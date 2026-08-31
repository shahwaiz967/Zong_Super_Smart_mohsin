package com.appyeditors.smartbundle.ui.packages.international;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.appyeditors.smartbundle.R;

public class InternationalOffers extends AppCompatActivity {
    ViewPager viewPager;
    PagerViewAdapterInternational pagerViewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_main);

        ImageView imgFavorite = findViewById(R.id.back);
        imgFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                InternationalOffers.this.finish();
            }
        });

        viewPager = findViewById(R.id.view_pager);
        pagerViewAdapter = new PagerViewAdapterInternational(getSupportFragmentManager());
        TabLayout tabs = findViewById(R.id.tabs);
        pagerViewAdapter.AddFragment(new Saudia(), "Saudia");
        pagerViewAdapter.AddFragment(new Uae(), "UAE");
        pagerViewAdapter.AddFragment(new Turkey(), "Turkey");
        pagerViewAdapter.AddFragment(new China(), "China");
        viewPager.setAdapter(pagerViewAdapter);
        tabs.setupWithViewPager(viewPager);
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        finish();
    }
}