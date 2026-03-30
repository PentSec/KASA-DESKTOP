package com.tplink.iot.viewmodel.cloudvideo;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.tplink.iot.cloud.bean.cloudvideo.common.CloudVideoDevice;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoDevicesResultV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CloudVideoDeviceListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b!\u0010\"J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000fR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoDeviceListViewModel;", "Landroidx/lifecycle/ViewModel;", "Lpf0/j;", "z", "I", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "a", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "cloudVideoRepository", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tplink/iot/cloud/bean/cloudvideo/common/CloudVideoDevice;", "b", "Landroidx/lifecycle/MutableLiveData;", "y", "()Landroidx/lifecycle/MutableLiveData;", "deviceListLivaData", "", "c", "F", "errorLiveData", "d", "G", "loadingLiveData", "Landroidx/lifecycle/MediatorLiveData;", "e", "Landroidx/lifecycle/MediatorLiveData;", "H", "()Landroidx/lifecycle/MediatorLiveData;", "orderInfosFlagLiveData", "f", "Z", "showed", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudVideoDeviceListViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CloudVideoRepository cloudVideoRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<CloudVideoDevice>> deviceListLivaData = new MutableLiveData<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> errorLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> orderInfosFlagLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private volatile boolean showed;

    public CloudVideoDeviceListViewModel() {
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.orderInfosFlagLiveData = mediatorLiveData;
        s7.a aVarA = s7.b.a(u10.a.g(), CloudVideoRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(accountContext,\n …eoRepository::class.java)");
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) aVarA;
        this.cloudVideoRepository = cloudVideoRepository;
        MutableLiveData<List<OrderInfo>> mutableLiveDataA0 = cloudVideoRepository.A0();
        final yf0.l<List<OrderInfo>, pf0.j> lVar = new yf0.l<List<OrderInfo>, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel.1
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
                boolean z11 = false;
                if (list != null && list.size() > 0) {
                    for (OrderInfo orderInfo : list) {
                        if (orderInfo != null && orderInfo.getTrial() == 0 && kotlin.jvm.internal.j.c("active", orderInfo.getStatus())) {
                            z11 = true;
                        }
                    }
                }
                CloudVideoDeviceListViewModel.this.H().postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveData.addSource(mutableLiveDataA0, new Observer() { // from class: com.tplink.iot.viewmodel.cloudvideo.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudVideoDeviceListViewModel.u(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(CloudVideoDeviceListViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.loadingLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Boolean> F() {
        return this.errorLiveData;
    }

    public final MutableLiveData<Boolean> G() {
        return this.loadingLiveData;
    }

    public final MediatorLiveData<Boolean> H() {
        return this.orderInfosFlagLiveData;
    }

    public final void I() {
        this.cloudVideoRepository.B0().o0(bf0.a.a()).L0();
    }

    public final MutableLiveData<List<CloudVideoDevice>> y() {
        return this.deviceListLivaData;
    }

    public final void z() {
        ze0.q<CloudVideoDevicesResultV2> qVarR0 = this.cloudVideoRepository.r0();
        final CloudVideoDeviceListViewModel$getDevices$1 cloudVideoDeviceListViewModel$getDevices$1 = new yf0.l<CloudVideoDevicesResultV2, List<CloudVideoDevice>>() { // from class: com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel$getDevices$1
            @Override // yf0.l
            public final List<CloudVideoDevice> invoke(CloudVideoDevicesResultV2 it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.getDeviceList();
            }
        };
        ze0.q<R> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.cloudvideo.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudVideoDeviceListViewModel.A(cloudVideoDeviceListViewModel$getDevices$1, obj);
            }
        });
        final yf0.l<List<CloudVideoDevice>, pf0.j> lVar = new yf0.l<List<CloudVideoDevice>, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel$getDevices$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<CloudVideoDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CloudVideoDevice> it) {
                ALKasaDevice ioTDevice;
                kotlin.jvm.internal.j.g(it, "it");
                for (CloudVideoDevice cloudVideoDevice : it) {
                    if (kotlin.jvm.internal.j.c(cloudVideoDevice.getDeviceType(), EnumDeviceType.KASA_CAMERA.getDeviceType())) {
                        KasaDeviceContext kasaDeviceContextC1 = TPIoTClientManager.C1(ac0.a.h(cloudVideoDevice.getDeviceId()));
                        cloudVideoDevice.setDeviceMac((kasaDeviceContextC1 == null || (ioTDevice = kasaDeviceContextC1.getIoTDevice()) == null) ? null : ioTDevice.getDeviceMac());
                    }
                }
                this.this$0.y().postValue(it);
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.b
            @Override // df0.g
            public final void accept(Object obj) {
                CloudVideoDeviceListViewModel.B(lVar, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar2 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel$getDevices$3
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
                if (this.this$0.showed) {
                    return;
                }
                this.this$0.G().postValue(Boolean.TRUE);
                this.this$0.showed = true;
            }
        };
        ze0.q qVarA = qVarG.H(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.c
            @Override // df0.g
            public final void accept(Object obj) {
                CloudVideoDeviceListViewModel.C(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.cloudvideo.d
            @Override // df0.a
            public final void run() {
                CloudVideoDeviceListViewModel.D(this.f58061a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.cloudvideo.CloudVideoDeviceListViewModel$getDevices$5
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
                this.this$0.F().postValue(Boolean.TRUE);
            }
        };
        qVarA.E(new df0.g() { // from class: com.tplink.iot.viewmodel.cloudvideo.e
            @Override // df0.g
            public final void accept(Object obj) {
                CloudVideoDeviceListViewModel.E(lVar3, obj);
            }
        }).L0();
    }
}
