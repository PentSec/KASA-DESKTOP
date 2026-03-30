package ey;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerDeviceValidators.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Ley/o;", "Ley/i;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "a", "Z", "isNoTriggerAndAction", "<init>", "(Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class o implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isNoTriggerAndAction;

    /* JADX INFO: compiled from: TriggerDeviceValidators.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Ley/o$a;", "Ley/o;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends o {
        public a() {
            super(false);
        }

        @Override // ey.o, ey.i
        public boolean a(BaseALIoTDevice device) {
            kotlin.jvm.internal.j.h(device, "device");
            return false;
        }
    }

    public o(boolean z11) {
        this.isNoTriggerAndAction = z11;
    }

    @Override // ey.i
    public boolean a(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        if ((device.isKasa() || device.isTapoRemodelKasaPlug()) && this.isNoTriggerAndAction) {
            return com.tplink.iot.view.smart.utils.h.y(device);
        }
        return false;
    }
}
