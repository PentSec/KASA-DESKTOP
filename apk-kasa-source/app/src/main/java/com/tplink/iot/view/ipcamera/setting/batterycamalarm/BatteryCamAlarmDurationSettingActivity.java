package com.tplink.iot.view.ipcamera.setting.batterycamalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityBatteryCamAlarmDurationSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import fw.i;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryCamAlarmDurationSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryCamAlarmDurationSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f54118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54119b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54120c = false;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num == null) {
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(0);
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 5) {
                if (BatteryCamAlarmDurationSettingActivity.this.f54120c) {
                    ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(4);
                    return;
                }
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(0);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25851f.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25853i.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25847b.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setVisibility(4);
                return;
            }
            if (iIntValue == 10) {
                if (BatteryCamAlarmDurationSettingActivity.this.f54120c) {
                    ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25851f.setVisibility(4);
                    return;
                }
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25851f.setVisibility(0);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25853i.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25847b.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setVisibility(4);
                return;
            }
            if (iIntValue == 30) {
                if (BatteryCamAlarmDurationSettingActivity.this.f54120c) {
                    ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25853i.setVisibility(4);
                    return;
                }
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25851f.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25853i.setVisibility(0);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25847b.setVisibility(4);
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setVisibility(4);
                return;
            }
            BatteryCamAlarmDurationSettingActivity.this.f54120c = true;
            ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25849d.setVisibility(4);
            ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25851f.setVisibility(4);
            ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25853i.setVisibility(4);
            ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25847b.setVisibility(0);
            ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setVisibility(0);
            if (num.intValue() > 30 || num.intValue() < 5) {
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setValue(0);
            } else {
                ((ActivityBatteryCamAlarmDurationSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmDurationSettingActivity.this).mBinding).f25855o.setValue(num.intValue() - 5);
            }
        }
    }

    class b implements NumberPickerView.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
        public void j7(NumberPickerView numberPickerView, int i11, int i12) {
            BatteryCamAlarmDurationSettingActivity.this.f54120c = true;
            BatteryCamAlarmDurationSettingActivity.this.f54118a.K1(i12 + 5);
        }
    }

    private void Ih() {
        this.f54118a.x0().observe(this, new Observer() { // from class: fw.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76184a.Jh((String) obj);
            }
        });
        this.f54118a.w0().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    public static void Kh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) BatteryCamAlarmDurationSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_cam_alarm_duration_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.gm_config_alarm_time));
        this.f54120c = false;
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25855o.S(i.a());
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25855o.setOnValueChangedListener(new b());
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25856p.setText(getString(R.string.time_seconds, 5));
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25857q.setText(getString(R.string.time_seconds, 10));
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25858r.setText(getString(R.string.time_seconds, 30));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.bat_cam_alarm_duration_setting_custom /* 2131362236 */:
                this.f54120c = true;
                ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25847b.setVisibility(0);
                ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25855o.setVisibility(0);
                int iIntValue = this.f54118a.w0().getValue() != null ? this.f54118a.w0().getValue().intValue() : 5;
                ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).f25855o.setValue(iIntValue - 5);
                this.f54118a.K1(iIntValue);
                break;
            case R.id.bat_cam_alarm_duration_setting_five_sec /* 2131362238 */:
                this.f54120c = false;
                this.f54118a.K1(5);
                break;
            case R.id.bat_cam_alarm_duration_setting_ten_sec /* 2131362244 */:
                this.f54120c = false;
                this.f54118a.K1(10);
                break;
            case R.id.bat_cam_alarm_duration_setting_thirty_sec /* 2131362246 */:
                this.f54120c = false;
                this.f54118a.K1(30);
                break;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("device_id_md5");
            this.f54119b = getIntent().getIntExtra("detection_home_mode", 3);
            BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(BatteryCamAlarmSettingsViewModel.class);
            this.f54118a = batteryCamAlarmSettingsViewModel;
            ((ActivityBatteryCamAlarmDurationSettingBinding) this.mBinding).e(batteryCamAlarmSettingsViewModel);
            this.f54118a.O1(this.f54119b);
            Ih();
        }
    }
}
