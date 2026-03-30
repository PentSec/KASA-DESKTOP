package com.tplink.iot.viewmodel.ipcamera;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libcloud.repository.TCAccountRepository;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraPreviewViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004J\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\bJ\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u00020\u000eH\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "w", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/iot/cloud/bean/cloudvideo/common/OrderInfo;", "y", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/cloud/context/TCAccountBean;", "z", "Lpf0/j;", "C", "B", "onCleared", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tpCameraClientManager", "Lio/reactivex/disposables/b;", "b", "Lio/reactivex/disposables/b;", "mCameraListRefreshDisposable", "c", "Landroidx/lifecycle/MediatorLiveData;", "mCameraListLiveData", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "d", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "firmwareManager", "e", "mCloudOrderLiveData", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "f", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "mCloudVideoRepository", "Lcom/tplink/libcloud/repository/TCAccountRepository;", "g", "Lcom/tplink/libcloud/repository/TCAccountRepository;", "mAccountRepository", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tpCameraClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mCameraListRefreshDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<BaseALIoTDevice>> mCameraListLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FirmwareManager firmwareManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<OrderInfo>> mCloudOrderLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CloudVideoRepository mCloudVideoRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TCAccountRepository mAccountRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreviewViewModel(Application application) {
        super(application);
        j.h(application, "application");
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveData = new MediatorLiveData<>();
        this.mCameraListLiveData = mediatorLiveData;
        MediatorLiveData<List<OrderInfo>> mediatorLiveData2 = new MediatorLiveData<>();
        this.mCloudOrderLiveData = mediatorLiveData2;
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, TPIoTClientManager.class);
        j.g(aVarA, "create(accountContext, T…lientManager::class.java)");
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.tpCameraClientManager = tPIoTClientManager;
        s7.a aVarA2 = s7.b.a(aVarG, FirmwareManager.class);
        j.g(aVarA2, "create(accountContext, F…mwareManager::class.java)");
        this.firmwareManager = (FirmwareManager) aVarA2;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = tPIoTClientManager.Q0();
        final l<List<BaseALIoTDevice>, pf0.j> lVar = new l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (BaseALIoTDevice device : list) {
                        if (device.isCamera()) {
                            j.g(device, "device");
                            arrayList.add(device);
                        }
                    }
                    CameraPreviewViewModel.this.mCameraListLiveData.postValue(arrayList);
                }
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraPreviewViewModel.s(lVar, obj);
            }
        });
        s7.a aVarA3 = s7.b.a(aVarG, CloudVideoRepository.class);
        j.g(aVarA3, "create(accountContext, C…eoRepository::class.java)");
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) aVarA3;
        this.mCloudVideoRepository = cloudVideoRepository;
        MutableLiveData<List<OrderInfo>> mutableLiveDataA0 = cloudVideoRepository.A0();
        final l<List<OrderInfo>, pf0.j> lVar2 = new l<List<OrderInfo>, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<OrderInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<OrderInfo> list) {
                CameraPreviewViewModel.this.mCloudOrderLiveData.postValue(list);
            }
        };
        mediatorLiveData2.addSource(mutableLiveDataA0, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraPreviewViewModel.t(lVar2, obj);
            }
        });
        s7.a aVarA4 = s7.b.a(aVarG, TCAccountRepository.class);
        j.g(aVarA4, "create(accountContext, T…ntRepository::class.java)");
        this.mAccountRepository = (TCAccountRepository) aVarA4;
    }

    private final boolean A() {
        return wb0.b.i(getApplication()) && wb0.b.h(getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B() {
        this.firmwareManager.R();
    }

    public final void C() {
        io.reactivex.disposables.b bVar = this.mCameraListRefreshDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        q<Boolean> qVarR0 = this.tpCameraClientManager.A2(h.b(), A()).D0(new t20.b()).R0(jf0.a.c());
        final CameraPreviewViewModel$refreshCameraList$1 cameraPreviewViewModel$refreshCameraList$1 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel$refreshCameraList$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        this.mCameraListRefreshDisposable = qVarR0.E(new g() { // from class: com.tplink.iot.viewmodel.ipcamera.c
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewViewModel.D(cameraPreviewViewModel$refreshCameraList$1, obj);
            }
        }).L0();
        q qVarH0 = q.h0(1);
        final l<Integer, pf0.j> lVar = new l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel$refreshCameraList$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                this.this$0.B();
            }
        };
        qVarH0.G(new g() { // from class: com.tplink.iot.viewmodel.ipcamera.d
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewViewModel.E(lVar, obj);
            }
        }).R0(jf0.a.c()).L0();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.mCameraListRefreshDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final MediatorLiveData<List<BaseALIoTDevice>> w() {
        return this.mCameraListLiveData;
    }

    public final MutableLiveData<List<OrderInfo>> y() {
        return this.mCloudOrderLiveData;
    }

    public final LiveData<TCAccountBean> z() {
        return this.mAccountRepository.g0();
    }
}
