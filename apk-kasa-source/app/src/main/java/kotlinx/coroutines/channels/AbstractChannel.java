package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0005:\u001b;<=B)\u0012 \u00107\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u000105j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`6¢\u0006\u0004\b8\u00109J!\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002J \u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0012\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0014J\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001b\u001a\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019J\u0019\u0010\u001d\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\nH\u0014J/\u0010&\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030$H\u0014ø\u0001\u0000ø\u0001\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0086\u0002J\u0010\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*H\u0014J\b\u0010,\u001a\u00020\u000eH\u0014J\b\u0010-\u001a\u00020\u000eH\u0014R\u0014\u00100\u001a\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\n8$X¤\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0014\u00104\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006>"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/b;", "Lkotlinx/coroutines/channels/d;", "R", "", "receiveMode", "(ILkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/p;", "receive", "", "H", "Lkotlinx/coroutines/p;", "cont", "Lpf0/j;", ExifInterface.LATITUDE_SOUTH, "", "Q", "I", "Lkotlinx/coroutines/channels/h;", "n", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "b", "", "G", "(Ljava/lang/Throwable;)Z", "wasClosed", "M", "Lkotlinx/coroutines/internal/j;", "Lkotlinx/coroutines/channels/t;", "list", "Lkotlinx/coroutines/channels/k;", "closed", "N", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/k;)V", "Lkotlinx/coroutines/channels/f;", "iterator", "Lkotlinx/coroutines/channels/r;", "C", "P", "O", "J", "()Z", "isBufferAlwaysEmpty", "K", "isBufferEmpty", "L", "isClosedForReceive", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(Lyf0/l;)V", "a", "c", "d", "e", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class AbstractChannel<E> extends kotlinx.coroutines.channels.b<E> implements kotlinx.coroutines.channels.d<E> {

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0013\u0010\u0007\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0005H\u0096Bø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$a;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/f;", "", "result", "", "c", "d", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "a", "next", "()Ljava/lang/Object;", "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/AbstractChannel;", "channel", "b", "Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "<init>", "(Lkotlinx/coroutines/channels/AbstractChannel;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static final class a<E> implements kotlinx.coroutines.channels.f<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final AbstractChannel<E> channel;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Object result = kotlinx.coroutines.channels.a.f81286d;

        public a(AbstractChannel<E> abstractChannel) {
            this.channel = abstractChannel;
        }

        private final boolean c(Object result) throws Throwable {
            if (!(result instanceof k)) {
                return true;
            }
            k kVar = (k) result;
            if (kVar.closeCause == null) {
                return false;
            }
            throw x.a(kVar.E());
        }

        private final Object d(kotlin.coroutines.c<? super Boolean> cVar) {
            kotlinx.coroutines.q qVarB = kotlinx.coroutines.s.b(IntrinsicsKt__IntrinsicsJvmKt.c(cVar));
            d dVar = new d(this, qVarB);
            while (true) {
                if (this.channel.H(dVar)) {
                    this.channel.S(qVarB, dVar);
                    break;
                }
                Object objQ = this.channel.Q();
                e(objQ);
                if (objQ instanceof k) {
                    k kVar = (k) objQ;
                    if (kVar.closeCause == null) {
                        Result.Companion companion = Result.INSTANCE;
                        qVarB.resumeWith(Result.m139constructorimpl(kotlin.coroutines.jvm.internal.a.a(false)));
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        qVarB.resumeWith(Result.m139constructorimpl(pf0.g.a(kVar.E())));
                    }
                } else if (objQ != kotlinx.coroutines.channels.a.f81286d) {
                    Boolean boolA = kotlin.coroutines.jvm.internal.a.a(true);
                    yf0.l<E, pf0.j> lVar = this.channel.onUndeliveredElement;
                    qVarB.x(boolA, lVar == null ? null : OnUndeliveredElementKt.a(lVar, objQ, qVarB.getContext()));
                }
            }
            Object objV = qVarB.v();
            if (objV == kotlin.coroutines.intrinsics.b.d()) {
                kotlin.coroutines.jvm.internal.f.c(cVar);
            }
            return objV;
        }

        @Override // kotlinx.coroutines.channels.f
        public Object a(kotlin.coroutines.c<? super Boolean> cVar) {
            Object result = getResult();
            y yVar = kotlinx.coroutines.channels.a.f81286d;
            if (result != yVar) {
                return kotlin.coroutines.jvm.internal.a.a(c(getResult()));
            }
            e(this.channel.Q());
            return getResult() != yVar ? kotlin.coroutines.jvm.internal.a.a(c(getResult())) : d(cVar);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getResult() {
            return this.result;
        }

        public final void e(Object obj) {
            this.result = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.channels.f
        public E next() throws Throwable {
            E e11 = (E) this.result;
            if (e11 instanceof k) {
                throw x.a(((k) e11).E());
            }
            y yVar = kotlinx.coroutines.channels.a.f81286d;
            if (e11 == yVar) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.result = yVar;
            return e11;
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001f\u0012\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00028\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0011\u001a\u00020\f2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$b;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/p;", "value", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;", "otherOp", "Lkotlinx/coroutines/internal/y;", "e", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;)Lkotlinx/coroutines/internal/y;", "Lpf0/j;", "d", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/channels/k;", "closed", "z", "", "toString", "Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/p;", "cont", "", "I", "receiveMode", "<init>", "(Lkotlinx/coroutines/p;I)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static class b<E> extends p<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final kotlinx.coroutines.p<Object> cont;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final int receiveMode;

        public b(kotlinx.coroutines.p<Object> pVar, int i11) {
            this.cont = pVar;
            this.receiveMode = i11;
        }

        public final Object A(E value) {
            return this.receiveMode == 1 ? h.b(h.INSTANCE.c(value)) : value;
        }

        @Override // kotlinx.coroutines.channels.r
        public void d(E value) {
            this.cont.q(kotlinx.coroutines.r.f81491a);
        }

        @Override // kotlinx.coroutines.channels.r
        public y e(E value, LockFreeLinkedListNode.b otherOp) {
            if (this.cont.c(A(value), null, y(value)) == null) {
                return null;
            }
            return kotlinx.coroutines.r.f81491a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ReceiveElement@" + l0.b(this) + "[receiveMode=" + this.receiveMode + ']';
        }

        @Override // kotlinx.coroutines.channels.p
        public void z(k<?> kVar) {
            if (this.receiveMode == 1) {
                kotlinx.coroutines.p<Object> pVar = this.cont;
                Result.Companion companion = Result.INSTANCE;
                pVar.resumeWith(Result.m139constructorimpl(h.b(h.INSTANCE.a(kVar.closeCause))));
            } else {
                kotlinx.coroutines.p<Object> pVar2 = this.cont;
                Result.Companion companion2 = Result.INSTANCE;
                pVar2.resumeWith(Result.m139constructorimpl(pf0.g.a(kVar.E())));
            }
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00010\u0002B=\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00028\u0001`\t¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\f\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\u0004j\b\u0012\u0004\u0012\u00028\u0001`\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$c;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/AbstractChannel$b;", "value", "Lkotlin/Function1;", "", "Lpf0/j;", "y", "(Ljava/lang/Object;)Lyf0/l;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "f", "Lyf0/l;", "onUndeliveredElement", "Lkotlinx/coroutines/p;", "", "cont", "", "receiveMode", "<init>", "(Lkotlinx/coroutines/p;ILyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static final class c<E> extends b<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public final yf0.l<E, pf0.j> onUndeliveredElement;

        /* JADX WARN: Multi-variable type inference failed */
        public c(kotlinx.coroutines.p<Object> pVar, int i11, yf0.l<? super E, pf0.j> lVar) {
            super(pVar, i11);
            this.onUndeliveredElement = lVar;
        }

        @Override // kotlinx.coroutines.channels.p
        public yf0.l<Throwable, pf0.j> y(E value) {
            return OnUndeliveredElementKt.a(this.onUndeliveredElement, value, this.cont.getContext());
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B#\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00028\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u000e\u001a\u00020\t2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0016J%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$d;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/p;", "value", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;", "otherOp", "Lkotlinx/coroutines/internal/y;", "e", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;)Lkotlinx/coroutines/internal/y;", "Lpf0/j;", "d", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/channels/k;", "closed", "z", "Lkotlin/Function1;", "", "y", "(Ljava/lang/Object;)Lyf0/l;", "", "toString", "Lkotlinx/coroutines/channels/AbstractChannel$a;", "Lkotlinx/coroutines/channels/AbstractChannel$a;", "iterator", "Lkotlinx/coroutines/p;", "", "Lkotlinx/coroutines/p;", "cont", "<init>", "(Lkotlinx/coroutines/channels/AbstractChannel$a;Lkotlinx/coroutines/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static class d<E> extends p<E> {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final a<E> iterator;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public final kotlinx.coroutines.p<Boolean> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public d(a<E> aVar, kotlinx.coroutines.p<? super Boolean> pVar) {
            this.iterator = aVar;
            this.cont = pVar;
        }

        @Override // kotlinx.coroutines.channels.r
        public void d(E value) {
            this.iterator.e(value);
            this.cont.q(kotlinx.coroutines.r.f81491a);
        }

        @Override // kotlinx.coroutines.channels.r
        public y e(E value, LockFreeLinkedListNode.b otherOp) {
            if (this.cont.c(Boolean.TRUE, null, y(value)) == null) {
                return null;
            }
            return kotlinx.coroutines.r.f81491a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return kotlin.jvm.internal.j.p("ReceiveHasNext@", l0.b(this));
        }

        @Override // kotlinx.coroutines.channels.p
        public yf0.l<Throwable, pf0.j> y(E value) {
            yf0.l<E, pf0.j> lVar = this.iterator.channel.onUndeliveredElement;
            if (lVar == null) {
                return null;
            }
            return OnUndeliveredElementKt.a(lVar, value, this.cont.getContext());
        }

        @Override // kotlinx.coroutines.channels.p
        public void z(k<?> kVar) {
            Object objA = kVar.closeCause == null ? p.a.a(this.cont, Boolean.FALSE, null, 2, null) : this.cont.u(kVar.E());
            if (objA != null) {
                this.iterator.e(kVar);
                this.cont.q(objA);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$e;", "Lkotlinx/coroutines/g;", "", "cause", "Lpf0/j;", "a", "", "toString", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "receive", "<init>", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private final class e extends kotlinx.coroutines.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p<?> receive;

        public e(p<?> pVar) {
            this.receive = pVar;
        }

        @Override // kotlinx.coroutines.o
        public void a(Throwable th2) {
            if (this.receive.s()) {
                AbstractChannel.this.O();
            }
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
            a(th2);
            return pf0.j.f86523a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.receive + ']';
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/channels/AbstractChannel$f", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$a;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "i", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class f extends LockFreeLinkedListNode.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LockFreeLinkedListNode f81281d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractChannel f81282e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(LockFreeLinkedListNode lockFreeLinkedListNode, AbstractChannel abstractChannel) {
            super(lockFreeLinkedListNode);
            this.f81281d = lockFreeLinkedListNode;
            this.f81282e = abstractChannel;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(LockFreeLinkedListNode affected) {
            if (this.f81282e.K()) {
                return null;
            }
            return kotlinx.coroutines.internal.n.a();
        }
    }

    public AbstractChannel(yf0.l<? super E, pf0.j> lVar) {
        super(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H(p<? super E> receive) {
        boolean zI = I(receive);
        if (zI) {
            P();
        }
        return zI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <R> Object R(int i11, kotlin.coroutines.c<? super R> cVar) {
        kotlinx.coroutines.q qVarB = kotlinx.coroutines.s.b(IntrinsicsKt__IntrinsicsJvmKt.c(cVar));
        b bVar = this.onUndeliveredElement == null ? new b(qVarB, i11) : new c(qVarB, i11, this.onUndeliveredElement);
        while (true) {
            if (H(bVar)) {
                S(qVarB, bVar);
                break;
            }
            Object objQ = Q();
            if (objQ instanceof k) {
                bVar.z((k) objQ);
                break;
            }
            if (objQ != kotlinx.coroutines.channels.a.f81286d) {
                qVarB.x(bVar.A(objQ), bVar.y(objQ));
                break;
            }
        }
        Object objV = qVarB.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(kotlinx.coroutines.p<?> pVar, p<?> pVar2) {
        pVar.m(new e(pVar2));
    }

    @Override // kotlinx.coroutines.channels.b
    protected r<E> C() {
        r<E> rVarC = super.C();
        if (rVarC != null && !(rVarC instanceof k)) {
            O();
        }
        return rVarC;
    }

    public final boolean G(Throwable cause) {
        boolean zA = A(cause);
        M(zA);
        return zA;
    }

    protected boolean I(p<? super E> receive) {
        int iW;
        LockFreeLinkedListNode lockFreeLinkedListNodeO;
        if (!J()) {
            LockFreeLinkedListNode queue = getQueue();
            f fVar = new f(receive, this);
            do {
                LockFreeLinkedListNode lockFreeLinkedListNodeO2 = queue.o();
                if (!(!(lockFreeLinkedListNodeO2 instanceof t))) {
                    return false;
                }
                iW = lockFreeLinkedListNodeO2.w(receive, queue, fVar);
                if (iW != 1) {
                }
            } while (iW != 2);
            return false;
        }
        LockFreeLinkedListNode queue2 = getQueue();
        do {
            lockFreeLinkedListNodeO = queue2.o();
            if (!(!(lockFreeLinkedListNodeO instanceof t))) {
                return false;
            }
        } while (!lockFreeLinkedListNodeO.h(receive, queue2));
        return true;
    }

    protected abstract boolean J();

    protected abstract boolean K();

    public boolean L() {
        return g() != null && K();
    }

    protected void M(boolean z11) {
        k<?> kVarI = i();
        if (kVarI == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objB = kotlinx.coroutines.internal.j.b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeO = kVarI.o();
            if (lockFreeLinkedListNodeO instanceof kotlinx.coroutines.internal.m) {
                N(objB, kVarI);
                return;
            } else if (lockFreeLinkedListNodeO.s()) {
                objB = kotlinx.coroutines.internal.j.c(objB, (t) lockFreeLinkedListNodeO);
            } else {
                lockFreeLinkedListNodeO.p();
            }
        }
    }

    protected void N(Object list, k<?> closed) {
        if (list == null) {
            return;
        }
        if (!(list instanceof ArrayList)) {
            ((t) list).z(closed);
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i11 = size - 1;
            ((t) arrayList.get(size)).z(closed);
            if (i11 < 0) {
                return;
            } else {
                size = i11;
            }
        }
    }

    protected Object Q() {
        while (true) {
            t tVarD = D();
            if (tVarD == null) {
                return kotlinx.coroutines.channels.a.f81286d;
            }
            if (tVarD.A(null) != null) {
                tVarD.x();
                return tVarD.getElement();
            }
            tVarD.B();
        }
    }

    @Override // kotlinx.coroutines.channels.q
    public final void b(CancellationException cancellationException) {
        if (L()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(kotlin.jvm.internal.j.p(l0.a(this), " was cancelled"));
        }
        G(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.q
    public final kotlinx.coroutines.channels.f<E> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.q
    public final Object l() {
        Object objQ = Q();
        return objQ == kotlinx.coroutines.channels.a.f81286d ? h.INSTANCE.b() : objQ instanceof k ? h.INSTANCE.a(((k) objQ).closeCause) : h.INSTANCE.c(objQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(kotlin.coroutines.c<? super kotlinx.coroutines.channels.h<? extends E>> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.AbstractChannel$receiveCatching$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r5)
            goto L5b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            pf0.g.b(r5)
            java.lang.Object r5 = r4.Q()
            kotlinx.coroutines.internal.y r2 = kotlinx.coroutines.channels.a.f81286d
            if (r5 == r2) goto L52
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.k
            if (r0 == 0) goto L4b
            kotlinx.coroutines.channels.h$b r0 = kotlinx.coroutines.channels.h.INSTANCE
            kotlinx.coroutines.channels.k r5 = (kotlinx.coroutines.channels.k) r5
            java.lang.Throwable r5 = r5.closeCause
            java.lang.Object r5 = r0.a(r5)
            goto L51
        L4b:
            kotlinx.coroutines.channels.h$b r0 = kotlinx.coroutines.channels.h.INSTANCE
            java.lang.Object r5 = r0.c(r5)
        L51:
            return r5
        L52:
            r0.label = r3
            java.lang.Object r5 = r4.R(r3, r0)
            if (r5 != r1) goto L5b
            return r1
        L5b:
            kotlinx.coroutines.channels.h r5 = (kotlinx.coroutines.channels.h) r5
            java.lang.Object r5 = r5.getHolder()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractChannel.n(kotlin.coroutines.c):java.lang.Object");
    }

    protected void O() {
    }

    protected void P() {
    }
}
