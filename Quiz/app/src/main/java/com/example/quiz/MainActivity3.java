package com.example.quiz;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        TextView tvResult = findViewById(R.id.tvResult);

        String name = getIntent().getStringExtra("name");
        int score = getIntent().getIntExtra("score", 0);

        tvResult.setText("Gratulacje " + name + ", zdobyłeś " + score + " punktów!");
    }
}

