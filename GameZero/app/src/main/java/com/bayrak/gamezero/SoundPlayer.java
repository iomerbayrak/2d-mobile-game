package com.bayrak.gamezero;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Build;

public class SoundPlayer {

    private AudioAttributes audioAttributes;
    final int SOUND_POOL_MAX =2;
    private static SoundPool soundPool;
    private static int coinSound;
    private static int bombSound;
    private static int diamondSound;
    private static int bgSound;

    public SoundPlayer(Context context){

        if (Build.VERSION.SDK_INT >=Build.VERSION_CODES.LOLLIPOP){

            audioAttributes = new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build();

            soundPool = new SoundPool.Builder()
                    .setAudioAttributes(audioAttributes)
                    .setMaxStreams(SOUND_POOL_MAX)
                    .build();
        }else{
            soundPool = new SoundPool(SOUND_POOL_MAX, AudioManager.STREAM_MUSIC,0);

        }


        coinSound = soundPool.load(context,R.raw.coin,1);
        bombSound = soundPool.load(context,R.raw.bomb,1);
        diamondSound = soundPool.load(context,R.raw.diamond,1);
        bgSound = soundPool.load(context,R.raw.backses,1);
    }
    public void playCoinSound(){
        soundPool.play(coinSound,1.0f,1.0f,1,0,1.0f);
    }

    public void playBombSound(){
        soundPool.play(bombSound,1.0f,1.0f,1,0,1.0f);

    }

    public void playDiamondSound(){
        soundPool.play(diamondSound,1.0f,1.0f,1,0,1.0f);

    }
    public void playBgSound(){
        soundPool.play(bgSound,1.0f,1.0f,1,0,1.0f);

    }
}
