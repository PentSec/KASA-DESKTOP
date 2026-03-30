package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.SwitchCompat;
import com.tplink.hellotp.activity.LocationAssistantActivity;
import com.tplink.hellotp.activity.REDetailActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.DeleteDeviceDialogFragment;
import com.tplink.hellotp.model.DeviceInfo;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.events.EventConstants;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REDeviceSettingsFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f21412f = Boolean.FALSE;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((REDetailActivity) REDeviceSettingsFragment.this.getActivity()).yh("REDetailActivity.TAG_SETUP_NAME_FRAGMENT", null);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((REDetailActivity) REDeviceSettingsFragment.this.getActivity()).yh("REDetailActivity.TAG_CHANGE_PASSWORD_FRAGMENT", null);
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (REDeviceSettingsFragment.this.f21412f.booleanValue()) {
                REDeviceSettingsFragment.this.f21412f = Boolean.FALSE;
                REDeviceSettingsFragment rEDeviceSettingsFragment = REDeviceSettingsFragment.this;
                rEDeviceSettingsFragment.qd(rEDeviceSettingsFragment.getString(p.toast_waiting), "REDeviceSettingsFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
                REDeviceSettingsFragment.this.f21517a.q().H(Boolean.valueOf(z11));
            }
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            REDeviceSettingsFragment.this.f21412f = Boolean.TRUE;
            return false;
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REDeviceSettingsFragment.this.Ld();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REDeviceSettingsFragment.this.startActivity(new Intent(REDeviceSettingsFragment.this.getActivity(), (Class<?>) LocationAssistantActivity.class));
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21420b;

        static {
            int[] iArr = new int[TaskEnum.values().length];
            f21420b = iArr;
            try {
                iArr[TaskEnum.TURN_LED_ONOFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[SubTaskEnum.values().length];
            f21419a = iArr2;
            try {
                iArr2[SubTaskEnum.GET_DEVICE_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21419a[SubTaskEnum.GET_DEVICE_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21419a[SubTaskEnum.SET_LED_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21419a[SubTaskEnum.SET_LED_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void Ad(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            Od();
            return;
        }
        r.f("REDeviceSettingsFragment", "on get device info error: " + str);
    }

    private void Cd(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            Sd();
            return;
        }
        r.f("REDeviceSettingsFragment", "on set device name error: " + str);
    }

    private void Dd(StatusType statusType, String str) {
        if (statusType != StatusType.SUCCESS) {
            r.f("REDeviceSettingsFragment", "on set led off error: " + str);
            ((SwitchCompat) this.f21518b.findViewById(i.led_switch)).setChecked(true);
        }
    }

    private void Ed(StatusType statusType, String str) {
        if (statusType != StatusType.SUCCESS) {
            r.f("REDeviceSettingsFragment", "on set led on error: " + str);
            ((SwitchCompat) this.f21518b.findViewById(i.led_switch)).setChecked(false);
        }
    }

    private void Gd() {
        ActionBar supportActionBar = ((TPActivity) getActivity()).getSupportActionBar();
        supportActionBar.show();
        supportActionBar.setTitle(p.device_settings_title);
        supportActionBar.setHomeAsUpIndicator(h.icon_back);
        this.f21518b.findViewById(i.device_setting_name_panel).setOnClickListener(new a());
        this.f21518b.findViewById(i.device_setting_password_panel).setOnClickListener(new b());
        SwitchCompat switchCompat = (SwitchCompat) this.f21518b.findViewById(i.led_switch);
        switchCompat.setOnCheckedChangeListener(new c());
        switchCompat.setOnTouchListener(new d());
        this.f21518b.findViewById(i.device_setting_delete_from_list).setOnClickListener(new e());
        this.f21518b.findViewById(i.device_location_assistant_panel).setOnClickListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        r.e("REDeviceSettingsFragment", "delete device dialog show");
        new DeleteDeviceDialogFragment().show(getChildFragmentManager(), "REDeviceSettingsFragment.TAG_DELETE_DEVICE_DIALOG_FRAGMENT");
    }

    private void Od() {
        DeviceInfo deviceInfo = this.f21517a.l().getDeviceInfo();
        if (deviceInfo != null) {
            String routerLedStatus = deviceInfo.getRouterLedStatus();
            ((SwitchCompat) this.f21518b.findViewById(i.led_switch)).setChecked(!TextUtils.isEmpty(routerLedStatus) && routerLedStatus.equals(EventConstants.Device.NAME_ON));
            String sysTime = deviceInfo.getSysTime();
            if (!TextUtils.isEmpty(sysTime) && eh0.a.d(sysTime)) {
                ((TextView) this.f21518b.findViewById(i.device_time)).setText(TpTime.f(TpTime.d(Long.parseLong(sysTime)), getActivity()));
            }
            String model = deviceInfo.getModel();
            if (!TextUtils.isEmpty(model)) {
                ((TextView) this.f21518b.findViewById(i.device_model)).setText(model);
            }
            String ethMacAddr = deviceInfo.getEthMacAddr();
            if (!TextUtils.isEmpty(ethMacAddr)) {
                ((TextView) this.f21518b.findViewById(i.mac_address)).setText(ethMacAddr);
            }
            String hardwareVer = deviceInfo.getHardwareVer();
            if (!TextUtils.isEmpty(hardwareVer)) {
                ((TextView) this.f21518b.findViewById(i.hardware_version)).setText(hardwareVer);
            }
            String firmwareVer = deviceInfo.getFirmwareVer();
            if (TextUtils.isEmpty(firmwareVer)) {
                return;
            }
            int iIndexOf = firmwareVer.indexOf("Build") - 1;
            if (iIndexOf > 0 && iIndexOf < firmwareVer.length()) {
                firmwareVer = firmwareVer.substring(0, iIndexOf).trim();
            }
            ((TextView) this.f21518b.findViewById(i.firmware_version)).setText(firmwareVer);
        }
    }

    private void Sd() {
        org.json.b currentDevice;
        if (TextUtils.isEmpty(this.f21517a.l().getDeviceIndex()) || (currentDevice = this.f21517a.l().getCurrentDevice()) == null) {
            return;
        }
        String strOptString = currentDevice.optString("KEY_DEVICE_NAME", "");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        ((TextView) this.f21518b.findViewById(i.device_name_text)).setText(strOptString);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_re_device_settings, viewGroup, false);
        Gd();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("REDeviceSettingsFragment", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        int i11 = g.f21419a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            Ad(statusType, str);
        } else if (i11 == 2) {
            Cd(statusType, str);
        } else if (i11 == 3) {
            Ed(statusType, str);
        } else if (i11 == 4) {
            Dd(statusType, str);
        }
        if (g.f21420b[pVar.f2163a.ordinal()] == 1 && pVar.f2164b == SubTaskEnum.TASK_DONE) {
            Rc("REDeviceSettingsFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Sd();
        Od();
        this.f21517a.q().getSettingsInfo();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }
}
