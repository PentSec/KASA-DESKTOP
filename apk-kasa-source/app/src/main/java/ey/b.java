package ey;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingService;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\f"}, d2 = {"Ley/b;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "a", "Lkotlin/Function1;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "Lyf0/l;", "mThingModelAccessor", "<init>", "(Lyf0/l;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yf0.l<BaseALIoTDevice, ThingModel> mThingModelAccessor;

    /* JADX WARN: Multi-variable type inference failed */
    public b(yf0.l<? super BaseALIoTDevice, ? extends ThingModel> mThingModelAccessor) {
        kotlin.jvm.internal.j.h(mThingModelAccessor, "mThingModelAccessor");
        this.mThingModelAccessor = mThingModelAccessor;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        ThingModel thingModelInvoke = this.mThingModelAccessor.invoke(device);
        if (thingModelInvoke == null) {
            return false;
        }
        List<ThingProperty> properties = thingModelInvoke.getProperties();
        boolean z11 = !(properties == null || properties.isEmpty());
        List<ThingService> services = thingModelInvoke.getServices();
        return z11 || ((services == null || services.isEmpty()) ^ true);
    }
}
