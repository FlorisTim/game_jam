package GameObjects;

import processing.core.PApplet;
import processing.core.PImage;

public abstract class Item {
    public String name = "Item";
    public String description = "Item description";
    public Entity owner = null;
    public PImage image = null;
    public boolean used = false;
    public static PApplet sketch = null;

    public abstract void use(Entity target);
    public abstract void use();
    public abstract void draw(float x, float y);
    public void remove(){
        if (owner.mainHand == this){
            owner.mainHand = null;
        }
        used = true;
    }
    public static void grant(PApplet sketch){
        Item.sketch = sketch;
    }


}
