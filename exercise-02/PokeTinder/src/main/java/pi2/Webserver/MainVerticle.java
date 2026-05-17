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

public class MainVerticle extends VerticleBase {
  private HandlebarsTemplateEngine engine;
  private final int PORT = 8888;

  /**
   * Generate the image URL with leading zeros
   */
  private String pokemonImageURL(int pokedexNumber) {
    return String.format("./static/images/pokemon/%03d.png", pokedexNumber);
  }

  private int randomPokemonNumber() {
    // TODO: Randomize the number [1, 151], currently it is always Eevee.
    return 133;
  }

  private void handleGetRoot(RoutingContext ctx) {
    // Get a random Pokemon ID
    int pokenumber = randomPokemonNumber();

    System.out.println("[GET /] Serve request with Pokemon: " + pokenumber);

    // Prepare the variables for the Handlebars template
    Map<String, Object> data = new HashMap<>();
    data.put("pokenumber", pokenumber);
    data.put("imageUrl", pokemonImageURL(pokenumber));

    // Render the index.hbs template
    engine.render(data, "templates/index.hbs").onComplete(res -> {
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

  private void handlePostLike(RoutingContext ctx) {
    System.out.println("[POST /like] Received JSON: " + ctx.body().asString());
    // Read the pokemon number from the JSON object
    JsonObject jsonBody = ctx.body().asJsonObject();
    int pokenumber = jsonBody.getInteger("pokemon");

    // TODO: Count the likes. You can do this in a global array.

    // TODO: Send the appropriate text back (as HTML), later use voting.hbs
    ctx.response()
        .putHeader("content-type", "text/html; charset=utf-8")
        .setStatusCode(200)
        .end("POST /like ist noch nicht implementiert");
  }

  @Override
  public Future<?> start() {
    var router = Router.router(vertx);

    // Remember Template Engines from PI1? We can use them with Vert.x too.
    engine = HandlebarsTemplateEngine.create(vertx);

    // Static Content
    router.route("/static/*").handler(
        StaticHandler.create("public"));

    // Dynamic Content
    router.get("/")
        .handler(this::handleGetRoot);
    router.post("/like")
        .handler(BodyHandler.create())
        .handler(this::handlePostLike);
    // TODO: Implement POST /dislike
    // TODO: Implement GET /highscore
    // TODO: Implement GET /api/highscore

    return vertx.createHttpServer()
        .requestHandler(router)
        .listen(PORT).onSuccess(http -> {
          System.out.println("Webserver started: http://localhost:" + PORT);
        });
  }
}
