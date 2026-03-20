package com.example.pr13_03.datas.players;

import android.media.MediaPlayer;
import android.util.Log;

public class PlayerHelper {
    public MediaPlayer MediaPlayer;
    public void StartPlay(String pathFile){
        try {
            MediaPlayer = new MediaPlayer();
            MediaPlayer = setDataSource(pathFile);
            MediaPlayer.prepare();
            MediaPlayer.start();
        } catch (Exception exp){
            Log.e("PLAY", exp.getMessage());
        }
    }

    public void StopPlay(){
        if(MediaPlayer != null){
            MediaPlayer.stop();
            MediaPlayer = null;
        }
    }
}
