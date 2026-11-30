package io.github.lamamilu.mpp_game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import com.badlogic.gdx.ApplicationListener;

import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    SpriteBatch batch;
    FitViewport viewport;
    BitmapFont font;

    Texture guyTexture;
    Texture guy2Texture;
    Texture bgTexture;
    Texture leafTexture;

    Sprite guySprite;
    Sprite leafSprite;

    Rectangle guyRectangle;
    Rectangle leafRectangle;

    @Override
    public void create() {

        guyTexture = new Texture("guy.png");
        guy2Texture = new Texture("guy2.png");
        bgTexture = new Texture("bg.png");
        leafTexture = new Texture("leaf.png");

        batch = new SpriteBatch();
        viewport = new FitViewport(8, 8);

        font = new BitmapFont();
        font.setUseIntegerPositions(false);
		font.getData().setScale(viewport.getWorldHeight() / Gdx.graphics.getHeight());

        guySprite = new Sprite(guyTexture);
        guySprite.setSize(1,2);

        leafSprite = new Sprite(leafTexture);
        leafSprite.setSize(1,1);
        leafSprite.setPosition(6, 0);

        guyRectangle = new Rectangle();
        leafRectangle = new Rectangle();
    }

    @Override
    public void render() {

        // DRAW

        ScreenUtils.clear(Color.WHITE);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        
        batch.begin();

        batch.draw(bgTexture, 0, 0, 8, 8); // draw the bucket with width/height of 1 meter
        guySprite.draw(batch);
        leafSprite.draw(batch);

        batch.end();



        // INPUT

        float speed = 4f;
        float delta = Gdx.graphics.getDeltaTime(); // retrieve the current delta

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            guySprite.translateX(speed * delta); // Move the guy right
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            guySprite.translateX(-speed * delta); // Move the guy left
        }

        if (Gdx.input.isTouched()) {
            guySprite.setTexture(guy2Texture);
        } else {
            guySprite.setTexture(guyTexture);
        }

        guyRectangle.set(guySprite.getX(), guySprite.getY(), guySprite.getWidth(), guySprite.getHeight());
        leafRectangle.set(leafSprite.getX(), leafSprite.getY(), leafSprite.getWidth(), leafSprite.getHeight());



        // LOGIC

        if (guyRectangle.overlaps(leafRectangle)) setScreen(new MainMenuScreen(this));

        super.render();

    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

        // Resize your screen here. The parameters represent the new window size.
        viewport.update(width, height, true); // true centers the camera
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
}