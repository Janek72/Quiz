package com.example.quiz;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class MainActivity2 extends AppCompatActivity {

    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        String name = getIntent().getStringExtra("name");

        RadioGroup group = findViewById(R.id.radioGroup);
        Button btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            int checkedId = group.getCheckedRadioButtonId();
            if (checkedId != -1) {
                RadioButton selected = findViewById(checkedId);
                String answer = selected.getText().toString();

                if (answer.equals("Warszawa")) {
                    score = 5;
                }

                Intent intent = new Intent(this, MainActivity3.class);
                intent.putExtra("name", name);
                intent.putExtra("score", score);
                startActivity(intent);
            }
        });
    }
}

