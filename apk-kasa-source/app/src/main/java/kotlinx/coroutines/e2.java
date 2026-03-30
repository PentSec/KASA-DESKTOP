package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096\u0002R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/e2;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/u1;", "", "cause", "Lpf0/j;", "x", "Lkotlinx/coroutines/q;", "e", "Lkotlinx/coroutines/q;", "continuation", "<init>", "(Lkotlinx/coroutines/q;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class e2<T> extends u1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final q<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public e2(q<? super T> qVar) {
        this.continuation = qVar;
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        x(th2);
        return pf0.j.f86523a;
    }

    @Override // kotlinx.coroutines.c0
    public void x(Throwable th2) {
        Object objD0 = y().d0();
        if (objD0 instanceof a0) {
            q<T> qVar = this.continuation;
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m139constructorimpl(pf0.g.a(((a0) objD0).cause)));
        } else {
            q<T> qVar2 = this.continuation;
            Result.Companion companion2 = Result.INSTANCE;
            qVar2.resumeWith(Result.m139constructorimpl(v1.h(objD0)));
        }
    }
}
