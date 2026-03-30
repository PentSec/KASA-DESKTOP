package com.tplink.iot.view.home;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.devicecommon.feature.DeviceRemoveFeature;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.iot.view.home.DeviceOfflineTroubleshootingActivity;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.widget.viewgroup.LedBlinkTitleView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceRegistry;
import org.libpag.PAGView;
import pf0.j;
import sx.a;
import sx.c;
import sx.d;
import sx.h;
import sx.k;
import yf0.l;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/home/DeviceOfflineTroubleshootingActivity")
public class DeviceOfflineTroubleshootingActivity extends BaseActivity implements DeviceRemoveFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f50596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f50597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f50598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f50600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f50601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f50602g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceOfflineTroubleshootingActivity.this.finish();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f50604a;

        b(String str) {
            this.f50604a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_mac)).getWidth() < ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_mac)).getPaint().measureText(this.f50604a)) {
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_mac_new)).setVisibility(0);
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_mac_new)).setText(this.f50604a);
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_mac)).setVisibility(8);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_fw_version)).getWidth() < ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_fw_version)).getPaint().measureText(DeviceOfflineTroubleshootingActivity.this.f50602g.getDeviceFwVer())) {
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_fw_version_new)).setVisibility(0);
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_fw_version_new)).setText(DeviceOfflineTroubleshootingActivity.this.f50602g.getDeviceFwVer());
                ((TextView) DeviceOfflineTroubleshootingActivity.this.findViewById(R.id.tv_fw_version)).setVisibility(8);
            }
        }
    }

    class d implements w0.i {
        d() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            if (m.i()) {
                DeviceOfflineTroubleshootingActivity.this.zh();
            } else {
                DeviceOfflineTroubleshootingActivity.this.gotoActivity(DeviceTypeListActivity.class);
            }
        }
    }

    class e implements w0.i {
        e() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            DeviceOfflineTroubleshootingActivity.this.Ah();
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50609a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f50609a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_HUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f50609a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f50609a[EnumDeviceType.ROBOVAC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f50609a[EnumDeviceType.KASA_CAMERA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah() {
        com.tplink.iot.view.quicksetup.base.d.s(this, this.f50597b);
    }

    private boolean Bh() {
        BaseALIoTDevice baseALIoTDevice = this.f50602g;
        return (baseALIoTDevice != null && baseALIoTDevice.isCameraHub()) || yc0.c.g(this.f50596a, this.f50597b);
    }

    private boolean Ch() {
        BaseALIoTDevice baseALIoTDevice = this.f50602g;
        return baseALIoTDevice != null && baseALIoTDevice.isCamera() && this.f50602g.isSubDevice();
    }

    private boolean Dh() {
        BaseALIoTDevice baseALIoTDevice = this.f50602g;
        return baseALIoTDevice != null && baseALIoTDevice.isWiFiSwitchDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j Eh(PAGView pAGView) {
        pAGView.setRepeatCount(0);
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh() {
        com.tplink.iot.devicecommon.utils.d.a(this.f50602g, getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh() {
        FirmwareErrorStatusUtils.f(this.f50602g, getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f50601f) > 500) {
            this.f50601f = jCurrentTimeMillis;
            DeviceLowBatteryUtils.a(this.f50602g, getSupportFragmentManager());
        }
    }

    public static void Ih(Activity activity, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(activity, (Class<?>) DeviceOfflineTroubleshootingActivity.class);
        intent.putExtra("device_type", str);
        intent.putExtra("device_model", str2);
        intent.putExtra("device_hw_ver", str3);
        intent.putExtra("device_id_md5", str4);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.push_in_from_bottom, R.anim.anim_fake_out);
    }

    private void Jh(TextView textView) {
        String string = getString(R.string.reconnect_tip_content);
        w0.g(textView, getString(R.string.reconnect_tip, string), string, ContextCompat.getColor(this, R.color.common_iot_purple), new e());
    }

    private void Kh() {
        TextView textView = (TextView) this.f50600e.findViewById(R.id.tv_how_to_reset);
        String string = getString(R.string.how_to_reset_with_question_mark);
        w0.i(this, textView, string, string, true, new w0.i() { // from class: hv.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f77536a.Fh();
            }
        });
    }

    private void Lh() {
        w0.o((TextView) this.f50600e.findViewById(R.id.tv_restart_device), getString(R.string.how_to_restart_with_question_mark), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: hv.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f77540a.Gh();
            }
        });
    }

    private void Mh() {
        w0.o((TextView) this.f50600e.findViewById(R.id.tv_replace_battery), getString(R.string.how_to_replace_battery_with_question_mark), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: hv.d
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f77547a.Hh();
            }
        });
    }

    private void lh(String str) {
        switch (f.f50609a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
            case 2:
                sh();
                break;
            case 3:
                mh();
                break;
            case 4:
            case 5:
                if (!Ch()) {
                    nh();
                } else {
                    vh();
                }
                break;
            case 6:
            case 7:
                if (!Bh()) {
                    qh();
                } else {
                    oh();
                }
                break;
            case 8:
                uh();
                break;
            case 9:
            case 10:
                if (!Dh()) {
                    wh();
                } else {
                    xh();
                }
                break;
            case 11:
            case 12:
                ph();
                break;
            case 13:
                th();
                break;
            case 14:
                rh();
                break;
        }
    }

    private void mh() {
        if (jr.b.i(this.f50597b)) {
            w.d(this.f50600e.findViewById(R.id.tv_tip3), getString(R.string.offline_troubleshooting_turn_off_device_and_on));
        }
    }

    private void nh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f50600e.findViewById(R.id.tv_camera_led_blink_slowly);
        if (ledBlinkTitleView != null) {
            ledBlinkTitleView.setTitleText(vv.c.n(DeviceModel.fromValue(this.f50597b), this.f50598c));
            ledBlinkTitleView.setDynamicLedColor(getResources().getColor(vv.c.o(DeviceModel.fromValue(this.f50597b), this.f50598c)));
        }
        LedBlinkTitleView ledBlinkTitleView2 = (LedBlinkTitleView) this.f50600e.findViewById(R.id.tv_camera_led_solid);
        if (ledBlinkTitleView2 != null) {
            int iP = vv.c.p(DeviceModel.fromValue(this.f50597b), this.f50598c);
            ledBlinkTitleView2.setTitleText(iP);
            ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_green));
            if (R.string.offline_troubleshooting_led_green_or_amber == iP) {
                ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_orange)), null, 0);
            }
        }
    }

    private void oh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f50600e.findViewById(R.id.tv_led_blink_red);
        if (ledBlinkTitleView != null) {
            ledBlinkTitleView.e(ContextCompat.getColor(this, R.color.led_red), ContextCompat.getColor(this, R.color.led_green), 500);
        }
    }

    private void ph() {
        if ("E100".equals(this.f50597b) || DeviceRegistry.Energy.KE100.equals(this.f50597b)) {
            w.d(this.f50600e.findViewById(R.id.tv_reset_hint), getString(R.string.subg_qs_press_reset_button_hint, 5));
        }
        Mh();
        Lh();
        Kh();
    }

    private void rh() {
        View viewFindViewById = this.f50600e.findViewById(R.id.ll_kasa_camera_hub_sub);
        View viewFindViewById2 = this.f50600e.findViewById(R.id.ll_kasa_camera);
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(8);
        BaseALIoTDevice baseALIoTDeviceW0 = !TextUtils.a(this.f50599d) ? TPIoTClientManager.W0(this.f50599d) : null;
        if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && x10.a.f(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(0);
        }
    }

    private void sh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f50600e.findViewById(R.id.ts_plug_led_1);
        LedBlinkTitleView ledBlinkTitleView2 = (LedBlinkTitleView) this.f50600e.findViewById(R.id.ts_plug_led_2);
        LedBlinkTitleView ledBlinkTitleView3 = (LedBlinkTitleView) this.f50600e.findViewById(R.id.tv_plug_led_blink_quickly);
        String strH = r.h(this.f50597b);
        BaseALIoTDevice baseALIoTDevice = this.f50602g;
        String specs = baseALIoTDevice != null ? baseALIoTDevice.getSpecs() : null;
        if ("P110".equals(strH) || DeviceRegistry.SmartPlug.KP125M.equals(strH)) {
            if (ledBlinkTitleView != null) {
                ledBlinkTitleView.setTitleText(R.string.offline_troubleshooting_led_red);
                ledBlinkTitleView.setStaticLedColor(getResources().getColor(R.color.led_red));
            }
            if (ledBlinkTitleView2 != null) {
                ledBlinkTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_green);
                ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_green)), null, 0);
                return;
            }
            return;
        }
        if (com.tplink.iot.view.quicksetup.base.c.H1(strH)) {
            if (EnumCountry.fromString(specs) == EnumCountry.IT) {
                if (ledBlinkTitleView2 != null) {
                    ledBlinkTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_blue);
                    ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                    ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
                }
                if (ledBlinkTitleView3 != null) {
                    ledBlinkTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
                    ledBlinkTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
                    return;
                }
                return;
            }
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.c.I1(strH)) {
            if (com.tplink.iot.view.quicksetup.base.c.J1(strH)) {
                if (ledBlinkTitleView2 != null) {
                    ledBlinkTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_blue);
                    ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                    ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
                }
                if (ledBlinkTitleView3 != null) {
                    ledBlinkTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
                    ledBlinkTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
                    return;
                }
                return;
            }
            return;
        }
        if (ledBlinkTitleView != null) {
            ledBlinkTitleView.setTitleText(R.string.offline_troubleshooting_led_red);
            ledBlinkTitleView.setStaticLedColor(getResources().getColor(R.color.led_red));
        }
        if (ledBlinkTitleView2 != null) {
            ledBlinkTitleView2.setTitleText(R.string.offline_troubleshooting_led_pink_or_blue);
            ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_rose_red));
            ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
        }
        View viewFindViewById = this.f50600e.findViewById(R.id.tv_led_blink_quickly_tip);
        if (ledBlinkTitleView3 != null) {
            ledBlinkTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
            ledBlinkTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
        }
        w.d(viewFindViewById, getString(R.string.offline_troubleshooting_led_blink_blue_tip));
    }

    private void th() {
        RobotUtils.p(this, (TextView) this.f50600e.findViewById(R.id.tv_vac_reset_hint), R.string.robot_vac_reset_hint);
        PAGViewFeature.b(this, (PAGView) this.f50600e.findViewById(R.id.pag_robot_reset), hu.a.j(RobotDeviceModel.INSTANCE.a(this.f50597b)), new l() { // from class: hv.c
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return DeviceOfflineTroubleshootingActivity.Eh((PAGView) obj);
            }
        });
    }

    private void uh() {
        TextView textView = (TextView) this.f50600e.findViewById(R.id.tv_reset_hint);
        LinearLayout linearLayout = (LinearLayout) this.f50600e.findViewById(R.id.ll_button_reset);
        if (a0.w(this.f50602g)) {
            w.d(textView, d.a.f89465a.n());
        } else if (a0.u(this.f50602g)) {
            w.d(textView, c.a.f89464a.n());
        } else if (a0.s(this.f50602g)) {
            w.d(this.f50600e.findViewById(R.id.tv_tip3), getString(R.string.switch_offline_trigger_device_by_single_tap));
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                View viewFindViewById = findViewById(R.id.tv_button_reset_hint_a);
                a.C0731a c0731a = a.C0731a.f89458a;
                w.d(viewFindViewById, c0731a.x());
                w.d(findViewById(R.id.tv_button_reset_hint_b), c0731a.y());
            }
        } else if (rr.a.e(this.f50602g)) {
            if (rr.a.d(this.f50602g)) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    View viewFindViewById2 = findViewById(R.id.tv_button_reset_hint_a);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("1. ");
                    k.a aVar = k.a.f89479a;
                    sb2.append(aVar.x());
                    w.d(viewFindViewById2, sb2.toString());
                    w.d(findViewById(R.id.tv_button_reset_hint_b), "2. " + aVar.y());
                    findViewById(R.id.tv_button_reset_hint_c).setVisibility(8);
                }
                w.d(this.f50600e.findViewById(R.id.tv_tip3), getString(R.string.ths_offline_troubleshooting_tip));
            } else {
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(getString(R.string.t315_reset, 5));
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                w.d(findViewById(R.id.tv_tip0), getString(R.string.switch_check_battery_charged));
                w.d(findViewById(R.id.tv_tip3), getString(R.string.ths_offline_troubleshooting_tip));
            }
        } else if (a0.A(this.f50602g)) {
            if (textView != null) {
                textView.setText(getString(R.string.subg_qs_reset_t300, 5));
            }
            w.d(findViewById(R.id.tv_tip0), getString(R.string.switch_check_battery_charged));
            PointTextView pointTextView = (PointTextView) findViewById(R.id.tv_tip1);
            pointTextView.setVisibility(0);
            pointTextView.setContent(getString(R.string.switch_offline_make_sure_battery_insert_correctly));
            w.d(findViewById(R.id.tv_tip3), getString(R.string.troubleshooting_press_button_check_hub_make_a_voice_prompt));
        }
        Mh();
        Lh();
        Kh();
    }

    private void vh() {
        Mh();
    }

    private void wh() {
        w.d(this.f50600e.findViewById(R.id.tv_reset_hint), h.c(this.f50597b).n());
        Mh();
        Lh();
        Kh();
    }

    private void xh() {
        com.tplink.iot.view.quicksetup.base.l.q(this, this.f50600e.findViewById(R.id.tv_reset_hint));
    }

    @LayoutRes
    private int yh(String str) {
        switch (f.f50609a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
            case 2:
                break;
            case 3:
                break;
            case 4:
            case 5:
                if (Ch()) {
                }
                break;
            case 6:
            case 7:
                if (Bh()) {
                }
                break;
            case 8:
                break;
            case 9:
            case 10:
                if (Dh()) {
                }
                break;
            case 11:
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            default:
                finish();
                break;
        }
        return R.layout.layout_device_offline_troubleshooting_bulb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        gotoActivity(FeedbackActivity.class);
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void Q2() {
        com.tplink.iot.Utils.extension.l.k(this, null);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.push_out_to_bottom);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_offline_troubleshooting);
        findViewById(R.id.img_close).setOnClickListener(new a());
        this.f50596a = getIntent().getStringExtra("device_type");
        this.f50597b = getIntent().getStringExtra("device_model");
        this.f50598c = getIntent().getStringExtra("device_hw_ver");
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f50599d = stringExtra;
        if (stringExtra == null) {
            this.f50599d = getIntent().getStringExtra("troubleshooting_device_id_md5");
        }
        String str = this.f50599d;
        if (str != null) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
            this.f50602g = baseALIoTDeviceW0;
            if (baseALIoTDeviceW0 != null) {
                ((ImageView) findViewById(R.id.iv_device)).setImageResource(this.f50602g.isKasa() ? com.tplink.iot.Utils.iot.w.k(this.f50597b) : q.i(this.f50602g));
                ((TextView) findViewById(R.id.tv_model)).setText(getString(R.string.setting_model) + ": " + this.f50597b);
                String strB = q.b(this.f50602g.getDeviceMac());
                ((TextView) findViewById(R.id.tv_mac_t)).setText(String.format("%s: ", getString(R.string.setting_mac_address)));
                ((TextView) findViewById(R.id.tv_mac)).setText(strB);
                ((TextView) findViewById(R.id.tv_mac)).post(new b(strB));
                ((TextView) findViewById(R.id.tv_hw_version)).setText(getString(R.string.hardware_version) + ": " + this.f50598c);
                ((TextView) findViewById(R.id.tv_fw_version_t)).setText(String.format("%s: ", getString(R.string.setting_firmware_version)));
                ((TextView) findViewById(R.id.tv_fw_version)).setText(this.f50602g.getDeviceFwVer());
                ((TextView) findViewById(R.id.tv_fw_version)).post(new c());
            }
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.offline_troubleshooting_container);
        viewStub.setLayoutResource(yh(this.f50596a));
        this.f50600e = viewStub.inflate();
        lh(this.f50596a);
        Jh((TextView) this.f50600e.findViewById(R.id.tv_reconnect));
        TextView textView = (TextView) findViewById(R.id.tv_contact_us);
        String upperCase = getString(R.string.quicksetup_common_contact_us_end).toUpperCase();
        w0.g(textView, getString(R.string.quicksetup_common_contact_us_problem, upperCase), upperCase, ContextCompat.getColor(this, R.color.common_iot_purple), new d());
        DeviceRemoveFeature.Companion aVar = DeviceRemoveFeature.INSTANCE;
        View viewFindViewById = findViewById(R.id.btn_remove);
        String str2 = this.f50599d;
        if (str2 == null) {
            str2 = "";
        }
        aVar.a(this, viewFindViewById, str2).v(this);
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void onSuccess() {
        finish();
    }

    private void qh() {
    }
}
