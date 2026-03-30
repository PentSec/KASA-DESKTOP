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
import com.tplink.iot.databinding.FragmentCameraWiredConnectApBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredConnectApViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWiredConnectApFragment extends OnBoardingFragment<FragmentCameraWiredConnectApBinding, CameraWiredConnectApViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownTimer f51980e;

    private void gd() {
        this.f51980e = new a(60000L, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            uo.g.J(this.f52017d.R0());
            ((CameraWiredConnectApViewModel) this.f52015b).t();
        } else {
            uo.g.I(this.f52017d.R0());
            this.f52017d.Q0().postValue(new p20.a<>(getString(R.string.camera_onboarding_network_unstable)));
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(p20.a aVar) {
        int i11;
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            uo.g.D(this.f52017d.R0(), this.f52017d.P0());
            qd();
            return;
        }
        if (num.intValue() >= 0) {
            ((CameraWiredConnectApViewModel) this.f52015b).s();
            return;
        }
        CountDownTimer countDownTimer = this.f51980e;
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
    public /* synthetic */ void pd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.f51980e.start();
        } else {
            this.f52017d.Q0().postValue(new p20.a<>(getString(R.string.camera_onboarding_network_unstable)));
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    private void qd() {
        CountDownTimer countDownTimer = this.f51980e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f52017d.f59001z4.clear();
        this.f52016c.Od("CameraCompleteFragment.TAG", null);
    }

    private void rd() {
        LiveData<p20.a<Boolean>> liveDataA1 = this.f52017d.a1();
        if (liveDataA1 == null || liveDataA1.getValue() == null || liveDataA1.getValue().c() == null || !liveDataA1.getValue().c().booleanValue()) {
            this.f52017d.A0();
        } else {
            ((CameraWiredConnectApViewModel) this.f52015b).t();
        }
    }

    private void sd() {
        ((FragmentCameraWiredConnectApBinding) this.f52014a).f32368c.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    private void td() {
        this.f52017d.a1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.p1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52084a.jd((p20.a) obj);
            }
        });
        ((CameraWiredConnectApViewModel) this.f52015b).v().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52087a.kd((p20.a) obj);
            }
        });
        ((CameraWiredConnectApViewModel) this.f52015b).u().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52090a.pd((p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] */
    public CameraWiredConnectApViewModel Tc() {
        return (CameraWiredConnectApViewModel) ViewModelProviders.of(this).get(CameraWiredConnectApViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_wired_connect_ap;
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
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        sd();
        this.f52016c.Le();
        ((CameraWiredConnectApViewModel) this.f52015b).B(this.f52017d);
        this.f52017d.f3(true);
        ((FragmentCameraWiredConnectApBinding) this.f52014a).f32369d.e();
        gd();
        td();
        rd();
    }

    class a extends CountDownTimer {
        a(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CameraWiredConnectApFragment.this.f52016c.Od("CameraWiredSetWirelessFailedFragment.TAG", null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
        }
    }
}
