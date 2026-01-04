package com.ayursl.multimedia.sonido;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ayursl.multimedia.Inicio;
import com.ayursl.multimedia.R;

public class Sonido extends AppCompatActivity {

    private enum Canciones {
        LATIN_GIRL, THE_BEATLES
    }

    private ImageButton btnVolver, btnPlayPause;
    private TextView tituloSonido;
    private SeekBar progressionBar, volumenBar;
    private Button btnNext;
    private ImageView portada;
    private Canciones cancion;
    private final String latinGirl = "Latin Girl";  // título 1
    private final String theBeatles = "I Want To Hold Your Hand";   // título 2

    private MediaPlayer reproductor;
    private Handler handler;    // para actualizar la barra de progreso

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sonido);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        reproductor = new MediaPlayer();
        handler = new Handler();

        cancion = Canciones.THE_BEATLES;

        btnVolver = findViewById(R.id.btn_volver);
        btnPlayPause = findViewById(R.id.btn_play_pause);
        tituloSonido = findViewById(R.id.titulo_sonido);
        progressionBar = findViewById(R.id.progreso_sonido);
        volumenBar = findViewById(R.id.volumen_sonido);
        btnNext = findViewById(R.id.btn_next);
        portada = findViewById(R.id.portada);

        volumenBar.setMax(100);

        btnVolver.setOnClickListener(v -> {
            reproductor.release();
            startActivity(new Intent(Sonido.this, Inicio.class));
        });

        progressionBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // El parámetro 'fromUser' indica si ha sido un cambio del usuario y no del progreso del sonido
                if (fromUser && reproductor != null){
                    reproductor.seekTo(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { // Se ejecuta cuando el usuario toca la SeekBar.
                if (reproductor.isPlaying()){
                    reproductor.pause();
                }
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {  // Se ejecuta cuando el usuario suelta la SeekBar.
                reproductor.seekTo(seekBar.getProgress());
                reproductor.start();
            }
        });

        volumenBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float volume = progress / 100f;
                reproductor.setVolume(volume, volume);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                float volume = seekBar.getProgress() / 100f;
                reproductor.setVolume(volume, volume);
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                float volume = seekBar.getProgress() / 100f;
                reproductor.setVolume(volume, volume);
            }
        });

        btnPlayPause.setOnClickListener(v -> {
            if (!reproductor.isPlaying()){
                reproductor.start();
            }else{
                reproductor.pause();
            }
        });

        btnNext.setOnClickListener(v -> {
            if (cancion == Canciones.THE_BEATLES){
                cargarCancion(Canciones.LATIN_GIRL);
            }else{
                cargarCancion(Canciones.THE_BEATLES);
            }
        });

        // DATOS INICIALES
        cargarCancion(Canciones.THE_BEATLES);
    }

    private void cargarCancion(Canciones c){
        cancion = c;

        if (reproductor != null) {
            reproductor.release();
        }


        if (c == Canciones.THE_BEATLES){
            portada.setImageResource(R.drawable.the_beatles);
            tituloSonido.setText(theBeatles);
            reproductor = MediaPlayer.create(this, R.raw.the_beatles);
        }else{
            portada.setImageResource(R.drawable.latin_girl);
            tituloSonido.setText(latinGirl);
            reproductor = MediaPlayer.create(this, R.raw.latin_girl);
        }

        reproductor.setVolume(0.5f, 0.5f);
        volumenBar.setProgress(50);

        progressionBar.setMax(reproductor.getDuration());
        reproductor.start();
        actualizarProgressionBar();
    }

    private void actualizarProgressionBar(){
        Runnable actualizarProgreso = new Runnable() {
            @Override
            public void run() {
                if (reproductor != null && reproductor.isPlaying()){
                    progressionBar.setProgress(reproductor.getCurrentPosition());
                    handler.postDelayed(this, 500); // actualiza cada 0.5s
                }
            }
        };
        handler.post(actualizarProgreso);
    }
}