package com.tplink.iot.devices.switches.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchInstallGuideViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/switches/viewmodel/SwitchInstallGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", Device.DEVICE_MODEL, "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchInstallGuideViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String deviceModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchInstallGuideViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        this.deviceModel = deviceModel == null ? "" : deviceModel;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }
}
