package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import g80.m;

/* JADX INFO: loaded from: classes5.dex */
public class InputPwdViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f59038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraOnBoardingViewModel f59039b;

    public InputPwdViewModel(@NonNull Application application) {
        super(application);
        this.f59038a = new ObservableBoolean(false);
    }

    public void o() {
        if (this.f59039b.f58961f.get()) {
            m.e(new WirelessInfoParams(this.f59039b.f58954a.get(), this.f59039b.f58955b.get(), "wpa2_psk"));
        } else {
            m.d(new WirelessInfoParams(this.f59039b.f58954a.get(), "", ""));
        }
    }

    public void p(CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f59039b = cameraOnBoardingViewModel;
    }
}
