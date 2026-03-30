package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlinx.coroutines.channels.b;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.y;

/* JADX INFO: compiled from: LinkedListChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012 \u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/channels/m;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/AbstractChannel;", "element", "", "w", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/j;", "Lkotlinx/coroutines/channels/t;", "list", "Lkotlinx/coroutines/channels/k;", "closed", "Lpf0/j;", "N", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/k;)V", "", "J", "()Z", "isBufferAlwaysEmpty", "K", "isBufferEmpty", "s", "isBufferAlwaysFull", "t", "isBufferFull", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class m<E> extends AbstractChannel<E> {
    public m(yf0.l<? super E, pf0.j> lVar) {
        super(lVar);
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean J() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean K() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void N(Object list, k<?> closed) {
        UndeliveredElementException undeliveredElementExceptionC = null;
        if (list != null) {
            if (list instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) list;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    UndeliveredElementException undeliveredElementExceptionC2 = null;
                    while (true) {
                        int i11 = size - 1;
                        t tVar = (t) arrayList.get(size);
                        if (tVar instanceof b.a) {
                            yf0.l<E, pf0.j> lVar = this.onUndeliveredElement;
                            undeliveredElementExceptionC2 = lVar == null ? null : OnUndeliveredElementKt.c(lVar, ((b.a) tVar).element, undeliveredElementExceptionC2);
                        } else {
                            tVar.z(closed);
                        }
                        if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                    undeliveredElementExceptionC = undeliveredElementExceptionC2;
                }
            } else {
                t tVar2 = (t) list;
                if (tVar2 instanceof b.a) {
                    yf0.l<E, pf0.j> lVar2 = this.onUndeliveredElement;
                    if (lVar2 != null) {
                        undeliveredElementExceptionC = OnUndeliveredElementKt.c(lVar2, ((b.a) tVar2).element, null);
                    }
                } else {
                    tVar2.z(closed);
                }
            }
        }
        if (undeliveredElementExceptionC != null) {
            throw undeliveredElementExceptionC;
        }
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean t() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.b
    protected Object w(E element) {
        r<?> rVarY;
        do {
            Object objW = super.w(element);
            y yVar = a.f81284b;
            if (objW == yVar) {
                return yVar;
            }
            if (objW != a.f81285c) {
                if (objW instanceof k) {
                    return objW;
                }
                throw new IllegalStateException(kotlin.jvm.internal.j.p("Invalid offerInternal result ", objW).toString());
            }
            rVarY = y(element);
            if (rVarY == null) {
                return yVar;
            }
        } while (!(rVarY instanceof k));
        return rVarY;
    }
}
