package com.example.sudoku;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Keypad extends Dialog {

    private final PuzzleView puzzleView;
    private final Button[] keys = new Button[9];
    private View keypad;

    public Keypad(Context context, PuzzleView puzzleView) {
        super(context);
        this.puzzleView = puzzleView;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Select a Number");
        setContentView(R.layout.keypad);
        findViews();
        setListeners();
    }

    private void findViews() {
        keypad = findViewById(R.id.keypad);
        keys[0] = findViewById(R.id.keypad_1);
        keys[1] = findViewById(R.id.keypad_2);
        keys[2] = findViewById(R.id.keypad_3);
        keys[3] = findViewById(R.id.keypad_4);
        keys[4] = findViewById(R.id.keypad_5);
        keys[5] = findViewById(R.id.keypad_6);
        keys[6] = findViewById(R.id.keypad_7);
        keys[7] = findViewById(R.id.keypad_8);
        keys[8] = findViewById(R.id.keypad_9);
    }

    private void setListeners() {
        for (int i = 0; i < keys.length; i++) {
            final int t = i + 1;
            keys[i].setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    returnResult(t);
                }
            });
        }
        // Add listener for clear button if you have one
    }

    // Send the chosen number back to the PuzzleView
    private void returnResult(int tile) {
        puzzleView.setSelectedTileValue(tile);
        dismiss(); // Close the dialog
    }
}
