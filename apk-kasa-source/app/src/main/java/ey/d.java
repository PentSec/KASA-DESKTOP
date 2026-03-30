package ey;

import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Ley/d;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTriggers", "", "b", "c", "a", "Lkotlin/Function0;", "Lyf0/a;", "mThingTriggersAccessor", "<init>", "(Lyf0/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<List<SmartThingTrigger>> mThingTriggersAccessor;

    /* JADX WARN: Multi-variable type inference failed */
    public d(yf0.a<? extends List<? extends SmartThingTrigger>> mThingTriggersAccessor) {
        kotlin.jvm.internal.j.h(mThingTriggersAccessor, "mThingTriggersAccessor");
        this.mThingTriggersAccessor = mThingTriggersAccessor;
    }

    private final boolean b(BaseALIoTDevice device, List<? extends SmartThingTrigger> thingTriggers) {
        boolean z11;
        Iterator<? extends SmartThingTrigger> it = thingTriggers.iterator();
        do {
            z11 = false;
            if (!it.hasNext()) {
                return false;
            }
            SmartThingTrigger next = it.next();
            if (kotlin.jvm.internal.j.c(device.getDeviceId(), next.getThingName())) {
                ThingEventParams event = next.getEvent();
                if (kotlin.jvm.internal.j.c(event != null ? event.getName() : null, "ringEvent")) {
                    z11 = true;
                }
            }
        } while (!z11);
        return true;
    }

    private final boolean c(BaseALIoTDevice device, List<? extends SmartThingTrigger> thingTriggers) {
        boolean z11;
        Iterator<? extends SmartThingTrigger> it = thingTriggers.iterator();
        do {
            z11 = false;
            if (!it.hasNext()) {
                return false;
            }
            SmartThingTrigger next = it.next();
            if (kotlin.jvm.internal.j.c(device.getDeviceId(), next.getThingName()) && SmartThingTriggerUtils.f57747a.s(next)) {
                z11 = true;
            }
        } while (!z11);
        return true;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if (!device.isHub()) {
            return true;
        }
        List<SmartThingTrigger> listInvoke = this.mThingTriggersAccessor.invoke();
        if (device.isCameraHub()) {
            if (!b(device, listInvoke)) {
                return true;
            }
        } else if (!c(device, listInvoke)) {
            return true;
        }
        return false;
    }
}
