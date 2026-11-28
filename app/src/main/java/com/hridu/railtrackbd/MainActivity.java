package com.hridu.railtrackbd;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private boolean bangla = true;
    private LinearLayout page;
    private LinearLayout results;
    private EditText search;
    private final List<String> trains = Arrays.asList(
        "Subarna Express", "Sonar Bangla Express", "Mahanagar Godhuli",
        "Mahanagar Express", "Turna Nishita", "Parabat Express",
        "Upaban Express", "Chattala Express", "Ekota Express",
        "Drutojan Express", "Panchagarh Express", "Silk City Express"
    );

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

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private void showHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(24));
        page.setBackgroundColor(Color.rgb(245, 248, 252));
        scroll.addView(page);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = text("🚆  " + (bangla ? "ট্রেন এখন কোথায়" : "Where Is My Train BD"),
                20, Color.rgb(16, 48, 82), true);
        top.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        Button language = new Button(this);
        language.setText(bangla ? "EN" : "বাংলা");
        language.setOnClickListener(v -> { bangla = !bangla; showHome(); });
        top.addView(language);
        page.addView(top);

        TextView subtitle = text(
            bangla ? "বাংলাদেশ রেলওয়ের ট্রেন তথ্য এক জায়গায়" : "Bangladesh railway information in one place",
            14, Color.DKGRAY, false);
        LinearLayout.LayoutParams sub = new LinearLayout.LayoutParams(-1, -2);
        sub.topMargin = dp(8);
        page.addView(subtitle, sub);

        TextView heading = text(bangla ? "আপনার ট্রেন খুঁজুন" : "Find your train",
                21, Color.rgb(16, 48, 82), true);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, -2);
        hp.topMargin = dp(28);
        page.addView(heading, hp);

        search = new EditText(this);
        search.setSingleLine(true);
        search.setTextSize(16);
        search.setHint(bangla ? "ট্রেনের নাম লিখুন" : "Type a train name");
        search.setPadding(dp(14), 0, dp(14), 0);
        search.setBackground(bg(Color.WHITE, 12));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, dp(54));
        sp.topMargin = dp(12);
        page.addView(search, sp);

        TextView demo = text(bangla ? "নমুনা ট্রেনের তালিকা" : "Sample train list",
                17, Color.rgb(16, 48, 82), true);
        LinearLayout.LayoutParams dp = new LinearLayout.LayoutParams(-1, -2);
        dp.topMargin = dp(24);
        page.addView(demo, dp);

        TextView note = text(
            bangla ? "নোট: এটি পরীক্ষামূলক তালিকা; সময়সূচি ও লাইভ অবস্থান এখনো যুক্ত হয়নি।"
                   : "Note: This is a sample list. Timetables and live locations are not connected yet.",
            13, Color.rgb(120, 75, 15), false);
        note.setPadding(dp(12), dp(12), dp(12), dp(12));
        note.setBackground(bg(Color.rgb(255, 239, 210), 10));
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = dp(10);
        page.addView(note, np);

        results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, -2);
        rp.topMargin = dp(12);
        page.addView(results, rp);
        renderResults("");

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                renderResults(s.toString());
            }
            @Override public void afterTextChanged(Editable e) {}
        });

        TextView footer = text("RailTrack BD  •  Hridu", 12, Color.GRAY, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1, -2);
        fp.topMargin = dp(28);
        page.addView(footer, fp);
        setContentView(scroll);
    }

    private void renderResults(String query) {
        results.removeAllViews();
        int count = 0;
        for (String train : trains) {
            if (!train.toLowerCase(Locale.ROOT).contains(query.trim().toLowerCase(Locale.ROOT))) continue;
            Button item = new Button(this);
            item.setAllCaps(false);
            item.setGravity(Gravity.CENTER_VERTICAL);
            item.setText("🚆  " + train + "     ›");
            item.setTextSize(15);
            item.setOnClickListener(v -> showTrain(train));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(58));
            p.bottomMargin = dp(8);
            results.addView(item, p);
            count++;
        }
        if (count == 0) {
            TextView empty = text(bangla ? "কোনো ট্রেন পাওয়া যায়নি" : "No trains found",
                    14, Color.DKGRAY, false);
            empty.setPadding(dp(8), dp(16), dp(8), dp(16));
            results.addView(empty);
        }
    }

    private void showTrain(String train) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(22), dp(28), dp(22), dp(22));
        box.setBackgroundColor(Color.rgb(245, 248, 252));

        Button back = new Button(this);
        back.setText(bangla ? "← ফিরে যান" : "← Back");
        back.setOnClickListener(v -> showHome());
        box.addView(back);

        TextView name = text("🚆  " + train, 23, Color.rgb(16, 48, 82), true);
        LinearLayout.LayoutParams n = new LinearLayout.LayoutParams(-1, -2);
        n.topMargin = dp(28);
        box.addView(name, n);

        TextView status = text(bangla ? "ডেমো তথ্য" : "DEMO INFORMATION",
                13, Color.rgb(150, 85, 0), true);
        LinearLayout.LayoutParams st = new LinearLayout.LayoutParams(-1, -2);
        st.topMargin = dp(18);
        box.addView(status, st);

        TextView info = text(
            bangla
            ? "এই ট্রেনের যাচাইকৃত রুট, সময়সূচি ও বর্তমান অবস্থানের তথ্য এখনো অ্যাপে যুক্ত করা হয়নি।"
            : "Verified route, timetable and current location data for this train have not been added yet.",
            15, Color.DKGRAY, false);
        info.setPadding(dp(14), dp(14), dp(14), dp(14));
        info.setBackground(bg(Color.WHITE, 12));
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1, -2);
        ip.topMargin = dp(12);
        box.addView(info, ip);

        TextView map = text(bangla ? "মানচিত্র ও লাইভ ট্র্যাকিং পরবর্তী ধাপে যুক্ত হবে।"
                                  : "Map and live tracking will be added in a later stage.",
                14, Color.DKGRAY, false);
        LinearLayout.LayoutParams mp = new LinearLayout.LayoutParams(-1, -2);
        mp.topMargin = dp(18);
        box.addView(map, mp);
        setContentView(box);
    }
}
