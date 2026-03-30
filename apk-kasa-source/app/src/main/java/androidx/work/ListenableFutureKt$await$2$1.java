package androidx.work;

import com.google.common.util.concurrent.l;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.c;
import kotlinx.coroutines.p;
import pf0.g;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n"}, d2 = {"R", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
public final class ListenableFutureKt$await$2$1 implements Runnable {
    final /* synthetic */ p<R> $cancellableContinuation;
    final /* synthetic */ l<R> $this_await;

    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFutureKt$await$2$1(p<? super R> pVar, l<R> lVar) {
        this.$cancellableContinuation = pVar;
        this.$this_await = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$cancellableContinuation.resumeWith(Result.m139constructorimpl(this.$this_await.get()));
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                cause = th2;
            }
            if (th2 instanceof CancellationException) {
                this.$cancellableContinuation.f(cause);
                return;
            }
            c cVar = this.$cancellableContinuation;
            Result.Companion companion = Result.INSTANCE;
            cVar.resumeWith(Result.m139constructorimpl(g.a(cause)));
        }
    }
}
