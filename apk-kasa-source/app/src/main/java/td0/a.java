package td0;

import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.common.DeviceState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceStateExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0000\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/tplinkra/iot/devices/common/DeviceState;", "Lpf0/j;", "b", "", "a", "c", "", "Ljava/lang/String;", "TAG", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90086a;

    static {
        String simpleName = DeviceState.class.getSimpleName();
        j.g(simpleName, "DeviceState::class.java.simpleName");
        f90086a = simpleName;
    }

    public static final boolean a(DeviceState deviceState) {
        j.h(deviceState, "<this>");
        String str = f90086a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("hasMaxConnectionUnavailableCount: ");
        Integer connectionUnavailableCount = deviceState.getConnectionUnavailableCount();
        j.g(connectionUnavailableCount, "connectionUnavailableCount");
        sb2.append(connectionUnavailableCount.intValue() >= 2 ? "true" : "false");
        r.a(str, sb2.toString());
        Integer connectionUnavailableCount2 = deviceState.getConnectionUnavailableCount();
        j.g(connectionUnavailableCount2, "connectionUnavailableCount");
        return connectionUnavailableCount2.intValue() >= 2;
    }

    public static final void b(DeviceState deviceState) {
        j.h(deviceState, "<this>");
        if (System.currentTimeMillis() > deviceState.getLastConnectionUnavailableTime().longValue() + ((long) PlaybackException.ERROR_CODE_IO_UNSPECIFIED) && !deviceState.isIgnoreConnectionUnavailableTracking().booleanValue()) {
            deviceState.setConnectionUnavailableCount(Integer.valueOf(deviceState.getConnectionUnavailableCount().intValue() + 1));
            deviceState.setLastConnectionUnavailableTime(Long.valueOf(System.currentTimeMillis()));
        }
        r.a(f90086a, "incrementConnectionUnavailableCount: " + deviceState.getConnectionUnavailableCount());
    }

    public static final void c(DeviceState deviceState) {
        j.h(deviceState, "<this>");
        r.a(f90086a, "resetConnectionUnavailableCount");
        deviceState.setConnectionUnavailableCount(0);
    }
}
