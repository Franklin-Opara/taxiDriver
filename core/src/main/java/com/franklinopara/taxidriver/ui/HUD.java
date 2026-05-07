package com.franklinopara.taxidriver.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class HUD {
    private final SpriteBatch batch;
    private final BitmapFont font;

    public HUD(SpriteBatch batch) {
        this.batch = batch;
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        font.setColor(Color.WHITE);
    }

    public void draw(int money, float fuelPercent) {
        batch.begin();
        font.draw(batch, "Money: $" + money, 24f, 696f);
        font.draw(batch, "Fuel: " + Math.round(fuelPercent) + "%", 24f, 660f);
        font.draw(batch, "Esc: Menu", 1100f, 696f);
        batch.end();
    }

    public void dispose() {
        font.dispose();
    }
}
