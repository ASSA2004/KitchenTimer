// ImplementationActivity.java
package com.example.kitchentimer;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class ImplementationActivity extends AppCompatActivity {

    private TextView tvTask, tvTimeLeft;
    private ProgressBar progressTimer;
    private TaskManager taskManager;
    private List<Task> tasks;
    private int currentTaskIndex = 0;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_implementation);

        tvTask = findViewById(R.id.tvTask);
        tvTimeLeft = findViewById(R.id.tvTimeLeft);
        progressTimer = findViewById(R.id.progressTimer);

        taskManager = TaskManager.getInstance();
        tasks = taskManager.getTaskList();

        startNextTask();
    }

    private void startNextTask() {
        // If there was a previous timer, cancel it.
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        if (currentTaskIndex < tasks.size()) {
            final Task currentTask = tasks.get(currentTaskIndex);
            final long totalTime = currentTask.getDurationInMillis();

            tvTask.setText(currentTask.getName());
            progressTimer.setMax((int) (totalTime / 1000)); // Max progress in seconds

            countDownTimer = new CountDownTimer(totalTime, 100) { // Tick every 100ms for smoother progress bar
                public void onTick(long millisUntilFinished) {
                    // Update time left text
                    long secondsLeft = millisUntilFinished / 1000;
                    tvTimeLeft.setText(String.format(Locale.getDefault(), "%d seconds left", secondsLeft));

                    // Update progress bar
                    progressTimer.setProgress((int) (secondsLeft));
                }

                public void onFinish() {
                    // Alert user that task is done
                    Toast.makeText(ImplementationActivity.this, "'" + currentTask.getName() + "' completed!", Toast.LENGTH_SHORT).show();

                    currentTaskIndex++; // Move to the next task
                    startNextTask(); // Start the next task in the sequence
                }
            }.start();
        } else {
            // All tasks are completed
            tvTask.setText("All Done!");
            tvTimeLeft.setText("✅ All tasks completed!");
            progressTimer.setProgress(0);
            taskManager.clearTasks(); // Clear tasks for the next run
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Ensure the timer is cancelled to prevent memory leaks if the user leaves the screen
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}