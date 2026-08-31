package com.appyeditors.smartbundle.ui.fourg.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.appyeditors.smartbundle.R;
import com.appyeditors.smartbundle.ui.fourg.Activities.MainActivity;
import com.appyeditors.smartbundle.ui.fourg.BaseActivity;

public class AnimationActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animation);

    }

    public void GetStarted(View view) {
        startActivity(new Intent(AnimationActivity.this, MainActivity.class));
        finish();
    }
}