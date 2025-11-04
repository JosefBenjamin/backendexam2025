package app.populators;

import java.util.Set;

public interface IPopulate<T, D> {
    Set<T> populateAndPersist(D dao);
}
