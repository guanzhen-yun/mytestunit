package com.example.mytestunit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.app.Activity;
import android.app.Application;
import android.widget.TextView;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
//@Config(constants = BuildConfig.class)
@Config(sdk = {28}, application = TestApplication.class)
public class MainActivityTest {

    @Test
    public void titleIsCorrect() throws Exception{
        Activity activity = Robolectric.setupActivity(MainActivity.class);
        assertTrue(activity.getTitle().toString().equals("Deckard"));
    }

    @Test
    public void testLifecycle() {
        ActivityController<MainActivity> activityController = Robolectric.buildActivity(MainActivity.class).create().start();
        Activity activity = activityController.get();
        TextView textView = activity.findViewById(R.id.tv_lifecycle_value);
        assertEquals("onCreate", textView.getText().toString());
        activityController.resume();
        assertEquals("onResume", textView.getText().toString());
    }
}
