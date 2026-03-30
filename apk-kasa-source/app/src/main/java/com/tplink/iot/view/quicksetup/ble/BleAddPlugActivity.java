package com.tplink.iot.view.quicksetup.ble;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.ble.d;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.ble.BleAddPlugActivity;
import com.tplink.iot.view.quicksetup.ble.kasa.BleConnectPlugKasaActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes5.dex */
public class BleAddPlugActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPMaterialDialogV2 f55594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f55595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f55596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f55597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f55598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55600g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ValueAnimator f55601i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f55602k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPMaterialDialogV2 f55603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55604p;

    class a extends com.tplink.iot.view.quicksetup.base.b {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            BleAddPlugActivity.this.kh();
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            BleAddPlugActivity.this.vh();
        }
    }

    class c implements w0.i {
        c() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            BleAddPlugActivity.this.vh();
        }
    }

    private void hh() {
        if (this.f55600g) {
            finish();
        } else {
            uh();
        }
    }

    private void ih() {
        ValueAnimator valueAnimator = this.f55601i;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55601i.cancel();
            this.f55601i = null;
        }
        ImageView imageView = this.f55597d;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) this.f55597d.getDrawable()).stop();
    }

    private void jh() {
        ValueAnimator valueAnimator = this.f55602k;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55602k.cancel();
            this.f55602k = null;
        }
        ImageView imageView = this.f55598e;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) this.f55598e.getDrawable()).stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        if (!d.f(this)) {
            startActivityForResult(new Intent(this, (Class<?>) BleAllowActivity.class), 501);
            return;
        }
        if (!z70.b.d()) {
            if (d.b(this)) {
                nh();
                return;
            } else {
                startActivityForResult(new Intent(this, (Class<?>) LocationAllowActivity.class), 500);
                return;
            }
        }
        if (r10.d.H0().c("has_refused_location_permission", false)) {
            nh();
        } else if (d.c(this) && d.h(this)) {
            nh();
        } else {
            startActivityForResult(new Intent(this, (Class<?>) LocationAllowActivity.class), 500);
        }
    }

    private void lh() {
        if (com.tplink.iot.view.quicksetup.base.c.N1(this.f55599f)) {
            View viewFindViewById = findViewById(R.id.ll_common_trouble_shooting);
            TextView textView = (TextView) findViewById(R.id.tv_custom_trouble_shooting);
            if (viewFindViewById == null || textView == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
            textView.setText(getString(R.string.quicksetup_first_introduce_p400_not_blinking, 5));
            textView.setVisibility(0);
        }
    }

    private void mh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55599f = extras.getString("device_model");
    }

    private void nh() {
        if (m.i()) {
            BleConnectPlugKasaActivity.Ih(this, this.f55599f, this.f55604p);
        } else {
            BleConnectPlugActivity.hi(this, this.f55599f, this.f55604p);
        }
    }

    private void oh() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        this.f55595b = findViewById(R.id.layout_first);
        this.f55596c = findViewById(R.id.layout_second);
        w.d(findViewById(R.id.tv_power_up_hint), getString(com.tplink.iot.view.quicksetup.base.c.f1(this.f55599f)));
        Button button = (Button) findViewById(R.id.btn_bottom);
        button.setOnClickListener(new a());
        button.setText(com.tplink.iot.view.quicksetup.base.c.d1(this.f55599f));
        TextView textView = (TextView) findViewById(R.id.tv_first_page_note);
        if (textView != null) {
            if (com.tplink.iot.view.quicksetup.base.c.N1(this.f55599f)) {
                textView.setText(R.string.quicksetup_make_sure_good_signals);
                textView.setVisibility(0);
            } else if (com.tplink.iot.view.quicksetup.base.c.M1(this.f55599f) || com.tplink.iot.view.quicksetup.base.c.G1(this.f55599f)) {
                textView.setText(R.string.quicksetup_keep_phone_close_device);
                textView.setVisibility(0);
            }
        }
        ViewStub viewStub = (ViewStub) findViewById(R.id.view_stub_introduce_ble);
        viewStub.setLayoutResource(com.tplink.iot.view.quicksetup.base.c.O1(this.f55599f) ? R.layout.layout_onboarding_introduce_second_ble : R.layout.layout_onboarding_introduce_second_ble_no_ffs);
        View viewInflate = viewStub.inflate();
        this.f55596c = viewInflate;
        w.d(viewInflate.findViewById(R.id.tv_reset_title1), com.tplink.iot.view.quicksetup.base.c.i1(this.f55599f));
        w.d(this.f55596c.findViewById(R.id.tv_reset_hint1), com.tplink.iot.view.quicksetup.base.c.g1(this.f55599f));
        w.d(this.f55596c.findViewById(R.id.tv_reset_title2), getString(com.tplink.iot.view.quicksetup.base.c.j1(this.f55599f)));
        w.d(this.f55596c.findViewById(R.id.tv_reset_hint2), com.tplink.iot.view.quicksetup.base.c.h1(this, this.f55599f));
        ((ImageView) findViewById(R.id.img_first)).setImageResource(com.tplink.iot.view.quicksetup.base.c.s0(this.f55599f));
        ((ImageView) this.f55596c.findViewById(R.id.img_second)).setImageResource(com.tplink.iot.view.quicksetup.base.c.Q0(this.f55599f));
        this.f55597d = (ImageView) findViewById(R.id.img_led_first);
        this.f55598e = (ImageView) this.f55596c.findViewById(R.id.img_led_second);
        TextView textView2 = (TextView) findViewById(R.id.tv_bottom_tip);
        int iE1 = com.tplink.iot.view.quicksetup.base.c.e1(this.f55599f);
        if (m.i()) {
            w0.o(textView2, getString(iE1), ContextCompat.getColor(this, R.color.common_iot_main_blue), new b());
        } else {
            w0.o(textView2, getString(iE1), ContextCompat.getColor(this, R.color.common_iot_purple), new c());
        }
        uh();
        if (j.a0(this)) {
            wh();
        }
        th();
    }

    private void ph() {
        xh(this.f55597d, this.f55601i, new int[]{com.tplink.iot.view.quicksetup.base.c.A0(this.f55599f), com.tplink.iot.view.quicksetup.base.c.n0(this.f55599f)}, 1000);
    }

    private void qh() {
        xh(this.f55598e, this.f55602k, new int[]{com.tplink.iot.view.quicksetup.base.c.R0(this.f55599f), com.tplink.iot.view.quicksetup.base.c.O0(this.f55599f)}, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void rh(ImageView imageView, ValueAnimator valueAnimator) {
        imageView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void sh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) BleAddPlugActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void th() {
        w.f(this.f55596c.findViewById(R.id.ll_ob_type), j.c0(this.f55599f));
        w.f(this.f55596c.findViewById(R.id.image_version_tips), true);
        w.d(this.f55596c.findViewById(R.id.tv_ob_type), getString(R.string.ob_opt_select_correct_mode));
        w.d(this.f55596c.findViewById(R.id.tv_choose_version_tips), getString(R.string.ob_opt_select_correct_mode_tips));
        w.a(this.f55596c.findViewById(R.id.image_version_tips), R.drawable.ic_kasa_ob_opt_find_bluetooth_transparent);
        View viewFindViewById = this.f55596c.findViewById(R.id.tv_action_switch_ob_version);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        if (com.tplink.iot.view.quicksetup.base.c.O1(this.f55599f)) {
            return;
        }
        float dimensionPixelSize = getResources().getDimensionPixelSize(2131165701);
        w.e(this.f55596c.findViewById(R.id.tv_ob_type), dimensionPixelSize);
        w.e(this.f55596c.findViewById(R.id.tv_choose_version_tips), dimensionPixelSize);
        w.e(viewFindViewById, dimensionPixelSize);
    }

    private void uh() {
        this.f55600g = true;
        this.f55595b.setVisibility(0);
        this.f55596c.setVisibility(8);
        ph();
        jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        this.f55600g = false;
        this.f55595b.setVisibility(8);
        this.f55596c.setVisibility(0);
        qh();
        ih();
        lh();
    }

    private void wh() {
        if (this.f55594a == null) {
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.j(getString(R.string.quicksetup_save_mode_off));
            builder.o(R.string.common_ok, R.color.common_iot_main_blue, null);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            this.f55594a = builder.create();
        }
        this.f55594a.show();
    }

    private void xh(@NonNull final ImageView imageView, @NonNull ValueAnimator valueAnimator, int[] iArr, int i11) {
        if (iArr == null || iArr.length == 0) {
            imageView.setVisibility(8);
            return;
        }
        if (iArr.length == 1) {
            imageView.setVisibility(0);
            imageView.setImageResource(iArr[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i11);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dx.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    BleAddPlugActivity.rh(imageView, valueAnimator2);
                }
            });
            duration.setRepeatCount(-1);
            duration.setRepeatMode(2);
            duration.start();
            return;
        }
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        for (int i12 : iArr) {
            try {
                animationDrawable.addFrame(ContextCompat.getDrawable(this, i12), i11);
            } catch (Exception e11) {
                qb0.a.g("BleAddPlugActivity", e11, "getDrawable fail. resId: " + i12, new Object[0]);
            }
        }
        imageView.setImageDrawable(animationDrawable);
        animationDrawable.start();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            kh();
        } else if (i11 == 501 && i12 == -1) {
            kh();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        hh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.img_back) {
            hh();
        } else {
            if (id2 != R.id.tv_action_switch_ob_version) {
                return;
            }
            j.M(this, this.f55599f);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_add_plug_introduce_ble);
        mh();
        oh();
        this.f55604p = System.currentTimeMillis();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55594a;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55594a = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f55603o;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f55603o = null;
        }
        ih();
        jh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}
