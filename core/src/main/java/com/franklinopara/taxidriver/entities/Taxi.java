package com.franklinopara.taxidriver.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Taxi {
    private static final float WIDTH = 42f;
    private static final float HEIGHT = 68f;
    private static final float ACCELERATION = 720f;
    private static final float MAX_SPEED = 310f;
    private static final float DRAG = 7.5f;

    private final Vector2 position;
    private final Vector2 velocity;
    private float rotation;

    public Taxi(float x, float y) {
        position = new Vector2(x, y);
        velocity = new Vector2();
        rotation = 0f;
    }

    public void update(float delta, Rectangle mapBounds) {
        float horizontal = axis(Input.Keys.LEFT, Input.Keys.A) - axis(Input.Keys.RIGHT, Input.Keys.D);
        float vertical = axis(Input.Keys.UP, Input.Keys.W) - axis(Input.Keys.DOWN, Input.Keys.S);

        Vector2 input = new Vector2(-horizontal, vertical);
        if (input.len2() > 0f) {
            input.nor();
            velocity.mulAdd(input, ACCELERATION * delta);
            velocity.limit(MAX_SPEED);
            rotation = input.angleDeg() - 90f;
        } else {
            velocity.lerp(Vector2.Zero, MathUtils.clamp(DRAG * delta, 0f, 1f));
        }

        position.mulAdd(velocity, delta);
        clampToMap(mapBounds);
    }

    public void draw(ShapeRenderer shapes) {
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(Color.YELLOW);
        shapes.rect(position.x - WIDTH * 0.5f, position.y - HEIGHT * 0.5f, WIDTH * 0.5f, HEIGHT * 0.5f,
            WIDTH, HEIGHT, 1f, 1f, rotation);

        shapes.setColor(Color.BLACK);
        shapes.rect(position.x - 13f, position.y - 12f, 26f, 20f);
        shapes.setColor(Color.WHITE);
        shapes.rect(position.x - 12f, position.y + 18f, 24f, 10f);
        shapes.end();
    }

    private int axis(int keyA, int keyB) {
        return Gdx.input.isKeyPressed(keyA) || Gdx.input.isKeyPressed(keyB) ? 1 : 0;
    }

    private void clampToMap(Rectangle mapBounds) {
        float halfWidth = WIDTH * 0.5f;
        float halfHeight = HEIGHT * 0.5f;
        position.x = MathUtils.clamp(position.x, mapBounds.x + halfWidth, mapBounds.x + mapBounds.width - halfWidth);
        position.y = MathUtils.clamp(position.y, mapBounds.y + halfHeight, mapBounds.y + mapBounds.height - halfHeight);

        if (position.x <= mapBounds.x + halfWidth || position.x >= mapBounds.x + mapBounds.width - halfWidth) {
            velocity.x = 0f;
        }
        if (position.y <= mapBounds.y + halfHeight || position.y >= mapBounds.y + mapBounds.height - halfHeight) {
            velocity.y = 0f;
        }
    }
}
