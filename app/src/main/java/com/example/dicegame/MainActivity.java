package com.example.dicegame;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView dice1Image, dice2Image;
    private TextView resultText;
    private Button rollButton;
    private Random random = new Random();

    private int[] diceImages = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dice1Image = findViewById(R.id.dice1Image);
        dice2Image = findViewById(R.id.dice2Image);
        resultText = findViewById(R.id.resultText);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> {
            int die1 = random.nextInt(6);
            int die2 = random.nextInt(6);

            dice1Image.setImageResource(diceImages[die1]);
            dice2Image.setImageResource(diceImages[die2]);

            if (die1 > die2) {
                resultText.setText("Player 1 Wins!");
            } else if (die2 > die1) {
                resultText.setText("Player 2 Wins!");
            } else {
                resultText.setText("It's a Draw!");
            }
        });
    }
}
