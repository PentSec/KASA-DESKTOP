package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityHubAlarmSoundBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.CommonStatus;

/* JADX INFO: loaded from: classes5.dex */
public class HubAlarmSoundActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f53402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityHubAlarmSoundBinding f53403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f53404d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53405a;

        static {
            int[] iArr = new int[DeviceModel.values().length];
            f53405a = iArr;
            try {
                iArr[DeviceModel.CAMERA_C400.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53405a[DeviceModel.CAMERA_C420.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private int ih() {
        DeviceModel deviceModelV0 = this.f53404d.v0();
        return (deviceModelV0 == null || a.f53405a[deviceModelV0.ordinal()] != 1) ? R.mipmap.alarm_connected_hub : R.mipmap.hub_alarm_c400_image;
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f53401a = intent.getStringExtra("device_id_md5");
            this.f53402b = intent.getIntExtra("detection_home_mode", 3);
        }
        String str = this.f53401a;
        if (str == null) {
            str = "";
        }
        BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(BatteryCamAlarmSettingsViewModel.class);
        this.f53404d = batteryCamAlarmSettingsViewModel;
        batteryCamAlarmSettingsViewModel.D1();
    }

    private void initView() {
        ActivityHubAlarmSoundBinding activityHubAlarmSoundBinding = (ActivityHubAlarmSoundBinding) DataBindingUtil.setContentView(this, R.layout.activity_hub_alarm_sound);
        this.f53403c = activityHubAlarmSoundBinding;
        activityHubAlarmSoundBinding.f27120q.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.n5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54484a.nh(view);
            }
        });
        this.f53403c.d(this);
        this.f53403c.f27116i.setBackgroundResource(ih());
    }

    private void jh() {
        this.f53404d.f60777x.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54443a.kh((Boolean) obj);
            }
        });
        this.f53404d.f60774s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54456a.lh((Boolean) obj);
            }
        });
        this.f53404d.f60773r.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.m5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54471a.mh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        this.f53403c.f27117k.setVisibility(org.apache.commons.lang.b.d(bool) ? 0 : 4);
        this.f53403c.f27113e.setChecked(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53403c.f27119p.b();
        } else {
            this.f53403c.f27119p.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(View view) {
        finish();
    }

    public static void oh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) HubAlarmSoundActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.hub_alarm_setting) {
            HubAlarmSettingActivity.sh(this, this.f53401a, this.f53402b);
        } else {
            if (id2 != R.id.hub_alarm_switch) {
                return;
            }
            boolean zH = g80.i.h(this.f53404d.f60777x);
            if (!zH) {
                this.f53403c.f27113e.setChecked(false);
            }
            this.f53404d.Q1(new CommonStatus(zH));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        jh();
    }
}
