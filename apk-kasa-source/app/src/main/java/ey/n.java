package ey;

import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\u000f"}, d2 = {"Ley/n;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingActions", "", "b", "a", "Lkotlin/Function0;", "Lyf0/a;", "mThingActionsAccessor", "<init>", "(Lyf0/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<List<SmartThingAction>> mThingActionsAccessor;

    /* JADX WARN: Multi-variable type inference failed */
    public n(yf0.a<? extends List<? extends SmartThingAction>> mThingActionsAccessor) {
        kotlin.jvm.internal.j.h(mThingActionsAccessor, "mThingActionsAccessor");
        this.mThingActionsAccessor = mThingActionsAccessor;
    }

    private final boolean b(BaseALIoTDevice device, List<? extends SmartThingAction> thingActions) {
        for (SmartThingAction smartThingAction : thingActions) {
            if (kotlin.jvm.internal.j.c(device.getDeviceId(), smartThingAction.getThingName())) {
                ThingServiceParams service = smartThingAction.getService();
                if (kotlin.jvm.internal.j.c("ring", service != null ? service.getServiceId() : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if (device.isHub()) {
            return !b(device, this.mThingActionsAccessor.invoke());
        }
        return true;
    }
}
