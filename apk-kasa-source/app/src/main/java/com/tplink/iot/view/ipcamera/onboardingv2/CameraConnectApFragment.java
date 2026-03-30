package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.WorkRequest;
import com.tplink.iot.databinding.FragmentCameraV2ConnectApBinding;
import com.tplink.iot.view.ipcamera.base.AutoRefreshTimer;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectApViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectApFragment extends OnBoardingFragment<FragmentCameraV2ConnectApBinding, CameraConnectApViewModel> implements AutoRefreshTimer.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownTimer f51890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AutoRefreshTimer f51891f;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolC = aVar.c();
            if (boolC != null && boolC.booleanValue()) {
                CameraConnectApFragment.this.sd();
            }
        }
    }

    class b extends CountDownTimer {
        b(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            uo.g.A(CameraConnectApFragment.this.f52017d.R0(), CameraConnectApFragment.this.f52017d.P0());
            CameraConnectApFragment.this.sd();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            if (((CameraConnectApViewModel) CameraConnectApFragment.this.f52015b).f58946c.get()) {
                CameraConnectApFragment.this.f52017d.L0();
            }
        }
    }

    private void gd() {
        if (this.f52017d.q1()) {
            AutoRefreshTimer autoRefreshTimer = new AutoRefreshTimer(0L, 3000L, this);
            this.f51891f = autoRefreshTimer;
            autoRefreshTimer.a(this);
        }
    }

    private void kd() {
        this.f51890e = new b(60000L, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            uo.g.J(this.f52017d.R0());
            ((CameraConnectApViewModel) this.f52015b).t();
        } else {
            uo.g.I(this.f52017d.R0());
            this.f52017d.Q0().postValue(new p20.a<>(getString(R.string.camera_onboarding_network_unstable)));
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(p20.a aVar) {
        int i11;
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            uo.g.D(this.f52017d.R0(), this.f52017d.P0());
            sd();
            return;
        }
        if (num.intValue() >= 0) {
            ((CameraConnectApViewModel) this.f52015b).s();
            return;
        }
        CountDownTimer countDownTimer = this.f51890e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        int iIntValue = num.intValue();
        if (iIntValue == -3) {
            uo.g.C(this.f52017d.R0(), this.f52017d.P0());
            i11 = R.string.camera_onboarding_not_get_ip;
        } else if (iIntValue != -2) {
            i11 = R.string.camera_onboarding_network_unstable;
            if (iIntValue == -1) {
                uo.g.B(this.f52017d.R0(), this.f52017d.P0());
            }
        } else {
            uo.g.F(this.f52017d.R0(), this.f52017d.P0());
            i11 = R.string.onboarding_new_ipc_check_password;
        }
        this.f52017d.Q0().postValue(new p20.a<>(getString(i11)));
        this.f52016c.Od("CameraInputPwdFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f51890e.start();
        } else {
            this.f52017d.Q0().postValue(new p20.a<>(getString(R.string.camera_onboarding_network_unstable)));
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sd() {
        AutoRefreshTimer autoRefreshTimer = this.f51891f;
        if (autoRefreshTimer != null) {
            autoRefreshTimer.cancel();
        }
        CountDownTimer countDownTimer = this.f51890e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f52017d.f59001z4.clear();
        this.f52016c.Od("CameraSearchAfterSetupFragment.TAG", null);
    }

    private void td() {
        LiveData<p20.a<Boolean>> liveDataA1 = this.f52017d.a1();
        if (liveDataA1 == null || liveDataA1.getValue() == null || liveDataA1.getValue().c() == null || !liveDataA1.getValue().c().booleanValue()) {
            this.f52017d.A0();
        } else {
            ((CameraConnectApViewModel) this.f52015b).t();
        }
    }

    private void ud() {
        ((FragmentCameraV2ConnectApBinding) this.f52014a).f31944c.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    private void yd() {
        this.f52017d.a1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52065a.pd((p20.a) obj);
            }
        });
        ((CameraConnectApViewModel) this.f52015b).v().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52068a.qd((p20.a) obj);
            }
        });
        ((CameraConnectApViewModel) this.f52015b).u().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52072a.rd((p20.a) obj);
            }
        });
        this.f52017d.W.observe(this, new a());
    }

    @Override // com.tplink.iot.view.ipcamera.base.AutoRefreshTimer.a
    public void X() {
        if (this.f52017d.q1()) {
            CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
            if (cameraOnBoardingViewModel.x1(cameraOnBoardingViewModel.l1())) {
                return;
            }
            com.tplink.iot.Utils.q0.b(this.f52017d.l1(), null, null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_connect_ap;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: jd, reason: merged with bridge method [inline-methods] */
    public CameraConnectApViewModel Tc() {
        return (CameraConnectApViewModel) ViewModelProviders.of(this).get(CameraConnectApViewModel.class);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ud();
        this.f52016c.Le();
        ((CameraConnectApViewModel) this.f52015b).B(this.f52017d);
        this.f52017d.f3(true);
        ((FragmentCameraV2ConnectApBinding) this.f52014a).f31945d.e();
        kd();
        yd();
        td();
    }
}
