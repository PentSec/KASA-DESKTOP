package ey;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0012"}, d2 = {"Ley/e;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "kasaSwitch", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTriggers", "", "b", "device", "a", "Lkotlin/Function0;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "Lyf0/a;", "mSmartInfoAccess", "mThingTriggersAccessor", "<init>", "(Lyf0/a;Lyf0/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<SmartInfo> mSmartInfoAccess;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final yf0.a<List<SmartThingTrigger>> mThingTriggersAccessor;

    /* JADX WARN: Multi-variable type inference failed */
    public e(yf0.a<? extends SmartInfo> mSmartInfoAccess, yf0.a<? extends List<? extends SmartThingTrigger>> mThingTriggersAccessor) {
        kotlin.jvm.internal.j.h(mSmartInfoAccess, "mSmartInfoAccess");
        kotlin.jvm.internal.j.h(mThingTriggersAccessor, "mThingTriggersAccessor");
        this.mSmartInfoAccess = mSmartInfoAccess;
        this.mThingTriggersAccessor = mThingTriggersAccessor;
    }

    private final boolean b(BaseALIoTDevice kasaSwitch, List<? extends SmartThingTrigger> thingTriggers) {
        for (SmartThingTrigger smartThingTrigger : thingTriggers) {
            if (TextUtils.equals(smartThingTrigger.getThingName(), kasaSwitch.getDeviceId())) {
                boolean z11 = SmartThingTriggerUtils.z(smartThingTrigger);
                SmartInfo smartInfoInvoke = this.mSmartInfoAccess.invoke();
                return z11 || com.tplink.iot.view.smart.utils.h.g(smartInfoInvoke) > 1 || com.tplink.iot.view.smart.utils.h.a(smartInfoInvoke) >= 1;
            }
        }
        return false;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if (qz.a.f(device)) {
            return !b(device, this.mThingTriggersAccessor.invoke());
        }
        return true;
    }
}
