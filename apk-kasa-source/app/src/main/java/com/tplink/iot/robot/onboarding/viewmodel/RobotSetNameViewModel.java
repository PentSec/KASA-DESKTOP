package com.tplink.iot.robot.onboarding.viewmodel;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplinkra.db.android.model.Device;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetNameViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetNameViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "", Device.DEVICE_NAME, "", "o", "Landroidx/databinding/ObservableBoolean;", "a", "Landroidx/databinding/ObservableBoolean;", "p", "()Landroidx/databinding/ObservableBoolean;", "isNextEnable", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetNameViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isNextEnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSetNameViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.isNextEnable = new ObservableBoolean(true);
    }

    public final boolean o(String deviceName) {
        int length;
        kotlin.jvm.internal.j.h(deviceName, "deviceName");
        try {
            Charset charsetForName = Charset.forName("UTF-8");
            kotlin.jvm.internal.j.g(charsetForName, "forName(charsetName)");
            byte[] bytes = deviceName.getBytes(charsetForName);
            kotlin.jvm.internal.j.g(bytes, "this as java.lang.String).getBytes(charset)");
            length = bytes.length;
        } catch (Exception e11) {
            e11.printStackTrace();
            length = 0;
        }
        return 1 <= length && length < 33;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ObservableBoolean getIsNextEnable() {
        return this.isNextEnable;
    }
}
