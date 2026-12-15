package GameObjects;

import java.util.ArrayList;
import java.util.List;

import Engine.Game;
import GameObjects.Entities.DroppedItem;
import GameObjects.Items.Apple;
import processing.core.PApplet;
import processing.core.PImage;

import static processing.core.PApplet.println;

public abstract class Entity {
    public int health = 100;
    public int maxHealth = 100;
    public float x = 0;
    public float y = 0;
    public float xVel = 0f;
    public float yVel = 0f;
    boolean immovable = false;
    public float friction = 1.2f;
    public float bounce = 10f;
    public PImage image = null;
    public static PApplet sketch = null;

    public Item mainHand = null;

    public static void grant(PApplet sketch) {
        Entity.sketch = sketch;
    }

    public ArrayList<Item> inventory = new ArrayList<>();

    public abstract void start();

    public abstract void update();

    public abstract void touch(Entity entity);

    public Entity(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void colllide() {

        for (Entity a : Game.entities) {

            float xDist = (a.x + a.image.pixelWidth / 2f) - (x + image.pixelWidth / 2f);
            float yDist = (a.y + a.image.pixelHeight / 2f) - (y + image.pixelHeight / 2f);
            float dist = (float) Math.sqrt(xDist * xDist + yDist * yDist);

            if (dist < 50f && dist > 0) {
                touch(a);
                xVel -= bounce / Math.abs(xDist) > 1 ? xDist : Math.signum(xDist);
                yVel -= bounce / Math.abs(yDist) > 1 ? yDist : Math.signum(yDist);
            }
        }
    }

    public void move(){
        xVel /= friction;
        yVel /= friction;
        x += xVel;
        y += yVel;
    }

    public void removeEmptyItems(){
        ArrayList<Item> newInventory = new ArrayList<>();
        for (Item i : inventory){
            if (!i.used){
                newInventory.add(i);
            }
        }
        inventory = newInventory;
    }

    public boolean alive = true;


    public void giveItem(Item item) {
        inventory.add(item);
        item.owner = this;
    }

    public void move(float x, float y) {
        xVel += x;
        yVel += y;
    }

    public void heal(int amount) {
        health += amount;
        health = Math.min(health, maxHealth);
    }

    public void delete(){
        for (Item i : inventory){
            Game.newEntities.add(new DroppedItem((float) (x + Math.random()*5),(float) (y + Math.random()*5), i));
        }
        alive = false;
    }

    public void damage(int amount) {
        health -= amount;
        if (health < 0){
            delete();
        }
    }

    public void cameraDraw(){
        float ox = this.x;
        float oy = this.y;
        float x = Game.mainCharacter.x - sketch.pixelWidth/2f + 90;
        float y = Game.mainCharacter.y - sketch.pixelHeight/2f + 100;

        this.x -= x;
        this.y -= y;

        draw();

        this.x = ox;
        this.y = oy;
    }

    public abstract void draw();
}
