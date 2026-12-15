package GameObjects.Items;

import GameObjects.Entity;
import GameObjects.Item;

public class RottenApple extends Item {

    public RottenApple() {
        name = "rotten apple";
        description = "Upon eating could damage 2 or heal 5";
        image = sketch.loadImage("assets/AppleRotte.png");
        image.resize(100,80);

    }


    public void draw(float x, float y) {
        sketch.image(image, x, y);

    }


    public void use(Entity target) {
        if (used)
            owner.heal(-5);
        else owner.heal(+5);
        remove();
    }
}