package ey;

import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\u000f"}, d2 = {"Ley/g;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTriggers", "", "b", "a", "Lkotlin/Function0;", "Lyf0/a;", "mThingTriggersAccessor", "<init>", "(Lyf0/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<List<SmartThingTrigger>> mThingTriggersAccessor;

    /* JADX WARN: Multi-variable type inference failed */
    public g(yf0.a<? extends List<? extends SmartThingTrigger>> mThingTriggersAccessor) {
        kotlin.jvm.internal.j.h(mThingTriggersAccessor, "mThingTriggersAccessor");
        this.mThingTriggersAccessor = mThingTriggersAccessor;
    }

    private final boolean b(BaseALIoTDevice device, List<? extends SmartThingTrigger> thingTriggers) {
        List<? extends SmartThingTrigger> list = thingTriggers;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.j.c(((SmartThingTrigger) it.next()).getThingName(), device.getDeviceId())) {
                return true;
            }
        }
        return false;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if (device.isTapoProtocolSwitch()) {
            return !b(device, this.mThingTriggersAccessor.invoke());
        }
        return true;
    }
}
