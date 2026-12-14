package Engine;

import processing.core.PApplet;

interface VoidLambda{
    void op();
}

public class GUI{
    static PApplet sketch = null;

    public static void grant(PApplet sketch){
        GUI.sketch = sketch;
    }

    static boolean clicked = false;

    static boolean checkClick(){
        boolean result = false;
        if (sketch.mousePressed){
            if (!clicked) {result = true;}
            clicked = true;
        } else {
            clicked = false;
        }
        return result;
    }

    public static void button(float x, float y, String text, VoidLambda op){
        float w = sketch.textWidth(text)+12;
        x -= w/2;
        boolean hover = (
                sketch.mouseX > x-6 && sketch.mouseX < x + w &&
                        sketch.mouseY + 40 > y && sketch.mouseY < y + 20
        );
        sketch.textSize(50);
        sketch.fill(hover ? 0 : 127);
        sketch.rect(x-6, y-40, w, 50);
        sketch.fill(255);
        sketch.text(text, x, y);
        if (hover && checkClick()) {
            op.op();
        }

    }
}
