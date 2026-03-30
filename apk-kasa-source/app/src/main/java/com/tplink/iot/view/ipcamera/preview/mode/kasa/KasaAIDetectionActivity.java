package com.tplink.iot.view.ipcamera.preview.mode.kasa;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.ActivityKasaModeAiDetectionBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.OptionSwitch;

/* JADX INFO: loaded from: classes5.dex */
public class KasaAIDetectionActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaModeAiDetectionBinding f52987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52990d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(View view) {
        KasaModeHumanDetectionActivity.INSTANCE.a(this, this.f52988b, this.f52989c, this.f52990d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ih(View view) {
        KasaModeSoundDetectionActivity.INSTANCE.a(this, this.f52988b, this.f52989c, this.f52990d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(com.tplink.libtpmediaother.database.model.d dVar) {
        this.f52987a.f27427a.setItemInfo(OptionSwitch.fromBoolean(dVar.r()).getRaw());
        this.f52987a.f27428b.setItemInfo(OptionSwitch.fromBoolean(dVar.t()).getRaw());
    }

    public static void kh(Activity activity, String str, String str2, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) KasaAIDetectionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("device_id", str2);
        intent.putExtra("detection_home_mode", z11);
        activity.startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f52990d = getIntent().getBooleanExtra("detection_home_mode", true);
        this.f52988b = getIntent().getStringExtra("device_id_md5");
        this.f52989c = getIntent().getStringExtra("device_id");
        ActivityKasaModeAiDetectionBinding activityKasaModeAiDetectionBinding = (ActivityKasaModeAiDetectionBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_mode_ai_detection);
        this.f52987a = activityKasaModeAiDetectionBinding;
        activityKasaModeAiDetectionBinding.f27427a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53059a.hh(view);
            }
        });
        this.f52987a.f27428b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53062a.ih(view);
            }
        });
        this.f52987a.f27427a.setVisibility(d.d(this.f52989c) ? 0 : 8);
        setTitle(R.string.ai_detection_title);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        z70.o.r(this.f52988b, this.f52990d, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.kasa.c
            @Override // h80.b
            public final void a(Object obj) {
                this.f53065a.jh((com.tplink.libtpmediaother.database.model.d) obj);
            }
        });
    }
}
