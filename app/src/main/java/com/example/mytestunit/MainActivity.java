package com.example.mytestunit;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * The main activity of the application.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * The text view that shows the lifecycle state of the activity.
     */
    private TextView mTvLifecycleValue;

    /**
     * Called when the activity is first created.
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(final @Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        mTvLifecycleValue = findViewById(R.id.tv_lifecycle_value);
        mTvLifecycleValue.setText("onCreate");
        setTitle("Deckard");
    }

    /**
     * Called when the activity is becoming visible to the user.
     * It is part of the Activity lifecycle.
     */
    @Override
    protected void onResume() {
        super.onResume();
        mTvLifecycleValue.setText("onResume");
    }
}
