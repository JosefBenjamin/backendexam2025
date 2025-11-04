package app.dtos.candidatedtos;

public record UpdateCandidateDTO(
        Long id,
        String fullname,
        String phoneNumber,
        String educationalBackground
) {
}
