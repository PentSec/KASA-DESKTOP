package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.l0;

/* JADX INFO: compiled from: AbstractChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00017B)\u0012 \u00109\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010)j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`6¢\u0006\u0004\bR\u0010-J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\b\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\t2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\u0006\u0010\b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010\u000bJ$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0!2\u0006\u0010\b\u001a\u00028\u0000ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\"\u0010\u0019J\u0019\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010#\u001a\u00020\u001aH\u0014¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020&2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u00020\t2\u0018\u0010+\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\t0)j\u0002`*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0014¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R.\u00109\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010)j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`68\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010?\u001a\u00020:8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u00105R\u0014\u0010F\u001a\u00020&8$X¤\u0004¢\u0006\u0006\u001a\u0004\bE\u0010AR\u0014\u0010H\u001a\u00020&8$X¤\u0004¢\u0006\u0006\u001a\u0004\bG\u0010AR\u001a\u0010K\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0011\u0010O\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\bN\u0010AR\u0014\u0010Q\u001a\u0002038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bP\u00105\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006S"}, d2 = {"Lkotlinx/coroutines/channels/b;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/u;", "Lkotlinx/coroutines/channels/k;", "closed", "", "p", "(Lkotlinx/coroutines/channels/k;)Ljava/lang/Throwable;", "element", "Lpf0/j;", "z", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/coroutines/c;", "q", "(Lkotlin/coroutines/c;Ljava/lang/Object;Lkotlinx/coroutines/channels/k;)V", "cause", "r", "(Ljava/lang/Throwable;)V", "m", "(Lkotlinx/coroutines/channels/k;)V", "", "d", "()I", "", "w", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/t;", "D", "()Lkotlinx/coroutines/channels/t;", "Lkotlinx/coroutines/channels/r;", "y", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/r;", "B", "Lkotlinx/coroutines/channels/h;", "h", "send", "e", "(Lkotlinx/coroutines/channels/t;)Ljava/lang/Object;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "v", "(Lyf0/l;)V", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "x", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "C", "()Lkotlinx/coroutines/channels/r;", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "a", "Lyf0/l;", "onUndeliveredElement", "Lkotlinx/coroutines/internal/m;", "b", "Lkotlinx/coroutines/internal/m;", "j", "()Lkotlinx/coroutines/internal/m;", "queue", "u", "()Z", "isFullImpl", "k", "queueDebugStateString", "s", "isBufferAlwaysFull", "t", "isBufferFull", "i", "()Lkotlinx/coroutines/channels/k;", "closedForSend", "g", "closedForReceive", "o", "isClosedForSend", "f", "bufferDebugString", "<init>", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class b<E> implements u<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f81289c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "onCloseHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected final yf0.l<E, pf0.j> onUndeliveredElement;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final kotlinx.coroutines.internal.m queue = new kotlinx.coroutines.internal.m();
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/channels/b$b", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$a;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "i", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class C0588b extends LockFreeLinkedListNode.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LockFreeLinkedListNode f81293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f81294e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0588b(LockFreeLinkedListNode lockFreeLinkedListNode, b bVar) {
            super(lockFreeLinkedListNode);
            this.f81293d = lockFreeLinkedListNode;
            this.f81294e = bVar;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(LockFreeLinkedListNode affected) {
            if (this.f81294e.t()) {
                return null;
            }
            return kotlinx.coroutines.internal.n.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(yf0.l<? super E, pf0.j> lVar) {
        this.onUndeliveredElement = lVar;
    }

    private final int d() {
        kotlinx.coroutines.internal.m mVar = this.queue;
        int i11 = 0;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeN = (LockFreeLinkedListNode) mVar.m(); !kotlin.jvm.internal.j.c(lockFreeLinkedListNodeN, mVar); lockFreeLinkedListNodeN = lockFreeLinkedListNodeN.n()) {
            if (lockFreeLinkedListNodeN instanceof LockFreeLinkedListNode) {
                i11++;
            }
        }
        return i11;
    }

    private final String k() {
        LockFreeLinkedListNode lockFreeLinkedListNodeN = this.queue.n();
        if (lockFreeLinkedListNodeN == this.queue) {
            return "EmptyQueue";
        }
        String string = lockFreeLinkedListNodeN instanceof k ? lockFreeLinkedListNodeN.toString() : lockFreeLinkedListNodeN instanceof p ? "ReceiveQueued" : lockFreeLinkedListNodeN instanceof t ? "SendQueued" : kotlin.jvm.internal.j.p("UNEXPECTED:", lockFreeLinkedListNodeN);
        LockFreeLinkedListNode lockFreeLinkedListNodeO = this.queue.o();
        if (lockFreeLinkedListNodeO == lockFreeLinkedListNodeN) {
            return string;
        }
        String str = string + ",queueSize=" + d();
        if (!(lockFreeLinkedListNodeO instanceof k)) {
            return str;
        }
        return str + ",closedForSend=" + lockFreeLinkedListNodeO;
    }

    private final void m(k<?> closed) {
        Object objB = kotlinx.coroutines.internal.j.b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeO = closed.o();
            p pVar = lockFreeLinkedListNodeO instanceof p ? (p) lockFreeLinkedListNodeO : null;
            if (pVar == null) {
                break;
            } else if (pVar.s()) {
                objB = kotlinx.coroutines.internal.j.c(objB, pVar);
            } else {
                pVar.p();
            }
        }
        if (objB != null) {
            if (objB instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objB;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        ((p) arrayList.get(size)).z(closed);
                        if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
            } else {
                ((p) objB).z(closed);
            }
        }
        x(closed);
    }

    private final Throwable p(k<?> closed) {
        m(closed);
        return closed.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(kotlin.coroutines.c<?> cVar, E e11, k<?> kVar) {
        UndeliveredElementException undeliveredElementExceptionD;
        m(kVar);
        Throwable thF = kVar.F();
        yf0.l<E, pf0.j> lVar = this.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, e11, null, 2, null)) == null) {
            Result.Companion companion = Result.INSTANCE;
            cVar.resumeWith(Result.m139constructorimpl(pf0.g.a(thF)));
        } else {
            pf0.b.a(undeliveredElementExceptionD, thF);
            Result.Companion companion2 = Result.INSTANCE;
            cVar.resumeWith(Result.m139constructorimpl(pf0.g.a(undeliveredElementExceptionD)));
        }
    }

    private final void r(Throwable cause) {
        y yVar;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (yVar = kotlinx.coroutines.channels.a.f81288f) || !androidx.concurrent.futures.a.a(f81289c, this, obj, yVar)) {
            return;
        }
        ((yf0.l) kotlin.jvm.internal.q.e(obj, 1)).invoke(cause);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u() {
        return !(this.queue.n() instanceof r) && t();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0055 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object z(E r4, kotlin.coroutines.c<? super pf0.j> r5) {
        /*
            r3 = this;
            kotlin.coroutines.c r0 = kotlin.coroutines.intrinsics.a.c(r5)
            kotlinx.coroutines.q r0 = kotlinx.coroutines.s.b(r0)
        L8:
            boolean r1 = c(r3)
            if (r1 == 0) goto L4d
            yf0.l<E, pf0.j> r1 = r3.onUndeliveredElement
            if (r1 != 0) goto L18
            kotlinx.coroutines.channels.v r1 = new kotlinx.coroutines.channels.v
            r1.<init>(r4, r0)
            goto L1f
        L18:
            kotlinx.coroutines.channels.w r1 = new kotlinx.coroutines.channels.w
            yf0.l<E, pf0.j> r2 = r3.onUndeliveredElement
            r1.<init>(r4, r0, r2)
        L1f:
            java.lang.Object r2 = r3.e(r1)
            if (r2 != 0) goto L29
            kotlinx.coroutines.s.c(r0, r1)
            goto L6f
        L29:
            boolean r1 = r2 instanceof kotlinx.coroutines.channels.k
            if (r1 == 0) goto L33
            kotlinx.coroutines.channels.k r2 = (kotlinx.coroutines.channels.k) r2
            a(r3, r0, r4, r2)
            goto L6f
        L33:
            kotlinx.coroutines.internal.y r1 = kotlinx.coroutines.channels.a.f81287e
            if (r2 != r1) goto L38
            goto L4d
        L38:
            boolean r1 = r2 instanceof kotlinx.coroutines.channels.p
            if (r1 == 0) goto L3d
            goto L4d
        L3d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "enqueueSend returned "
            java.lang.String r5 = kotlin.jvm.internal.j.p(r5, r2)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L4d:
            java.lang.Object r1 = r3.w(r4)
            kotlinx.coroutines.internal.y r2 = kotlinx.coroutines.channels.a.f81284b
            if (r1 != r2) goto L61
            kotlin.Result$a r4 = kotlin.Result.INSTANCE
            pf0.j r4 = pf0.j.f86523a
            java.lang.Object r4 = kotlin.Result.m139constructorimpl(r4)
            r0.resumeWith(r4)
            goto L6f
        L61:
            kotlinx.coroutines.internal.y r2 = kotlinx.coroutines.channels.a.f81285c
            if (r1 != r2) goto L66
            goto L8
        L66:
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.k
            if (r2 == 0) goto L86
            kotlinx.coroutines.channels.k r1 = (kotlinx.coroutines.channels.k) r1
            a(r3, r0, r4, r1)
        L6f:
            java.lang.Object r4 = r0.v()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            if (r4 != r0) goto L7c
            kotlin.coroutines.jvm.internal.f.c(r5)
        L7c:
            java.lang.Object r5 = kotlin.coroutines.intrinsics.a.d()
            if (r4 != r5) goto L83
            return r4
        L83:
            pf0.j r4 = pf0.j.f86523a
            return r4
        L86:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "offerInternal returned "
            java.lang.String r5 = kotlin.jvm.internal.j.p(r5, r1)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.b.z(java.lang.Object, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.u
    public boolean A(Throwable cause) {
        boolean z11;
        k<?> kVar = new k<>(cause);
        LockFreeLinkedListNode lockFreeLinkedListNode = this.queue;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNodeO = lockFreeLinkedListNode.o();
            z11 = true;
            if (!(!(lockFreeLinkedListNodeO instanceof k))) {
                z11 = false;
                break;
            }
            if (lockFreeLinkedListNodeO.h(kVar, lockFreeLinkedListNode)) {
                break;
            }
        }
        if (!z11) {
            kVar = (k) this.queue.o();
        }
        m(kVar);
        if (z11) {
            r(cause);
        }
        return z11;
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object B(E e11, kotlin.coroutines.c<? super pf0.j> cVar) {
        if (w(e11) == kotlinx.coroutines.channels.a.f81284b) {
            return pf0.j.f86523a;
        }
        Object objZ = z(e11, cVar);
        return objZ == kotlin.coroutines.intrinsics.b.d() ? objZ : pf0.j.f86523a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.LockFreeLinkedListNode] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected kotlinx.coroutines.channels.r<E> C() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.m r0 = r4.queue
        L2:
            java.lang.Object r1 = r0.m()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof kotlinx.coroutines.channels.r
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            kotlinx.coroutines.channels.r r2 = (kotlinx.coroutines.channels.r) r2
            boolean r2 = r2 instanceof kotlinx.coroutines.channels.k
            if (r2 == 0) goto L20
            boolean r2 = r1.r()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r1.u()
            if (r2 != 0) goto L29
        L26:
            kotlinx.coroutines.channels.r r1 = (kotlinx.coroutines.channels.r) r1
            return r1
        L29:
            r2.q()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.b.C():kotlinx.coroutines.channels.r");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final kotlinx.coroutines.channels.t D() {
        /*
            r4 = this;
            kotlinx.coroutines.internal.m r0 = r4.queue
        L2:
            java.lang.Object r1 = r0.m()
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = 0
            if (r1 != r0) goto Ld
        Lb:
            r1 = r2
            goto L26
        Ld:
            boolean r3 = r1 instanceof kotlinx.coroutines.channels.t
            if (r3 != 0) goto L12
            goto Lb
        L12:
            r2 = r1
            kotlinx.coroutines.channels.t r2 = (kotlinx.coroutines.channels.t) r2
            boolean r2 = r2 instanceof kotlinx.coroutines.channels.k
            if (r2 == 0) goto L20
            boolean r2 = r1.r()
            if (r2 != 0) goto L20
            goto L26
        L20:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r1.u()
            if (r2 != 0) goto L29
        L26:
            kotlinx.coroutines.channels.t r1 = (kotlinx.coroutines.channels.t) r1
            return r1
        L29:
            r2.q()
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.b.D():kotlinx.coroutines.channels.t");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        return kotlinx.coroutines.channels.a.f81287e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object e(kotlinx.coroutines.channels.t r5) {
        /*
            r4 = this;
            boolean r0 = r4.s()
            if (r0 == 0) goto L18
            kotlinx.coroutines.internal.m r0 = r4.queue
        L8:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = r0.o()
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.r
            if (r2 == 0) goto L11
            return r1
        L11:
            boolean r1 = r1.h(r5, r0)
            if (r1 == 0) goto L8
            goto L39
        L18:
            kotlinx.coroutines.internal.m r0 = r4.queue
            kotlinx.coroutines.channels.b$b r1 = new kotlinx.coroutines.channels.b$b
            r1.<init>(r5, r4)
        L1f:
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = r0.o()
            boolean r3 = r2 instanceof kotlinx.coroutines.channels.r
            if (r3 == 0) goto L28
            return r2
        L28:
            int r2 = r2.w(r5, r0, r1)
            r3 = 1
            if (r2 == r3) goto L34
            r3 = 2
            if (r2 == r3) goto L33
            goto L1f
        L33:
            r3 = 0
        L34:
            if (r3 != 0) goto L39
            kotlinx.coroutines.internal.y r5 = kotlinx.coroutines.channels.a.f81287e
            return r5
        L39:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.b.e(kotlinx.coroutines.channels.t):java.lang.Object");
    }

    protected String f() {
        return "";
    }

    protected final k<?> g() {
        LockFreeLinkedListNode lockFreeLinkedListNodeN = this.queue.n();
        k<?> kVar = lockFreeLinkedListNodeN instanceof k ? (k) lockFreeLinkedListNodeN : null;
        if (kVar == null) {
            return null;
        }
        m(kVar);
        return kVar;
    }

    @Override // kotlinx.coroutines.channels.u
    public final Object h(E element) {
        Object objW = w(element);
        if (objW == kotlinx.coroutines.channels.a.f81284b) {
            return h.INSTANCE.c(pf0.j.f86523a);
        }
        if (objW == kotlinx.coroutines.channels.a.f81285c) {
            k<?> kVarI = i();
            return kVarI == null ? h.INSTANCE.b() : h.INSTANCE.a(p(kVarI));
        }
        if (objW instanceof k) {
            return h.INSTANCE.a(p((k) objW));
        }
        throw new IllegalStateException(kotlin.jvm.internal.j.p("trySend returned ", objW).toString());
    }

    protected final k<?> i() {
        LockFreeLinkedListNode lockFreeLinkedListNodeO = this.queue.o();
        k<?> kVar = lockFreeLinkedListNodeO instanceof k ? (k) lockFreeLinkedListNodeO : null;
        if (kVar == null) {
            return null;
        }
        m(kVar);
        return kVar;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    protected final kotlinx.coroutines.internal.m getQueue() {
        return this.queue;
    }

    @Override // kotlinx.coroutines.channels.u
    public final boolean o() {
        return i() != null;
    }

    protected abstract boolean s();

    protected abstract boolean t();

    public String toString() {
        return l0.a(this) + '@' + l0.b(this) + '{' + k() + '}' + f();
    }

    @Override // kotlinx.coroutines.channels.u
    public void v(yf0.l<? super Throwable, pf0.j> handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f81289c;
        if (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, null, handler)) {
            Object obj = this.onCloseHandler;
            if (obj != kotlinx.coroutines.channels.a.f81288f) {
                throw new IllegalStateException(kotlin.jvm.internal.j.p("Another handler was already registered: ", obj));
            }
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        k<?> kVarI = i();
        if (kVarI == null || !androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, handler, kotlinx.coroutines.channels.a.f81288f)) {
            return;
        }
        handler.invoke(kVarI.closeCause);
    }

    protected Object w(E element) {
        r<E> rVarC;
        do {
            rVarC = C();
            if (rVarC == null) {
                return kotlinx.coroutines.channels.a.f81285c;
            }
        } while (rVarC.e(element, null) == null);
        rVarC.d(element);
        return rVarC.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final r<?> y(E element) {
        LockFreeLinkedListNode lockFreeLinkedListNodeO;
        kotlinx.coroutines.internal.m mVar = this.queue;
        a aVar = new a(element);
        do {
            lockFreeLinkedListNodeO = mVar.o();
            if (lockFreeLinkedListNodeO instanceof r) {
                return (r) lockFreeLinkedListNodeO;
            }
        } while (!lockFreeLinkedListNodeO.h(aVar, mVar));
        return null;
    }

    /* JADX INFO: compiled from: AbstractChannel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0014\u0010\u000b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0010\u001a\u00028\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/channels/b$a;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/t;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$b;", "otherOp", "Lkotlinx/coroutines/internal/y;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lpf0/j;", "x", "Lkotlinx/coroutines/channels/k;", "closed", "z", "", "toString", "d", "Ljava/lang/Object;", "element", "", "y", "()Ljava/lang/Object;", "pollResult", "<init>", "(Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class a<E> extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final E element;

        public a(E e11) {
            this.element = e11;
        }

        @Override // kotlinx.coroutines.channels.t
        public y A(LockFreeLinkedListNode.b otherOp) {
            return kotlinx.coroutines.r.f81491a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "SendBuffered@" + l0.b(this) + '(' + this.element + ')';
        }

        @Override // kotlinx.coroutines.channels.t
        /* JADX INFO: renamed from: y, reason: from getter */
        public Object getElement() {
            return this.element;
        }

        @Override // kotlinx.coroutines.channels.t
        public void x() {
        }

        @Override // kotlinx.coroutines.channels.t
        public void z(k<?> kVar) {
        }
    }

    protected void x(LockFreeLinkedListNode closed) {
    }
}
