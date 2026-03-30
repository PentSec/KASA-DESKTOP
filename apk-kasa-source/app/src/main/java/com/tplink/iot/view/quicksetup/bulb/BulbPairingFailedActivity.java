package com.tplink.iot.view.quicksetup.bulb;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.devicecommon.feature.AnimationDrawableImageViewFeature;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.widget.OrderTextView;
import com.tplink.iot.widget.plug.g;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes5.dex */
public class BulbPairingFailedActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f55869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationDrawable f55870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f55871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessInfoParams f55872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f55873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f55875g;

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55879a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f55879a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55879a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void eh() {
        ValueAnimator valueAnimator = this.f55869a;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55869a.cancel();
            this.f55869a = null;
        }
        g gVar = this.f55871c;
        if (gVar != null) {
            gVar.b();
            this.f55871c = null;
        }
        AnimationDrawable animationDrawable = this.f55870b;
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
        this.f55873e = extras.getString("device_model");
        this.f55874f = extras.getString("device_type");
        this.f55872d = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void gh() {
        ImageView imageView = (ImageView) this.f55875g.findViewById(R.id.iv_bulb_reset);
        if (imageView != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
            this.f55869a = duration;
            duration.addListener(new a(imageView));
            this.f55869a.setRepeatCount(-1);
            this.f55869a.setRepeatMode(1);
            this.f55869a.start();
        }
    }

    private void hh() {
        w.d(this.f55875g.findViewById(R.id.tv_reset_hint), getString(R.string.onboarding_reset_hub_hint_V3, 5));
        ImageView imageView = (ImageView) this.f55875g.findViewById(R.id.iv_reset);
        if (imageView != null) {
            AnimationDrawableImageViewFeature.a(this, imageView);
        }
    }

    private void ih() {
        OrderTextView orderTextView = (OrderTextView) this.f55875g.findViewById(R.id.tv_reset_hint);
        if (orderTextView != null) {
            orderTextView.setContent(getString(jr.b.j(this.f55873e) ? R.string.light_strip_obd_reset_hint_l920 : R.string.light_strip_obd_reset_hint_l900));
        }
        ImageView imageView = (ImageView) this.f55875g.findViewById(R.id.iv_bulb_reset);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f55875g.findViewById(R.id.lottie_light_strip_reset);
        if (jr.b.g(this.f55873e)) {
            if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
                return;
            }
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            this.f55870b = animationDrawable;
            animationDrawable.start();
            return;
        }
        if (!jr.b.j(this.f55873e) || imageView == null || lottieAnimationView == null) {
            return;
        }
        imageView.setVisibility(8);
        LottieAnimationViewFeature.b(this, lottieAnimationView, R.raw.light_strip_marquee_reset);
    }

    private void initView() {
        findViewById(R.id.img_close).setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setOnClickListener(this);
        button.setText(R.string.try_again);
        ViewStub viewStub = (ViewStub) findViewById(R.id.softap_pairing_failed_tips_container);
        viewStub.setLayoutResource(ix.b.u(this.f55874f, this.f55873e));
        View viewInflate = viewStub.inflate();
        this.f55875g = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.failed_to_connect_one);
        WirelessInfoParams wirelessInfoParams = this.f55872d;
        String ssid = wirelessInfoParams != null ? wirelessInfoParams.getSsid() : null;
        if (ssid == null) {
            ssid = "";
        }
        String string = getString(R.string.quicksetup_connected_network_and_tablet, ssid);
        if (viewFindViewById instanceof PointTextView) {
            w0.e((PointTextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_purple));
        } else if (viewFindViewById instanceof TextView) {
            w0.d((TextView) viewFindViewById, string, ssid, ContextCompat.getColor(this, R.color.common_iot_purple));
        }
        View viewFindViewById2 = this.f55875g.findViewById(R.id.tv_order_bulb_reset_tips2);
        if (viewFindViewById2 instanceof OrderTextView) {
            ((OrderTextView) viewFindViewById2).setContent(getString(R.string.qs_bulb_pair_failed_tips2_v2, 4));
        }
        j.n0(this, (TextView) findViewById(R.id.tv_contact_us), this.f55873e);
        kh();
    }

    private void jh() {
        if (TextUtils.isEmpty(this.f55873e)) {
            return;
        }
        View viewFindViewById = this.f55875g.findViewById(R.id.tv_led_1);
        View viewFindViewById2 = this.f55875g.findViewById(R.id.tv_led_2);
        View viewFindViewById3 = this.f55875g.findViewById(R.id.tv_led_3);
        if (this.f55873e.startsWith("P115")) {
            w.d(viewFindViewById, getString(R.string.plug_pairing_failed_led_blue_or_pink));
            w.d(viewFindViewById2, getString(R.string.plug_pairing_failed_led_blinks_pink));
            w.d(viewFindViewById3, getString(R.string.plug_troubleshooting_led_blink_three_colors_p115));
        }
    }

    private void kh() {
        switch (b.f55879a[ix.b.l(this.f55873e).ordinal()]) {
            case 1:
                if (!jr.b.i(this.f55873e)) {
                    gh();
                } else {
                    ih();
                }
                break;
            case 2:
            case 3:
                jh();
                break;
            case 4:
            case 5:
                hh();
                break;
            case 6:
            case 7:
                lh();
                break;
        }
    }

    private void lh() {
        l.q(this, this.f55875g.findViewById(R.id.tv_reset_hint));
        ImageView imageView = (ImageView) this.f55875g.findViewById(R.id.iv_reset);
        if (imageView != null) {
            imageView.setImageResource(l.i(this.f55873e));
        }
    }

    public static void mh(Activity activity, WirelessInfoParams wirelessInfoParams, String str, String str2, int i11) {
        Intent intent = new Intent(activity, (Class<?>) BulbPairingFailedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_type", str);
        bundle.putString("device_model", str2);
        bundle.putSerializable("ap_ssid", wirelessInfoParams);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    private void nh() {
        ix.a.h(this, ix.b.l(this.f55873e).getDeviceType(), this.f55873e, "PairingFailedPage");
    }

    private void oh() {
        setResult(-1);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        nh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            oh();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            nh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_softap_bulb_pairing_failed);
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
        private boolean f55876a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f55877b;

        a(ImageView imageView) {
            this.f55877b = imageView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            boolean z11 = !this.f55876a;
            this.f55876a = z11;
            this.f55877b.setImageResource(z11 ? R.mipmap.bulb_configuration_on : R.mipmap.bulb_configuration_off);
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
