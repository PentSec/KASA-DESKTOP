package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.widget.OrderTextView;
import com.tplink.iot.widget.plug.g;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApPairingFailedActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f44452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationDrawable f44453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f44454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessInfoParams f44455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f44456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f44457f;

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44461a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f44461a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44461a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44461a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44461a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44461a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void eh() {
        ValueAnimator valueAnimator = this.f44452a;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f44452a.cancel();
            this.f44452a = null;
        }
        g gVar = this.f44454c;
        if (gVar != null) {
            gVar.b();
            this.f44454c = null;
        }
        AnimationDrawable animationDrawable = this.f44453b;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    private void fh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44456e = extras.getString("device_model");
        this.f44455d = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void gh() {
        ImageView imageView = (ImageView) this.f44457f.findViewById(R.id.iv_bulb_reset);
        if (imageView != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
            this.f44452a = duration;
            duration.addListener(new a(imageView));
            this.f44452a.setRepeatCount(-1);
            this.f44452a.setRepeatMode(1);
            this.f44452a.start();
        }
    }

    private void hh() {
        w.d(this.f44457f.findViewById(R.id.tv_reset_hint), getString(R.string.onboarding_reset_hub_hint_V3, 5));
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) this.f44457f.findViewById(R.id.lav_reset);
        if (kasaLottieAnimationView != null) {
            LottieAnimationViewFeature.c(this, kasaLottieAnimationView, "kasa/onboarding/hub/kh100_reset.json");
        }
    }

    private void ih() {
        OrderTextView orderTextView = (OrderTextView) this.f44457f.findViewById(R.id.tv_reset_hint);
        if (orderTextView != null) {
            orderTextView.setContent(getString(jr.b.j(this.f44456e) ? R.string.light_strip_obd_reset_hint_l920 : R.string.light_strip_obd_reset_hint_l900));
        }
        ImageView imageView = (ImageView) this.f44457f.findViewById(R.id.iv_bulb_reset);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f44457f.findViewById(R.id.lottie_light_strip_reset);
        if (jr.b.g(this.f44456e)) {
            if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
                return;
            }
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            this.f44453b = animationDrawable;
            animationDrawable.start();
            return;
        }
        if (!jr.b.j(this.f44456e) || imageView == null || lottieAnimationView == null) {
            return;
        }
        imageView.setVisibility(8);
        LottieAnimationViewFeature.b(this, lottieAnimationView, R.raw.light_strip_marquee_reset);
    }

    private void initView() {
        findViewById(R.id.img_close).setOnClickListener(this);
        TextViewPlus textViewPlus = (TextViewPlus) findViewById(R.id.btn_bottom);
        textViewPlus.setOnClickListener(this);
        textViewPlus.setText(R.string.try_again);
        ViewStub viewStub = (ViewStub) findViewById(R.id.softap_pairing_failed_tips_container);
        viewStub.setLayoutResource(gs.a.b(this.f44456e));
        View viewInflate = viewStub.inflate();
        this.f44457f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.failed_to_connect_one);
        WirelessInfoParams wirelessInfoParams = this.f44455d;
        String ssid = wirelessInfoParams != null ? wirelessInfoParams.getSsid() : null;
        if (ssid == null) {
            ssid = "";
        }
        String string = getString(R.string.quicksetup_connected_network_and_tablet, ssid);
        if (viewFindViewById instanceof PointTextView) {
            w0.e((PointTextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_main_blue));
        } else if (viewFindViewById instanceof TextView) {
            w0.d((TextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_main_blue));
        }
        View viewFindViewById2 = this.f44457f.findViewById(R.id.tv_order_bulb_reset_tips2);
        if (viewFindViewById2 instanceof OrderTextView) {
            ((OrderTextView) viewFindViewById2).setContent(getString(R.string.qs_bulb_pair_failed_tips2_v2, 4));
        }
        ns.b.c(this, (TextView) findViewById(R.id.tv_contact_us));
        kh();
    }

    private void jh() {
        if (TextUtils.isEmpty(this.f44456e)) {
            return;
        }
        View viewFindViewById = this.f44457f.findViewById(R.id.tv_led_1);
        View viewFindViewById2 = this.f44457f.findViewById(R.id.tv_led_2);
        View viewFindViewById3 = this.f44457f.findViewById(R.id.tv_led_3);
        if (this.f44456e.startsWith("P115")) {
            w.d(viewFindViewById, getString(R.string.plug_pairing_failed_led_blue_or_pink));
            w.d(viewFindViewById2, getString(R.string.plug_pairing_failed_led_blinks_pink));
            w.d(viewFindViewById3, getString(R.string.plug_troubleshooting_led_blink_three_colors_p115));
        }
    }

    private void kh() {
        int i11 = b.f44461a[ix.b.l(this.f44456e).ordinal()];
        if (i11 == 1) {
            if (jr.b.i(this.f44456e)) {
                ih();
                return;
            } else {
                gh();
                return;
            }
        }
        if (i11 == 2 || i11 == 3) {
            jh();
        } else if (i11 == 4 || i11 == 5) {
            hh();
        }
    }

    public static void lh(Activity activity, WirelessInfoParams wirelessInfoParams, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) KasaSoftApPairingFailedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        bundle.putSerializable("ap_ssid", wirelessInfoParams);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    private void mh() {
        ix.a.h(this, ix.b.l(this.f44456e).getDeviceType(), this.f44456e, "PairingFailedPage");
    }

    private void nh() {
        setResult(-1);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        mh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            nh();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            mh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_softap_pairing_failed);
        fh();
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        eh();
        super.onDestroy();
    }

    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f44458a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f44459b;

        a(ImageView imageView) {
            this.f44459b = imageView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            boolean z11 = !this.f44458a;
            this.f44458a = z11;
            this.f44459b.setImageResource(z11 ? R.mipmap.bulb_configuration_on : R.mipmap.bulb_configuration_off);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
