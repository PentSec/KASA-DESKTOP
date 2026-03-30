package es;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.collections.w;

/* JADX INFO: compiled from: KE110StateUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¨\u0006\u0006"}, d2 = {"", "Les/l;", "entries", "", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class f {
    public static final Set<Integer> a(List<l> entries) {
        kotlin.jvm.internal.j.h(entries, "entries");
        ArrayList arrayList = new ArrayList();
        for (l lVar : entries) {
            Integer[] numArr = new Integer[3];
            Integer num = null;
            numArr[0] = lVar.getLowBattery() ? 0 : null;
            numArr[1] = lVar.getDeviceError() ? 4 : null;
            if (lVar.getIsOffline()) {
                num = 5;
            }
            numArr[2] = num;
            w.x(arrayList, r.m(numArr));
        }
        return CollectionsKt___CollectionsKt.s0(arrayList);
    }
}
