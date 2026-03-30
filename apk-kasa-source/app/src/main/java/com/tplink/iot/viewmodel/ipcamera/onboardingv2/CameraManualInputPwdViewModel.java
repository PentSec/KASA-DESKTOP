package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import com.tplink.libtapocameranetwork.model.Wifi;
import uo.g;
import vb0.b;

/* JADX INFO: loaded from: classes5.dex */
public class CameraManualInputPwdViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraOnBoardingViewModel f58952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableBoolean f58953b;

    public CameraManualInputPwdViewModel(@NonNull Application application) {
        super(application);
        this.f58953b = new ObservableBoolean(false);
    }

    public void o() {
        String str = this.f58952a.f58954a.get();
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = this.f58952a.f58955b.get();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        Wifi wifi = new Wifi(str, "", 4, 3, 0, str2);
        if (TextUtils.isEmpty(str2)) {
            wifi = new Wifi(str, "", 0, 0, 0, "");
        }
        this.f58952a.Y2(wifi);
        this.f58952a.f58954a.set(!TextUtils.isEmpty(wifi.getSsid()) ? wifi.getSsid() : "");
        this.f58952a.f58955b.set(TextUtils.isEmpty(wifi.getPassword()) ? "" : wifi.getPassword());
        g.H(this.f58952a.R0(), wifi);
    }

    public boolean p(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !b.b(str);
    }

    public void q(CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f58952a = cameraOnBoardingViewModel;
    }
}
