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
import com.tplink.iot.adapter.camera.RingSoundAdapter;
import com.tplink.iot.databinding.ActivityDoorbellRingSettingBinding;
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
public class DoorbellRingSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityDoorbellRingSettingBinding f53378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DoorBellRingViewModel f53379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RingSoundAdapter f53380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f53381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SeekBar.OnSeekBarChangeListener f53382g = new a();

    private void initData() {
        this.f53381f = new io.reactivex.disposables.a();
        this.f53376a = getIntent().getStringExtra("device_id_md5");
        this.f53377b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53376a;
        if (str == null) {
            str = "";
        }
        DoorBellRingViewModel doorBellRingViewModel = (DoorBellRingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(DoorBellRingViewModel.class);
        this.f53379d = doorBellRingViewModel;
        doorBellRingViewModel.C1();
        this.f53379d.D0();
        this.f53380e = new RingSoundAdapter(this.f53379d);
    }

    private void initView() {
        ActivityDoorbellRingSettingBinding activityDoorbellRingSettingBinding = (ActivityDoorbellRingSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_doorbell_ring_setting);
        this.f53378c = activityDoorbellRingSettingBinding;
        activityDoorbellRingSettingBinding.f26629d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.v4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54763a.uh(view);
            }
        });
        this.f53378c.f26636p.setOnSeekBarChangeListener(this.f53382g);
        this.f53378c.d(this.f53379d);
        this.f53378c.f26630e.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f53378c.f26630e.setAdapter(this.f53380e);
    }

    private void nh() {
        this.f53379d.f60009o.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.w4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54792a.oh((CommonSoundConfig) obj);
            }
        });
        this.f53379d.f60006g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.x4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54808a.ph((ArrayList) obj);
            }
        });
        this.f53379d.f60003d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.y4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54826a.qh((Boolean) obj);
            }
        });
        this.f53379d.f60002c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.z4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54839a.rh((Boolean) obj);
            }
        });
        this.f53379d.f60007i.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.a5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f53802a.sh((RingStatus) obj);
            }
        });
        this.f53379d.f60004e.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.b5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54096a.th((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(CommonSoundConfig commonSoundConfig) {
        int i11 = (commonSoundConfig.getVolume() == null || TextUtils.isEmpty(commonSoundConfig.getVolume())) ? 0 : Integer.parseInt(commonSoundConfig.getVolume());
        this.f53380e.t(this.f53379d.H0(commonSoundConfig.getRingType()), false);
        wh(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(ArrayList arrayList) {
        this.f53380e.s(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53378c.f26628c.b();
        } else {
            this.f53378c.f26628c.a();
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
            this.f53380e.t(this.f53379d.H0(ringStatus.getRingType()), true);
        } else {
            this.f53380e.t(this.f53379d.H0(ringStatus.getRingType()), false);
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
        Intent intent = new Intent(context, (Class<?>) DoorbellRingSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh(int i11) {
        int i12;
        if (i11 >= 70) {
            this.f53378c.f26632g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53378c.f26633i.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53378c.f26631f.setTextColor(getResources().getColor(R.color.text_black));
            i12 = 2;
        } else if (i11 > 40) {
            this.f53378c.f26632g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53378c.f26633i.setTextColor(getResources().getColor(R.color.text_black));
            this.f53378c.f26631f.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 1;
        } else {
            this.f53378c.f26632g.setTextColor(getResources().getColor(R.color.text_black));
            this.f53378c.f26633i.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53378c.f26631f.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 0;
        }
        this.f53378c.f26636p.setProgress(i12);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f53379d.A0();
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
        this.f53381f.dispose();
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            int i11 = progress == 2 ? 70 : progress == 1 ? 55 : 40;
            CommonSoundConfig commonSoundConfig = new CommonSoundConfig(Integer.valueOf(i11), ((CommonSoundConfig) g80.i.f(DoorbellRingSettingActivity.this.f53379d.f60009o, new CommonSoundConfig((Integer) 0, ""))).getRingType());
            DoorbellRingSettingActivity.this.wh(i11);
            DoorbellRingSettingActivity.this.f53379d.w0(commonSoundConfig);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        }
    }
}
