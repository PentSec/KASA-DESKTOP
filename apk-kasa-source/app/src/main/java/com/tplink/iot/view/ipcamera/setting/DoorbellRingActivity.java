package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDoorBellRingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellRingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f53371a = 111;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityDoorBellRingBinding f53372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DoorBellRingViewModel f53373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53375e;

    private void initData() {
        this.f53374d = getIntent().getStringExtra("device_id_md5");
        this.f53375e = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53374d;
        if (str == null) {
            str = "";
        }
        DoorBellRingViewModel doorBellRingViewModel = (DoorBellRingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DoorBellRingViewModel.class);
        this.f53373c = doorBellRingViewModel;
        doorBellRingViewModel.C1();
    }

    private void initView() {
        ActivityDoorBellRingBinding activityDoorBellRingBinding = (ActivityDoorBellRingBinding) DataBindingUtil.setContentView(this, R.layout.activity_door_bell_ring);
        this.f53372b = activityDoorBellRingBinding;
        activityDoorBellRingBinding.f26548i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.u4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54748a.oh(view);
            }
        });
        this.f53372b.d(this);
        this.f53372b.e(this.f53373c);
    }

    private void jh() {
        this.f53373c.f60002c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.q4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54614a.kh((Boolean) obj);
            }
        });
        this.f53373c.f60003d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.r4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54628a.lh((Boolean) obj);
            }
        });
        this.f53373c.f60005f.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54680a.mh((Boolean) obj);
            }
        });
        this.f53373c.f60008k.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54696a.nh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53372b.f26551p.b();
        } else {
            this.f53372b.f26551p.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        this.f53372b.f26552q.setChecked(org.apache.commons.lang.b.d(bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(Boolean bool) {
        this.f53372b.f26554s.setText(bool.booleanValue() ? R.string.common_on : R.string.common_off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(View view) {
        finish();
    }

    public static void ph(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) DoorbellRingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.doorbell_ring_setting) {
            DoorbellRingSettingActivity.vh(this, this.f53374d, this.f53375e);
            return;
        }
        if (id2 == R.id.hub_ring_setting) {
            DoorbellHubRingActivity.ph(this, this.f53374d, this.f53375e);
        } else {
            if (id2 != R.id.ring_switch) {
                return;
            }
            if (g80.i.h(this.f53373c.f60005f)) {
                this.f53372b.f26552q.setChecked(false);
            }
            this.f53373c.y0();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        jh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f53373c.C1();
    }
}
