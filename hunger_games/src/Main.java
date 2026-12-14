import processing.core.PApplet;

public class Main extends PApplet {

    public static void main(String[] args) {
        PApplet.main("Main");
    }

    @Override
    public void settings() {
        size(800, 600);
    }

    @Override
    public void setup() {
        background(30);
    }

    @Override
    public void draw() {
        fill(255, 100, 100);
        noStroke();
        ellipse(mouseX, mouseY, 40, 40);
    }
}
