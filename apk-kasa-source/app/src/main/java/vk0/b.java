package vk0;

import androidx.core.location.LocationRequestCompat;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.i;

/* JADX INFO: compiled from: DefaultInterfaceTemporal.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends c implements org.threeten.bp.temporal.a {
    public org.threeten.bp.temporal.a minus(e eVar) {
        return eVar.subtractFrom(this);
    }

    public org.threeten.bp.temporal.a plus(e eVar) {
        return eVar.addTo(this);
    }

    public org.threeten.bp.temporal.a with(org.threeten.bp.temporal.c cVar) {
        return cVar.adjustInto(this);
    }

    public org.threeten.bp.temporal.a minus(long j11, i iVar) {
        return j11 == Long.MIN_VALUE ? plus(LocationRequestCompat.PASSIVE_INTERVAL, iVar).plus(1L, iVar) : plus(-j11, iVar);
    }
}
