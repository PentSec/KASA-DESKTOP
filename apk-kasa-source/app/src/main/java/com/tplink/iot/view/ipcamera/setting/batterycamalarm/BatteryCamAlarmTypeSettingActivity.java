package com.tplink.iot.view.ipcamera.setting.batterycamalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityBatteryCamAlarmTypeSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryCamAlarmTypeSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryCamAlarmTypeSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f54140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54141b = 3;

    class a implements Observer<List> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List list) {
            if (list == null) {
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25920f.setVisibility(0);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25918d.setVisibility(4);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25916b.setVisibility(4);
                return;
            }
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    return;
                }
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25920f.setVisibility(4);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25918d.setVisibility(4);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25916b.setVisibility(0);
                return;
            }
            if (AbstractSiren.MODULE.equals(list.get(0).toString())) {
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25920f.setVisibility(0);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25918d.setVisibility(4);
            } else {
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25920f.setVisibility(4);
                ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25918d.setVisibility(0);
            }
            ((ActivityBatteryCamAlarmTypeSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmTypeSettingActivity.this).mBinding).f25916b.setVisibility(4);
        }
    }

    private void qh() {
        this.f54140a.x0().observe(this, new Observer() { // from class: fw.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76191a.rh((String) obj);
            }
        });
        this.f54140a.s0().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    public static void sh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) BatteryCamAlarmTypeSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_cam_alarm_type_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.camera_alarm_type));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.bat_cam_alarm_duration_setting_both) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(AbstractSiren.MODULE);
            arrayList.add("light");
            this.f54140a.M1(arrayList);
            return;
        }
        if (id2 == R.id.bat_cam_alarm_duration_setting_light) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.add("light");
            this.f54140a.M1(arrayList2);
        } else {
            if (id2 != R.id.bat_cam_alarm_duration_setting_sound) {
                return;
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            arrayList3.add(AbstractSiren.MODULE);
            this.f54140a.M1(arrayList3);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryCamAlarmTypeSettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("device_id_md5");
            this.f54141b = getIntent().getIntExtra("detection_home_mode", 3);
            BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(BatteryCamAlarmSettingsViewModel.class);
            this.f54140a = batteryCamAlarmSettingsViewModel;
            ((ActivityBatteryCamAlarmTypeSettingBinding) this.mBinding).e(batteryCamAlarmSettingsViewModel);
            this.f54140a.O1(this.f54141b);
            qh();
        }
    }
}
