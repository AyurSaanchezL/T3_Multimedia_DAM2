package com.ayursl.multimedia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ayursl.multimedia.logo.Logo;
import com.ayursl.multimedia.sonido.Sonido;
import com.ayursl.multimedia.video.Video;

public class Inicio extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.inicio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnLogo = findViewById(R.id.btn_logo);
        Button btnAudio = findViewById(R.id.btn_sonido);
        Button btnVideo = findViewById(R.id.btn_video);

        btnLogo.setOnClickListener(v -> startActivity(new Intent(Inicio.this, Logo.class)));

        btnAudio.setOnClickListener(v -> startActivity(new Intent(Inicio.this, Sonido.class)));

        btnVideo.setOnClickListener(v -> startActivity(new Intent(Inicio.this, Video.class)));
    }
}