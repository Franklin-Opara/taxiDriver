package com.franklinopara.taxidriver.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.franklinopara.taxidriver.TaxiGame;
import com.franklinopara.taxidriver.entities.Taxi;
import com.franklinopara.taxidriver.ui.HUD;

public class GameScreen extends ScreenAdapter {
    public static final float WORLD_WIDTH = 1280f;
    public static final float WORLD_HEIGHT = 720f;

    private final TaxiGame game;
    private final OrthographicCamera camera;
    private final Viewport viewport;
    private final ShapeRenderer shapes;
    private final Taxi taxi;
    private final HUD hud;
    private final Rectangle mapBounds;

    public GameScreen(TaxiGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);
        shapes = new ShapeRenderer();
        mapBounds = new Rectangle(40f, 40f, WORLD_WIDTH - 80f, WORLD_HEIGHT - 80f);
        taxi = new Taxi(WORLD_WIDTH * 0.5f, WORLD_HEIGHT * 0.5f);
        hud = new HUD(game.getBatch());
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new MenuScreen(game));
            dispose();
            return;
        }

        taxi.update(delta, mapBounds);
        camera.position.set(WORLD_WIDTH * 0.5f, WORLD_HEIGHT * 0.5f, 0f);
        camera.update();

        Gdx.gl.glClearColor(0.08f, 0.1f, 0.1f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        shapes.setProjectionMatrix(camera.combined);
        drawCity();
        taxi.draw(shapes);
        game.getBatch().setProjectionMatrix(camera.combined);
        hud.draw(0, 100f);
    }

    private void drawCity() {
        shapes.begin(ShapeRenderer.ShapeType.Filled);
        shapes.setColor(0.1f, 0.13f, 0.13f, 1f);
        shapes.rect(0f, 0f, WORLD_WIDTH, WORLD_HEIGHT);

        shapes.setColor(0.18f, 0.18f, 0.17f, 1f);
        shapes.rect(0f, 300f, WORLD_WIDTH, 120f);
        shapes.rect(560f, 0f, 130f, WORLD_HEIGHT);
        shapes.rect(120f, 80f, 170f, 560f);
        shapes.rect(850f, 80f, 150f, 560f);

        shapes.setColor(0.08f, 0.12f, 0.14f, 1f);
        shapes.rect(330f, 80f, 180f, 180f);
        shapes.rect(730f, 80f, 100f, 180f);
        shapes.rect(1030f, 80f, 160f, 180f);
        shapes.rect(330f, 460f, 180f, 180f);
        shapes.rect(730f, 460f, 100f, 180f);
        shapes.rect(1030f, 460f, 160f, 180f);

        shapes.setColor(Color.YELLOW);
        shapes.rect(0f, 357f, WORLD_WIDTH, 6f);
        shapes.rect(622f, 0f, 6f, WORLD_HEIGHT);
        shapes.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        shapes.dispose();
        hud.dispose();
    }
}
