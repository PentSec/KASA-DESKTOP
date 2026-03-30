package kq;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoDiscoveryDeviceBaseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¨\u0006\u0005"}, d2 = {"Lkq/a;", "item1", "item2", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(a item1, a item2) {
        j.h(item1, "item1");
        j.h(item2, "item2");
        return item1.getType() == item2.getType() && j.c(item1.a(), item2.a());
    }
}
