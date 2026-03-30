package g80;

import kotlin.Metadata;

/* JADX INFO: compiled from: TapoIoTDeviceSPUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lg80/s;", "", "", "key", "", "a", "isFirstEnterDetailPage", "Lpf0/j;", "b", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f76482a = new s();

    private s() {
    }

    public static final boolean a(String key) {
        return r10.d.H0().c("sp_is_first_enter_detail_page" + w10.c.k() + key, true);
    }

    public final void b(String str, boolean z11) {
        r10.d.H0().h("sp_is_first_enter_detail_page" + w10.c.k() + str, z11);
    }
}
