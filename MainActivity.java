
package com.tasneem.mylearningapp;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView lessonContent;
    private RadioGroup textSizeGroup;
    private RadioGroup languageGroup;
    private SharedPreferences preferences;

    private final String englishText =
            "A computer network is a group of connected computers that share information and resources.";

    private final String arabicText =
            "شبكة الحاسوب هي مجموعة من أجهزة الحاسوب المتصلة معًا بهدف تبادل المعلومات والموارد.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lessonContent = findViewById(R.id.lessonContent);
        textSizeGroup = findViewById(R.id.textSizeGroup);
        languageGroup = findViewById(R.id.languageGroup);

        preferences = getSharedPreferences("AppSettings", MODE_PRIVATE);

        loadSettings();

        textSizeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            float size = 18;

            if (checkedId == R.id.smallSize) {
                size = 14;
            } else if (checkedId == R.id.mediumSize) {
                size = 18;
            } else if (checkedId == R.id.largeSize) {
                size = 24;
            }

            lessonContent.setTextSize(size);

            preferences.edit()
                    .putFloat("textSize", size)
                    .apply();
        });

        languageGroup.setOnCheckedChangeListener((group, checkedId) -> {
            boolean isArabic = checkedId == R.id.arabicLanguage;

            lessonContent.setText(isArabic ? arabicText : englishText);

            preferences.edit()
                    .putBoolean("isArabic", isArabic)
                    .apply();
        });
    }

    private void loadSettings() {

        float savedSize = preferences.getFloat("textSize", 18);
        boolean isArabic = preferences.getBoolean("isArabic", false);

        lessonContent.setTextSize(savedSize);

        if (savedSize == 14) {
            textSizeGroup.check(R.id.smallSize);
        } else if (savedSize == 24) {
            textSizeGroup.check(R.id.largeSize);
        } else {
            textSizeGroup.check(R.id.mediumSize);
        }

        if (isArabic) {
            languageGroup.check(R.id.arabicLanguage);
            lessonContent.setText(arabicText);
        } else {
            languageGroup.check(R.id.englishLanguage);
            lessonContent.setText(englishText);
        }
    }
}
