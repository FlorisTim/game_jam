import Engine.GUI;
import Engine.Game;
import GameObjects.Entity;
import GameObjects.Item;
import processing.core.PApplet;

public class Main extends PApplet {

    public void settings() {
        pixelDensity(1);
        size(800, 600);
    }

    public void setup() {
        background(30);

        GUI.grant(this);
        Game.grant(this);
        Item.grant(this);
        Entity.grant(this);


    }

    public void draw() {
        background(30);
        Game.draw();
    }

    public static void main(String[] args) {
        PApplet.main(Main.class);
    }

    public void keyPressed() {
        if (keyCode == RIGHT) {
            Game.inputXVel = 1;
        }

        if (keyCode == LEFT) {
            Game.inputXVel = -1;
        }

        if (keyCode == UP) {
            Game.inputYVel = -1;
        }

        if (keyCode == DOWN) {
            Game.inputYVel = 1;
        }
    }

    public void keyReleased() {
        if (keyCode == RIGHT || keyCode == LEFT) {
            Game.inputXVel = 0;
        }

        if (keyCode == UP || keyCode == DOWN) {
            Game.inputYVel = 0;
        }
    }
}
