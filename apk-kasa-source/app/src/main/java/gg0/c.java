package gg0;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lgg0/c;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/a;", "value", "Lpf0/j;", "J0", "(Ljava/lang/Object;)V", "", "cause", "", "handled", "I0", "Lgg0/b;", "c", "Lgg0/b;", "future", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-guava"}, k = 1, mv = {1, 6, 0})
final class c<T> extends kotlinx.coroutines.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final b<T> future;

    public c(CoroutineContext coroutineContext) {
        super(coroutineContext, true, true);
        this.future = new b<>(this);
    }

    @Override // kotlinx.coroutines.a
    protected void I0(Throwable th2, boolean z11) {
        this.future.b(th2);
    }

    @Override // kotlinx.coroutines.a
    protected void J0(T value) {
        this.future.a(value);
    }
}
