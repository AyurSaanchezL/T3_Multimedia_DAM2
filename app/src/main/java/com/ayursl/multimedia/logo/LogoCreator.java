package com.ayursl.multimedia.logo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.Path.Direction;
import android.view.View;

import java.util.Random;

public class LogoCreator extends View {
    private int color = Color.YELLOW;
    private float centroX, centroY, radioCirculo;
    private float velocidad = 7;
    private Paint pincel;
    private Path t1, t2, textoElipse, circulo;

    public LogoCreator(Context context) {
        super(context);
        init();
        post(animacion);
    }

    private void init(){
        pincel = new Paint();
        t1 = new Path();
        t2 = new Path();
        textoElipse = new Path();
        circulo = new Path();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);

        this.centroX = w / 2f;
        this.centroY = h / 2f;
        this.radioCirculo = centroX / 1.25f;

        circulo.addCircle(centroX, centroY, radioCirculo / 1.3f, Direction.CW);

        t1.moveTo(centroX, centroY - radioCirculo + 50);
        t1.lineTo(centroX - radioCirculo + 90, centroY + 180);
        t1.lineTo(centroX + radioCirculo - 90, centroY + 180);

        t2.moveTo(centroX, centroY + radioCirculo - 50);
        t2.lineTo(centroX - radioCirculo + 90, centroY - 180);
        t2.lineTo(centroX + radioCirculo - 90, centroY - 180);

        textoElipse.reset();
        textoElipse.addArc(
                centroX - radioCirculo/1.8f,
                150,
                centroX + radioCirculo/1.8f,
                radioCirculo-40,
                180,
                180
        );
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint pincelGradiente = new Paint();
        LinearGradient gradiente = new LinearGradient(
                0, 0,
                0, centroY*2,
                Color.parseColor("#779FBF"),
                Color.parseColor("#26B286"),
                Shader.TileMode.CLAMP
        );
        pincelGradiente.setShader(gradiente);
        canvas.drawRect(0, 0, getWidth(), getHeight(), pincelGradiente);

        pincel.setStrokeWidth(15);
        pincel.setColor(Color.WHITE);
        pincel.setStyle(Paint.Style.STROKE);    // para que solo dibuje el borde del círculo
        canvas.drawPath(circulo, pincel);
        pincel.setColor(color);
        pincel.setStyle(Paint.Style.FILL);
        canvas.drawPath(t1, pincel);
        canvas.drawPath(t2, pincel);

        pincel.setColor(Color.WHITE);
        pincel.setStrokeWidth(10);
        pincel.setStyle(Paint.Style.STROKE);
        canvas.drawPath(textoElipse, pincel);
        pincel.setStyle(Paint.Style.FILL);
        pincel.setTextSize(60);  // esto establece el tamaño de la fuente
        pincel.setFakeBoldText(true);
        pincel.setTextAlign(Paint.Align.CENTER);  // esto centra el texto en la curva
        pincel.setAntiAlias(true);  // esto hace que texto se vea más nítido

        // drawTextOnPath(String texto, Path trazo, float desplazamHor, float desplazamVert, Paint pincel)
        canvas.drawTextOnPath("Ayur Sánchez Lozano", textoElipse, 0, -35, pincel);
    }

    // ANIMACIÓN
    private Runnable animacion = new Runnable() {
        @Override
        public void run() {
            update();
            invalidate();
            postDelayed(this, 16);
        }
    };

    private void update(){
        Random rn = new Random();
        centroY += velocidad;

        if (centroY+(radioCirculo/1.3) < getHeight()/2f - 90) {
            velocidad *= -1;
            int r = rn.nextInt(256);
            int g = rn.nextInt(256);
            int b = rn.nextInt(256);
            color = Color.rgb(r, g, b);
        }
        if (centroY-(radioCirculo/1.3) > getHeight()/2f + 30) {
            velocidad *= -1;

            int r = rn.nextInt(256);
            int g = rn.nextInt(256);
            int b = rn.nextInt(256);
            color = Color.rgb(r, g, b);
        };

        circulo.reset();
        circulo.addCircle(centroX, centroY, radioCirculo/1.3f, Direction.CW);

        t1.reset();
        t1.moveTo(centroX, centroY - radioCirculo + 50);
        t1.lineTo(centroX - radioCirculo + 90, centroY + 180);
        t1.lineTo(centroX + radioCirculo - 90, centroY + 180);

        t2.reset();
        t2.moveTo(centroX, centroY + radioCirculo - 50);
        t2.lineTo(centroX - radioCirculo + 90, centroY - 180);
        t2.lineTo(centroX + radioCirculo - 90, centroY - 180);
    }
}
