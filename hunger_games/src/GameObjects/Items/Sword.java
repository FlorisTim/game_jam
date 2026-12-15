package GameObjects.Items;

import GameObjects.Entity;
import GameObjects.Item;

public class Sword extends Item {
    public int durability = 100;

    public Sword(int durability){
        durability = 100;
        image = sketch.loadImage("assets/apple.png");
        image.resize(100,80);

    }

    @Override
    public void use(Entity target) {

    }

    @Override
    public void draw(float x, float y) {
        sketch.image(this.image, x, y);
    }
}
