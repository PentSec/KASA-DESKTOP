package com.tplink.iot.robot.onboarding.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.databinding.ObservableBoolean;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.libtapocameranetwork.model.Wifi;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotWifiManualInputPwdViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\f\u001a\u00020\u0004R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotWifiManualInputPwdViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "onBoardingViewModel", "Lpf0/j;", "s", "", "password", "", "q", "ssid", "r", "o", "a", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "Landroidx/databinding/ObservableBoolean;", "b", "Landroidx/databinding/ObservableBoolean;", "p", "()Landroidx/databinding/ObservableBoolean;", "isNextEnable", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiManualInputPwdViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private RobotSetupViewModel onBoardingViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isNextEnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotWifiManualInputPwdViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.isNextEnable = new ObservableBoolean(false);
    }

    public final void o() {
        RobotSetupViewModel robotSetupViewModel = this.onBoardingViewModel;
        RobotSetupViewModel robotSetupViewModel2 = null;
        if (robotSetupViewModel == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel = null;
        }
        String str = robotSetupViewModel.v1().get();
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        RobotSetupViewModel robotSetupViewModel3 = this.onBoardingViewModel;
        if (robotSetupViewModel3 == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel3 = null;
        }
        String str2 = robotSetupViewModel3.i1().get();
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        kotlin.jvm.internal.j.e(str);
        kotlin.jvm.internal.j.e(str2);
        Wifi wifi = new Wifi(str, "", 4, 3, 0, str2);
        if (TextUtils.isEmpty(str2)) {
            wifi = new Wifi(str, "", 0, 0, 0, "");
        }
        RobotSetupViewModel robotSetupViewModel4 = this.onBoardingViewModel;
        if (robotSetupViewModel4 == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel4 = null;
        }
        robotSetupViewModel4.v1().set(!TextUtils.isEmpty(wifi.getSsid()) ? wifi.getSsid() : "");
        RobotSetupViewModel robotSetupViewModel5 = this.onBoardingViewModel;
        if (robotSetupViewModel5 == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
        } else {
            robotSetupViewModel2 = robotSetupViewModel5;
        }
        robotSetupViewModel2.i1().set(TextUtils.isEmpty(wifi.getPassword()) ? "" : wifi.getPassword());
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ObservableBoolean getIsNextEnable() {
        return this.isNextEnable;
    }

    public final boolean q(String password) {
        return (TextUtils.isEmpty(password) || vb0.b.b(password)) ? false : true;
    }

    public final boolean r(String ssid) {
        return (ssid == null || ssid.length() == 0) || ssid.length() > 64;
    }

    public final void s(RobotSetupViewModel onBoardingViewModel) {
        kotlin.jvm.internal.j.h(onBoardingViewModel, "onBoardingViewModel");
        this.onBoardingViewModel = onBoardingViewModel;
    }
}
