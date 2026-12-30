package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.architecture.domain.InvalidInputException;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usecases.CalculateFibonacciSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;

import java.util.Map;

public class Main {
    private static final int PORT = 8080;
    private static final Gson GSON = new Gson();
    private  static  final UseCase USE_CASE = new CalculateFibonacciSeriesUseCase(new GsonSeriesSerializer());

    private static void main(String[] args){
        Javalin.create(Main::init).start(PORT);
    }

    private static void init(JavalinConfig config) {
        config.routes.get("/fibonacci", Main::fibonacci);
    }

    private static void fibonacci(@NotNull Context context) {
        context.contentType("application/json");
        try {
            Input input = new ContextInput(context);
            Output output = USE_CASE.execute(input);
            context.status(200).result(output.result());
        } catch (InvalidInputException e){
            context.status(400).result(GSON.toJson(Map.of("error", e.getMessage())));
        }
    }
}
