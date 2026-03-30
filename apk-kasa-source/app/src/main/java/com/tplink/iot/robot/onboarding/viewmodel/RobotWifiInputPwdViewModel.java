package com.tplink.iot.robot.onboarding.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotWifiInputPwdViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotWifiInputPwdViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "onBoardingViewModel", "Lpf0/j;", "s", "r", "", "o", "", "password", "q", "Landroidx/databinding/ObservableBoolean;", "a", "Landroidx/databinding/ObservableBoolean;", "p", "()Landroidx/databinding/ObservableBoolean;", "isNextEnable", "b", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiInputPwdViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isNextEnable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private RobotSetupViewModel onBoardingViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotWifiInputPwdViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.isNextEnable = new ObservableBoolean(false);
    }

    public final boolean o() {
        RobotSetupViewModel robotSetupViewModel = this.onBoardingViewModel;
        if (robotSetupViewModel == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel = null;
        }
        WirelessScanInfoBean chooseWifi = robotSetupViewModel.getChooseWifi();
        return kotlin.jvm.internal.j.c(chooseWifi != null ? chooseWifi.getKeyType() : null, "none");
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ObservableBoolean getIsNextEnable() {
        return this.isNextEnable;
    }

    public final boolean q(String password) {
        return (o() || vb0.b.b(password)) ? false : true;
    }

    public final void r() {
        RobotSetupViewModel robotSetupViewModel = this.onBoardingViewModel;
        RobotSetupViewModel robotSetupViewModel2 = null;
        if (robotSetupViewModel == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel = null;
        }
        if (!robotSetupViewModel.getIsSavePwd().get()) {
            RobotSetupViewModel robotSetupViewModel3 = this.onBoardingViewModel;
            if (robotSetupViewModel3 == null) {
                kotlin.jvm.internal.j.y("onBoardingViewModel");
            } else {
                robotSetupViewModel2 = robotSetupViewModel3;
            }
            g80.m.d(new WirelessInfoParams(robotSetupViewModel2.v1().get(), "", ""));
            return;
        }
        RobotSetupViewModel robotSetupViewModel4 = this.onBoardingViewModel;
        if (robotSetupViewModel4 == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
            robotSetupViewModel4 = null;
        }
        String str = robotSetupViewModel4.v1().get();
        RobotSetupViewModel robotSetupViewModel5 = this.onBoardingViewModel;
        if (robotSetupViewModel5 == null) {
            kotlin.jvm.internal.j.y("onBoardingViewModel");
        } else {
            robotSetupViewModel2 = robotSetupViewModel5;
        }
        g80.m.e(new WirelessInfoParams(str, robotSetupViewModel2.i1().get(), "wpa2_psk"));
    }

    public final void s(RobotSetupViewModel onBoardingViewModel) {
        kotlin.jvm.internal.j.h(onBoardingViewModel, "onBoardingViewModel");
        this.onBoardingViewModel = onBoardingViewModel;
    }
}
