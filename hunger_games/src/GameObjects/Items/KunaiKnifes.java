package GameObjects.Items;

import GameObjects.Entity;
import GameObjects.Item;

public class KunaiKnifes extends Item {
    public KunaiKnifes() {
        name = "Apple";
        description = "Eat it to gain 5 hp";

        image = sketch.loadImage("assets/SlopKunai.png");
        image.resize(100,80);

    }

    public void draw(float x, float y){
        sketch.image(image, x, y);
    }

    public void use(){
        owner.heal(5);
        remove();
    }

    public void use(Entity target){
    }
}
