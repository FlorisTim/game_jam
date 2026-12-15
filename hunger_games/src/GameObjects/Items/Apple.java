package GameObjects.Items;
import GameObjects.Entity;
import GameObjects.Item;


public class Apple extends Item {
    public Apple() {
        name = "Apple";
        description = "Eat it to gain 5 hp";

        image = sketch.loadImage("assets/apple.png");
        image.resize(100,80);

    }

    public void draw(float x, float y){
        sketch.image(image, x, y);
    }

    public void use(Entity target){

    }

    public void use() {
        owner.heal(5);
        remove();
    }
}
