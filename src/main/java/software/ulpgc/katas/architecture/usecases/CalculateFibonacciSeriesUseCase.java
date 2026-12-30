package software.ulpgc.katas.architecture.usecases;

import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.architecture.domain.InvalidInputException;
import software.ulpgc.katas.architecture.domain.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculateFibonacciSeriesUseCase implements UseCase {
    private static final int MAX_LENGTH = 47;
    private final SeriesSerializer serializer;

    public CalculateFibonacciSeriesUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output execute(Input input) {
        int n = input.get("n").asInteger();
        if(n<0|| n>MAX_LENGTH){
            throw new InvalidInputException("Parameter n must be between 0 and MAX_LENGTH");
        }
        Series series = calculate(n);
        return () -> serializer.serialize(series);
    }

    private Series calculate(int n) {
        Series series = new Series();
        int a=0;
        int b=1;
        for(int i=0; i<n; i++){
            series = series.put(a);
            a=b;
            b+=series.last();
        }
        return series;
    }
}
