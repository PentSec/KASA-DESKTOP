package com.tplink.iot.view.quicksetup.lightstrip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.ActivityLightStripUserGuideBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class LightStripUserGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityLightStripUserGuideBinding f56414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56415b = false;

    public static Intent eh(Context context, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) LightStripUserGuideActivity.class);
        intent.putExtra("ExtraIsFromOnboarding", z11);
        return intent;
    }

    private void initData() {
        if (getIntent() != null) {
            this.f56415b = getIntent().getBooleanExtra("ExtraIsFromOnboarding", false);
        }
    }

    private void initView() {
        this.f56414a.f28072a.setVisibility(this.f56415b ? 0 : 8);
        this.f56414a.f28078g.setContent(getString(R.string.light_strip_onboarding_guide3, 5));
        this.f56414a.f28079i.setContent(getString(R.string.light_strip_onboarding_guide4, 10));
        this.f56414a.f28073b.setOnClickListener(this);
        this.f56414a.d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_bottom) {
            setResult(-1);
            finish();
        } else if (view.getId() == R.id.iv_back) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f56414a = (ActivityLightStripUserGuideBinding) DataBindingUtil.setContentView(this, R.layout.activity_light_strip_user_guide);
        initData();
        initView();
    }
}
