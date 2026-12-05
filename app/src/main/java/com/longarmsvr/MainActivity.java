package com.longarmsvr;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );

        TextView screen = new TextView(this);
        screen.setText("LongArmsVR\n\nQuest 3 prototype\n\nOpenXR tracking and long-arm mechanics are the next build milestone.");
        screen.setTextColor(Color.WHITE);
        screen.setBackgroundColor(Color.rgb(18, 22, 32));
        screen.setTextSize(28);
        screen.setGravity(Gravity.CENTER);
        screen.setPadding(36, 36, 36, 36);
        setContentView(screen);
    }
}
