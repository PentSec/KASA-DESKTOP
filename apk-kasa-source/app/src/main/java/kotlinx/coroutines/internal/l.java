package kotlinx.coroutines.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¨\u0006\u0003"}, d2 = {"", "Lpf0/j;", "a", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class l {
    public static final void a(int i11) {
        if (!(i11 >= 1)) {
            throw new IllegalArgumentException(kotlin.jvm.internal.j.p("Expected positive parallelism level, but got ", Integer.valueOf(i11)).toString());
        }
    }
}
