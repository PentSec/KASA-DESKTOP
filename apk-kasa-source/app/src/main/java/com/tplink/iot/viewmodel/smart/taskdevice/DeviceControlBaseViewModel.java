package com.tplink.iot.viewmodel.smart.taskdevice;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import bg0.d;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import n7.b;
import pf0.f;

/* JADX INFO: compiled from: DeviceControlBaseViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010!\u001a\u00020 \u0012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\n¢\u0006\u0004\b\"\u0010#J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004R\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00028DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "getThingModel", "", "serviceId", "", "t", "propertyId", "s", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "b", "Lbg0/d;", "p", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "c", "Lpf0/f;", "q", "()Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "mThingModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "getBaseALIoTDevice", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "r", "()Z", "isDeviceOnline", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class DeviceControlBaseViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f62285d = {m.h(new PropertyReference1Impl(DeviceControlBaseViewModel.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d mThingCloudRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mThingModel;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, ThingCloudRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingCloudRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libiotcloud.repository.ThingCloudRepository, java.lang.Object, s7.a] */
        public a(b bVar) {
            ?? A = s7.b.a(bVar, ThingCloudRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThingCloudRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceControlBaseViewModel(Application application, TPBaseDeviceContext<?> mBaseDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(mBaseDeviceContext, "mBaseDeviceContext");
        this.mBaseDeviceContext = mBaseDeviceContext;
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mThingCloudRepository = new a(aVarG);
        this.mThingModel = kotlin.b.b(new yf0.a<ThingModel>() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.DeviceControlBaseViewModel$mThingModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ThingModel invoke() {
                return this.this$0.getThingModel();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThingModel getThingModel() {
        ThingModel thingModel = this.mBaseDeviceContext.getThingModel();
        if (thingModel == null) {
            String thingModelId = this.mBaseDeviceContext.getThingModelId();
            thingModel = thingModelId != null ? p().x0(thingModelId) : null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ThingModel Of [");
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        sb2.append(ioTDevice != null ? ioTDevice.getDeviceName() : null);
        sb2.append("]: ");
        sb2.append(xc0.b.k(thingModel));
        qb0.a.q("Smart", sb2.toString());
        return thingModel;
    }

    private final ThingCloudRepository p() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, f62285d[0]);
    }

    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.mBaseDeviceContext.getIoTDevice();
    }

    protected final ThingModel q() {
        return (ThingModel) this.mThingModel.getValue();
    }

    public final boolean r() {
        BaseALIoTDevice ioTDevice = this.mBaseDeviceContext.getIoTDevice();
        return ioTDevice != null && ioTDevice.isOnline();
    }

    public final boolean s(String propertyId) {
        if (propertyId == null) {
            return false;
        }
        ThingModel thingModelQ = q();
        return (thingModelQ != null ? thingModelQ.getThingProperty(propertyId) : null) != null;
    }

    public final boolean t(String serviceId) {
        if (serviceId == null) {
            return false;
        }
        ThingModel thingModelQ = q();
        return (thingModelQ != null ? thingModelQ.getThingService(serviceId) : null) != null;
    }
}
