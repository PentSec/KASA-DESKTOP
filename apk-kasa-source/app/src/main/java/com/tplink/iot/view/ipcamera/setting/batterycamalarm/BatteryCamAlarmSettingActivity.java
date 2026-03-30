package com.tplink.iot.view.ipcamera.setting.batterycamalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.ActivityBatteryCamAlarmSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.setting.HubAlarmSoundActivity;
import com.tplink.iot.view.ipcamera.setting.ScheduleEditActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryCamAlarmSettingActivity extends IoTMVVMBaseActivity<ActivityBatteryCamAlarmSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BatteryCamAlarmSettingsViewModel f54123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54124b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f54125c;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).f25879p1.setChecked(bool != null ? bool.booleanValue() : false);
        }
    }

    class b implements Observer<CommonSchedule> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CommonSchedule commonSchedule) {
            if (commonSchedule != null) {
                int i11 = d.f54129a[commonSchedule.ordinal()];
                if (i11 == 1) {
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).H.setVisibility(0);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).L.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).M.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).I.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).X.setVisibility(8);
                    return;
                }
                if (i11 == 2) {
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).H.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).L.setVisibility(0);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).M.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).I.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).X.setVisibility(8);
                    return;
                }
                if (i11 == 3) {
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).H.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).L.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).M.setVisibility(0);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).I.setVisibility(4);
                    ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).X.setVisibility(8);
                    return;
                }
                if (i11 != 4) {
                    return;
                }
                ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).H.setVisibility(4);
                ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).L.setVisibility(4);
                ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).M.setVisibility(4);
                ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).I.setVisibility(0);
                ((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).X.setVisibility(0);
            }
        }
    }

    class c implements TPSwitchCompat.a {
        c() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                z.e(((ActivityBatteryCamAlarmSettingBinding) ((IoTMVVMBaseActivity) BatteryCamAlarmSettingActivity.this).mBinding).f25879p1, 800L);
                BatteryCamAlarmSettingActivity.this.f54123a.L1(z11);
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f54129a;

        static {
            int[] iArr = new int[CommonSchedule.values().length];
            f54129a = iArr;
            try {
                iArr[CommonSchedule.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f54129a[CommonSchedule.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f54129a[CommonSchedule.NIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f54129a[CommonSchedule.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void Fh() {
        this.f54123a.x0().observe(this, new Observer() { // from class: fw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76185a.Gh((String) obj);
            }
        });
        this.f54123a.q0().observe(this, new a());
        this.f54123a.s0().observe(this, new Observer() { // from class: fw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76186a.Hh((List) obj);
            }
        });
        this.f54123a.w0().observe(this, new Observer() { // from class: fw.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76187a.Ih((Integer) obj);
            }
        });
        this.f54123a.f60770p.observe(this, new b());
        this.f54123a.f60777x.observe(this, new Observer() { // from class: fw.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f76188a.Jh((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(List list) {
        if (list == null) {
            return;
        }
        String string = getString(R.string.alarm_type_sound);
        String string2 = getString(R.string.alarm_type_sound);
        String string3 = getString(R.string.alarm_type_light);
        int size = list.size();
        if (size == 1) {
            string = AbstractSiren.MODULE.equals(list.get(0).toString()) ? string2 : string3;
        } else if (size == 2) {
            string = getString(R.string.alarm_type_sound_light);
        }
        ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).f25890z.setText(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(Integer num) {
        int i11 = 5;
        int iIntValue = num == null ? 5 : num.intValue();
        if (iIntValue <= 30 && iIntValue >= 5) {
            i11 = iIntValue;
        }
        ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).f25869d.setText(getString(R.string.time_second, Integer.valueOf(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(Boolean bool) {
        ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).Q.setText(getString(org.apache.commons.lang.b.d(bool) ? R.string.common_on : R.string.common_off));
    }

    public static void Kh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) BatteryCamAlarmSettingActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    private void Lh() {
        Intent intent = new Intent(this, (Class<?>) ScheduleEditActivity.class);
        intent.putExtra("canPastMidnight", true);
        intent.putExtra(RtspHeaders.Values.MODE, "modify");
        intent.putExtra("deletable", false);
        intent.putExtra("startTime", this.f54123a.B);
        intent.putExtra("endTime", this.f54123a.H);
        intent.putExtra("device_id_md5", this.f54125c);
        n20.b bVarR0 = this.f54123a.r0();
        intent.putExtra("weekDayArr", this.f54123a.E1(bVarR0 != null ? bVarR0.b().getType() : BR.liveTagVisible));
        startActivityForResult(intent, 101);
    }

    private List<BitwiseWeekDay> Mh(boolean[] zArr) {
        ArrayList arrayList = new ArrayList();
        List<BitwiseWeekDay> allDays = BitwiseWeekDayUtils.getAllDays();
        if (zArr.length == allDays.size()) {
            for (int i11 = 0; i11 < zArr.length; i11++) {
                if (zArr[i11]) {
                    arrayList.add(allDays.get(i11));
                }
            }
        }
        return arrayList;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_battery_cam_alarm_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.camera_alarm_new));
        ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).f25879p1.setOnSwitchCheckedChangeListener(new c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (intent == null || i12 != 101) {
            return;
        }
        this.f54123a.Z1(true, intent.getIntExtra("startTime", 0), intent.getIntExtra("endTime", 0), Mh((boolean[]) intent.getSerializableExtra("weekDayArr")));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.bat_cam_alarm_duration_setting /* 2131362233 */:
                BatteryCamAlarmDurationSettingActivity.Kh(this, this.f54125c, this.f54124b);
                break;
            case R.id.bat_cam_alarm_setting_all_day /* 2131362250 */:
                this.f54123a.I1();
                break;
            case R.id.bat_cam_alarm_setting_custom_schedule /* 2131362252 */:
                this.f54123a.J1();
                break;
            case R.id.bat_cam_alarm_setting_in_day /* 2131362254 */:
                this.f54123a.R1();
                break;
            case R.id.bat_cam_alarm_setting_in_night /* 2131362257 */:
                this.f54123a.S1();
                break;
            case R.id.bat_cam_alarm_siren_setting /* 2131362265 */:
                BatteryCamAlarmSirenSettingActivity.Hi(this, this.f54125c, this.f54124b);
                break;
            case R.id.bat_cam_alarm_type_setting /* 2131362271 */:
                BatteryCamAlarmTypeSettingActivity.sh(this, this.f54125c, this.f54124b);
                break;
            case R.id.bat_cam_trigger_hub_alarm /* 2131362281 */:
                HubAlarmSoundActivity.oh(this, this.f54125c, this.f54124b);
                break;
            case R.id.item_schedule_container /* 2131364829 */:
                Lh();
                break;
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).d(this);
        if (getIntent() != null) {
            this.f54125c = getIntent().getStringExtra("device_id_md5");
            this.f54124b = getIntent().getIntExtra("detection_home_mode", 3);
            BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel = (BatteryCamAlarmSettingsViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f54125c)).get(BatteryCamAlarmSettingsViewModel.class);
            this.f54123a = batteryCamAlarmSettingsViewModel;
            ((ActivityBatteryCamAlarmSettingBinding) this.mBinding).e(batteryCamAlarmSettingsViewModel);
            this.f54123a.M0(this.f54124b);
            this.f54123a.D1();
            Fh();
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f54123a.D1();
    }
}
