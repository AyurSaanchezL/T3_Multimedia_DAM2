package com.ayursl.multimedia.video;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ayursl.multimedia.Inicio;
import com.ayursl.multimedia.R;

public class Video extends AppCompatActivity {

    private static final int REQUEST_VIDEO = 1;  // código de permisos 1
    private static final int REQUEST_CAMERA_PERMISSION = 100;  // código de permisos 2

    private Button btnGrabar;
    private ImageButton btnVolver;
    private VideoView videoView;
    private Uri videoUri;  // dirección de almacenamiento del vídeo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGrabar = findViewById(R.id.btn_grabar);
        videoView = findViewById(R.id.video);
        btnVolver = findViewById(R.id.btn_volver);

        btnVolver.setOnClickListener(v -> {
            startActivity(new Intent(Video.this, Inicio.class));
        });

        btnGrabar.setOnClickListener(v -> {
            if (checkSelfPermission(Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                grabarVideo();
            } else {
                requestPermissions(
                        new String[]{Manifest.permission.CAMERA},
                        REQUEST_CAMERA_PERMISSION
                );
            }
        });
    }

    private void grabarVideo(){
        Intent i = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
        startActivityIfNeeded(i, REQUEST_VIDEO);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_VIDEO && resultCode == RESULT_OK) {
            videoUri = data.getData();
            reproducirVideo();
        }
    }

    private void reproducirVideo() {
        videoView.setVideoURI(videoUri);

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        videoView.start();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                grabarVideo();
            } else {
                Toast.makeText(this,
                        "Permiso de cámara denegado",
                        Toast.LENGTH_LONG).show();
            }
        }
    }

}