package GameObjects.Entities;

import Engine.Game;
import GameObjects.Entity;
import GameObjects.Items.Apple;
import GameObjects.Items.Sword;

public class Chicken extends Entity {
    public Chicken(float x, float y) {
        super(x, y);
        health = 10;
        maxHealth = 100;

        image = sketch.loadImage("assets/Kip.png");
        image.resize(120,100);



    }


    @Override
    public void draw() {
        sketch.image(image, x-50,y+30);
    }

    public void start() {
        giveItem(new Apple());
        giveItem(new Sword(5, 10));
        giveItem(new Apple());
        giveItem(new Sword(5, 10));
    }

    @Override
    public void update() {

    }

    @Override
    public void touch(Entity entity) {

    }





}
