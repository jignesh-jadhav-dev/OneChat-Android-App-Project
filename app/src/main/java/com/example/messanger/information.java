package com.example.messanger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class information extends AppCompatActivity {

    Button buttonback;

    TextView communicationn,gallary,cameraFeature,voiceCall01,videoCall21,setting12,logout32;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        buttonback = findViewById(R.id.button_back);

        communicationn = findViewById(R.id.communication);
        gallary = findViewById(R.id.gallary01);
        cameraFeature = findViewById(R.id.camerafeature);
        voiceCall01 = findViewById(R.id.voicecall01);
        videoCall21 = findViewById(R.id.videocall21);
        setting12 = findViewById(R.id.setting123);
        logout32 = findViewById(R.id.logout321);


        buttonback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        communicationn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,communication.class);
                startActivity(intent);

            }
        });

        gallary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,gallary01.class);
                startActivity(intent);

            }
        });

        cameraFeature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,camerafeature.class);
                startActivity(intent);

            }
        });

        voiceCall01.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,voicecall01.class);
                startActivity(intent);

            }
        });

        videoCall21.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,videocall21.class);
                startActivity(intent);

            }
        });

        setting12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,setting123.class);
                startActivity(intent);

            }
        });

        logout32.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(information.this,logout321.class);
                startActivity(intent);

            }
        });
    }
}