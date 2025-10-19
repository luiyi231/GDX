package com.mygdx.sensorgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class MyGdxGame extends ApplicationAdapter {
    private ShapeRenderer shapeRenderer;
    private float ballX, ballY, ballRadius = 30;
    private float targetX, targetY, targetRadius = 30;
    private float speed = 5f;
    private BitmapFont font;
    private SpriteBatch batch;
    private boolean showMessage = true;

    @Override
    public void create() {
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2);

        // posición inicial bola en el centro
        ballX = Gdx.graphics.getWidth() / 2f;
        ballY = Gdx.graphics.getHeight() / 2f;

        // posición inicial objetivo aleatoria
        targetX = (float)Math.random() * (Gdx.graphics.getWidth() - targetRadius * 2) + targetRadius;
        targetY = (float)Math.random() * (Gdx.graphics.getHeight() - targetRadius * 2) + targetRadius;
    }

    @Override
    public void render() {
        float accelX = Gdx.input.getAccelerometerX();
        float accelY = Gdx.input.getAccelerometerY();

        // mover bola con acelerómetro
        ballX -= accelX * speed;
        ballY += accelY * speed;

        // limitar dentro de la pantalla
        if (ballX < ballRadius) ballX = ballRadius;
        if (ballX > Gdx.graphics.getWidth() - ballRadius) ballX = Gdx.graphics.getWidth() - ballRadius;
        if (ballY < ballRadius) ballY = ballRadius;
        if (ballY > Gdx.graphics.getHeight() - ballRadius) ballY = Gdx.graphics.getHeight() - ballRadius;

        // limpiar pantalla
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // dibujar bola y objetivo
        shapeRenderer.begin(ShapeType.Filled);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.circle(ballX, ballY, ballRadius);
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.circle(targetX, targetY, targetRadius);
        shapeRenderer.end();

        // dibujar mensaje de bienvenida
        if (showMessage) {
            batch.begin();
            font.draw(batch, "Inclina el celular para mover la bola!", 50, Gdx.graphics.getHeight() / 2f);
            batch.end();
        }

        // comprobar si tocó el objetivo
        float dx = ballX - targetX;
        float dy = ballY - targetY;
        float distance = (float)Math.sqrt(dx * dx + dy * dy);
        if (distance < ballRadius + targetRadius) {
            // reposicionar objetivo aleatoriamente
            targetX = (float)Math.random() * (Gdx.graphics.getWidth() - targetRadius * 2) + targetRadius;
            targetY = (float)Math.random() * (Gdx.graphics.getHeight() - targetRadius * 2) + targetRadius;
            showMessage = false;
        }
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
        font.dispose();
        batch.dispose();
    }
}
