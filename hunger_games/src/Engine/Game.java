    package Engine;

    import GameObjects.Entities.DroppedItem;
    import GameObjects.Entities.Player;
    import GameObjects.Entity;
    import GameObjects.Item;
    import GameObjects.Items.Apple;
    import processing.core.PApplet;

    import java.util.ArrayList;

    public class Game {
        public static Screen screen = Screen.Title;
        static PApplet sketch = null;

        public static void grant(PApplet sketch){
            Game.sketch = sketch;
        }
        public static void setScreen(Screen screen){
            Game.screen = screen;
        }


        public static void draw() {
            switch (Game.screen) {
                case Screen.Title -> titleScreen();
                case Screen.Game -> gameScreen();
            }
        }

        public static float timer = 0;

        public static float inputXVel = 0;
        public static float inputYVel = 0;

        public static boolean gamePrepared = false;

        public static Entity mainCharacter = null;

        public static ArrayList<Entity> entities = null;

        static void gameScreen(){
            timer += 0.1f;
            if (!gamePrepared){
                entities = new ArrayList<>();
                entities.add(new Player(150,0));
                entities.add(new DroppedItem(120,0, new Apple()));
                entities.add(new DroppedItem(200,20, new Apple()));
                entities.add(new DroppedItem(665,400, new Apple()));

                for (Entity e : entities){
                    e.start();
                }
                gamePrepared = true;
                return;
            }
            for (Entity e : entities){
                e.colllide();
                e.move();
                e.update();
                e.removeEmptyItems();
                e.cameraDraw();
            }
            float inventX = 0;
            for (Item i : mainCharacter.inventory){
                sketch.fill(64);
                sketch.rect(inventX,0,i.image.pixelWidth,i.image.pixelHeight);
                i.draw(inventX, 0);
                GUI.button(inventX + 60, 100, "Use",() -> {
                    i.use(null);
                });
                inventX += i.image.pixelWidth + 20;
            }
            ArrayList<Entity> newEntities = new ArrayList<>();
            for (Entity e : entities){
                if (e.alive){
                    newEntities.add(e);
                }
            }
            entities = newEntities;
        }

        static void titleScreen(){
            gamePrepared = false;
            GUI.button(sketch.width/2f,sketch.height/2f,"start",() -> {
                Game.setScreen(Screen.Game);
            });
        }
    }
