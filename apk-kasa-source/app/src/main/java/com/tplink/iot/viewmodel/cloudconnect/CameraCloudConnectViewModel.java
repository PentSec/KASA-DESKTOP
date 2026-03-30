package com.tplink.iot.viewmodel.cloudconnect;

import android.app.Application;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.repository.TCDeviceRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraCloudConnectViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b-\u0010.J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/iot/viewmodel/cloudconnect/CameraCloudConnectViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "y", "Lpf0/j;", "B", "K", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "a", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "", "b", "Ljava/lang/String;", "tag", "Lio/reactivex/disposables/b;", "c", "Lio/reactivex/disposables/b;", "startConnectCloudDisposable", "Lcom/tplink/libcloud/repository/TCDeviceRepository;", "d", "Lcom/tplink/libcloud/repository/TCDeviceRepository;", "deviceRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tpCameraClientManager", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "f", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Lp20/a;", "", "g", "Landroidx/lifecycle/MutableLiveData;", "z", "()Landroidx/lifecycle/MutableLiveData;", "connectSuccess", "i", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "connecting", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCloudConnectViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext cameraDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b startConnectCloudDisposable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TCDeviceRepository deviceRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tpCameraClientManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ThingCloudRepository mThingCloudRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> connectSuccess;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> connecting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraCloudConnectViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.cameraDeviceContext = cameraDeviceContext;
        this.tag = "CameraCloudConnectViewModel";
        this.connectSuccess = new MutableLiveData<>();
        this.connecting = new MutableLiveData<>();
        p7.b bVarC = s7.b.c(cameraDeviceContext.getTcAccountContext());
        kotlin.jvm.internal.j.g(bVarC, "of(cameraDeviceContext.tcAccountContext)");
        p7.a aVarA = bVarC.a(TCDeviceRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "repositoryProvider.get(T…ceRepository::class.java)");
        this.deviceRepository = (TCDeviceRepository) aVarA;
        s7.a aVarA2 = s7.b.a(cameraDeviceContext.getTcAccountContext(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(cameraDeviceConte…lientManager::class.java)");
        this.tpCameraClientManager = (TPIoTClientManager) aVarA2;
        p7.a aVarA3 = bVarC.a(ThingCloudRepository.class);
        kotlin.jvm.internal.j.g(aVarA3, "repositoryProvider.get(T…udRepository::class.java)");
        this.mThingCloudRepository = (ThingCloudRepository) aVarA3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(CameraCloudConnectViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.connecting.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(CameraCloudConnectViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.connecting.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Boolean> A() {
        return this.connecting;
    }

    public final void B() {
        ALCameraDevice ioTDevice = this.cameraDeviceContext.getIoTDevice();
        boolean z11 = true;
        if (!(ioTDevice != null && ioTDevice.isFirmwareSupportIoTCloud())) {
            TCDeviceRepository tCDeviceRepository = this.deviceRepository;
            ALCameraDevice cameraDevice = this.cameraDeviceContext.getCameraDevice();
            q<DeviceInfoResult> qVarC = tCDeviceRepository.C(cameraDevice != null ? cameraDevice.getDeviceId() : null);
            final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$5
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    this.this$0.A().postValue(Boolean.TRUE);
                }
            };
            q<DeviceInfoResult> qVarR0 = qVarC.H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.e
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraCloudConnectViewModel.G(lVar, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudconnect.f
                @Override // df0.a
                public final void run() {
                    CameraCloudConnectViewModel.H(this.f57989a);
                }
            }).R0(jf0.a.c());
            final l<DeviceInfoResult, pf0.j> lVar2 = new l<DeviceInfoResult, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$7
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(DeviceInfoResult deviceInfoResult) {
                    invoke2(deviceInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DeviceInfoResult info) {
                    kotlin.jvm.internal.j.h(info, "info");
                    qb0.a.c(this.this$0.tag, info);
                    this.this$0.z().postValue(new p20.a<>(Boolean.TRUE));
                }
            };
            df0.g<? super DeviceInfoResult> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.g
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraCloudConnectViewModel.I(lVar2, obj);
                }
            };
            final l<Throwable, pf0.j> lVar3 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$8
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable throwable) {
                    kotlin.jvm.internal.j.h(throwable, "throwable");
                    qb0.a.f(this.this$0.tag, Log.getStackTraceString(throwable));
                    this.this$0.z().postValue(new p20.a<>(Boolean.FALSE));
                }
            };
            this.startConnectCloudDisposable = qVarR0.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.h
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraCloudConnectViewModel.J(lVar3, obj);
                }
            });
            return;
        }
        final String deviceId = this.cameraDeviceContext.getDeviceId();
        if (deviceId != null && deviceId.length() != 0) {
            z11 = false;
        }
        if (z11) {
            MutableLiveData<Boolean> mutableLiveData = this.connecting;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            this.connectSuccess.postValue(new p20.a<>(bool));
            return;
        }
        q<List<ThingInfo>> qVarS = this.mThingCloudRepository.S();
        final l<io.reactivex.disposables.b, pf0.j> lVar4 = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.A().postValue(Boolean.TRUE);
            }
        };
        q<List<ThingInfo>> qVarR02 = qVarS.H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.a
            @Override // df0.g
            public final void accept(Object obj) {
                CameraCloudConnectViewModel.C(lVar4, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudconnect.b
            @Override // df0.a
            public final void run() {
                CameraCloudConnectViewModel.D(this.f57985a);
            }
        }).R0(jf0.a.c());
        final l<List<ThingInfo>, pf0.j> lVar5 = new l<List<ThingInfo>, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<ThingInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ThingInfo> thingInfoList) {
                kotlin.jvm.internal.j.g(thingInfoList, "thingInfoList");
                List<ThingInfo> list = thingInfoList;
                String str = deviceId;
                boolean z12 = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (kotlin.jvm.internal.j.c(str, ((ThingInfo) it.next()).getThingName())) {
                            z12 = true;
                            break;
                        }
                    }
                }
                qb0.a.d(this.this$0.tag, "IoT Thing List Found");
                this.this$0.z().postValue(new p20.a<>(Boolean.valueOf(z12)));
            }
        };
        df0.g<? super List<ThingInfo>> gVar2 = new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.c
            @Override // df0.g
            public final void accept(Object obj) {
                CameraCloudConnectViewModel.E(lVar5, obj);
            }
        };
        final l<Throwable, pf0.j> lVar6 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudconnect.CameraCloudConnectViewModel$startConnectCloud$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.f(this.this$0.tag, Log.getStackTraceString(th2));
                this.this$0.z().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        this.startConnectCloudDisposable = qVarR02.N0(gVar2, new df0.g() { // from class: com.tplink.iot.viewmodel.cloudconnect.d
            @Override // df0.g
            public final void accept(Object obj) {
                CameraCloudConnectViewModel.F(lVar6, obj);
            }
        });
    }

    public final void K() {
        io.reactivex.disposables.b bVar = this.startConnectCloudDisposable;
        if (bVar != null) {
            kotlin.jvm.internal.j.e(bVar);
            bVar.dispose();
            this.startConnectCloudDisposable = null;
        }
    }

    public final MutableLiveData<List<BaseALIoTDevice>> y() {
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = this.tpCameraClientManager.Q0();
        kotlin.jvm.internal.j.g(mutableLiveDataQ0, "tpCameraClientManager.allIoTDeviceLiveData");
        return mutableLiveDataQ0;
    }

    public final MutableLiveData<p20.a<Boolean>> z() {
        return this.connectSuccess;
    }
}
