package GameObjects.Items;

import GameObjects.Entity;
import GameObjects.Item;

public class Sword extends Item {
    public int durability = 100;
    public int damage = 5;

    public Sword(int durability, int damage){
        this.durability = durability;
        this.damage = damage;
        image = sketch.loadImage("assets/SlopKatana.png");
        image.resize(100,80);

    }

    @Override
    public void use(Entity target) {
        target.damage(damage);
        durability -= 1;
        if (durability < 0){
            remove();
        }
    }

    @Override
    public void draw(float x, float y) {
        sketch.image(this.image, x, y);
    }
}
