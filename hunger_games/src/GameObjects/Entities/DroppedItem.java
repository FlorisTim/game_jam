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
        float offset1 = (float) Math.sin(Game.timer)*10;
        float offset2 = (float) Math.cos(Game.timer)*5;
        item.draw(x + offset1,y + offset2);
    }
}
