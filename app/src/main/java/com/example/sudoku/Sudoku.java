package com.example.sudoku;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.navigation.ui.AppBarConfiguration;

public class Sudoku extends AppCompatActivity implements View.OnClickListener {

    private AppBarConfiguration appBarConfiguration;

    /**
     * Called when the activity is first created.
     */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);


//        Toolbar toolbar = findViewById(R.id.toolbar);
//        setSupportActionBar(toolbar);

        // Set up click listeners for all the buttons
        View continueButton = findViewById(R.id.continue_button);
        continueButton.setOnClickListener(this);
        View newButton = findViewById(R.id.new_button);
        newButton.setOnClickListener(this);
        View aboutButton = findViewById(R.id.about_button);
        aboutButton.setOnClickListener(this);
        View exitButton = findViewById(R.id.exit_button);
        exitButton.setOnClickListener(this);
    }

    public void onClick(View v) {
        // Determine which button was clicked based on its ID
        int viewId = v.getId();

        if (viewId == R.id.continue_button) {
            // Action for Continue Button: Start the main game activity
            // Assuming the Game activity handles loading a saved game state
            startGame();
        } else if (viewId == R.id.new_button) {
            startGame();
        } else if (viewId == R.id.about_button) {
            // Action for About Button (Already implemented)
            Intent aboutIntent = new Intent(this, About.class);
            startActivity(aboutIntent);
        } else if (viewId == R.id.exit_button) {
            // Action for Exit Button: Close the current activity/application
            finish();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.settings) {
            startActivity(new Intent(this, Settings.class));
            return true;
        }
        // Handle other menu items here if you add more
        return super.onOptionsItemSelected(item);
    }

    // Helper method to start the game
    private void startGame() {
        Intent gameIntent = new Intent(this, Game.class);
        startActivity(gameIntent);
    }

}
