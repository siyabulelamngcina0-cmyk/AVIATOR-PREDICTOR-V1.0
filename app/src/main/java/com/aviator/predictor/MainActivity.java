
package com.aviator.predictor;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;
    TextView status, prediction, history;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 35, 25, 25);
        layout.setBackgroundColor(Color.rgb(8, 13, 30));

        TextView title = new TextView(this);
        title.setText("AVIATOR PREDICTOR PRO");
        title.setTextColor(Color.CYAN);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        status = new TextView(this);
        status.setText("\n● SYSTEM INITIALIZING");
        status.setTextColor(Color.GREEN);
        status.setTextSize(17);
        layout.addView(status);

        TextView heading = new TextView(this);
        heading.setText("\nLIVE ANALYSIS");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(21);
        layout.addView(heading);

        prediction = new TextView(this);
        prediction.setText("\nAwaiting verified round data...");
        prediction.setTextColor(Color.CYAN);
        prediction.setTextSize(19);
        layout.addView(prediction);

        Button monitor = new Button(this);
        monitor.setText("START SCREEN MONITORING");
        layout.addView(monitor);

        monitor.setOnClickListener(v -> {
            status.setText("● SCREEN MONITORING NOT YET CONNECTED");
            prediction.setText(
                "Waiting for authorised screen capture and round data."
            );
        });

        Button historyButton = new Button(this);
        historyButton.setText("ROUND HISTORY");
        layout.addView(historyButton);

        history = new TextView(this);
        history.setTextColor(Color.WHITE);
        history.setText("\nNo verified rounds collected.");
        layout.addView(history);

        historyButton.setOnClickListener(v ->
            Toast.makeText(this,
                "Round history module coming next",
                Toast.LENGTH_SHORT).show()
        );

        setContentView(layout);
    }
}
