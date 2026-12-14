package GameObjects.Entities;

import Engine.Game;
import GameObjects.Entity;
import GameObjects.Items.Apple;
import processing.core.PImage;


public class Player extends Entity {
    public int health = 100;
    public int maxHealth = 100;

    PImage second = sketch.loadImage("assets/john_smith_2.png");

    public Player(float x, float y) {
        super(x, y);

        image = sketch.loadImage("assets/john_smith.png");
        image.resize(200,200);
        second.resize(215,200);
    }

    public void start() {
        giveItem(new Apple());
        giveItem(new Apple());
        giveItem(new Apple());
        giveItem(new Apple());
        giveItem(new Apple());
    }

    public void update() {
        yVel += Game.inputYVel*1.5f;
        xVel += Game.inputXVel*1.5f;

        Game.mainCharacter = this;
    }

    public void touch(Entity entity) {

    }

    public void draw(){
        if (Game.timer % 2 < 1 ||  (Math.abs(xVel) < 0.3 && Math.abs(yVel) < 0.3)) {
            sketch.image(image, x, y);
        } else {
            sketch.image(second, x, y);
        }
    }
}
