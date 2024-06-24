package com.bayrak.gamezero;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class SonEkran extends AppCompatActivity {
    private TextView ToplamSkor;
    private TextView highScore;
    private Button buttonTekrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_son_ekran);

        ToplamSkor = findViewById(R.id.ToplamSkor);
        highScore = findViewById(R.id.highScore);
        buttonTekrar = findViewById(R.id.buttonTekrar);

        int score = getIntent().getIntExtra("skor",0);
        ToplamSkor.setText(String.valueOf(score));

        SharedPreferences sp =getSharedPreferences("Sonuc", Context.MODE_PRIVATE);
        int enYuksekSkor=sp.getInt("enYuksekSkor",0);

        if (score > enYuksekSkor){

            SharedPreferences.Editor editor = sp.edit();
            editor.putInt("enYuksekSkor",score);
            editor.commit();

            highScore.setText(String.valueOf(score));
        }else{
            highScore.setText(String.valueOf(enYuksekSkor));
        }

        buttonTekrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SonEkran.this,OyunEkrani.class));
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();

        startActivity(new Intent(SonEkran.this,MainActivity.class));
    }
}