package com.tplink.iot.viewmodel.smart;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import bg0.d;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import n7.b;

/* JADX INFO: compiled from: DeviceChooseViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/DeviceChooseViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "deviceContext", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "q", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "p", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "a", "Lbg0/d;", "o", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceChooseViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f62225b = {m.h(new PropertyReference1Impl(DeviceChooseViewModel.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mThingCloudRepository;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/DeviceChooseViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
    public DeviceChooseViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mThingCloudRepository = new a(aVarG);
    }

    private final ThingCloudRepository o() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, f62225b[0]);
    }

    private final ThingModel q(TPBaseDeviceContext<?> deviceContext) {
        String thingModelId;
        ThingModel thingModel;
        if (deviceContext == null || (thingModel = deviceContext.getThingModel()) == null) {
            return (deviceContext == null || (thingModelId = deviceContext.getThingModelId()) == null) ? null : o().x0(thingModelId);
        }
        return thingModel;
    }

    public final ThingModel p(BaseALIoTDevice device) {
        if (device == null) {
            return null;
        }
        return device.isKasa() ? q(TPIoTClientManager.C1(device.getDeviceIdMD5())) : device.isCameraObject() ? q(TPIoTClientManager.Y0(device.getDeviceIdMD5())) : device.isRobot() ? q(TPIoTClientManager.I1(device.getDeviceIdMD5())) : q(TPIoTClientManager.M1(device.getDeviceIdMD5()));
    }
}
