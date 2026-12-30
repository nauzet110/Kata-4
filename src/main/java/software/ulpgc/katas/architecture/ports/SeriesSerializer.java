package software.ulpgc.katas.architecture.ports;

import software.ulpgc.katas.architecture.domain.Series;

import java.util.Set;

public interface SeriesSerializer {
    String serialize(Series series);
}

