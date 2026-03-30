package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.internal.y;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u0012\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u0012\u0004\b\n\u0010\u0004\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\f\u0010\u0002\u0012\u0004\b\r\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u0012\u0004\b\u0010\u0010\u0004\"\u001a\u0010\u0014\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u0012\u0004\b\u0013\u0010\u0004*(\b\u0000\u0010\u0018\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00170\u0015¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/internal/y;", "a", "Lkotlinx/coroutines/internal/y;", "getEMPTY$annotations", "()V", "EMPTY", "b", "getOFFER_SUCCESS$annotations", "OFFER_SUCCESS", "c", "getOFFER_FAILED$annotations", "OFFER_FAILED", "d", "getPOLL_FAILED$annotations", "POLL_FAILED", "e", "getENQUEUE_FAILED$annotations", "ENQUEUE_FAILED", "f", "getHANDLER_INVOKED$annotations", "HANDLER_INVOKED", "Lkotlin/Function1;", "", "Lpf0/j;", "Handler", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f81283a = new y("EMPTY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f81284b = new y("OFFER_SUCCESS");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f81285c = new y("OFFER_FAILED");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f81286d = new y("POLL_FAILED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f81287e = new y("ENQUEUE_FAILED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f81288f = new y("ON_CLOSE_HANDLER_INVOKED");
}
