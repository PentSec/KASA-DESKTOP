package com.tplink.iot.Utils.extension;

import androidx.lifecycle.LiveData;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: DelegateUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\"\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0003*\u0006\u0012\u0002\b\u00030\b\u001a\u0016\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u0003*\u00020\n¨\u0006\r"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "", "deviceIdMD5", "Lbg0/d;", "", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "b", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class DelegateUtilsKt {

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001d\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0096\u0002R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/Utils/extension/DelegateUtilsKt$a", "Lbg0/d;", "", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "thisRef", "Lfg0/j;", "property", "b", "a", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, IoTComponentProxyRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final IoTComponentProxyRepository mRepoValue;

        a(ThingContext thingContext) {
            com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTComponentProxyRepository.class);
            kotlin.jvm.internal.j.g(bVarC, "create(this@componentPro…xyRepository::class.java)");
            this.mRepoValue = (IoTComponentProxyRepository) bVarC;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IoTComponentProxyRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    public static final bg0.d<Object, LiveData<BaseALIoTDevice>> a(TPBaseDeviceContext<?> tPBaseDeviceContext) {
        kotlin.jvm.internal.j.h(tPBaseDeviceContext, "<this>");
        return new DelegateUtilsKt$baseALIoTDeviceLiveData$2(tPBaseDeviceContext);
    }

    public static final bg0.d<Object, LiveData<BaseALIoTDevice>> b(TPIoTClientManager tPIoTClientManager, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(tPIoTClientManager, "<this>");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        return new DelegateUtilsKt$baseALIoTDeviceLiveData$1(tPIoTClientManager, deviceIdMD5);
    }

    public static final bg0.d<Object, IoTComponentProxyRepository> c(ThingContext thingContext) {
        kotlin.jvm.internal.j.h(thingContext, "<this>");
        return new a(thingContext);
    }
}
