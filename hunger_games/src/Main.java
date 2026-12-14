import processing.core.PApplet;

public class Main extends PApplet {

    public void settings() {
        size(800, 600);
    }

    public void setup() {
        background(30);
    }

    public void draw() {
        fill(255, 100, 50);

        ellipse(mouseX, mouseY, 60, 60);
    }

    public static void main(String[] args) {
        PApplet.main(Main.class);
    }
}
