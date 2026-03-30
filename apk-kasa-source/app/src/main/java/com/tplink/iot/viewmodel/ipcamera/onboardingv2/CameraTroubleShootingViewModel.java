package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
public class CameraTroubleShootingViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField<String> f59026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableField<String> f59027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField<Drawable> f59028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField<String> f59029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField<String> f59030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField<Drawable> f59031f;

    public CameraTroubleShootingViewModel(@NonNull Application application) {
        super(application);
        this.f59026a = new ObservableField<>();
        this.f59027b = new ObservableField<>();
        this.f59028c = new ObservableField<>();
        this.f59029d = new ObservableField<>();
        this.f59030e = new ObservableField<>();
        this.f59031f = new ObservableField<>();
    }

    public void o(DeviceModel deviceModel) {
        this.f59026a.set(getApplication().getString(R.string.onboarding_new_ipc_check_your_network));
        this.f59027b.set(getApplication().getString(R.string.onboarding_new_ipc_check_your_network_hint));
        this.f59028c.set(getApplication().getResources().getDrawable(2131232445));
        this.f59029d.set(getApplication().getString(R.string.onBoarding_reset_camera_title));
        this.f59030e.set(c.A(deviceModel));
        this.f59031f.set(getApplication().getResources().getDrawable(c.B(deviceModel)));
    }
}
