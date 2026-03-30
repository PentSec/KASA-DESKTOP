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
import com.tplink.iot.view.quicksetup.base.c;
import com.tplink.iot.view.quicksetup.base.d;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.widget.OrderTextView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libutility.enumerate.EnumDeviceType;
import uo.s;

/* JADX INFO: loaded from: classes5.dex */
public class BulbNoFindActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f55861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnimationDrawable f55862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f55864d;

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55868a;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            f55868a = iArr;
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_HUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55868a[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void fh() {
        ValueAnimator valueAnimator = this.f55861a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f55861a.removeAllListeners();
            this.f55861a = null;
        }
        AnimationDrawable animationDrawable = this.f55862b;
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
        this.f55863c = extras.getString("device_model");
    }

    private void hh() {
        ImageView imageView = (ImageView) this.f55864d.findViewById(R.id.iv_bulb_reset);
        if (imageView != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
            this.f55861a = duration;
            duration.addListener(new a(imageView));
            this.f55861a.setRepeatCount(-1);
            this.f55861a.setRepeatMode(1);
            this.f55861a.start();
        }
    }

    private void ih() {
        w.d(this.f55864d.findViewById(R.id.tv_reset_hint), getString(R.string.onboarding_reset_hub_hint_V3, 5));
        ImageView imageView = (ImageView) this.f55864d.findViewById(R.id.iv_reset);
        if (imageView != null) {
            AnimationDrawableImageViewFeature.a(this, imageView);
        }
    }

    private void initView() {
        j.n0(this, (TextView) findViewById(R.id.tv_contact_us), this.f55863c);
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setText(getString(R.string.try_again));
        button.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ViewStub viewStub = (ViewStub) findViewById(R.id.softap_no_find_tips_container);
        viewStub.setLayoutResource(ix.b.t(this.f55863c));
        View viewInflate = viewStub.inflate();
        this.f55864d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.tv_device_network_content);
        if (viewFindViewById != null) {
            String strY = ix.b.y(this.f55863c);
            String string = getString(R.string.qs_connect_device_network_content_double_check_tip, strY);
            if (viewFindViewById instanceof TextView) {
                w0.d((TextView) viewFindViewById, string, strY, ContextCompat.getColor(this, R.color.common_iot_purple));
            } else if (viewFindViewById instanceof PointTextView) {
                w0.e((PointTextView) viewFindViewById, string, strY, ContextCompat.getColor(this, R.color.common_iot_purple));
            }
        }
        View viewFindViewById2 = this.f55864d.findViewById(R.id.tv_order_bulb_reset_tips2);
        if (viewFindViewById2 instanceof OrderTextView) {
            ((OrderTextView) viewFindViewById2).setContent(getString(R.string.qs_bulb_pair_failed_tips2_v2, 4));
        }
        lh();
    }

    private void jh() {
        OrderTextView orderTextView = (OrderTextView) this.f55864d.findViewById(R.id.tv_reset_hint);
        if (orderTextView != null) {
            orderTextView.setContent(getString(jr.b.j(this.f55863c) ? R.string.light_strip_obd_reset_hint_l920 : R.string.light_strip_obd_reset_hint_l900));
        }
        ImageView imageView = (ImageView) this.f55864d.findViewById(R.id.iv_bulb_reset);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f55864d.findViewById(R.id.lottie_light_strip_reset);
        if (jr.b.g(this.f55863c)) {
            if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
                return;
            }
            AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
            this.f55862b = animationDrawable;
            animationDrawable.start();
            return;
        }
        if (!jr.b.j(this.f55863c) || imageView == null || lottieAnimationView == null) {
            return;
        }
        imageView.setVisibility(8);
        LottieAnimationViewFeature.b(this, lottieAnimationView, R.raw.light_strip_marquee_reset);
    }

    private void kh() {
        if (TextUtils.isEmpty(this.f55863c)) {
            return;
        }
        PointTextView pointTextView = (PointTextView) findViewById(R.id.tv_ffs_hint);
        int iF = c.F(this.f55863c);
        String string = getString(R.string.ffs_set_it_up_again);
        w0.j(pointTextView.getContentTextView(), getString(R.string.ffs_check_led_status_or_troubleshooting, getString(iF), string), string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: hx.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f77634a.nh();
            }
        });
        w.d(this.f55864d.findViewById(R.id.tv_reset_hint), c.h1(this, this.f55863c));
    }

    private void lh() {
        switch (b.f55868a[ix.b.l(this.f55863c).ordinal()]) {
            case 1:
                if (!jr.b.i(this.f55863c)) {
                    hh();
                } else {
                    jh();
                }
                break;
            case 2:
            case 3:
                kh();
                break;
            case 4:
            case 5:
                ih();
                break;
            case 6:
            case 7:
                mh();
                break;
        }
    }

    private void mh() {
        l.q(this, this.f55864d.findViewById(R.id.tv_reset_hint));
        ImageView imageView = (ImageView) this.f55864d.findViewById(R.id.iv_reset);
        if (imageView != null) {
            imageView.setImageResource(l.i(this.f55863c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nh() {
        d.p(this, this.f55863c);
    }

    public static void oh(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) BulbNoFindActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, i11);
    }

    private void ph() {
        fh();
        ix.a.h(this, ix.b.l(this.f55863c).getDeviceType(), this.f55863c, "NotFindDevicePage");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ph();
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
            ph();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_bulb_no_find);
        gh();
        initView();
        s.Q(this.f55863c);
    }

    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f55865a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f55866b;

        a(ImageView imageView) {
            this.f55866b = imageView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            boolean z11 = !this.f55865a;
            this.f55865a = z11;
            this.f55866b.setImageResource(z11 ? R.mipmap.bulb_configuration_on : R.mipmap.bulb_configuration_off);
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
