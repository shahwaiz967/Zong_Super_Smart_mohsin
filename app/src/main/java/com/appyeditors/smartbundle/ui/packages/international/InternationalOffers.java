package com.appyeditors.smartbundle.ui.packages.international;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;

import com.appyeditors.smartbundle.ads.AdManager;
import com.appyeditors.smartbundle.ads.config.GlobalVariables;
import com.appyeditors.smartbundle.ui.BaseActivity;
import com.google.android.material.tabs.TabLayout;
import com.appyeditors.smartbundle.R;

public class InternationalOffers extends BaseActivity {
    ViewPager viewPager;
    PagerViewAdapterInternational pagerViewAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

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
        AdManager.INSTANCE.displayAd(
                this,
                findViewById(R.id.adNative),
                findViewById(R.id.nativeAd),
                findViewById(R.id.adNativeText),
                GlobalVariables.INSTANCE.getAdsConfig().getInternationalBanner()
        );
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        finish();
    }
}