package com.changwenting.orbitcounter;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private CounterState state;
    private SharedPreferences preferences;
    private TextView counter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        preferences = getSharedPreferences("counter", MODE_PRIVATE);
        state = new CounterState(savedInstanceState == null
                ? preferences.getInt("value", 0) : savedInstanceState.getInt("value", 0));
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(22, 36, 61));
        int padding = Math.round(24 * getResources().getDisplayMetrics().density);
        layout.setPadding(padding, padding, padding, padding);
        addText(layout, getString(R.string.app_name), 30);
        addText(layout, getString(R.string.description), 16);
        addText(layout, getString(R.string.version, BuildConfig.VERSION_NAME), 14);
        counter = addText(layout, "", 26);
        addButton(layout, R.string.increase, view -> { state.increase(); persistAndRender(); });
        addButton(layout, R.string.decrease, view -> { state.decrease(); persistAndRender(); });
        addButton(layout, R.string.reset, view -> { state.reset(); persistAndRender(); });
        addText(layout, getString(R.string.hint), 14);
        persistAndRender();
        setContentView(layout);
    }
    private TextView addText(LinearLayout layout, String text, int size) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(Color.WHITE);
        view.setGravity(Gravity.CENTER);
        view.setPadding(0, 12, 0, 12);
        layout.addView(view);
        return view;
    }
    private void addButton(LinearLayout layout, int label, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(listener);
        layout.addView(button, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    }
    private void persistAndRender() {
        preferences.edit().putInt("value", state.getValue()).apply();
        counter.setText(getString(R.string.counter_value, state.getValue()));
    }
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("value", state.getValue());
        super.onSaveInstanceState(outState);
    }
}
