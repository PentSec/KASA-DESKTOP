package com.tplink.iot.view.ipcamera.setting.batterycamalarm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityBatteryCamAlarmSirenSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import df0.g;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryCamAlarmSirenSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryCamAlarmSirenSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f54130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.reactivex.disposables.b f54131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54132c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54133d = false;

    class a implements Observer<List> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List list) {
            if (list == null) {
                return;
            }
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).B.setVisibility(0);
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).A.setVisibility(0);
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).H.setVisibility(0);
            if (!list.contains("Siren")) {
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).B.setVisibility(8);
            }
            if (!list.contains("Tone")) {
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).H.setVisibility(8);
            }
            if (list.contains("Dog")) {
                return;
            }
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).A.setVisibility(8);
        }
    }

    class b implements Observer<String> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (str == null) {
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25898c.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25901f.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25903i.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25899d.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(4);
            }
            switch (str) {
                case "Dog":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25898c.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25901f.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25903i.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25899d.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25900e.setVisibility(0);
                    break;
                case "Tone":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25898c.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25901f.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25903i.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25899d.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25900e.setVisibility(4);
                    break;
                case "Siren":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25898c.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25901f.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25903i.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25899d.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25900e.setVisibility(4);
                    break;
                default:
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25898c.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25901f.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25903i.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25904k.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25899d.setVisibility(4);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25900e.setVisibility(4);
                    break;
            }
        }
    }

    class c implements Observer<Boolean> {

        class a implements g<Long> {
            a() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Long l11) throws Exception {
                BatteryCamAlarmSirenSettingActivity.this.f54133d = false;
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25906p.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25907q.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25905o.setVisibility(0);
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.Observer
        @SuppressLint({"CheckResult"})
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (!bool.booleanValue()) {
                if (BatteryCamAlarmSirenSettingActivity.this.f54131b == null || BatteryCamAlarmSirenSettingActivity.this.f54131b.isDisposed()) {
                    return;
                }
                BatteryCamAlarmSirenSettingActivity.this.f54131b.dispose();
                return;
            }
            if (BatteryCamAlarmSirenSettingActivity.this.f54130a.w0().getValue() != null) {
                BatteryCamAlarmSirenSettingActivity.this.f54131b = q.f1(r4.intValue(), TimeUnit.SECONDS).o0(bf0.a.a()).M0(new a());
            }
        }
    }

    class d implements Observer<SirenStatusResult> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(SirenStatusResult sirenStatusResult) {
            if (sirenStatusResult == null || BatteryCamAlarmSirenSettingActivity.this.f54130a.F0().getValue() == null) {
                return;
            }
            if (!"on".equals(sirenStatusResult.getStatus())) {
                BatteryCamAlarmSirenSettingActivity.this.f54133d = false;
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.p();
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.setVisibility(4);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25906p.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25907q.setVisibility(0);
                ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25905o.setVisibility(0);
            }
            BatteryCamAlarmSirenSettingActivity.this.f54133d = true;
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25906p.setVisibility(4);
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25907q.setVisibility(4);
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25905o.setVisibility(4);
            String value = BatteryCamAlarmSirenSettingActivity.this.f54130a.F0().getValue();
            value.hashCode();
            switch (value) {
                case "Dog":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25908r.q();
                    break;
                case "Tone":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25910v.q();
                    break;
                case "Siren":
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.setVisibility(0);
                    ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25909s.q();
                    break;
            }
        }
    }

    private void Ei() {
        this.f54130a.x0().observe(this, new Observer() { // from class: fw.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76189a.Fi((String) obj);
            }
        });
        this.f54130a.G0().observe(this, new Observer() { // from class: fw.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76190a.Gi((Integer) obj);
            }
        });
        this.f54130a.E0().observe(this, new a());
        this.f54130a.F0().observe(this, new b());
        this.f54130a.f60769o.observe(this, new c());
        this.f54130a.D0().observe(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fi(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gi(Integer num) {
        int i11 = R.color.common_iot_dark_black;
        if (num == null) {
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).I.setProgress(30);
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25913y.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25912x.setTextColor(getResources().getColor(R.color.common_iot_light_gray));
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25914z.setTextColor(getResources().getColor(R.color.common_iot_light_gray));
            return;
        }
        if (num.intValue() > 2 || num.intValue() < 0) {
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).I.setProgress(30);
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25913y.setTextColor(getResources().getColor(R.color.common_iot_dark_black));
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25912x.setTextColor(getResources().getColor(R.color.common_iot_light_gray));
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25914z.setTextColor(getResources().getColor(R.color.common_iot_light_gray));
            return;
        }
        ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).I.setProgress(this.f54130a.e0(num.intValue()));
        ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25913y.setTextColor(getResources().getColor(num.intValue() == 1 ? R.color.common_iot_dark_black : R.color.common_iot_light_gray));
        ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25912x.setTextColor(getResources().getColor(num.intValue() == 0 ? R.color.common_iot_dark_black : R.color.common_iot_light_gray));
        TextView textView = ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).f25914z;
        Resources resources = getResources();
        if (num.intValue() != 2) {
            i11 = R.color.common_iot_light_gray;
        }
        textView.setTextColor(resources.getColor(i11));
    }

    public static void Hi(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) BatteryCamAlarmSirenSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_cam_alarm_siren_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.camera_alarm_sound));
        ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).I.setOnSeekBarChangeListener(new e());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.bat_cam_alarm_dog /* 2131362231 */:
                if (this.f54133d) {
                    this.f54130a.T1(null, true);
                }
                this.f54130a.U1("Dog");
                break;
            case R.id.bat_cam_alarm_siren /* 2131362260 */:
                if (this.f54133d) {
                    this.f54130a.T1(null, true);
                }
                this.f54130a.U1("Siren");
                break;
            case R.id.bat_cam_alarm_siren_dog_play /* 2131362263 */:
                this.f54130a.T1("Dog", this.f54133d);
                break;
            case R.id.bat_cam_alarm_siren_play /* 2131362264 */:
                this.f54130a.T1("Siren", this.f54133d);
                break;
            case R.id.bat_cam_alarm_tone /* 2131362267 */:
                if (this.f54133d) {
                    this.f54130a.T1(null, true);
                }
                this.f54130a.U1("Tone");
                break;
            case R.id.bat_cam_alarm_tone_play /* 2131362269 */:
                this.f54130a.T1("Tone", this.f54133d);
                break;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("device_id_md5");
            this.f54132c = getIntent().getIntExtra("detection_home_mode", 3);
            BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(BatteryCamAlarmSettingsViewModel.class);
            this.f54130a = batteryCamAlarmSettingsViewModel;
            ((ActivityBatteryCamAlarmSirenSettingBinding) this.mBinding).e(batteryCamAlarmSettingsViewModel);
            this.f54130a.O1(this.f54132c);
            Ei();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f54133d) {
            this.f54130a.T1(null, true);
        }
    }

    class e implements SeekBar.OnSeekBarChangeListener {
        e() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            TextView textView = ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25913y;
            Resources resources = BatteryCamAlarmSirenSettingActivity.this.getResources();
            int iH1 = BatteryCamAlarmSirenSettingActivity.this.f54130a.H1(((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).I.getProgress());
            int i12 = R.color.common_iot_dark_black;
            textView.setTextColor(resources.getColor(iH1 == 1 ? R.color.common_iot_dark_black : R.color.common_iot_light_gray));
            ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25912x.setTextColor(BatteryCamAlarmSirenSettingActivity.this.getResources().getColor(BatteryCamAlarmSirenSettingActivity.this.f54130a.H1(((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).I.getProgress()) == 0 ? R.color.common_iot_dark_black : R.color.common_iot_light_gray));
            TextView textView2 = ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).f25914z;
            Resources resources2 = BatteryCamAlarmSirenSettingActivity.this.getResources();
            if (BatteryCamAlarmSirenSettingActivity.this.f54130a.H1(((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).I.getProgress()) != 2) {
                i12 = R.color.common_iot_light_gray;
            }
            textView2.setTextColor(resources2.getColor(i12));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            String str;
            if (seekBar == ((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).I) {
                int iH1 = BatteryCamAlarmSirenSettingActivity.this.f54130a.H1(((ActivityBatteryCamAlarmSirenSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSirenSettingActivity.this).mBinding).I.getProgress());
                if (iH1 != 0) {
                    str = "normal";
                    if (iH1 != 1 && iH1 == 2) {
                        str = "high";
                    }
                } else {
                    str = "low";
                }
                if (BatteryCamAlarmSirenSettingActivity.this.f54133d) {
                    BatteryCamAlarmSirenSettingActivity.this.f54130a.T1(null, true);
                }
                BatteryCamAlarmSirenSettingActivity.this.f54130a.N1(str);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
