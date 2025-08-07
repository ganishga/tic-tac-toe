package com.example.tic_tac_toe;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private GridLayout gridLayout;
    private Button[] buttons = new Button[9];
    private boolean playerTurn = true; // true = X, false = O
    private TextView statusText;
    private Button resetBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridLayout = findViewById(R.id.gridLayout);
        statusText = findViewById(R.id.statusText);
        resetBtn = findViewById(R.id.resetBtn);

        // Initialize buttons
        for (int i = 0; i < 9; i++) {
            buttons[i] = new Button(this);
            buttons[i].setTextSize(40);
            buttons[i].setTag(i); // Store position
            buttons[i].setOnClickListener(this::onCellClick);
            gridLayout.addView(buttons[i]);
        }

        resetBtn.setOnClickListener(v -> resetGame());
    }

    private void onCellClick(View view) {
        Button button = (Button) view;
        int position = (int) button.getTag();

        if (!button.getText().toString().isEmpty()) return; // Cell already taken

        if (playerTurn) {
            button.setText("X");
            statusText.setText("AI's Turn (O)");
        } else {
            button.setText("O");
            statusText.setText("Your Turn (X)");
        }

        if (checkWinner()) return; // Game over if someone wins

        playerTurn = !playerTurn;
        if (!playerTurn) aiMove(); // AI's turn
    }

    private void aiMove() {
        Random random = new Random();
        int position;

        // Find empty cells
        do {
            position = random.nextInt(9);
        } while (!buttons[position].getText().toString().isEmpty());

        buttons[position].setText("O");
        statusText.setText("Your Turn (X)");

        if (checkWinner()) return;
        playerTurn = true;
    }

    private boolean checkWinner() {
        String[] board = new String[9];
        for (int i = 0; i < 9; i++) {
            board[i] = buttons[i].getText().toString();
        }

        // Check rows, columns, and diagonals
        int[][] winConditions = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
                {0, 4, 8}, {2, 4, 6}             // Diagonals
        };

        for (int[] condition : winConditions) {
            if (board[condition[0]].equals(board[condition[1]]) &&
                    board[condition[0]].equals(board[condition[2]]) &&
                    !board[condition[0]].isEmpty()) {

                String winner = board[condition[0]];
                statusText.setText(winner.equals("X") ? "You Win!" : "AI Wins!");
                disableButtons();
                return true;
            }
        }

        // Check for draw
        boolean isDraw = true;
        for (Button button : buttons) {
            if (button.getText().toString().isEmpty()) {
                isDraw = false;
                break;
            }
        }

        if (isDraw) {
            statusText.setText("Draw!");
            return true;
        }

        return false;
    }

    private void disableButtons() {
        for (Button button : buttons) {
            button.setEnabled(false);
        }
    }

    private void resetGame() {
        for (Button button : buttons) {
            button.setText("");
            button.setEnabled(true);
        }
        playerTurn = true;
        statusText.setText("Your Turn (X)");
    }
}