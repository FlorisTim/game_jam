package GameObjects.Entities;

import Engine.Game;
import GameObjects.Entity;
import GameObjects.Items.KunaiKnifes;
import GameObjects.Items.Sword;
import processing.core.PConstants;


public class Player extends Entity {
    public Player(float x, float y) {
        super(x, y);

        health = 100;
        maxHealth = 100;

        image = sketch.loadImage("assets/SlopSantaHat.png");
        image.resize(250, 200);
    }

    public void start() {
        giveItem(new Sword(5, 10));
        giveItem(new KunaiKnifes(5, 10));
    }

    public void update() {
        yVel += Game.inputYVel * 1.5f;
        xVel += Game.inputXVel * 1.5f;

        Game.mainCharacter = this;
    }

    float armOffset = 0;

    public void touch(Entity entity) {
        if (armOffset < 1) {
            armOffset = 5;
            if (mainHand == null) {
                entity.damage(1);
            } else {

                mainHand.use(entity);
            }
        }
    }

    public void draw() {
        sketch.pushMatrix();
        sketch.translate(70, 100);
        float speed = (float) Math.sqrt(xVel * xVel + yVel * yVel) / 20;
        leftLeg(speed);
        rightLeg(speed);
        leftArm(speed);
        torso(speed);
        rightArm(speed);
        sketch.popMatrix();
    }

    void torso(float speed) {
        sketch.fill(255, 255, 1);

        sketch.pushMatrix();
        sketch.translate(x, y - 60);
        sketch.rect(-22, (float) Math.cos((Game.timer * 4)) * speed * 10, 44, 60);
        sketch.rect(-18, (float) Math.sin((Game.timer * 4)) * speed * 10 - 36, 36, 36);
        sketch.image(image, -105, (float) Math.sin((Game.timer * 4 - 1)) * speed * 10 - 134);
        sketch.popMatrix();
    }

    void leftArm(float speed) {

        sketch.fill(255, 255, 1);

        sketch.pushMatrix();
        sketch.translate(x - 30, y - 60);
        sketch.rotate((float) Math.sin((Game.timer * 4) + PConstants.PI) * speed);
        sketch.rect(-7, 0, 14, 60);
        sketch.popMatrix();
    }

    void rightArm(float speed) {

        sketch.fill(255, 1, 1);

        sketch.pushMatrix();
        sketch.translate(x + 30, y - 60);
        sketch.rotate((float) Math.sin((Game.timer * 4)) * speed + armOffset);
        sketch.rect(-7, 0, 14, 60);
        if (mainHand != null) {
            sketch.translate(-73, 85);
            sketch.rotate(5);
            mainHand.draw(0, 0);
        }
        sketch.popMatrix();
        armOffset /= 1.1f;
    }

    void rightLeg(float speed) {

        sketch.fill(255, 1, 255);

        sketch.pushMatrix();
        sketch.translate(x + 15, y);
        sketch.rotate((float) Math.sin((Game.timer * 4) + PConstants.PI) * speed);
        sketch.rect(-9, 0, 18, 60);
        sketch.popMatrix();
    }

    void leftLeg(float speed) {

        sketch.fill(1, 1, 255);

        sketch.pushMatrix();
        sketch.translate(x - 15, y);
        sketch.rotate((float) Math.sin(Game.timer * 4) * speed);
        sketch.rect(-9, 0, 18, 60);
        sketch.popMatrix();
    }
}
