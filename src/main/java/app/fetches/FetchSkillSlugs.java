package app.fetches;

import app.exceptions.ApiException;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Set;

public class FetchSkillSlugs {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    // ADDED: A constant for the base URL to avoid "magic strings".
    private static final String API_BASE_URL = "https://apiprovider.cphbusinessapps.dk/api/v1/skills/stats?slugs=";

    public String fetchSkillStats(Set<String> slugs) {
        // CHANGED: Validation now checks if the collection is null or empty.
        if (slugs == null || slugs.isEmpty()) {
            throw new ApiException(400, "A non-empty set of skill slugs is required for fetching stats.");
        }

        //takes all the strings in the Set<String> slugs and concatenates them into one single comma-separated string
        String joinedSlugs = String.join(",", slugs);
        String fullUrl = API_BASE_URL + joinedSlugs;

        HttpRequest request;
        try {
            request = HttpRequest.newBuilder()
                    //Use the dynamically built URL.
                    .uri(new URI(fullUrl))
                    .GET()
                    .build();
        } catch (URISyntaxException ex) {
            throw new ApiException(500, "Could not prepare external API request", ex);
        }

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                // The API call was made, but the external service returned an error.
                throw new ApiException(response.statusCode(), "External API returned status " + response.statusCode());
            }
            return response.body();
        } catch (IOException ex) {
            // The request could not be sent (e.g., network error).
            throw new ApiException(502, "Error communicating with the external skill stats API", ex);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new ApiException(502, "External API call interrupted", ex);
        }
    }
}