package com.tplink.iot.view.ipcamera.onboardingv2;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.WorkRequest;
import com.tplink.iot.databinding.FragmentCameraWiredConnectingBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredConnectingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWiredConnectingFragment extends OnBoardingFragment<FragmentCameraWiredConnectingBinding, CameraWiredConnectingViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f51982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ValueAnimator f51983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f51984g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f51985i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51986k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CountDownTimer f51987o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f51990r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.reactivex.disposables.b f51992v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f51988p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f51989q = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f51991s = new Handler();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraWiredConnectingFragment.this.f52017d.A0();
        }
    }

    class b extends CountDownTimer {
        b(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            uo.g.N();
            CameraWiredConnectingFragment.this.f52017d.r3();
            CameraWiredConnectingFragment.this.fe(true);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            if (CameraWiredConnectingFragment.this.f51989q) {
                CameraWiredConnectingFragment.this.f51989q = false;
                CameraWiredConnectingFragment.this.wf();
            }
        }
    }

    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32384i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            CameraWiredConnectingFragment.this.tf();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            VDB vdb = CameraWiredConnectingFragment.this.f52014a;
            if (((FragmentCameraWiredConnectingBinding) vdb).f32388q == null || ((FragmentCameraWiredConnectingBinding) vdb).f32379c == null) {
                return;
            }
            if (fFloatValue < 60.0f) {
                ((FragmentCameraWiredConnectingBinding) vdb).f32385k.setTranslationY((fFloatValue / 60.0f) * (((FragmentCameraWiredConnectingBinding) vdb).f32377a.getHeight() + ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32384i.getHeight()));
            }
            if (fFloatValue > 45.0f && fFloatValue <= 100.0f) {
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32389r.setVisibility(4);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32387p.setVisibility(4);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setVisibility(0);
            }
            if (fFloatValue > 40.0f && fFloatValue <= 100.0f) {
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setTranslationY(((40.0f - fFloatValue) / 100.0f) * ((FragmentCameraWiredConnectingBinding) r3).f32377a.getHeight());
                float f11 = ((fFloatValue - 40.0f) / 100.0f) + 1.0f;
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setScaleX(f11);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setScaleY(f11);
            }
            if (fFloatValue >= 100.0f && fFloatValue <= 200.0f) {
                float f12 = (fFloatValue - 100.0f) / 100.0f;
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.setScaleX(f12);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.setScaleY(f12);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.setVisibility(0);
            }
            if (fFloatValue >= 200.0f && fFloatValue <= 300.0f && !CameraWiredConnectingFragment.this.f51986k) {
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.h();
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32390s.setText("");
                CameraWiredConnectingFragment.this.f51986k = true;
            }
            if (fFloatValue > 300.0f) {
                float f13 = 400.0f - fFloatValue;
                float f14 = f13 / 110.0f;
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.setScaleX(f14);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32379c.setScaleY(f14);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32390s.setAlpha((f13 * 1.0f) / 100.0f);
                float f15 = (((fFloatValue - 300.0f) * 8.0f) / 100.0f) + 1.6f;
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setScaleX(f15);
                ((FragmentCameraWiredConnectingBinding) CameraWiredConnectingFragment.this.f52014a).f32388q.setScaleY(f15);
            }
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f51998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f51999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f52000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f52001d;

        f(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f51998a = rectF;
            this.f51999b = i11;
            this.f52000c = canvas;
            this.f52001d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f51998a;
            int i11 = this.f51999b;
            V v11 = CameraWiredConnectingFragment.this.f52015b;
            rectF.top = ((i11 - (i11 / 12)) - ((((CameraWiredConnectingViewModel) v11).f59036a * i11) / 8)) - 3;
            rectF.bottom = (i11 - ((((CameraWiredConnectingViewModel) v11).f59036a * i11) / 8)) - 3;
            this.f52000c.drawRoundRect(rectF, 8.0f, 8.0f, this.f52001d);
            CameraWiredConnectingFragment cameraWiredConnectingFragment = CameraWiredConnectingFragment.this;
            ((FragmentCameraWiredConnectingBinding) cameraWiredConnectingFragment.f52014a).f32377a.setImageBitmap(cameraWiredConnectingFragment.f51985i);
        }
    }

    private void Bf() {
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32384i.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void De() {
        requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.c2
            @Override // java.lang.Runnable
            public final void run() {
                this.f52033a.xe();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fe() {
        this.f52016c.Od("CameraConnectRouterFragment.TAG", null);
    }

    private void Ff() {
        if (isAdded()) {
            UniversalDialog universalDialogM = new UniversalDialog.a().r(getString(R.string.camera_soft_ap_found_not_factory)).v(getString(R.string.go_to_reset)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.a2
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52025a.De();
                }
            }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.b2
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f52029a.Ke();
                }
            }).m();
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(universalDialogM, "");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private void If() {
        this.f52017d.b1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.v1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52118a.Le((p20.a) obj);
            }
        });
        this.f52017d.a1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.w1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52121a.Ve((p20.a) obj);
            }
        });
        this.f52017d.d1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52124a.Ye((p20.a) obj);
            }
        });
        this.f52017d.c1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52127a.Ze((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke() {
        requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.f52096a.Fe();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (!bool.booleanValue()) {
            uo.g.L(this.f52017d.R0());
            this.f52017d.r3();
            CountDownTimer countDownTimer = this.f51987o;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            Ff();
            return;
        }
        this.f52017d.t1();
        this.f52017d.r3();
        CountDownTimer countDownTimer2 = this.f51987o;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        this.f52017d.h3();
        this.f52017d.Z2();
        this.f52017d.O0();
        this.f51991s.postDelayed(new a(), 2000L);
    }

    private void Sd() {
        ValueAnimator valueAnimator = this.f51982e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f51982e.cancel();
            this.f51982e = null;
        }
        ValueAnimator valueAnimator2 = this.f51983f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f51983f.cancel();
            this.f51983f = null;
        }
        ValueAnimator valueAnimator3 = this.f51984g;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f51984g.cancel();
            this.f51984g = null;
        }
        VDB vdb = this.f52014a;
        if (((FragmentCameraWiredConnectingBinding) vdb).f32386o != null) {
            ((FragmentCameraWiredConnectingBinding) vdb).f32386o.f();
        }
        VDB vdb2 = this.f52014a;
        if (((FragmentCameraWiredConnectingBinding) vdb2).f32385k != null) {
            ((FragmentCameraWiredConnectingBinding) vdb2).f32385k.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (!bool.booleanValue()) {
            this.f52016c.Od("CameraNotFoundFragment.TAG", null);
            return;
        }
        this.f52017d.a1().removeObservers(getViewLifecycleOwner());
        ce();
        ff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        CountDownTimer countDownTimer = this.f51987o;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f51987o = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        qb0.a.d("CameraWiredConnectingFragment.TAG", "IsSameAccount = " + bool);
        if (bool.booleanValue()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_same_account", bool.booleanValue());
            this.f52016c.Od("CameraConfiguredBeforeFragment.TAG", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            qb0.a.f("tttCam", "getIsResetConfigSuccess---CameraConnectingFragment");
            nf();
        } else {
            qb0.a.f("tttCam", "getIsResetConfigSuccess---reset fail...");
            fe(false);
        }
    }

    private void ce() {
        this.f51988p = true;
        if (isAdded()) {
            ((FragmentCameraWiredConnectingBinding) this.f52014a).f32390s.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
        }
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32384i.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32384i.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32385k.setTranslationY(0.0f);
        ValueAnimator valueAnimator = this.f51984g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f51984g.cancel();
            this.f51984g = null;
        }
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32385k.f();
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32386o.f();
        this.f51986k = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 400.0f).setDuration(4000L);
        this.f51983f = duration;
        duration.setStartDelay(200L);
        this.f51983f.addUpdateListener(new d());
        this.f51983f.addListener(new e());
        this.f51983f.start();
    }

    private void de() {
        io.reactivex.disposables.b bVar = this.f51992v;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(boolean z11) {
        de();
        Wd();
        this.f52016c.Od("CameraNotFoundFragment.TAG", null);
    }

    private void jf() {
        this.f52017d.r3();
        this.f51989q = true;
        de();
        Wd();
        le();
        tf();
    }

    private void le() {
        this.f51988p = false;
        this.f52017d.a3(null);
        this.f51987o = new b(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, 1000L);
        VDB vdb = this.f52014a;
        if (((FragmentCameraWiredConnectingBinding) vdb).f32384i != null) {
            ((FragmentCameraWiredConnectingBinding) vdb).f32384i.getViewTreeObserver().addOnGlobalLayoutListener(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        if (this.f51988p) {
            return;
        }
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f51984g = duration;
        duration.setStartDelay(200L);
        this.f51984g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.s1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f52093a.pe(valueAnimator);
            }
        });
        this.f51984g.setRepeatMode(1);
        this.f51984g.setRepeatCount(-1);
        this.f51984g.start();
    }

    private void ne() {
        if (this.f51990r) {
            return;
        }
        this.f51990r = true;
        VDB vdb = this.f52014a;
        if (((FragmentCameraWiredConnectingBinding) vdb).f32377a != null) {
            int height = ((FragmentCameraWiredConnectingBinding) vdb).f32377a.getHeight();
            ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setImageResource(R.color.transparent);
            ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setVisibility(0);
            this.f51985i = Bitmap.createBitmap(((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f51985i);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(getActivity(), R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f51982e = duration;
            duration.setStartDelay(200L);
            this.f51982e.addUpdateListener(new f(rectF, height, canvas, paint));
            this.f51982e.addListener(new g());
            this.f51982e.setRepeatMode(1);
            this.f51982e.setRepeatCount(8);
            this.f51982e.start();
        }
    }

    private void nf() {
        this.f51992v = ze0.q.f1(7L, TimeUnit.SECONDS).o0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.z1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52131a.re((Long) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setTranslationY(((fFloatValue / 200.0f) * ((FragmentCameraWiredConnectingBinding) r0).f32377a.getHeight()) + 8.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setTranslationY((((-fFloatValue) / 200.0f) * ((FragmentCameraWiredConnectingBinding) r1).f32377a.getHeight()) - 8.0f);
    }

    private void qf() {
        this.f51990r = false;
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32380d.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setVisibility(4);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32381e.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setImageResource(R.color.transparent);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32377a.setAlpha(1.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32385k.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32385k.setTranslationY(0.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32384i.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32384i.setAlpha(1.0f);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32389r.setVisibility(0);
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32389r.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void re(Long l11) throws Exception {
        jf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tf() {
        Sd();
        qf();
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32385k.e();
        ((FragmentCameraWiredConnectingBinding) this.f52014a).f32386o.e();
        this.f52017d.M2().G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.u1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52115a.ve((Boolean) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ve(Boolean bool) throws Exception {
        CountDownTimer countDownTimer = this.f51987o;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wf() {
        if (this.f52017d.G1()) {
            return;
        }
        ne();
        this.f52017d.T2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xe() {
        this.f52016c.Od("CameraResetFragment.TAG", null);
    }

    public void ff() {
        uo.s.g(this.f52017d.W0().getDeviceType(), this.f52017d.R0().getDeviceModel());
        this.f52017d.y0();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_wired_connecting;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: je, reason: merged with bridge method [inline-methods] */
    public CameraWiredConnectingViewModel Tc() {
        return (CameraWiredConnectingViewModel) ViewModelProviders.of(this).get(CameraWiredConnectingViewModel.class);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f52017d.r3();
        super.onDestroyView();
        this.f51991s.removeCallbacksAndMessages(null);
        Sd();
        Wd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bf();
        this.f52016c.Le();
        this.f52017d.l3(10002);
        le();
        If();
    }

    class e implements Animator.AnimatorListener {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CameraWiredConnectingFragment.this.Wd();
            CameraWiredConnectingFragment.this.f52016c.Od("CameraSetNameFragment.TAG", null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class g implements Animator.AnimatorListener {
        g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CameraWiredConnectingFragment cameraWiredConnectingFragment = CameraWiredConnectingFragment.this;
            ((CameraWiredConnectingViewModel) cameraWiredConnectingFragment.f52015b).f59036a = 0;
            cameraWiredConnectingFragment.me();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ((CameraWiredConnectingViewModel) CameraWiredConnectingFragment.this.f52015b).f59036a++;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
