package com.tplink.iot.kasahome;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.g1;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.devicecommon.feature.DeviceRemoveFeature;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.kasahome.widget.PointKasaTextView;
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.widget.viewgroup.LedBlinkKasaTitleView;
import com.tplink.iot.widget.viewgroup.LedBlinkTitleView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceRegistry;
import sx.a;
import sx.c;
import sx.d;
import sx.h;

/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/home/DeviceOfflineTroubleshootingRealKasaStyleActivity")
public class DeviceOfflineTroubleshootingRealKasaStyleActivity extends BaseActivity implements DeviceRemoveFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f45527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f45528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f45529f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceOfflineTroubleshootingRealKasaStyleActivity.this.finish();
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            if (m.i()) {
                FeedbackActivity.Hh(DeviceOfflineTroubleshootingRealKasaStyleActivity.this, true);
            } else {
                DeviceOfflineTroubleshootingRealKasaStyleActivity.this.gotoActivity(DeviceTypeListActivity.class);
            }
        }
    }

    class c implements w0.i {
        c() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            DeviceOfflineTroubleshootingRealKasaStyleActivity.this.th();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45533a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f45533a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f45533a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f45533a[EnumDeviceType.KASA_CAMERA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private void Ah() {
        w0.o((TextView) this.f45527d.findViewById(R.id.tv_restart_device), getString(R.string.how_to_restart_with_question_mark), ContextCompat.getColor(this, g1.a()), new w0.i() { // from class: vs.f
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91739a.vh();
            }
        });
    }

    private void Bh() {
        w0.o((TextView) this.f45527d.findViewById(R.id.tv_replace_battery), getString(R.string.how_to_replace_battery_with_question_mark), ContextCompat.getColor(this, g1.a()), new w0.i() { // from class: vs.e
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91737a.wh();
            }
        });
    }

    private void ih(String str) {
        switch (d.f45533a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
            case 2:
                oh();
                return;
            case 3:
                jh();
                return;
            case 4:
                kh();
                return;
            case 5:
            case 6:
                mh();
                return;
            case 7:
                ph();
                return;
            case 8:
                qh();
                break;
            case 9:
                break;
            case 10:
            case 11:
                lh();
                return;
            case 12:
                nh();
                return;
            default:
                return;
        }
        rh();
    }

    private void jh() {
        if (jr.b.i(this.f45524a)) {
            w.d(this.f45527d.findViewById(R.id.tv_tip3), getString(R.string.offline_troubleshooting_turn_off_device_and_on));
        }
    }

    private void kh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f45527d.findViewById(R.id.tv_camera_led_blink_slowly);
        if (ledBlinkTitleView != null) {
            ledBlinkTitleView.setTitleText(vv.c.n(DeviceModel.fromValue(this.f45524a), this.f45525b));
            ledBlinkTitleView.setDynamicLedColor(getResources().getColor(vv.c.o(DeviceModel.fromValue(this.f45524a), this.f45525b)));
        }
        LedBlinkTitleView ledBlinkTitleView2 = (LedBlinkTitleView) this.f45527d.findViewById(R.id.tv_camera_led_solid);
        if (ledBlinkTitleView2 != null) {
            int iP = vv.c.p(DeviceModel.fromValue(this.f45524a), this.f45525b);
            ledBlinkTitleView2.setTitleText(iP);
            ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_green));
            if (R.string.offline_troubleshooting_led_green_or_amber == iP) {
                ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_orange)), null, 0);
            }
        }
    }

    private void lh() {
        if ("E100".equals(this.f45524a) || DeviceRegistry.Energy.KE100.equals(this.f45524a)) {
            w.d(this.f45527d.findViewById(R.id.tv_reset_hint), getString(R.string.trv_offline_reset_hint));
        } else if (DeviceRegistry.Energy.KE110.equals(this.f45524a)) {
            View viewFindViewById = this.f45527d.findViewById(R.id.tv_reset_hint);
            LinearLayout linearLayout = (LinearLayout) this.f45527d.findViewById(R.id.ll_button_reset);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                w.d(viewFindViewById, getString(R.string.t315_reset, 5));
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            w.d(findViewById(R.id.tv_tip0), getString(R.string.switch_check_battery_charged));
            w.d(findViewById(R.id.tv_tip3), ys.d.a(getString(R.string.ths_offline_troubleshooting_tip)));
        }
        Bh();
        Ah();
    }

    private void nh() {
        View viewFindViewById = this.f45527d.findViewById(R.id.ll_kasa_camera_hub_sub);
        View viewFindViewById2 = this.f45527d.findViewById(R.id.ll_kasa_camera);
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(8);
        BaseALIoTDevice baseALIoTDeviceW0 = !TextUtils.a(this.f45526c) ? TPIoTClientManager.W0(this.f45526c) : null;
        if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && x10.a.f(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(0);
        }
    }

    private void oh() {
        int i11;
        LedBlinkKasaTitleView ledBlinkKasaTitleView = (LedBlinkKasaTitleView) this.f45527d.findViewById(R.id.ts_plug_led_1);
        LedBlinkKasaTitleView ledBlinkKasaTitleView2 = (LedBlinkKasaTitleView) this.f45527d.findViewById(R.id.ts_plug_led_2);
        LedBlinkKasaTitleView ledBlinkKasaTitleView3 = (LedBlinkKasaTitleView) this.f45527d.findViewById(R.id.tv_plug_led_blink_quickly);
        View viewFindViewById = this.f45527d.findViewById(R.id.tv_led_blink_quickly_tip);
        String strH = r.h(this.f45524a);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f45526c);
        String specs = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getSpecs() : null;
        if ("P110".equals(strH)) {
            if (ledBlinkKasaTitleView != null) {
                ledBlinkKasaTitleView.setTitleText(R.string.offline_troubleshooting_led_red);
                ledBlinkKasaTitleView.setStaticLedColor(getResources().getColor(R.color.led_red));
            }
            if (ledBlinkKasaTitleView2 != null) {
                ledBlinkKasaTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_green);
                ledBlinkKasaTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                ledBlinkKasaTitleView2.c(Integer.valueOf(getResources().getColor(R.color.led_green)), null, 0);
                return;
            }
            return;
        }
        if (com.tplink.iot.view.quicksetup.base.c.H1(strH)) {
            if (EnumCountry.fromString(specs) == EnumCountry.IT) {
                if (ledBlinkKasaTitleView2 != null) {
                    ledBlinkKasaTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_blue);
                    ledBlinkKasaTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                    ledBlinkKasaTitleView2.c(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
                }
                if (ledBlinkKasaTitleView3 != null) {
                    ledBlinkKasaTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
                    ledBlinkKasaTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
                }
            }
            w.d(viewFindViewById, getString(R.string.offline_troubleshooting_led_blink_green_quickly_tips));
            return;
        }
        if (com.tplink.iot.view.quicksetup.base.c.I1(strH)) {
            if (ledBlinkKasaTitleView != null) {
                ledBlinkKasaTitleView.setTitleText(R.string.offline_troubleshooting_led_red);
                ledBlinkKasaTitleView.setStaticLedColor(getResources().getColor(R.color.led_red));
            }
            if (ledBlinkKasaTitleView2 != null) {
                ledBlinkKasaTitleView2.setTitleText(R.string.offline_troubleshooting_led_pink_or_blue);
                ledBlinkKasaTitleView2.setStaticLedColor(getResources().getColor(R.color.led_rose_red));
                ledBlinkKasaTitleView2.c(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
            }
            if (ledBlinkKasaTitleView3 != null) {
                ledBlinkKasaTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
                ledBlinkKasaTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
                return;
            }
            return;
        }
        if (com.tplink.iot.view.quicksetup.base.c.J1(strH) || com.tplink.iot.view.quicksetup.base.c.G1(strH)) {
            if (ledBlinkKasaTitleView2 != null) {
                ledBlinkKasaTitleView2.setTitleText(R.string.offline_troubleshooting_led_orange_or_blue);
                ledBlinkKasaTitleView2.setStaticLedColor(getResources().getColor(R.color.led_orange));
                ledBlinkKasaTitleView2.c(Integer.valueOf(getResources().getColor(R.color.led_blue_p115)), null, 0);
            }
            if (ledBlinkKasaTitleView3 != null) {
                ledBlinkKasaTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
                ledBlinkKasaTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
                ledBlinkKasaTitleView3.setupLedColorAnimation();
                return;
            }
            return;
        }
        if (DeviceRegistry.SmartPlug.EP40M.equals(strH)) {
            if (ledBlinkKasaTitleView2 != null) {
                ledBlinkKasaTitleView2.setTitleText(R.string.offline_troubleshooting_led_green);
                Resources resources = getResources();
                i11 = R.color.led_green;
                ledBlinkKasaTitleView2.setStaticLedColor(resources.getColor(R.color.led_green));
            } else {
                i11 = R.color.led_green;
            }
            if (ledBlinkKasaTitleView3 != null) {
                ledBlinkKasaTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_green_quickly);
                ledBlinkKasaTitleView3.setDynamicLedColor(getResources().getColor(i11));
                ledBlinkKasaTitleView3.setupLedColorAnimation();
            }
            w.d(viewFindViewById, getString(R.string.offline_troubleshooting_led_blink_green_quickly_tips));
        }
    }

    private void ph() {
        TextView textView = (TextView) this.f45527d.findViewById(R.id.tv_reset_hint);
        LinearLayout linearLayout = (LinearLayout) this.f45527d.findViewById(R.id.ll_button_reset);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f45526c);
        if (a0.w(baseALIoTDeviceW0)) {
            w.d(textView, d.a.f89465a.n());
        } else if (a0.u(baseALIoTDeviceW0)) {
            w.d(textView, c.a.f89464a.n());
        } else if (a0.s(baseALIoTDeviceW0)) {
            w.d(this.f45527d.findViewById(R.id.tv_tip3), getString(R.string.switch_offline_trigger_device_by_single_tap));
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
        }
        Bh();
        Ah();
        zh();
    }

    private void qh() {
        w.d(this.f45527d.findViewById(R.id.tv_reset_hint), h.c(this.f45524a).n());
        Bh();
        Ah();
        zh();
    }

    private void rh() {
        PointKasaTextView pointKasaTextView = (PointKasaTextView) this.f45527d.findViewById(R.id.tv_reset_hint);
        if (!DeviceRegistry.SmartPlug.KS240.equals(this.f45524a)) {
            pointKasaTextView.setContent(getString(R.string.offline_troubleshooting_led_orange_tips4));
            return;
        }
        LedBlinkKasaTitleView ledBlinkKasaTitleView = (LedBlinkKasaTitleView) this.f45527d.findViewById(R.id.text_bullet_one_title);
        ledBlinkKasaTitleView.setTitleText(getString(R.string.offline_troubleshooting_led_blink_red_slowly));
        ledBlinkKasaTitleView.setDynamicLedColor(getResources().getColor(R.color.led_red));
        ledBlinkKasaTitleView.setupLedColorAnimation();
        pointKasaTextView.setContent(getString(R.string.ks240_offline_troubleshooting_press_and_hold_reset_button_to_reset_hint, 5));
        LedBlinkKasaTitleView ledBlinkKasaTitleView2 = (LedBlinkKasaTitleView) this.f45527d.findViewById(R.id.text_bullet_two_title);
        ledBlinkKasaTitleView2.setTitleText(getString(R.string.offline_troubleshooting_led_red));
        ledBlinkKasaTitleView2.setStaticLedColor(getResources().getColor(R.color.led_red));
    }

    @LayoutRes
    private int sh(String str) {
        switch (d.f45533a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            default:
                finish();
                break;
        }
        return R.layout.layout_device_offline_troubleshooting_bulb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        ns.a.a(this, r.h(this.f45524a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh() {
        com.tplink.iot.devicecommon.utils.d.a(TPIoTClientManager.W0(this.f45526c), getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh() {
        FirmwareErrorStatusUtils.f(TPIoTClientManager.W0(this.f45526c), getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f45528e) > 500) {
            this.f45528e = jCurrentTimeMillis;
            DeviceLowBatteryUtils.a(TPIoTClientManager.W0(this.f45526c), getSupportFragmentManager());
        }
    }

    public static void xh(Activity activity, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(activity, (Class<?>) DeviceOfflineTroubleshootingRealKasaStyleActivity.class);
        intent.putExtra("device_type", str);
        intent.putExtra("device_model", str2);
        intent.putExtra("device_hw_ver", str3);
        intent.putExtra("device_id_md5", str4);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.push_in_from_bottom, R.anim.anim_fake_out);
    }

    private void yh(TextView textView) {
        String string = getString(R.string.reconnect_tip_content);
        w0.g(textView, getString(R.string.reconnect_tip, string), string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new c());
    }

    private void zh() {
        TextView textView = (TextView) this.f45527d.findViewById(R.id.tv_how_to_reset);
        String string = getString(R.string.how_to_reset_with_question_mark);
        w0.i(this, textView, string, string, true, new w0.i() { // from class: vs.g
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91741a.uh();
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void Q2() {
        l.k(this, null);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.push_out_to_bottom);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_offline_troubleshooting_real_kasa_style);
        findViewById(R.id.img_close).setOnClickListener(new a());
        String stringExtra = getIntent().getStringExtra("device_type");
        this.f45524a = getIntent().getStringExtra("device_model");
        this.f45525b = getIntent().getStringExtra("device_hw_ver");
        String stringExtra2 = getIntent().getStringExtra("device_id_md5");
        this.f45526c = stringExtra2;
        if (stringExtra2 == null) {
            this.f45526c = getIntent().getStringExtra("troubleshooting_device_id_md5");
        }
        String str = this.f45526c;
        if (str != null) {
            this.f45529f = TPIoTClientManager.W0(str);
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.offline_troubleshooting_container);
        viewStub.setLayoutResource(sh(stringExtra));
        this.f45527d = viewStub.inflate();
        ih(stringExtra);
        yh((TextView) this.f45527d.findViewById(R.id.tv_reconnect));
        TextView textView = (TextView) findViewById(R.id.tv_contact_us);
        String string = getString(R.string.quicksetup_common_contact_us_end);
        w0.g(textView, getString(R.string.quicksetup_common_contact_us_problem, string), string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new b());
        DeviceRemoveFeature.Companion aVar = DeviceRemoveFeature.INSTANCE;
        View viewFindViewById = findViewById(R.id.btn_remove);
        String str2 = this.f45526c;
        if (str2 == null) {
            str2 = "";
        }
        aVar.a(this, viewFindViewById, str2).v(this);
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void onSuccess() {
        finish();
    }

    private void mh() {
    }
}
