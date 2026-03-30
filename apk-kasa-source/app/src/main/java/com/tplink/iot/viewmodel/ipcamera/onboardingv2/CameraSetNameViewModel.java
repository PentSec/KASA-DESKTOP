package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSetNameViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f59013a;

    public CameraSetNameViewModel(@NonNull Application application) {
        super(application);
        this.f59013a = new ObservableBoolean(true);
    }

    public boolean o(String str) {
        int length;
        try {
            length = str.getBytes("UTF-8").length;
        } catch (Exception e11) {
            e11.printStackTrace();
            length = 0;
        }
        return length > 0 && length <= 32;
    }
}
