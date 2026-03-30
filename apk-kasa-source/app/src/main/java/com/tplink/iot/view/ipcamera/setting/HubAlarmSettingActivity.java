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
import com.tplink.iot.adapter.camera.HubAlarmSoundAdapter;
import com.tplink.iot.databinding.ActivityHubAlarmSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class HubAlarmSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityHubAlarmSettingBinding f53393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f53394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HubAlarmSoundAdapter f53395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.a f53396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SeekBar.OnSeekBarChangeListener f53397g = new c();

    class a implements Observer<ArrayList<String>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<String> arrayList) {
            HubAlarmSettingActivity.this.f53395e.s(arrayList);
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            HubAlarmSettingActivity.this.finish();
        }
    }

    private void initData() {
        this.f53396f = new io.reactivex.disposables.a();
        this.f53391a = getIntent().getStringExtra("device_id_md5");
        this.f53392b = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.f53391a;
        if (str == null) {
            str = "";
        }
        BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(BatteryCamAlarmSettingsViewModel.class);
        this.f53394d = batteryCamAlarmSettingsViewModel;
        batteryCamAlarmSettingsViewModel.D1();
        this.f53394d.z0();
        this.f53395e = new HubAlarmSoundAdapter(this.f53394d);
    }

    private void initView() {
        ActivityHubAlarmSettingBinding activityHubAlarmSettingBinding = (ActivityHubAlarmSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_hub_alarm_setting);
        this.f53393c = activityHubAlarmSettingBinding;
        activityHubAlarmSettingBinding.f27097c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.f5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54209a.rh(view);
            }
        });
        this.f53393c.f27104o.setOnSeekBarChangeListener(this.f53397g);
        this.f53393c.f27098d.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.f53393c.f27098d.setAdapter(this.f53395e);
    }

    private void mh() {
        this.f53394d.f60776w.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54344a.nh((HubAlarmSoundConfig) obj);
            }
        });
        this.f53394d.f60775v.observe(this, new a());
        this.f53394d.f60774s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.h5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54357a.oh((Boolean) obj);
            }
        });
        this.f53394d.f60773r.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54416a.ph((Boolean) obj);
            }
        });
        this.f53394d.f60778y.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54430a.qh((HubSirenPlayStatus) obj);
            }
        });
        this.f53394d.f60772q.observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(HubAlarmSoundConfig hubAlarmSoundConfig) {
        int i11 = (hubAlarmSoundConfig.getSirenVolume() == null || TextUtils.isEmpty(hubAlarmSoundConfig.getSirenVolume())) ? 0 : Integer.parseInt(hubAlarmSoundConfig.getSirenVolume());
        this.f53395e.t(this.f53394d.y0(hubAlarmSoundConfig.getSirenType()), false);
        th(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53393c.f27096b.b();
        } else {
            this.f53393c.f27096b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(HubSirenPlayStatus hubSirenPlayStatus) {
        if (TextUtils.equals(hubSirenPlayStatus.getStatus(), OptionSwitch.ON.getRaw())) {
            this.f53395e.t(this.f53394d.y0(hubSirenPlayStatus.getSirenType()), true);
        } else {
            this.f53395e.t(this.f53394d.y0(hubSirenPlayStatus.getSirenType()), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(View view) {
        onBackPressed();
    }

    public static void sh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) HubAlarmSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th(int i11) {
        int i12;
        if (i11 >= 70) {
            this.f53393c.f27100f.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53393c.f27101g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53393c.f27099e.setTextColor(getResources().getColor(R.color.text_black));
            i12 = 2;
        } else if (i11 > 40) {
            this.f53393c.f27100f.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53393c.f27101g.setTextColor(getResources().getColor(R.color.text_black));
            this.f53393c.f27099e.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 1;
        } else {
            this.f53393c.f27100f.setTextColor(getResources().getColor(R.color.text_black));
            this.f53393c.f27101g.setTextColor(getResources().getColor(R.color.text_grey));
            this.f53393c.f27099e.setTextColor(getResources().getColor(R.color.text_grey));
            i12 = 0;
        }
        this.f53393c.f27104o.setProgress(i12);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f53394d.X1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        mh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f53396f.dispose();
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            int i11 = progress == 2 ? 70 : progress == 1 ? 55 : 40;
            HubAlarmSoundConfig hubAlarmSoundConfig = new HubAlarmSoundConfig(Integer.valueOf(i11), ((HubAlarmSoundConfig) g80.i.f(HubAlarmSettingActivity.this.f53394d.f60776w, new HubAlarmSoundConfig((Integer) 0, ""))).getSirenType());
            HubAlarmSettingActivity.this.th(i11);
            HubAlarmSettingActivity.this.f53394d.P1(hubAlarmSoundConfig);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        }
    }
}
