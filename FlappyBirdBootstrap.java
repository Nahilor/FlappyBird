public final class FlappyBirdBootstrap {

    public static void main(String[] args) {
        try {
            final FlappyBirdGame game = new FlappyBirdGame();
            game.start(args);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(e.hashCode());
        }
    }
}
