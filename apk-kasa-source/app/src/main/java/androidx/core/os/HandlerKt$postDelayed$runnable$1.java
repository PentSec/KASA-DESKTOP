package androidx.core.os;

import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: Handler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    final /* synthetic */ yf0.a<j> $action;

    public HandlerKt$postDelayed$runnable$1(yf0.a<j> aVar) {
        this.$action = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
