package pi2.Webserver;

import java.util.HashMap;
import java.util.Map;

import io.vertx.core.Future;
import io.vertx.core.VerticleBase;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.StaticHandler;
import io.vertx.ext.web.templ.handlebars.HandlebarsTemplateEngine;
import io.vertx.ext.web.handler.BodyHandler;

import pi2.Webserver.Pokemon;

public class MainVerticle extends VerticleBase {
  private HandlebarsTemplateEngine engine;
  private final int PORT = 8888;

  private void handleGetPokedex(RoutingContext ctx) {
    // Prepare the variables for the Handlebars template
    Map<String, Object> data = new HashMap<>();
    data.put("gen1", Pokemon.GEN1);

    engine.render(data, "templates/pokedex.hbs").onComplete(res -> {
      if (res.succeeded()) {
        ctx.response()
            .putHeader("content-type", "text/html; charset=utf-8")
            .setStatusCode(200)
            .end(res.result());
      } else {
        ctx.fail(res.cause());
      }
    });
  }

  @Override
  public Future<?> start() {
    var router = Router.router(vertx);
    engine = HandlebarsTemplateEngine.create(vertx);

    router.get("/pokedex").handler(this::handleGetPokedex);

    return vertx.createHttpServer()
        .requestHandler(router)
        .listen(PORT).onSuccess(http -> {
          System.out.println("Webserver started: http://localhost:" + PORT);
        });
  }
}
