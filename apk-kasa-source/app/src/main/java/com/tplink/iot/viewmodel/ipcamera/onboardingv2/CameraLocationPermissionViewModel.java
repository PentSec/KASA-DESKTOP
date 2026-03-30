package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class CameraLocationPermissionViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f58951a;

    public CameraLocationPermissionViewModel(@NonNull Application application) {
        super(application);
        this.f58951a = false;
    }

    public boolean o() {
        return this.f58951a;
    }

    public void p(boolean z11) {
        this.f58951a = z11;
    }
}
