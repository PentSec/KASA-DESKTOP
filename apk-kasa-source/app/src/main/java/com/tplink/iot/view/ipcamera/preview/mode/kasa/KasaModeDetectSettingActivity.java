package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityKasaModeDetectSettingBinding;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeDetectionSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeDetectSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaModeDetectSettingBinding f53006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaModeDetectionSettingsViewModel f53007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53010e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        onBackPressed();
    }

    public static void hh(Activity activity, String str, String str2, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) KasaModeDetectSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("device_id", str2);
        intent.putExtra("detection_home_mode", z11);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ai_detection /* 2131362042 */:
                KasaAIDetectionActivity.kh(this, this.f53008c, this.f53009d, this.f53010e);
                break;
            case R.id.ll_motion /* 2131366152 */:
                KasaModeMotionDetectionActivity.INSTANCE.a(this, this.f53008c, this.f53009d, this.f53010e);
                break;
            case R.id.ll_notification /* 2131366160 */:
                KasaModeNotificationActivity.INSTANCE.a(this, this.f53008c, this.f53009d, this.f53010e);
                break;
            case R.id.target_track /* 2131368469 */:
                KasaModeTargetTrackActivity.INSTANCE.a(this, this.f53008c, this.f53009d, this.f53010e);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f53010e = getIntent().getBooleanExtra("detection_home_mode", true);
        this.f53008c = getIntent().getStringExtra("device_id_md5");
        this.f53009d = getIntent().getStringExtra("device_id");
        this.f53006a = (ActivityKasaModeDetectSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_mode_detect_setting);
        KasaModeDetectionSettingsViewModel kasaModeDetectionSettingsViewModel = (KasaModeDetectionSettingsViewModel) ViewModelProviders.of(this).get(KasaModeDetectionSettingsViewModel.class);
        this.f53007b = kasaModeDetectionSettingsViewModel;
        this.f53006a.e(kasaModeDetectionSettingsViewModel);
        this.f53006a.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53106a.onClick(view);
            }
        });
        setSupportActionBar(this.f53006a.f27436d);
        this.f53006a.f27436d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53108a.gh(view);
            }
        });
        this.f53007b.p(this.f53008c, this.f53009d, this.f53010e);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f53007b.r();
    }
}
