package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlinx.coroutines.internal.y;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000\"\u001a\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u0012\u0004\b\n\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\f\u0010\u0005\u0012\u0004\b\r\u0010\u0007\"\u001a\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0005\u0012\u0004\b\u0010\u0010\u0007\"\u001a\u0010\u0016\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\u0007\"\u001a\u0010\u0019\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u0012\u0004\b\u0018\u0010\u0007¨\u0006\u001a"}, d2 = {"", "locked", "Lkotlinx/coroutines/sync/b;", "a", "Lkotlinx/coroutines/internal/y;", "Lkotlinx/coroutines/internal/y;", "getLOCK_FAIL$annotations", "()V", "LOCK_FAIL", "b", "getUNLOCK_FAIL$annotations", "UNLOCK_FAIL", "c", "getLOCKED$annotations", "LOCKED", "d", "getUNLOCKED$annotations", "UNLOCKED", "Lkotlinx/coroutines/sync/a;", "e", "Lkotlinx/coroutines/sync/a;", "getEMPTY_LOCKED$annotations", "EMPTY_LOCKED", "f", "getEMPTY_UNLOCKED$annotations", "EMPTY_UNLOCKED", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y f81559a = new y("LOCK_FAIL");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f81560b = new y("UNLOCK_FAIL");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y f81561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y f81562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f81563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f81564f;

    static {
        y yVar = new y("LOCKED");
        f81561c = yVar;
        y yVar2 = new y("UNLOCKED");
        f81562d = yVar2;
        f81563e = new a(yVar);
        f81564f = new a(yVar2);
    }

    public static final b a(boolean z11) {
        return new MutexImpl(z11);
    }

    public static /* synthetic */ b b(boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return a(z11);
    }
}
