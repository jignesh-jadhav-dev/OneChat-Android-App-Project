package com.example.messanger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class videocall21 extends AppCompatActivity {

    Button buttonBack15;
    ImageView imageView811,imageView901;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_videocall21);

        buttonBack15 = findViewById(R.id.buttonback15);

        imageView811 = findViewById(R.id.imageView811);
        imageView901 = findViewById(R.id.imageView901);

        buttonBack15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(videocall21.this,information.class);
                startActivity(intent);
                finish();
            }
        });

        imageView811.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(videocall21.this,imageView811.class);
                startActivity(intent);
                finish();
            }
        });


        imageView901.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(videocall21.this,imageView901.class);
                startActivity(intent);
                finish();
            }
        });
    }
}