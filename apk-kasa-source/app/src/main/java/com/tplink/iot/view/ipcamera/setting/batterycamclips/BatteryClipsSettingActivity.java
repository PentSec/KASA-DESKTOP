package com.tplink.iot.view.ipcamera.setting.batterycamclips;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.j;
import com.tplink.iot.databinding.ActivityBatteryClipsSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.setting.battery.BatteryPowerSaveSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamclips.BatteryClipsSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import g80.i;
import uo.h;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryClipsSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryClipsSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatteryClipsSettingsViewModel f54143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54144b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f54145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f54146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.a f54147e;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (org.apache.commons.lang.b.d(bool)) {
                BatteryClipsSettingActivity.this.Jh();
            } else {
                BatteryClipsSettingActivity.this.Ih();
            }
        }
    }

    private void Ah() {
        this.f54143a.y().observe(this, new Observer() { // from class: gw.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76779a.Dh((Integer) obj);
            }
        });
        this.f54143a.u().observe(this, new Observer() { // from class: gw.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76780a.Eh((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(Integer num) {
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25939p.setText(yh(num.intValue()));
        if (num.intValue() > 60 || num.intValue() < 0) {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setProgress(5);
            Mh(5);
        } else {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25937k.setProgress(num.intValue());
            Mh(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(Integer num) {
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.setText(yh(num.intValue()));
        if (num.intValue() > 10 || num.intValue() < 3) {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setProgress(3);
            Nh(3);
        } else {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setProgress(num.intValue() - 3);
            Nh(num.intValue() - 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh(Integer num) {
        String strYh = yh(num.intValue());
        if (num.intValue() < 20) {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setValue(0);
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25930b.setText(yh(20));
        } else if (num.intValue() <= 120) {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setValue(num.intValue() - 20);
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25930b.setText(strYh);
        } else {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setValue(100);
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25930b.setText(yh(120));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(NumberPickerView numberPickerView, int i11, int i12) {
        int i13 = i12 + 20;
        this.f54143a.D(null, null, Integer.valueOf(i13));
        Kh(-1, -1, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((ActivityBatteryClipsSettingBinding) this.mBinding).f25939p.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i12 = displayMetrics.widthPixels;
        int measuredWidth = ((ActivityBatteryClipsSettingBinding) this.mBinding).f25939p.getMeasuredWidth();
        int iA = j.a(this, 24.0f);
        layoutParams.setMarginStart(iA + ((((i12 - (iA * 2)) - measuredWidth) * i11) / 60));
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25939p.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i12 = displayMetrics.widthPixels;
        int measuredWidth = ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.getMeasuredWidth();
        int iA = j.a(this, 24.0f);
        layoutParams.setMarginStart(iA + ((((i12 - (iA * 2)) - measuredWidth) * i11) / 7));
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        Lh();
        Ah();
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25935g.setVisibility(8);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setEnabled(true);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25933e.setEnabled(true);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25933e.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        Lh();
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setValue(0);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25930b.setText(yh(20));
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.setText(yh(3));
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setProgress(0);
        Nh(0);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25935g.setVisibility(0);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setEnabled(false);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25933e.setEnabled(false);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25933e.setAlpha(0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(int i11, int i12, int i13) {
        if (i11 == -1) {
            i11 = ((Integer) i.f(this.f54143a.w(), 0)).intValue();
        }
        if (i12 == -1) {
            i12 = ((Integer) i.f(this.f54143a.y(), 3)).intValue();
        }
        if (i13 == -1) {
            i13 = ((Integer) i.f(this.f54143a.u(), 20)).intValue();
        }
        h.d(this.f54146d, i11, i12, i13);
    }

    private void Lh() {
        this.f54143a.y().removeObservers(this);
        this.f54143a.u().removeObservers(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(final int i11) {
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25939p.post(new Runnable() { // from class: gw.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f76782a.Gh(i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(final int i11) {
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25938o.post(new Runnable() { // from class: gw.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f76775a.Hh(i11);
            }
        });
    }

    @SuppressLint({"SetTextI18n"})
    private void Oh() {
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25940q.setText("* " + ((Object) ((ActivityBatteryClipsSettingBinding) this.mBinding).f25940q.getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String yh(int i11) {
        return this.f54145c.getString(R.string.time_second_abbr, Integer.valueOf(i11));
    }

    private void zh() {
        this.f54143a.v().observe(this, new Observer() { // from class: gw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76777a.Bh((String) obj);
            }
        });
        this.f54143a.w().observe(this, new Observer() { // from class: gw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76778a.Ch((Integer) obj);
            }
        });
        this.f54143a.f60832o.observe(this, new a());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_clips_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    @SuppressLint({"CheckResult"})
    public void initView() {
        setToolbarTitle(getString(R.string.bat_cam_clips_settings));
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.S(gw.h.a());
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setOnValueChangedListener(new NumberPickerView.d() { // from class: gw.f
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                this.f76781a.Fh(numberPickerView, i11, i12);
            }
        });
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25937k.setOnSeekBarChangeListener(new b());
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25936i.setOnSeekBarChangeListener(new c());
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setVisibility(this.f54144b ? 0 : 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.nv_clips_length_config) {
            if (id2 != R.id.power_save_mode_clips_tip) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) BatteryPowerSaveSettingActivity.class);
            intent.putExtra("device_id_md5", this.f54146d);
            startActivity(intent);
            return;
        }
        boolean z11 = !this.f54144b;
        this.f54144b = z11;
        ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setVisibility(z11 ? 0 : 8);
        if (this.f54144b) {
            ((ActivityBatteryClipsSettingBinding) this.mBinding).f25932d.setValue(this.f54143a.u().getValue() != null ? this.f54143a.u().getValue().intValue() - 20 : 0);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryClipsSettingBinding) this.mBinding).d(this);
        this.f54145c = this;
        if (getIntent() != null) {
            this.f54146d = getIntent().getStringExtra("device_id_md5");
            this.f54147e = new io.reactivex.disposables.a();
            BatteryClipsSettingsViewModel batteryClipsSettingsViewModel = (BatteryClipsSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f54146d)).get(BatteryClipsSettingsViewModel.class);
            this.f54143a = batteryClipsSettingsViewModel;
            ((ActivityBatteryClipsSettingBinding) this.mBinding).e(batteryClipsSettingsViewModel);
            Oh();
            this.f54143a.z();
            zh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f54147e.dispose();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Lh();
        if (this.f54143a.A()) {
            Jh();
        } else {
            Ih();
        }
    }

    class b implements SeekBar.OnSeekBarChangeListener {
        b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            ((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) BatteryClipsSettingActivity.this).mBinding).f25939p.setText(BatteryClipsSettingActivity.this.yh(i11));
            BatteryClipsSettingActivity.this.Mh(i11);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            BatteryClipsSettingActivity.this.f54143a.D(Integer.valueOf(((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) BatteryClipsSettingActivity.this).mBinding).f25937k.getProgress()), null, null);
            BatteryClipsSettingActivity batteryClipsSettingActivity = BatteryClipsSettingActivity.this;
            batteryClipsSettingActivity.Kh(((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) batteryClipsSettingActivity).mBinding).f25937k.getProgress(), -1, -1);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            ((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) BatteryClipsSettingActivity.this).mBinding).f25938o.setText(BatteryClipsSettingActivity.this.yh(i11 + 3));
            BatteryClipsSettingActivity.this.Nh(i11);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            BatteryClipsSettingActivity.this.f54143a.D(null, Integer.valueOf(((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) BatteryClipsSettingActivity.this).mBinding).f25936i.getProgress() + 3), null);
            BatteryClipsSettingActivity batteryClipsSettingActivity = BatteryClipsSettingActivity.this;
            batteryClipsSettingActivity.Kh(-1, ((ActivityBatteryClipsSettingBinding) ((IoTMVVMBaseActivity) batteryClipsSettingActivity).mBinding).f25936i.getProgress() + 3, -1);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
