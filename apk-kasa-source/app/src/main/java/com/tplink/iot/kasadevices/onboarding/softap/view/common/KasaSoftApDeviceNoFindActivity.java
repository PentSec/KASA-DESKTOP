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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libutility.enumerate.EnumDeviceType;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApDeviceNoFindActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f44405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationDrawable f44406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f44408d;

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44412a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f44412a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44412a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44412a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44412a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44412a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void fh() {
        ValueAnimator valueAnimator = this.f44405a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f44405a.removeAllListeners();
            this.f44405a = null;
        }
        AnimationDrawable animationDrawable = this.f44406b;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    private void gh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44407c = extras.getString("device_model");
    }

    private void hh() {
        ImageView imageView = (ImageView) this.f44408d.findViewById(R.id.iv_bulb_reset);
        if (imageView != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
            this.f44405a = duration;
            duration.addListener(new a(imageView));
            this.f44405a.setRepeatCount(-1);
            this.f44405a.setRepeatMode(1);
            this.f44405a.start();
        }
    }

    private void ih() {
        w.d(this.f44408d.findViewById(R.id.tv_reset_hint), getString(R.string.onboarding_reset_hub_hint_V3, 5));
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) this.f44408d.findViewById(R.id.lav_reset);
        if (kasaLottieAnimationView != null) {
            LottieAnimationViewFeature.c(this, kasaLottieAnimationView, "kasa/onboarding/hub/kh100_reset.json");
        }
    }

    private void initView() {
        ns.b.c(this, (TextView) findViewById(R.id.tv_contact_us));
        TextViewPlus textViewPlus = (TextViewPlus) findViewById(R.id.btn_bottom);
        textViewPlus.setText(getString(R.string.try_again));
        textViewPlus.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ViewStub viewStub = (ViewStub) findViewById(R.id.softap_no_find_tips_container);
        viewStub.setLayoutResource(gs.a.a(this.f44407c));
        View viewInflate = viewStub.inflate();
        this.f44408d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.tv_device_network_content);
        if (viewFindViewById != null) {
            String strY = ix.b.y(this.f44407c);
            String string = getString(R.string.qs_connect_device_network_content_check, strY);
            if (viewFindViewById instanceof TextView) {
                w0.d((TextView) viewFindViewById, string, strY, ContextCompat.getColor(this, R.color.common_iot_main_blue));
            } else if (viewFindViewById instanceof PointTextView) {
                w0.e((PointTextView) viewFindViewById, string, strY, ContextCompat.getColor(this, R.color.common_iot_main_blue));
            }
        }
        View viewFindViewById2 = this.f44408d.findViewById(R.id.tv_order_bulb_reset_tips2);
        if (viewFindViewById2 instanceof OrderTextView) {
            ((OrderTextView) viewFindViewById2).setContent(getString(R.string.qs_bulb_pair_failed_tips2_v2, 4));
        }
        lh();
    }

    private void jh() {
        OrderTextView orderTextView = (OrderTextView) this.f44408d.findViewById(R.id.tv_reset_hint);
        if (orderTextView != null) {
            orderTextView.setContent(getString(jr.b.j(this.f44407c) ? R.string.light_strip_obd_reset_hint_l920 : R.string.light_strip_obd_reset_hint_l900));
        }
        ImageView imageView = (ImageView) this.f44408d.findViewById(R.id.iv_bulb_reset);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f44408d.findViewById(R.id.lottie_light_strip_reset);
        if (jr.b.g(this.f44407c)) {
            if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
                return;
            }
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            this.f44406b = animationDrawable;
            animationDrawable.start();
            return;
        }
        if (!jr.b.j(this.f44407c) || imageView == null || lottieAnimationView == null) {
            return;
        }
        imageView.setVisibility(8);
        LottieAnimationViewFeature.b(this, lottieAnimationView, R.raw.light_strip_marquee_reset);
    }

    private void kh() {
        if (TextUtils.isEmpty(this.f44407c)) {
            return;
        }
        PointTextView pointTextView = (PointTextView) findViewById(R.id.tv_ffs_hint);
        int iF = com.tplink.iot.view.quicksetup.base.c.F(this.f44407c);
        String string = getString(R.string.ffs_set_it_up_again);
        w0.j(pointTextView.getContentTextView(), getString(R.string.ffs_check_led_status_or_troubleshooting, getString(iF), string), string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f44512a.mh();
            }
        });
        w.d(this.f44408d.findViewById(R.id.tv_reset_hint), com.tplink.iot.view.quicksetup.base.c.h1(this, this.f44407c));
    }

    private void lh() {
        int i11 = b.f44412a[ix.b.l(this.f44407c).ordinal()];
        if (i11 == 1) {
            if (jr.b.i(this.f44407c)) {
                jh();
                return;
            } else {
                hh();
                return;
            }
        }
        if (i11 == 2 || i11 == 3) {
            kh();
        } else if (i11 == 4 || i11 == 5) {
            ih();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh() {
        com.tplink.iot.view.quicksetup.base.d.p(this, this.f44407c);
    }

    public static void nh(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) KasaSoftApDeviceNoFindActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    private void oh() {
        fh();
        ix.a.h(this, ix.b.l(this.f44407c).getDeviceType(), this.f44407c, "NotFindDevicePage");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        oh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            setResult(-1);
            finish();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            oh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_softap_device_no_find);
        gh();
        initView();
    }

    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f44409a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f44410b;

        a(ImageView imageView) {
            this.f44410b = imageView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            boolean z11 = !this.f44409a;
            this.f44409a = z11;
            this.f44410b.setImageResource(z11 ? R.mipmap.bulb_configuration_on : R.mipmap.bulb_configuration_off);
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
