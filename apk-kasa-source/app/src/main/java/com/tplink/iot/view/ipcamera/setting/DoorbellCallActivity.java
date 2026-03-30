package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDoorbellCallBinding;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorbellCallViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellCallActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DoorbellCallViewModel f53355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityDoorbellCallBinding f53356c;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fh(View view) {
        finish();
    }

    public static void gh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) DoorbellCallActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void initData() {
        this.f53354a = getIntent().getStringExtra("device_id_md5");
        String str = this.f53354a;
        if (str == null) {
            str = "";
        }
        this.f53355b = (DoorbellCallViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DoorbellCallViewModel.class);
    }

    private void initView() {
        ActivityDoorbellCallBinding activityDoorbellCallBinding = (ActivityDoorbellCallBinding) DataBindingUtil.setContentView(this, R.layout.activity_doorbell_call);
        this.f53356c = activityDoorbellCallBinding;
        activityDoorbellCallBinding.e(this.f53355b);
        this.f53356c.d(this);
        this.f53356c.f26563d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.d4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54172a.fh(view);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.doorbell_play_sound) {
            tw.g.a().b(this);
        } else {
            if (id2 != R.id.ring_switch) {
                return;
            }
            this.f53355b.p();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
    }
}
