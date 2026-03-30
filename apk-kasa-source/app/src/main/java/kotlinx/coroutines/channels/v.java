package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0012\u001a\u00028\u0000\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0014\u0010\u000b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u001a\u0010\u0012\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/channels/v;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/t;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;", "otherOp", "Lkotlinx/coroutines/internal/y;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lpf0/j;", "x", "Lkotlinx/coroutines/channels/k;", "closed", "z", "", "toString", "d", "Ljava/lang/Object;", "y", "()Ljava/lang/Object;", "pollResult", "Lkotlinx/coroutines/p;", "e", "Lkotlinx/coroutines/p;", "cont", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class v<E> extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final E pollResult;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final kotlinx.coroutines.p<pf0.j> cont;

    /* JADX WARN: Multi-variable type inference failed */
    public v(E e11, kotlinx.coroutines.p<? super pf0.j> pVar) {
        this.pollResult = e11;
        this.cont = pVar;
    }

    @Override // kotlinx.coroutines.channels.t
    public y A(LockFreeLinkedListNode.b otherOp) {
        if (this.cont.s(pf0.j.f86523a, null) == null) {
            return null;
        }
        return kotlinx.coroutines.r.f81491a;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return l0.a(this) + '@' + l0.b(this) + '(' + getElement() + ')';
    }

    @Override // kotlinx.coroutines.channels.t
    public void x() {
        this.cont.q(kotlinx.coroutines.r.f81491a);
    }

    @Override // kotlinx.coroutines.channels.t
    /* JADX INFO: renamed from: y */
    public E getElement() {
        return this.pollResult;
    }

    @Override // kotlinx.coroutines.channels.t
    public void z(k<?> kVar) {
        kotlinx.coroutines.p<pf0.j> pVar = this.cont;
        Result.Companion companion = Result.INSTANCE;
        pVar.resumeWith(Result.m139constructorimpl(pf0.g.a(kVar.F())));
    }
}
