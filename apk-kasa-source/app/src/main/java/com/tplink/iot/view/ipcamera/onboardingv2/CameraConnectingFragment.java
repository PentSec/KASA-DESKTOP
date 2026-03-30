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
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2ConnectingBinding;
import com.tplink.iot.view.ipcamera.base.AutoRefreshTimer;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CheckStatusViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectingFragment extends OnBoardingFragment<FragmentCameraV2ConnectingBinding, CameraConnectingViewModel> implements AutoRefreshTimer.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f51900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ValueAnimator f51901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ValueAnimator f51902g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f51903i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51904k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AutoRefreshTimer f51905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CountDownTimer f51906p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f51910v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    io.reactivex.disposables.b f51912x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f51907q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f51908r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f51909s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Handler f51911w = new Handler();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f51913y = false;

    class a extends CountDownTimer {
        a(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            uo.g.N();
            CameraConnectingFragment.this.f52017d.r3();
            CameraConnectingFragment.this.pe(true);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            String strJ;
            if (!CameraConnectingFragment.this.f52017d.q1() && !CameraConnectingFragment.this.f51913y) {
                CameraConnectingFragment.this.f51913y = true;
                CameraConnectingFragment.this.Lf();
                return;
            }
            if (j11 < 37000 && !CameraConnectingFragment.this.f52017d.C1()) {
                CameraConnectingFragment.this.f52016c.Od("CameraNotFoundFragment.TAG", null);
            }
            if (CameraConnectingFragment.this.f52017d.C1() && !CameraConnectingFragment.this.f51913y) {
                if (CameraConnectingFragment.this.f51908r) {
                    uo.g.y(CameraConnectingFragment.this.f52017d.l1());
                    CameraConnectingFragment.this.f51908r = false;
                }
                CameraConnectingFragment.this.f51913y = true;
                CameraConnectingFragment.this.Lf();
                return;
            }
            if (!CameraConnectingFragment.this.f51909s || (strJ = wc0.i.k().j()) == null || TextUtils.equals(strJ, "00:00:00:00:00:00")) {
                return;
            }
            uo.g.K();
            CameraConnectingFragment.this.f51909s = false;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31970i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            CameraConnectingFragment.this.If();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            VDB vdb = CameraConnectingFragment.this.f52014a;
            if (((FragmentCameraV2ConnectingBinding) vdb).f31974q == null || ((FragmentCameraV2ConnectingBinding) vdb).f31965c == null) {
                return;
            }
            if (fFloatValue < 60.0f) {
                ((FragmentCameraV2ConnectingBinding) vdb).f31971k.setTranslationY((fFloatValue / 60.0f) * (((FragmentCameraV2ConnectingBinding) vdb).f31963a.getHeight() + ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31970i.getHeight()));
            }
            if (fFloatValue > 45.0f && fFloatValue <= 100.0f) {
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31975r.setVisibility(4);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31973p.setVisibility(4);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setVisibility(0);
            }
            if (fFloatValue > 40.0f && fFloatValue <= 100.0f) {
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setTranslationY(((40.0f - fFloatValue) / 100.0f) * ((FragmentCameraV2ConnectingBinding) r4).f31963a.getHeight());
                float f11 = ((fFloatValue - 40.0f) / 100.0f) + 1.0f;
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setScaleX(f11);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setScaleY(f11);
            }
            if (fFloatValue >= 100.0f && fFloatValue <= 200.0f) {
                float f12 = (fFloatValue - 100.0f) / 100.0f;
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setScaleX(f12);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setScaleY(f12);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setVisibility(0);
            }
            if (fFloatValue >= 200.0f && fFloatValue <= 300.0f && !CameraConnectingFragment.this.f51904k) {
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.h();
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31976s.setText("");
                CameraConnectingFragment.this.f51904k = true;
            }
            if (fFloatValue > 300.0f) {
                float f13 = 400.0f - fFloatValue;
                float f14 = f13 / 110.0f;
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setScaleX(f14);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setScaleY(f14);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31976s.setAlpha((f13 * 1.0f) / 100.0f);
                float f15 = (((fFloatValue - 300.0f) * 8.0f) / 100.0f) + 1.6f;
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setScaleX(f15);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setScaleY(f15);
            }
            if (fFloatValue >= 400.0f) {
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31965c.setVisibility(4);
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31974q.setVisibility(4);
                if (CameraConnectingFragment.this.f51901f != null) {
                    CameraConnectingFragment.this.f51901f.cancel();
                }
                CameraConnectingFragment.this.f51904k = false;
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31971k.e();
                ((FragmentCameraV2ConnectingBinding) CameraConnectingFragment.this.f52014a).f31976s.setAlpha(1.0f);
                if (CameraConnectingFragment.this.isAdded()) {
                    CameraConnectingFragment cameraConnectingFragment = CameraConnectingFragment.this;
                    ((FragmentCameraV2ConnectingBinding) cameraConnectingFragment.f52014a).f31976s.setText(cameraConnectingFragment.getString(R.string.quicksetup_scan_ap));
                }
            }
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f51917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f51918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f51919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f51920d;

        d(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f51917a = rectF;
            this.f51918b = i11;
            this.f51919c = canvas;
            this.f51920d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f51917a;
            int i11 = this.f51918b;
            V v11 = CameraConnectingFragment.this.f52015b;
            rectF.top = ((i11 - (i11 / 12)) - ((((CameraConnectingViewModel) v11).f58950a * i11) / 8)) - 3;
            rectF.bottom = (i11 - ((((CameraConnectingViewModel) v11).f58950a * i11) / 8)) - 3;
            this.f51919c.drawRoundRect(rectF, 8.0f, 8.0f, this.f51920d);
            CameraConnectingFragment cameraConnectingFragment = CameraConnectingFragment.this;
            ((FragmentCameraV2ConnectingBinding) cameraConnectingFragment.f52014a).f31963a.setImageBitmap(cameraConnectingFragment.f51903i);
        }
    }

    private void Bf() {
        this.f51912x = ze0.q.f1(7L, TimeUnit.SECONDS).o0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52031a.Ke((Long) obj);
            }
        }).L0();
    }

    private void De() {
        if (this.f51910v) {
            return;
        }
        this.f51910v = true;
        VDB vdb = this.f52014a;
        if (((FragmentCameraV2ConnectingBinding) vdb).f31963a != null) {
            int height = ((FragmentCameraV2ConnectingBinding) vdb).f31963a.getHeight();
            ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setImageResource(R.color.transparent);
            ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setVisibility(0);
            this.f51903i = Bitmap.createBitmap(((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f51903i);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                paint.setColor(ContextCompat.getColor(activity, R.color.common_white));
            }
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f51900e = duration;
            duration.setStartDelay(200L);
            this.f51900e.addUpdateListener(new d(rectF, height, canvas, paint));
            this.f51900e.addListener(new e());
            this.f51900e.setRepeatMode(1);
            this.f51900e.setRepeatCount(8);
            this.f51900e.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fe(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setTranslationY(((fFloatValue / 200.0f) * ((FragmentCameraV2ConnectingBinding) r0).f31963a.getHeight()) + 8.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setTranslationY((((-fFloatValue) / 200.0f) * ((FragmentCameraV2ConnectingBinding) r1).f31963a.getHeight()) - 8.0f);
    }

    private void Ff() {
        this.f51910v = false;
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setImageResource(R.color.transparent);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setAlpha(1.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31971k.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31971k.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31970i.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31970i.setAlpha(1.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31975r.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31975r.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void If() {
        je();
        Ff();
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31971k.e();
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31972o.e();
        this.f52017d.M2().G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52128a.Le((Boolean) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ke(Long l11) throws Exception {
        wf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(Boolean bool) throws Exception {
        CountDownTimer countDownTimer = this.f51906p;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf() {
        if (this.f52017d.G1()) {
            return;
        }
        De();
        this.f52017d.T2();
    }

    private void Pf() {
        String strL1 = this.f52017d.l1();
        if (!(CheckStatusViewModel.p(strL1) || CheckStatusViewModel.q(strL1))) {
            strL1 = vv.c.l(this.f52017d.T0());
        }
        com.tplink.iot.Utils.w0.a(((FragmentCameraV2ConnectingBinding) this.f52014a).f31978w, getString(R.string.onboarding_make_sure_connected_to_device_wifi, strL1), strL1);
    }

    private void Sf() {
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31970i.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve() {
        this.f52016c.Od("CameraResetFragment.TAG", null);
    }

    private void Vf() {
        if (isAdded()) {
            UniversalDialog universalDialogM = new UniversalDialog.a().r(getString(R.string.camera_soft_ap_found_not_factory)).v(getString(R.string.go_to_reset)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.a0
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52023a.Ye();
                }
            }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.b0
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f52027a.ff();
                }
            }).o(false).m();
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(universalDialogM, "");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private void Wf() {
        this.f52017d.b1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52094a.jf((p20.a) obj);
            }
        });
        this.f52017d.e1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52116a.nf((p20.a) obj);
            }
        });
        this.f52017d.d1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52119a.qf((p20.a) obj);
            }
        });
        this.f52017d.c1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52122a.tf((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye() {
        requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f52042a.Ve();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze() {
        this.f52016c.Od("CameraCheckStatusFragment.TAG", null);
    }

    private void fe() {
        if (this.f52017d.q1()) {
            AutoRefreshTimer autoRefreshTimer = new AutoRefreshTimer(0L, 3000L, this);
            this.f51905o = autoRefreshTimer;
            autoRefreshTimer.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff() {
        requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f52113a.Ze();
            }
        });
    }

    private void je() {
        ValueAnimator valueAnimator = this.f51900e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f51900e.cancel();
            this.f51900e = null;
        }
        ValueAnimator valueAnimator2 = this.f51901f;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f51901f.cancel();
            this.f51901f = null;
        }
        ValueAnimator valueAnimator3 = this.f51902g;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f51902g.cancel();
            this.f51902g = null;
        }
        VDB vdb = this.f52014a;
        if (((FragmentCameraV2ConnectingBinding) vdb).f31972o != null) {
            ((FragmentCameraV2ConnectingBinding) vdb).f31972o.f();
        }
        VDB vdb2 = this.f52014a;
        if (((FragmentCameraV2ConnectingBinding) vdb2).f31971k != null) {
            ((FragmentCameraV2ConnectingBinding) vdb2).f31971k.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        qb0.a.f("CameraConnectingFragment.TAG", "IsFindDevice = " + bool);
        if (!bool.booleanValue()) {
            uo.g.L(this.f52017d.R0());
            this.f52017d.r3();
            CountDownTimer countDownTimer = this.f51906p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            Vf();
            return;
        }
        Sf();
        me();
        this.f52017d.t1();
        this.f52017d.r3();
        this.f52017d.L2();
        this.f52017d.S2();
        this.f52017d.h3();
        this.f52017d.Z2();
        this.f52017d.O0();
        CountDownTimer countDownTimer2 = this.f51906p;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        uo.g.M(this.f52017d.R0());
    }

    private void le() {
        AutoRefreshTimer autoRefreshTimer = this.f51905o;
        if (autoRefreshTimer != null) {
            autoRefreshTimer.cancel();
            this.f51905o = null;
        }
        CountDownTimer countDownTimer = this.f51906p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f51906p = null;
        }
    }

    private void me() {
        this.f51907q = true;
        if (isAdded()) {
            ((FragmentCameraV2ConnectingBinding) this.f52014a).f31976s.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
        }
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31970i.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31970i.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31963a.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31971k.setTranslationY(0.0f);
        ValueAnimator valueAnimator = this.f51902g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f51902g.cancel();
            this.f51902g = null;
        }
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setVisibility(4);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31971k.f();
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31972o.f();
        this.f51904k = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 400.0f).setDuration(4000L);
        this.f51901f = duration;
        duration.setStartDelay(200L);
        this.f51901f.addUpdateListener(new c());
        this.f51901f.start();
    }

    private void ne() {
        io.reactivex.disposables.b bVar = this.f51912x;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (!bool.booleanValue()) {
            uo.g.Q(this.f52017d.R0());
            le();
            this.f52016c.Od("CameraWifiListFragment.TAG", null);
        } else {
            uo.g.T(this.f52017d.R0(), true);
            le();
            this.f52016c.Od("CameraWifiListFragment.TAG", null);
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pe(boolean z11) {
        ne();
        le();
        this.f52016c.Od("CameraNotFoundFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        qb0.a.f("CameraConnectingFragment.TAG", "IsSameAccount = " + bool);
        if (bool.booleanValue()) {
            le();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_same_account", bool.booleanValue());
            this.f52016c.Od("CameraConfiguredBeforeFragment.TAG", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tf(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            qb0.a.f("tttCam", "getIsResetConfigSuccess---CameraConnectingFragment");
            Bf();
        } else {
            qb0.a.f("tttCam", "getIsResetConfigSuccess---reset fail...");
            pe(false);
        }
    }

    private void ve() {
        this.f51907q = false;
        this.f51906p = new a(45000L, 1000L);
        VDB vdb = this.f52014a;
        if (((FragmentCameraV2ConnectingBinding) vdb).f31970i != null) {
            ((FragmentCameraV2ConnectingBinding) vdb).f31970i.getViewTreeObserver().addOnGlobalLayoutListener(new b());
        }
    }

    private void wf() {
        this.f52017d.r3();
        ne();
        le();
        this.f51913y = false;
        ve();
        If();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe() {
        if (this.f51907q) {
            return;
        }
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setTranslationY(0.0f);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31967e.setVisibility(0);
        ((FragmentCameraV2ConnectingBinding) this.f52014a).f31966d.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f51902g = duration;
        duration.setStartDelay(200L);
        this.f51902g.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.y
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f52125a.Fe(valueAnimator);
            }
        });
        this.f51902g.setRepeatMode(1);
        this.f51902g.setRepeatCount(-1);
        this.f51902g.start();
    }

    @Override // com.tplink.iot.view.ipcamera.base.AutoRefreshTimer.a
    public void X() {
        if (this.f52017d.q1() && !this.f52017d.C1()) {
            com.tplink.iot.Utils.q0.b(this.f52017d.l1(), null, null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_connecting;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f51911w.removeCallbacksAndMessages(null);
        je();
        le();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        fe();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sf();
        Pf();
        this.f52016c.Le();
        this.f52017d.l3(10002);
        ve();
        Wf();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: re, reason: merged with bridge method [inline-methods] */
    public CameraConnectingViewModel Tc() {
        return (CameraConnectingViewModel) ViewModelProviders.of(this).get(CameraConnectingViewModel.class);
    }

    class e implements Animator.AnimatorListener {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CameraConnectingFragment cameraConnectingFragment = CameraConnectingFragment.this;
            ((CameraConnectingViewModel) cameraConnectingFragment.f52015b).f58950a = 0;
            cameraConnectingFragment.xe();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ((CameraConnectingViewModel) CameraConnectingFragment.this.f52015b).f58950a++;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
