package Engine;

import GameObjects.Entities.Chicken;
import GameObjects.Entities.DroppedItem;
import GameObjects.Entities.Enemy;
import GameObjects.Entities.Player;
import GameObjects.Entity;
import GameObjects.Item;
import GameObjects.Items.Apple;
import processing.core.PApplet;
import processing.core.PImage;

import java.util.ArrayList;

public class Game {
    public static Screen screen = Screen.Title;
    static PApplet sketch = null;

    public static void grant(PApplet sketch) {
        Game.sketch = sketch;
        bg = sketch.loadImage("assets/IslandMap.png");
        bg.resize(15000,10500);
    }

    public static void setScreen(Screen screen) {
        Game.screen = screen;
    }

    public static PImage bg = null;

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
    public static ArrayList<Entity> newEntities = null;

    static void gameScreen() {
        timer += 0.1f;

        if (!gamePrepared) {
            Player p = new Player(2500, 1000);
            mainCharacter = p;
            entities = new ArrayList<>();
            entities.add(p);
            entities.add(new Enemy(2600,1000));
            entities.add(new Enemy(2600,1000));
            entities.add(new Enemy(2600,1000));
            entities.add(new Enemy(2600,1000));
            entities.add(new Enemy(2600,1000));
            entities.add(new Enemy(2600,1000));
            entities.add(new DroppedItem(120, 0, new Apple()));
            entities.add(new DroppedItem(200, 20, new Apple()));
            entities.add(new Chicken(2500,1100));

            for (Entity e : entities) {
                e.start();
            }
            gamePrepared = true;
            return;
        }
        sketch.image(bg, -mainCharacter.x - mainCharacter.xVel,-mainCharacter.y - mainCharacter.yVel);
        newEntities = new ArrayList<>();
        for (Entity e : entities) {
            e.colllide();
            e.move();
            e.update();
            e.removeEmptyItems();
            e.cameraDraw();
        }
        float inventX = 10;

        sketch.fill(0, 0, 0);
        sketch.rect(10, 10, 200, 20);
        sketch.fill(255, 0, 0);
        sketch.rect(10, 10, (200f / mainCharacter.maxHealth) * mainCharacter.health, 20);
        for (Item i : mainCharacter.inventory) {
            sketch.fill(64);
            sketch.rect(inventX, 35, i.image.pixelWidth, i.image.pixelHeight);
            i.draw(inventX, 35);
            GUI.button(inventX + 55, 145, "Use", i::use);

            inventX += i.image.pixelWidth + 10;
        }
        entities.addAll(Game.newEntities);
        ArrayList<Entity> filter = new ArrayList<>();
        for (Entity e : entities) {
            if (e.alive) {
                filter.add(e);
            }
        }
        entities = filter;
    }

    static void titleScreen() {
        gamePrepared = false;
        GUI.button(sketch.width / 2f, sketch.height / 2f, "start", () -> {
            Game.setScreen(Screen.Game);
        });
    }
}
