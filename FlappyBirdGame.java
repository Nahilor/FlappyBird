import de.gurkenlabs.litiengine.Game;

public final class FlappyBirdGame implements IGame {

    @Override
    public void start(String... args) {
        Game.init(args);
        Game.info().setName("Flappy Bird");
        Game.info().setVersion("1.0.0");
        Game.start();
    }

    @Override
    public void stop() {
        Game.exit();
    }
}
