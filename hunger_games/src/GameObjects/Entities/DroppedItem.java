package GameObjects.Entities;

import Engine.Game;
import GameObjects.Entity;
import GameObjects.Item;

public class DroppedItem  extends Entity {

    Item item;

    public DroppedItem(float x, float y, Item item) {
        super(x, y);
        this.item = item;
        this.image = item.image;
    }

    public void start() {}
    public void update() {}

    public void touch(Entity entity) {
        entity.giveItem(item);
        delete();
    }

    public void draw() {
        float offset = (float) Math.cos(Game.timer)*1;

        sketch.pushMatrix();
        sketch.translate(x-offset*image.pixelWidth/2f,y);
        sketch.scale(offset ,1);

        item.draw(0,offset*10);
        sketch.popMatrix();
    }
}
