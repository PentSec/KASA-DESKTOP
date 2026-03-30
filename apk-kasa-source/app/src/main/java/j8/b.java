package j8;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PSECertificationPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0007"}, d2 = {"Lj8/a;", "", "deviceId", "Lpf0/j;", "b", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(a aVar, String deviceId) {
        j.h(aVar, "<this>");
        j.h(deviceId, "deviceId");
        return aVar.get(deviceId).intValue() == 1;
    }

    public static final void b(a aVar, String deviceId) {
        j.h(aVar, "<this>");
        j.h(deviceId, "deviceId");
        aVar.f(deviceId, 1);
    }
}
