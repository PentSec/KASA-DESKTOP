package com.tplink.iot.kasahome;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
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
import com.tplink.iot.view.feedback.DeviceTypeListActivity;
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
import sx.a;
import sx.c;
import sx.d;
import sx.h;
import sx.k;

/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/home/DeviceOfflineTroubleshootingKasaStyleActivity")
public class KasaDeviceOfflineTroubleshootingActivity extends BaseActivity implements DeviceRemoveFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f45537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f45538e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaDeviceOfflineTroubleshootingActivity.this.finish();
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            if (m.i()) {
                FeedbackActivity.Hh(KasaDeviceOfflineTroubleshootingActivity.this, true);
            } else {
                KasaDeviceOfflineTroubleshootingActivity.this.gotoActivity(DeviceTypeListActivity.class);
            }
        }
    }

    class c implements w0.i {
        c() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            KasaDeviceOfflineTroubleshootingActivity.this.sh();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45542a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f45542a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_SENSOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_ENERGY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45542a[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f45542a[EnumDeviceType.KASA_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private void Ah() {
        w0.o((TextView) this.f45537d.findViewById(R.id.tv_replace_battery), getString(R.string.how_to_replace_battery_with_question_mark), ContextCompat.getColor(this, g1.a()), new w0.i() { // from class: vs.j
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91750a.vh();
            }
        });
    }

    private void ih(String str) {
        switch (d.f45542a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
                oh();
                break;
            case 2:
                jh();
                break;
            case 3:
                kh();
                break;
            case 4:
            case 5:
                mh();
                break;
            case 6:
                ph();
                break;
            case 7:
            case 8:
                qh();
                break;
            case 9:
            case 10:
                lh();
                break;
            case 11:
                nh();
                break;
        }
    }

    private void jh() {
        if (jr.b.i(this.f45534a)) {
            w.d(this.f45537d.findViewById(R.id.tv_tip3), getString(R.string.offline_troubleshooting_turn_off_device_and_on));
        }
    }

    private void kh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f45537d.findViewById(R.id.tv_camera_led_blink_slowly);
        if (ledBlinkTitleView != null) {
            ledBlinkTitleView.setTitleText(vv.c.n(DeviceModel.fromValue(this.f45534a), this.f45535b));
            ledBlinkTitleView.setDynamicLedColor(getResources().getColor(vv.c.o(DeviceModel.fromValue(this.f45534a), this.f45535b)));
        }
        LedBlinkTitleView ledBlinkTitleView2 = (LedBlinkTitleView) this.f45537d.findViewById(R.id.tv_camera_led_solid);
        if (ledBlinkTitleView2 != null) {
            int iP = vv.c.p(DeviceModel.fromValue(this.f45534a), this.f45535b);
            ledBlinkTitleView2.setTitleText(iP);
            ledBlinkTitleView2.setStaticLedColor(getResources().getColor(R.color.led_green));
            if (R.string.offline_troubleshooting_led_green_or_amber == iP) {
                ledBlinkTitleView2.d(Integer.valueOf(getResources().getColor(R.color.led_orange)), null, 0);
            }
        }
    }

    private void lh() {
        if ("E100".equals(this.f45534a) || DeviceRegistry.Energy.KE100.equals(this.f45534a)) {
            w.d(this.f45537d.findViewById(R.id.tv_reset_hint), getString(R.string.trv_offline_reset_hint));
        } else if (DeviceRegistry.Energy.KE110.equals(this.f45534a)) {
            View viewFindViewById = this.f45537d.findViewById(R.id.tv_reset_hint);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                w.d(viewFindViewById, getString(R.string.ke110_ob_no_blinking_tip3_content));
            }
            w.d(findViewById(R.id.text_bullet_one_text), getString(R.string.ke110_offline_troubleshooting_hint_1));
            w.d(findViewById(R.id.text_bullet_two_text), ys.d.a(getString(R.string.ke110_offline_troubleshooting_hint_2)));
        }
        Ah();
        zh();
    }

    private void nh() {
        View viewFindViewById = this.f45537d.findViewById(R.id.ll_kasa_camera_hub_sub);
        View viewFindViewById2 = this.f45537d.findViewById(R.id.ll_kasa_camera);
        viewFindViewById.setVisibility(0);
        viewFindViewById2.setVisibility(8);
        BaseALIoTDevice baseALIoTDeviceW0 = !TextUtils.a(this.f45536c) ? TPIoTClientManager.W0(this.f45536c) : null;
        if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && x10.a.f(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
            viewFindViewById.setVisibility(8);
            viewFindViewById2.setVisibility(0);
        }
    }

    private void oh() {
        LedBlinkTitleView ledBlinkTitleView = (LedBlinkTitleView) this.f45537d.findViewById(R.id.ts_plug_led_1);
        LedBlinkTitleView ledBlinkTitleView2 = (LedBlinkTitleView) this.f45537d.findViewById(R.id.ts_plug_led_2);
        LedBlinkTitleView ledBlinkTitleView3 = (LedBlinkTitleView) this.f45537d.findViewById(R.id.tv_plug_led_blink_quickly);
        String strH = r.h(this.f45534a);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f45536c);
        String specs = baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getSpecs() : null;
        if ("P110".equals(strH) || DeviceRegistry.SmartPlug.KP125M.equals(strH) || DeviceRegistry.SmartPlug.EP25.equals(strH)) {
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
        View viewFindViewById = this.f45537d.findViewById(R.id.tv_led_blink_quickly_tip);
        if (ledBlinkTitleView3 != null) {
            ledBlinkTitleView3.setTitleText(R.string.offline_troubleshooting_led_blink_blue_quickly);
            ledBlinkTitleView3.setDynamicLedColor(getResources().getColor(R.color.led_blue_p115));
        }
        w.d(viewFindViewById, getString(R.string.offline_troubleshooting_led_blink_blue_tip));
    }

    private void ph() {
        TextView textView = (TextView) this.f45537d.findViewById(R.id.tv_reset_hint);
        LinearLayout linearLayout = (LinearLayout) this.f45537d.findViewById(R.id.ll_button_reset);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f45536c);
        PointTextView pointTextView = (PointTextView) findViewById(R.id.tv_restart_device_tip);
        TextView textView2 = (TextView) findViewById(R.id.tv_reset_title_hint);
        pointTextView.setContent(ys.d.a(getString(R.string.cloud_connect_error_restart_device)));
        textView2.setText(ys.d.a(getString(R.string.offline_troubleshooting_if_problem_persists_then_reset_device)));
        if (a0.w(baseALIoTDeviceW0)) {
            w.d(textView, ys.d.a(d.a.f89465a.n()));
        } else if (a0.u(baseALIoTDeviceW0)) {
            w.d(textView, c.a.f89464a.n());
        } else if (a0.s(baseALIoTDeviceW0)) {
            w.d(this.f45537d.findViewById(R.id.tv_tip3), getString(R.string.switch_offline_trigger_device_by_single_tap));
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
        } else if (rr.a.e(baseALIoTDeviceW0)) {
            if (rr.a.d(baseALIoTDeviceW0)) {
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
                w.d(this.f45537d.findViewById(R.id.tv_tip3), ys.d.a(getString(R.string.ths_offline_troubleshooting_tip)));
            } else {
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(getString(R.string.t315_reset, 5));
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                w.d(findViewById(R.id.tv_tip0), getString(R.string.switch_check_battery_charged));
                w.d(findViewById(R.id.tv_tip3), ys.d.a(getString(R.string.ths_offline_troubleshooting_tip)));
            }
        } else if (a0.A(baseALIoTDeviceW0)) {
            if (textView != null) {
                textView.setText(getString(R.string.subg_qs_reset_t300, 5));
            }
            w.d(findViewById(R.id.tv_tip0), getString(R.string.switch_check_battery_charged));
            PointTextView pointTextView2 = (PointTextView) findViewById(R.id.tv_tip1);
            pointTextView2.setVisibility(0);
            pointTextView2.setContent(getString(R.string.switch_offline_make_sure_battery_insert_correctly));
            w.d(findViewById(R.id.tv_tip3), ys.d.a(getString(R.string.troubleshooting_press_button_check_hub_make_a_voice_prompt)));
        }
        Ah();
        zh();
        yh();
    }

    private void qh() {
        w.d(this.f45537d.findViewById(R.id.tv_reset_hint), h.c(this.f45534a).n());
        Ah();
        zh();
        yh();
    }

    @LayoutRes
    private int rh(String str) {
        switch (d.f45542a[EnumDeviceType.fromType(str).ordinal()]) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
            case 5:
                break;
            case 6:
                break;
            case 7:
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            default:
                finish();
                break;
        }
        return R.layout.layout_device_offline_troubleshooting_bulb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        ns.a.a(this, r.h(this.f45534a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th() {
        com.tplink.iot.devicecommon.utils.d.a(TPIoTClientManager.W0(this.f45536c), getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh() {
        FirmwareErrorStatusUtils.f(TPIoTClientManager.W0(this.f45536c), getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f45538e) > 500) {
            this.f45538e = jCurrentTimeMillis;
            DeviceLowBatteryUtils.a(TPIoTClientManager.W0(this.f45536c), getSupportFragmentManager());
        }
    }

    public static void wh(Activity activity, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(activity, (Class<?>) KasaDeviceOfflineTroubleshootingActivity.class);
        intent.putExtra("device_type", str);
        intent.putExtra("device_model", str2);
        intent.putExtra("device_hw_ver", str3);
        intent.putExtra("device_id_md5", str4);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.push_in_from_bottom, R.anim.anim_fake_out);
    }

    private void xh(TextView textView) {
        String string = getString(R.string.reconnect_tip_content);
        w0.g(textView, getString(R.string.reconnect_tip, string), string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new c());
    }

    private void yh() {
        TextView textView = (TextView) this.f45537d.findViewById(R.id.tv_how_to_reset);
        String string = getString(R.string.how_to_reset_with_question_mark);
        w0.i(this, textView, string, string, true, new w0.i() { // from class: vs.h
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91744a.th();
            }
        });
    }

    private void zh() {
        w0.o((TextView) this.f45537d.findViewById(R.id.tv_restart_device), getString(R.string.how_to_restart_with_question_mark), ContextCompat.getColor(this, g1.a()), new w0.i() { // from class: vs.i
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91747a.uh();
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
        setContentView(R.layout.activity_device_offline_troubleshooting_kasa_style);
        findViewById(R.id.img_close).setOnClickListener(new a());
        String stringExtra = getIntent().getStringExtra("device_type");
        this.f45534a = getIntent().getStringExtra("device_model");
        this.f45535b = getIntent().getStringExtra("device_hw_ver");
        String stringExtra2 = getIntent().getStringExtra("device_id_md5");
        this.f45536c = stringExtra2;
        if (stringExtra2 == null) {
            this.f45536c = getIntent().getStringExtra("troubleshooting_device_id_md5");
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.offline_troubleshooting_container);
        viewStub.setLayoutResource(rh(stringExtra));
        this.f45537d = viewStub.inflate();
        ih(stringExtra);
        xh((TextView) this.f45537d.findViewById(R.id.tv_reconnect));
        TextView textView = (TextView) findViewById(R.id.tv_contact_us);
        String string = getString(R.string.quicksetup_common_contact_us_end);
        w0.g(textView, getString(R.string.quicksetup_common_contact_us_problem, string), string, ContextCompat.getColor(this, R.color.common_iot_main_blue), new b());
        DeviceRemoveFeature.Companion aVar = DeviceRemoveFeature.INSTANCE;
        View viewFindViewById = findViewById(R.id.btn_remove);
        String str = this.f45536c;
        if (str == null) {
            str = "";
        }
        aVar.a(this, viewFindViewById, str).v(this);
    }

    @Override // com.tplink.iot.devicecommon.feature.DeviceRemoveFeature.b
    public void onSuccess() {
        finish();
    }

    private void mh() {
    }
}
