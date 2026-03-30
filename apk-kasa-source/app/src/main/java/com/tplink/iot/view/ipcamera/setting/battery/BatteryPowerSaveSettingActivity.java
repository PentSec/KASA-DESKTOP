package com.tplink.iot.view.ipcamera.setting.battery;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityBatteryPowerSaveSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import uo.h;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryPowerSaveSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryPowerSaveSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatterySettingsViewModel f54104a;

    class a implements Observer<String> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (str == null) {
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25949b.setVisibility(0);
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25956k.setVisibility(0);
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25948a.setVisibility(4);
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25955i.setVisibility(8);
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25950c.setVisibility(4);
                ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25957o.setVisibility(8);
            }
            switch (str) {
                case "on":
                case "off":
                    boolean zEquals = "on".equals(str);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25949b.setVisibility(zEquals ? 0 : 4);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25956k.setVisibility(zEquals ? 0 : 8);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25948a.setVisibility(!zEquals ? 0 : 4);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25955i.setVisibility(zEquals ? 8 : 0);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25950c.setVisibility(4);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25957o.setVisibility(8);
                    break;
                case "auto":
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25949b.setVisibility(4);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25956k.setVisibility(8);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25948a.setVisibility(4);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25955i.setVisibility(8);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25950c.setVisibility(0);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25957o.setVisibility(0);
                    ((ActivityBatteryPowerSaveSettingBinding) ((IoTMVVMBaseActivity) BatteryPowerSaveSettingActivity.this).mBinding).f25957o.setText(BatteryPowerSaveSettingActivity.this.getString(R.string.battery_auto_tip, String.format("%d%%", 10)));
                    break;
            }
        }
    }

    private void yh() {
        this.f54104a.L().observe(this, new Observer() { // from class: ew.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75436a.zh((String) obj);
            }
        });
        this.f54104a.F().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_power_save_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.bat_cam_power_saving_mode));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rl_bat_cam_power_save_always_off /* 2131367617 */:
                h.b(getMDeviceIdMD5(), DefaultStatesBean.REPOWER_CAPABILITY_ALWAYS_OFF);
                this.f54104a.Y("off");
                break;
            case R.id.rl_bat_cam_power_save_always_on /* 2131367618 */:
                h.b(getMDeviceIdMD5(), "always_on");
                this.f54104a.Y("on");
                break;
            case R.id.rl_bat_cam_power_save_auto /* 2131367619 */:
                h.b(getMDeviceIdMD5(), CurrentSmartMode.AUTO_MODE);
                this.f54104a.Y(CurrentSmartMode.AUTO_MODE);
                break;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryPowerSaveSettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("device_id_md5");
            BatterySettingsViewModel batterySettingsViewModel = (BatterySettingsViewModel) ViewModelProviders.of(this).get(BatterySettingsViewModel.class);
            this.f54104a = batterySettingsViewModel;
            batterySettingsViewModel.X(stringExtra);
            ((ActivityBatteryPowerSaveSettingBinding) this.mBinding).e(this.f54104a);
            yh();
        }
    }
}
