package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectTypeViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f58949a;

    public CameraConnectTypeViewModel(@NonNull Application application) {
        super(application);
        this.f58949a = new ObservableBoolean(true);
    }
}
