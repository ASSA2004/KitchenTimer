// EditActivity.java
package com.example.kitchentimer;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    EditText etTaskName, etDuration;
    Button btnSave;
    ImageButton btnBack;
    TaskManager taskManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        etTaskName = findViewById(R.id.etTaskName);
        etDuration = findViewById(R.id.etDuration);
        btnSave = findViewById(R.id.btnSave);
        btnBack = findViewById(R.id.btnBack);

        taskManager = TaskManager.getInstance();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etTaskName.getText().toString().trim();
                String durationStr = etDuration.getText().toString().trim();

                if (name.isEmpty() || durationStr.isEmpty()) {
                    Toast.makeText(EditActivity.this, "Please enter both task name and duration", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // Get duration in seconds and convert to milliseconds
                    long durationInSeconds = Long.parseLong(durationStr);
                    long durationInMillis = durationInSeconds * 1000;

                    // Create a new task and add it to the manager
                    Task newTask = new Task(name, durationInMillis);
                    taskManager.addTask(newTask);

                    Toast.makeText(EditActivity.this, "Task '" + name + "' added!", Toast.LENGTH_SHORT).show();

                    // Clear fields for next entry
                    etTaskName.setText("");
                    etDuration.setText("");
                    etTaskName.requestFocus();

                } catch (NumberFormatException e) {
                    Toast.makeText(EditActivity.this, "Please enter a valid number for duration", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Finishes this activity and returns to HomeActivity
            }
        });
    }
}