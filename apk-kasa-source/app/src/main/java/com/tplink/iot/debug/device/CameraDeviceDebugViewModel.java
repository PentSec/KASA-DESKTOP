package com.tplink.iot.debug.device;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraDeviceDebugViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR#\u0010\u0015\u001a\n \n*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R'\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/debug/device/CameraDeviceDebugViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtapocameranetwork/model/LocationInfo;", "locationInfo", "Lpf0/j;", "setLocationInfo", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "mCameraDeviceContext", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "", "kotlin.jvm.PlatformType", "mDeviceIdMD5", "Ljava/lang/String;", "", "isCameraHub", "Z", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mCameraHubSettingRepository$delegate", "Lpf0/f;", "getMCameraHubSettingRepository", "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mCameraHubSettingRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "requestEvent", "Landroidx/lifecycle/MutableLiveData;", "getRequestEvent", "()Landroidx/lifecycle/MutableLiveData;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraDeviceDebugViewModel extends AndroidViewModel {
    private final boolean isCameraHub;
    private final TPCameraDeviceContext mCameraDeviceContext;

    /* JADX INFO: renamed from: mCameraHubSettingRepository$delegate, reason: from kotlin metadata */
    private final pf0.f mCameraHubSettingRepository;
    private final String mDeviceIdMD5;
    private final MutableLiveData<p20.a<Integer>> requestEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraDeviceDebugViewModel(Application application, TPCameraDeviceContext mCameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(mCameraDeviceContext, "mCameraDeviceContext");
        this.mCameraDeviceContext = mCameraDeviceContext;
        this.mDeviceIdMD5 = mCameraDeviceContext.getDeviceIdMD5();
        ALCameraDevice ioTDevice = mCameraDeviceContext.getIoTDevice();
        boolean z11 = false;
        if (ioTDevice != null && ioTDevice.isCameraHub()) {
            z11 = true;
        }
        this.isCameraHub = z11;
        this.mCameraHubSettingRepository = kotlin.b.b(new yf0.a<CameraHubSettingRepository>() { // from class: com.tplink.iot.debug.device.CameraDeviceDebugViewModel$mCameraHubSettingRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CameraHubSettingRepository invoke() {
                return (CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.this$0.mDeviceIdMD5, CameraHubSettingRepository.class);
            }
        });
        this.requestEvent = new MutableLiveData<>();
    }

    private final CameraHubSettingRepository getMCameraHubSettingRepository() {
        return (CameraHubSettingRepository) this.mCameraHubSettingRepository.getValue();
    }

    public final MutableLiveData<p20.a<Integer>> getRequestEvent() {
        return this.requestEvent;
    }

    public final void setLocationInfo(LocationInfo locationInfo) {
        kotlin.jvm.internal.j.h(locationInfo, "locationInfo");
        if (this.isCameraHub) {
            getMCameraHubSettingRepository().f1(locationInfo).f(RxJavaTransformersKt.e(this.requestEvent)).C();
        }
    }
}
