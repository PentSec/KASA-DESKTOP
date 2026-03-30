package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\f\u001a\u00028\u0000\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R*\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/channels/w;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/v;", "", "s", "Lpf0/j;", "B", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "f", "Lyf0/l;", "onUndeliveredElement", "pollResult", "Lkotlinx/coroutines/p;", "cont", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/p;Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class w<E> extends v<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final yf0.l<E, pf0.j> onUndeliveredElement;

    /* JADX WARN: Multi-variable type inference failed */
    public w(E e11, kotlinx.coroutines.p<? super pf0.j> pVar, yf0.l<? super E, pf0.j> lVar) {
        super(e11, pVar);
        this.onUndeliveredElement = lVar;
    }

    @Override // kotlinx.coroutines.channels.t
    public void B() {
        OnUndeliveredElementKt.b(this.onUndeliveredElement, getElement(), this.cont.getContext());
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public boolean s() {
        if (!super.s()) {
            return false;
        }
        B();
        return true;
    }
}
