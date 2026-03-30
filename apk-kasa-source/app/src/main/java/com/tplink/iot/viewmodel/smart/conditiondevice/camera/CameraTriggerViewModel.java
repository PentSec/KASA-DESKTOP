package com.tplink.iot.viewmodel.smart.conditiondevice.camera;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.viewmodel.smart.conditiondevice.DeviceTriggerBaseViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import p20.a;

/* JADX INFO: compiled from: CameraTriggerViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R'\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/conditiondevice/camera/CameraTriggerViewModel;", "Lcom/tplink/iot/viewmodel/smart/conditiondevice/DeviceTriggerBaseViewModel;", "Lpf0/j;", "z", "", "e", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "f", "Landroidx/lifecycle/MutableLiveData;", "y", "()Landroidx/lifecycle/MutableLiveData;", "requestTapoCareNeedPayFuncEvent", "Landroid/app/Application;", "application", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraTriggerViewModel extends DeviceTriggerBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<a<Integer>> requestTapoCareNeedPayFuncEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraTriggerViewModel(Application application, TPBaseDeviceContext<?> baseDeviceContext) {
        super(application, baseDeviceContext);
        j.h(application, "application");
        j.h(baseDeviceContext, "baseDeviceContext");
        String deviceIdMD5 = baseDeviceContext.getDeviceIdMD5();
        j.g(deviceIdMD5, "baseDeviceContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.requestTapoCareNeedPayFuncEvent = new MutableLiveData<>();
    }

    public final MutableLiveData<a<Integer>> y() {
        return this.requestTapoCareNeedPayFuncEvent;
    }

    public final void z() {
        BaseALIoTDevice ioTDevice = r().getIoTDevice();
        if (!(ioTDevice != null && ioTDevice.isKasa()) && c.c(this.mDeviceIdMD5) == null) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.mDeviceIdMD5);
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isOnline()) {
                c.b(this.mDeviceIdMD5).k(RxJavaTransformersKt.i(this.requestTapoCareNeedPayFuncEvent)).L0();
            }
        }
    }
}
