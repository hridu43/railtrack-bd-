package com.hridu.railtrackbd;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;

public class MainActivity extends Activity {
    private boolean bangla = true;
    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private void showHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(20));
        root.setBackgroundColor(Color.rgb(245, 248, 252));

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = text("🚆  " + (bangla ? "ট্রেন এখন কোথায়" : "Where Is My Train BD"), 21,
                Color.rgb(16, 48, 82), true);
        top.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        Button language = new Button(this);
        language.setText(bangla ? "EN" : "বাংলা");
        language.setOnClickListener(v -> { bangla = !bangla; showHome(); });
        top.addView(language);
        root.addView(top);

        TextView subtitle = text(
                bangla ? "বাংলাদেশ রেলওয়ের ট্রেন তথ্য এক জায়গায়" : "Bangladesh railway information in one place",
                14, Color.DKGRAY, false);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.topMargin = dp(10);
        root.addView(subtitle, subParams);

        TextView heading = text(bangla ? "আপনার ট্রেন খুঁজুন" : "Find your train",
                20, Color.rgb(16, 48, 82), true);
        LinearLayout.LayoutParams headParams = new LinearLayout.LayoutParams(-1, -2);
        headParams.topMargin = dp(34);
        root.addView(heading, headParams);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint(bangla ? "ট্রেনের নাম বা নম্বর লিখুন" : "Enter train name or number");
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(-1, dp(56));
        searchParams.topMargin = dp(14);
        root.addView(search, searchParams);

        Button searchButton = new Button(this);
        searchButton.setText(bangla ? "ট্রেন খুঁজুন" : "Search trains");
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, dp(52));
        buttonParams.topMargin = dp(10);
        root.addView(searchButton, buttonParams);
        searchButton.setOnClickListener(v -> showMessage(
                bangla ? "ট্রেন অনুসন্ধান ফিচারটি তৈরি হচ্ছে।" : "Train search is being built."));

        TextView demo = text(bangla ? "ডেমো মোড" : "DEMO MODE", 13,
                Color.rgb(150, 85, 0), true);
        LinearLayout.LayoutParams demoParams = new LinearLayout.LayoutParams(-2, -2);
        demoParams.topMargin = dp(30);
        root.addView(demo, demoParams);

        TextView notice = text(
                bangla
                ? "এটি প্রাথমিক নমুনা অ্যাপ। এখানে এখনো যাচাইকৃত লাইভ ট্রেনের অবস্থান দেখানো হয় না।"
                : "This is an early prototype. Verified live train locations are not available yet.",
                14, Color.DKGRAY, false);
        notice.setPadding(dp(14), dp(14), dp(14), dp(14));
        notice.setBackgroundColor(Color.rgb(255, 239, 210));
        LinearLayout.LayoutParams noticeParams = new LinearLayout.LayoutParams(-1, -2);
        noticeParams.topMargin = dp(12);
        root.addView(notice, noticeParams);

        TextView footer = text("RailTrack BD  •  Hridu", 12, Color.GRAY, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, -2);
        footerParams.topMargin = dp(36);
        root.addView(footer, footerParams);

        setContentView(root);
    }

    private void showMessage(String message) {
        new android.app.AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton(bangla ? "ঠিক আছে" : "OK", null)
                .show();
    }
}
