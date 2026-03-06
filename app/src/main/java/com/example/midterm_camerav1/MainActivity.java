package com.example.midterm_camerav1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView Photo;
    Button Capture;
            private static final int pic_id=123;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                EdgeToEdge.enable(this);
                setContentView(R.layout.activity_main);

                Photo = findViewById(R.id.imgPhoto);
                Capture = findViewById(R.id.btnCapture);

                Capture.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        startActivityForResult(cameraIntent,pic_id);
                    }
                });

            }

            protected void onActivityResult(int requestCode, int resultCode, Intent data){
                super.onActivityResult(requestCode,resultCode,data);
                if(requestCode==pic_id){

                    Bitmap photo = (Bitmap) data.getExtras().get("data");
                    Photo.setImageBitmap(photo);
                }
            }
        }

