package com.example.messanger;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class gallary extends AppCompatActivity {


    private final int GALLERY_REQ_CODE = 1000;
    ImageView imgGallary;
    Button backButton01;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_gallary);

        imgGallary = findViewById(R.id.imgGallery);
        Button btnGallary = findViewById(R.id.btnGallary);


        backButton01 = findViewById(R.id.backbutton01);

        backButton01.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(gallary.this,MainActivity.class);
                startActivity(intent);
            }
        });


        btnGallary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iGallary = new Intent(Intent.ACTION_PICK);
                iGallary.setData(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(iGallary,GALLERY_REQ_CODE);
            }
        });


    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data){
        super.onActivityResult(requestCode,resultCode,data);

        if (resultCode==RESULT_OK){

            if (requestCode==GALLERY_REQ_CODE);{
                //for gallary

                imgGallary.setImageURI(data.getData());
            }

        }
    }
}