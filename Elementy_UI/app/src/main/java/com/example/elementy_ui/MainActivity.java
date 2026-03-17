package com.example.elementy_ui;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    private TextView text1;
    private TextView text2;
    private TextView text3;
    private TextView weightKG, weightLB, nightmodetxt;
    private SeekBar skbar, skbarrgb1, skbarrgb2, skbarrgb3, skbarweight;
    private Switch sw1, nightmodesw;
    private RatingBar ratingb;
    private int red;
    private int green;
    private int blue;
    private int color;
    private int weightkg, weightlb;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        text3 = findViewById(R.id.text3);
        text2 = findViewById(R.id.text2);
        text1 = findViewById(R.id.text);
        skbar = findViewById(R.id.seekbar);
        sw1 = findViewById(R.id.Switch);
        ratingb = findViewById(R.id.ratingbar);
        skbarrgb1 = findViewById(R.id.seekbarrgb1);
        skbarrgb2 = findViewById(R.id.seekbarrgb2);
        skbarrgb3 = findViewById(R.id.seekbarrgb3);
        skbarweight = findViewById(R.id.seekbarweight);
        weightKG = findViewById(R.id.wagaKG);
        weightLB = findViewById(R.id.wagaLB);
        nightmodetxt = findViewById(R.id.trybciemny);
        nightmodesw = findViewById(R.id.trybciemnyswitch);


        skbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float newSize = progress + 10;
                text1.setTextSize(newSize);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                text1.setText("Jest Zmieniany");
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                text1.setText("SeekBar");
            }
        });
        sw1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    text2.setText("Dziekujemy za zaakceptowanie");
                } else {
                    text2.setText("Zaakceptuj politykę XYZ");
                }
            }
        });
        ratingb.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                text3.setText("Ocena: " + rating + "/5");
                if(rating >= 4) {
                    text3.setTextColor(Color.GREEN);
                } else {
                    text3.setTextColor(Color.RED);
                }
            }
        });
        skbarrgb1.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                red = progress;
                green = skbarrgb2.getProgress();
                blue = skbarrgb3.getProgress();
                color = Color.rgb(red, green, blue);
                findViewById(android.R.id.content).setBackgroundColor(color);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        skbarrgb2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                red = skbarrgb1.getProgress();
                blue = skbarrgb3.getProgress();
                green = progress;
                color = Color.rgb(red, green, blue);
                findViewById(android.R.id.content).setBackgroundColor(color);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        skbarrgb3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                red = skbarrgb1.getProgress();
                green = skbarrgb2.getProgress();
                blue = progress;
                color = Color.rgb(red, green, blue);
                findViewById(android.R.id.content).setBackgroundColor(color);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        skbarweight.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                weightkg = progress;
                weightlb = ((int) Math.round(progress * 2.20462));
                weightKG.setText("Waga: "+weightkg+"Kg");
                weightLB.setText("Waga: "+weightlb+"Lb");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        nightmodesw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    nightmodetxt.setText("Zmień motyw na jasny");
                    findViewById(android.R.id.content).setBackgroundColor(Color.rgb(25, 25, 25));
                    nightmodetxt.setTextColor(Color.rgb(230,230,230));
                } else {
                    nightmodetxt.setText("Zmień motyw na ciemny");
                    findViewById(android.R.id.content).setBackgroundColor(Color.rgb(255, 255, 255));
                    nightmodetxt.setTextColor(Color.rgb(25,25,25));
                }
            }
        });

    }
}