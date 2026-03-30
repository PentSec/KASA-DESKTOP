package com.tplink.iot.view.ipcamera.setting.battery;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.ActivityBatterySettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.battery.BatterySettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import uo.h;

/* JADX INFO: loaded from: classes5.dex */
public class BatterySettingActivity extends IoTMVVMBaseActivity<ActivityBatterySettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatterySettingsViewModel f54106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54107b;

    class a implements Observer<Integer> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                ((ActivityBatterySettingBinding) ((IoTMVVMBaseActivity) BatterySettingActivity.this).mBinding).f25967b.setText(String.format("%d%%", num));
                if (num.intValue() < 0) {
                    num = 0;
                } else if (num.intValue() > 100) {
                    num = 100;
                }
                ((ActivityBatterySettingBinding) ((IoTMVVMBaseActivity) BatterySettingActivity.this).mBinding).f25968c.setProgress(num.intValue());
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ((ActivityBatterySettingBinding) ((IoTMVVMBaseActivity) BatterySettingActivity.this).mBinding).f25973i.setChecked(bool != null && bool.booleanValue());
        }
    }

    class c implements TPSwitchCompat.a {
        c() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                z.e(((ActivityBatterySettingBinding) ((IoTMVVMBaseActivity) BatterySettingActivity.this).mBinding).f25973i, 800L);
                h.s(BatterySettingActivity.this.f54107b, z11);
                BatterySettingActivity.this.f54106a.Z(z11);
            }
        }
    }

    private void mh() {
        this.f54106a.L().observe(this, new Observer() { // from class: ew.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75437a.nh((String) obj);
            }
        });
        this.f54106a.D().observe(this, new a());
        this.f54106a.K().observe(this, new Observer() { // from class: ew.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f75438a.oh((Integer) obj);
            }
        });
        this.f54106a.H().observe(this, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0 || iIntValue == 1) {
                ((ActivityBatterySettingBinding) this.mBinding).f25968c.setProgColor(R.color.battery_normal_start, R.color.battery_normal_end);
                ((ActivityBatterySettingBinding) this.mBinding).f25969d.setVisibility(8);
                ((ActivityBatterySettingBinding) this.mBinding).f25974k.setVisibility(8);
                return;
            }
            if (iIntValue == 2) {
                ((ActivityBatterySettingBinding) this.mBinding).f25968c.setProgColor(R.color.battery_power_saving_start, R.color.battery_power_saving_end);
                ((ActivityBatterySettingBinding) this.mBinding).f25969d.setVisibility(8);
                ((ActivityBatterySettingBinding) this.mBinding).f25974k.setText(getString(R.string.bat_cam_power_saving_mode));
                ((ActivityBatterySettingBinding) this.mBinding).f25974k.setVisibility(0);
                return;
            }
            if (iIntValue == 3) {
                ((ActivityBatterySettingBinding) this.mBinding).f25968c.setProgColor(R.color.battery_low_power_start, R.color.battery_low_power_end);
                ((ActivityBatterySettingBinding) this.mBinding).f25969d.setVisibility(8);
                ((ActivityBatterySettingBinding) this.mBinding).f25974k.setText(getString(R.string.trv_low_battery_tip));
                ((ActivityBatterySettingBinding) this.mBinding).f25974k.setVisibility(0);
                return;
            }
            if (iIntValue != 4) {
                return;
            }
            ((ActivityBatterySettingBinding) this.mBinding).f25968c.setProgColor(R.color.battery_charging_start, R.color.battery_charging_end);
            ((ActivityBatterySettingBinding) this.mBinding).f25969d.setVisibility(0);
            ((ActivityBatterySettingBinding) this.mBinding).f25974k.setText(getString(R.string.bat_cam_charging));
            ((ActivityBatterySettingBinding) this.mBinding).f25974k.setVisibility(0);
        }
    }

    public static void ph(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) BatterySettingActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.bat_cam_battery_status));
        ((ActivityBatterySettingBinding) this.mBinding).f25973i.setOnSwitchCheckedChangeListener(new c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.rl_bat_cam_battery_setting_power_save) {
            return;
        }
        gotoActivityByDeviceIdMD5(BatteryPowerSaveSettingActivity.class, this.f54107b);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatterySettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            this.f54107b = getIntent().getStringExtra("device_id_md5");
            BatterySettingsViewModel batterySettingsViewModel = (BatterySettingsViewModel) ViewModelProviders.of(this).get(BatterySettingsViewModel.class);
            this.f54106a = batterySettingsViewModel;
            batterySettingsViewModel.X(this.f54107b);
            ((ActivityBatterySettingBinding) this.mBinding).e(this.f54106a);
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f54106a.W();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f54106a.Q();
        mh();
    }
}
