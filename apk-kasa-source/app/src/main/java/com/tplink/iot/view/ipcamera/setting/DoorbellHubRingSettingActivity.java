package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.SeekBar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.camera.HubRingSoundAdapter;
import com.tplink.iot.databinding.ActivityDoorbellHubRingSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RingStatus;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class DoorbellHubRingSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityDoorbellHubRingSettingBinding f53365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorBellRingViewModel f53366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HubRingSoundAdapter f53367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f53368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SeekBar.OnSeekBarChangeListener f53369g = new a();

    private void initData() {
        this.f53368f = new io.reactivex.disposables.a();
        this.f53363a = getIntent().getStringExtra("device_id_md5");
        this.f53364b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53363a;
        if (str == null) {
            str = "";
        }
        DoorBellRingViewModel doorBellRingViewModel = (DoorBellRingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DoorBellRingViewModel.class);
        this.f53366d = doorBellRingViewModel;
        doorBellRingViewModel.C1();
        this.f53366d.B0();
        this.f53367e = new HubRingSoundAdapter(this.f53366d);
    }

    private void initView() {
        ActivityDoorbellHubRingSettingBinding activityDoorbellHubRingSettingBinding = (ActivityDoorbellHubRingSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_doorbell_hub_ring_setting);
        this.f53365c = activityDoorbellHubRingSettingBinding;
        activityDoorbellHubRingSettingBinding.f26613c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.p4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54511a.uh(view);
            }
        });
        this.f53365c.f26620o.setOnSeekBarChangeListener(this.f53369g);
        this.f53365c.d(this.f53366d);
        this.f53365c.f26614d.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f53365c.f26614d.setAdapter(this.f53367e);
    }

    private void nh() {
        this.f53366d.f60010p.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54429a.oh((CommonSoundConfig) obj);
            }
        });
        this.f53366d.f60011q.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54442a.ph((ArrayList) obj);
            }
        });
        this.f53366d.f60003d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54455a.qh((Boolean) obj);
            }
        });
        this.f53366d.f60002c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.m4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54470a.rh((Boolean) obj);
            }
        });
        this.f53366d.f60012r.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.n4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54483a.sh((RingStatus) obj);
            }
        });
        this.f53366d.f60004e.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.o4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54497a.th((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(CommonSoundConfig commonSoundConfig) {
        int i11 = (commonSoundConfig.getVolume() == null || TextUtils.isEmpty(commonSoundConfig.getVolume())) ? 0 : Integer.parseInt(commonSoundConfig.getVolume());
        this.f53367e.t(this.f53366d.F0(commonSoundConfig.getRingType()), false);
        wh(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(ArrayList arrayList) {
        this.f53367e.s(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53365c.f26612b.b();
        } else {
            this.f53365c.f26612b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(RingStatus ringStatus) {
        if (TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
            this.f53367e.t(this.f53366d.F0(ringStatus.getRingType()), true);
        } else {
            this.f53367e.t(this.f53366d.F0(ringStatus.getRingType()), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(Boolean bool) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(View view) {
        onBackPressed();
    }

    public static void vh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) DoorbellHubRingSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh(int i11) {
        int i12;
        if (i11 >= 70) {
            this.f53365c.f26616f.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53365c.f26617g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53365c.f26615e.setTextColor(getResources().getColor(R.color.text_black));
            i12 = 2;
        } else if (i11 > 40) {
            this.f53365c.f26616f.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53365c.f26617g.setTextColor(getResources().getColor(R.color.text_black));
            this.f53365c.f26615e.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 1;
        } else {
            this.f53365c.f26616f.setTextColor(getResources().getColor(R.color.text_black));
            this.f53365c.f26617g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53365c.f26615e.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 0;
        }
        this.f53365c.f26620o.setProgress(i12);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f53366d.z0();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53368f.dispose();
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            int i11 = progress == 2 ? 70 : progress == 1 ? 55 : 40;
            CommonSoundConfig commonSoundConfig = new CommonSoundConfig(Integer.valueOf(i11), ((CommonSoundConfig) g80.i.f(DoorbellHubRingSettingActivity.this.f53366d.f60010p, new CommonSoundConfig((Integer) 0, ""))).getRingType());
            DoorbellHubRingSettingActivity.this.wh(i11);
            DoorbellHubRingSettingActivity.this.f53366d.s0(commonSoundConfig);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        }
    }
}
