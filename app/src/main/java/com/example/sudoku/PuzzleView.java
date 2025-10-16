package com.example.sudoku;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.core.content.ContextCompat;

public class PuzzleView extends View {
    // --- Existing Paint objects ---
    private final Paint backgroundPaint = new Paint();
    private final Paint darkLinePaint = new Paint();
    private final Paint lightLinePaint = new Paint();
    private final Paint numberPaint = new Paint();
    private final Rect numberBounds = new Rect();

    // Add a paint for the selection highlight
    private final Paint selectionPaint = new Paint();

    // --- Existing dimensions and data ---
    private float tileWidth;
    private float tileHeight;
    private int[] puzzle = new int[9 * 9];

    // Add variables to track the selected tile
    private int selectedRow = -1;
    private int selectedCol = -1;

    public PuzzleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setFocusable(true);
        setFocusableInTouchMode(true);

        // --- Existing paint initializations ---
        backgroundPaint.setColor(ContextCompat.getColor(context, R.color.puzzle_background));
        darkLinePaint.setColor(ContextCompat.getColor(context, R.color.puzzle_dark_lines));
        darkLinePaint.setStrokeWidth(5f);
        lightLinePaint.setColor(ContextCompat.getColor(context, R.color.puzzle_light_lines));
        lightLinePaint.setStrokeWidth(2f);
        numberPaint.setColor(ContextCompat.getColor(context, R.color.puzzle_foreground));
        numberPaint.setStyle(Paint.Style.FILL);
        numberPaint.setTextAlign(Paint.Align.CENTER);

        // Initialize the new selection paint
        selectionPaint.setColor(ContextCompat.getColor(context, R.color.puzzle_selection));
    }

    public void setPuzzle(int[] puzzle) {
        this.puzzle = puzzle;
        invalidate();
    }

    // Add a method to update the selected tile's value
    public void setSelectedTileValue(int value) {
        if (selectedRow != -1 && selectedCol != -1) {
            puzzle[selectedRow * 9 + selectedCol] = value;
            invalidate(); // Redraw the view to show the new number
        }
    }


    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        float squareSize = Math.min(w, h);
        tileWidth = squareSize / 9f;
        tileHeight = squareSize / 9f;
        numberPaint.setTextSize(tileHeight * 0.75f);
        numberPaint.getTextBounds("0", 0, 1, numberBounds);
        super.onSizeChanged(w, h, oldw, oldh);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // 1. Draw the background
        canvas.drawRect(0, 0, getWidth(), getHeight(), backgroundPaint);

        // 2. Draw the selection highlight
        if (selectedRow != -1 && selectedCol != -1) {
            float left = selectedCol * tileWidth;
            float top = selectedRow * tileHeight;
            canvas.drawRect(left, top, left + tileWidth, top + tileHeight, selectionPaint);
        }

        // 3. Draw the grid lines
        // Calculate the total height of the 9x9 grid
        float gridHeight = 9 * tileHeight;

        for (int i = 0; i <= 9; i++) {
            Paint paint = (i % 3 == 0) ? darkLinePaint : lightLinePaint;

            // Draw vertical lines
            // MODIFICATION: Use gridHeight instead of getHeight() to prevent drawing below the puzzle
            canvas.drawLine(i * tileWidth, 0, i * tileWidth, gridHeight, paint);

            // Draw horizontal lines
            canvas.drawLine(0, i * tileHeight, getWidth(), i * tileHeight, paint);
        }

        // 4. Draw all the numbers
        float yOffset = tileHeight / 2 - (numberPaint.descent() + numberPaint.ascent()) / 2;
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int number = puzzle[row * 9 + col];
                if (number != 0) {
                    String numberStr = String.valueOf(number);
                    float x = col * tileWidth + (tileWidth / 2);
                    float y = row * tileHeight + yOffset;
                    canvas.drawText(numberStr, x, y, numberPaint);
                }
            }
        }
    }

    // 5. Handle touch events to select a tile
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() != MotionEvent.ACTION_DOWN) {
            return super.onTouchEvent(event);
        }

        // Calculate which tile was touched
        int touchedCol = (int) (event.getX() / tileWidth);
        int touchedRow = (int) (event.getY() / tileHeight);

        // Keep selection within the grid
        if (touchedCol >= 0 && touchedCol < 9 && touchedRow >= 0 && touchedRow < 9) {
            selectedCol = touchedCol;
            selectedRow = touchedRow;

            // Show the keypad dialog
            Keypad keypad = new Keypad(getContext(), this);
            keypad.show();

            invalidate(); // Redraw the view to show the new selection
        }

        return true;
    }
}
