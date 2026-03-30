package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2SearchAfterSetupBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSearchAfterSetupViewModel;
import com.tplink.kasa_android.R;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSearchAfterSetupFragment extends OnBoardingFragment<FragmentCameraV2SearchAfterSetupBinding, CameraSearchAfterSetupViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownTimer f51962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.reactivex.disposables.b f51963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f51964g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51965i = false;

    class a extends CountDownTimer {
        a(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CameraSearchAfterSetupFragment.this.jd();
            CameraSearchAfterSetupFragment.this.f52017d.r3();
            CameraSearchAfterSetupFragment.this.f52016c.Od("CameraPairingFailedFragment.TAG", null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            CameraSearchAfterSetupFragment.this.f52017d.L0();
        }
    }

    class b implements df0.g<Long> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            String strL1 = CameraSearchAfterSetupFragment.this.f52017d.l1();
            qb0.a.d("cameraOB", "search pair: connect ssid=" + wc0.i.k().l());
            if (TextUtils.isEmpty(strL1) || !CameraSearchAfterSetupFragment.this.f52017d.x1(strL1)) {
                CameraSearchAfterSetupFragment.this.yd();
                return;
            }
            qb0.a.d("cameraOB", "search pair: connect deviceSSID=" + strL1);
        }
    }

    private void Ad() {
        ((FragmentCameraV2SearchAfterSetupBinding) this.f52014a).f32270c.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    private void Cd() {
        this.f52017d.l3(10003);
        this.f52017d.f59001z4.clear();
        this.f52017d.W.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52046a.td((p20.a) obj);
            }
        });
    }

    private void gd() {
        jd();
        kd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd() {
        io.reactivex.disposables.b bVar = this.f51963f;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    private void kd() {
        CountDownTimer countDownTimer = this.f51962e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    private void pd() {
        this.f51963f = ze0.q.e0(1L, TimeUnit.SECONDS).R0(jf0.a.c()).G(new b()).L0();
    }

    private void rd() {
        this.f51962e = new a(60000L, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(Boolean bool) throws Exception {
        pd();
        CountDownTimer countDownTimer = this.f51962e;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        qb0.a.f("CameraSearchAfterSetupFragment.TAG", "IsFindDevice = " + bool);
        if (bool.booleanValue()) {
            this.f52017d.W.removeObservers(this);
            uo.g.h(this.f52017d.R0(), this.f52017d.P0());
            this.f52017d.r3();
            gd();
            if (this.f52017d.f58971p.get()) {
                this.f52016c.Od("CameraSdHintFragment.TAG", null);
            } else if (this.f52017d.z1()) {
                this.f52016c.Od("CameraCompleteFragment.TAG", null);
            } else {
                this.f52016c.Od("CameraSetNameFragment.TAG", null);
            }
            ud();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yd() {
        jd();
        if (this.f51965i) {
            return;
        }
        this.f51965i = true;
        this.f52017d.V2();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_search_after_setup;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((FragmentCameraV2SearchAfterSetupBinding) this.f52014a).f32271d.f();
        this.f52017d.r3();
        gd();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f52017d.M2().G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.f1
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f52049a.sd((Boolean) obj);
            }
        }).L0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        kd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ad();
        this.f52016c.Le();
        ((FragmentCameraV2SearchAfterSetupBinding) this.f52014a).f32271d.e();
        rd();
        Cd();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: qd, reason: merged with bridge method [inline-methods] */
    public CameraSearchAfterSetupViewModel Tc() {
        return (CameraSearchAfterSetupViewModel) ViewModelProviders.of(this).get(CameraSearchAfterSetupViewModel.class);
    }

    public void ud() {
        uo.s.g(this.f52017d.W0().getDeviceType(), this.f52017d.R0().getDeviceModel());
        this.f52017d.y0();
    }
}
