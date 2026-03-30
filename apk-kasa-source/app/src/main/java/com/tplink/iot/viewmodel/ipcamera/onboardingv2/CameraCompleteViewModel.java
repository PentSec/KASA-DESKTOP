package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCompleteViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f58943a;

    public CameraCompleteViewModel(@NonNull Application application) {
        super(application);
        this.f58943a = new ObservableBoolean(false);
    }

    public int o(DeviceModel deviceModel) {
        return (!c.G(deviceModel) || c.R(deviceModel)) ? 4 : 0;
    }
}
