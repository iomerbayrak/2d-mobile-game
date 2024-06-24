package com.bayrak.gamezero;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Timer;
import java.util.TimerTask;

public class OyunEkrani extends AppCompatActivity {

    private ConstraintLayout cl;
    private TextView skor;
    private TextView OyunaBasla;
    private ImageView coin;
    private ImageView elmas;
    private ImageView mine;
    private ImageView hero;

    //POZİZYONLAR
    private int heroX;
    private int heroY;
    private int mineX;
    private int mineY;
    private int elmasX;
    private int elmasY;
    private int coinX;
    private int coinY;


    //BOYUTLAR
    private int ekranGenislik;
    private int ekranYukseklik;
    private int heroGenislik;
    private int heroYukseklik;
    private int elmasYukseklik;
    private int coinYukseklik;

    //HIZLAR
    private int heroHiz;
    private int mineHiz;
    private int elmasHiz;
    private int coinHiz;

    //KONTROLLER
    private boolean dokunmaKontrol=false;
    private boolean baslangicKontrol=false;

    private int score = 0;

    private SoundPlayer sound;

    private Timer timer= new Timer();
    private Handler handler=new Handler();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oyun_ekrani);

        MediaPlayer mediaPlayer = MediaPlayer.create(this,R.raw.backses);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();

        sound = new SoundPlayer(this);

        cl = findViewById(R.id.cl);
        skor = findViewById(R.id.skor);
        OyunaBasla = findViewById(R.id.OyunaBasla);
        coin = findViewById(R.id.coin);
        elmas = findViewById(R.id.elmas);
        mine = findViewById(R.id.mine);
        hero = findViewById(R.id.hero);

        //CİSİMLERİ EKRANIN DIŞINA ÇIKARMA

        mine.setY(-200);
        mine.setX(-200);
        coin.setY(-200);
        coin.setX(-200);
        elmas.setY(-200);
        elmas.setX(-200);

        cl.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {

                if (baslangicKontrol){
                    if (event.getAction()==MotionEvent.ACTION_DOWN){
                        Log.e("MotionEvent","Ekrana Dokundu");

                            dokunmaKontrol=true;

                    }

                    if (event.getAction()==MotionEvent.ACTION_UP){
                        Log.e("MotionEvent","Ekranı Bıraktı");

                        dokunmaKontrol=false;

                    }
                }else{


                    baslangicKontrol=true;

                   OyunaBasla.setVisibility(View.INVISIBLE);

                    heroX = (int)hero.getX();
                    heroY = (int)hero.getY();

                    heroGenislik= hero.getWidth();
                    heroYukseklik=hero.getHeight();
                    elmasYukseklik=elmas.getHeight();
                    coinYukseklik=coin.getHeight();
                    ekranGenislik=cl.getWidth();
                    ekranYukseklik=cl.getHeight();
                    elmasYukseklik=cl.getHeight();
                    coinYukseklik=cl.getHeight();

                    timer.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {

                                    heroHareketEttirme();
                                    cisimHareketEttirme();
                                    carpismaKontrol();

                                }

                            });
                        }
                    },0,20);


                }

                return true;
            }
        });

    }
    public void heroHareketEttirme(){

        heroHiz = Math.round(ekranYukseklik/60);

        if (dokunmaKontrol){
            heroY-=heroHiz;
        }else{
            heroY+=heroHiz;
        }

        if (heroY <=0){
            heroY=0;
        }
        if (heroY >=ekranYukseklik-heroYukseklik){
            heroY =ekranYukseklik-heroYukseklik;
        }

        hero.setY(heroY);


    }

    public void cisimHareketEttirme(){
        coinHiz = Math.round(ekranGenislik/60);
        elmasHiz = Math.round(ekranGenislik/40);
        mineHiz = Math.round(ekranGenislik/50);


        mineX-=mineHiz;

        if (mineX <0){
            mineX = ekranGenislik + 20;
            mineY = (int)Math.floor(Math.random() * ekranYukseklik);
        }

        mine.setY(mineY);
        mine.setX(mineX);


        coinX-=coinHiz;

        if (coinX <0){
            coinX = ekranGenislik + 20;
            coinY = (int)Math.floor(Math.random() * ekranYukseklik);
        }

        coin.setY(coinY);
        coin.setX(coinX);


        elmasX-=elmasHiz;

        if (elmasX <0){
            elmasX = ekranGenislik + 20;
            elmasY = (int)Math.floor(Math.random() * ekranYukseklik);
        }

        elmas.setY(elmasY);
        elmas.setX(elmasX);



    }
    public void carpismaKontrol(){
        int coinMerkezX = coinX + coin.getWidth()/2;
        int coinMerkezY = coinY + coin.getHeight()/2;

        if (0 <= coinMerkezX && coinMerkezX <= heroGenislik &&
                heroY <= coinMerkezY && coinMerkezY <= heroY + heroYukseklik){
            score +=20;
            coinX=-10;
            sound.playCoinSound();

        }

        int elmasMerkezX = elmasX + elmas.getWidth()/2;
        int elmasMerkezY = elmasY + elmas.getHeight()/2;

        if (0 <= elmasMerkezX && elmasMerkezX <= heroGenislik &&
                heroY <= elmasMerkezY && elmasMerkezY <= heroY + heroYukseklik){
            score +=50;
            elmasX=-10;
            sound.playDiamondSound();

        }

        int mineMerkezX = mineX + mine.getWidth()/2;
        int mineMerkezY = mineY + mine.getHeight()/2;

        if (0 <= mineMerkezX && mineMerkezX <= heroGenislik &&
                heroY <= mineMerkezY && mineMerkezY <= heroY + heroYukseklik){
            mineX=-10;
            sound.playBombSound();
            timer.cancel();
            timer=null;
            Intent intent = new Intent(OyunEkrani.this,SonEkran.class);
            intent.putExtra("skor",score);
            startActivity(intent);

        }

        skor.setText(String.valueOf(score));

    }

}