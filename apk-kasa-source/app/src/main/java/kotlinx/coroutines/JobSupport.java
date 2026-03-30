package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.o1;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0005\u009b\u0001h¥\u0001B\u0012\u0012\u0007\u0010¢\u0001\u001a\u00020\u0015¢\u0006\u0006\b£\u0001\u0010¤\u0001J#\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u0010*\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b!\u0010\u001eJ\u0019\u0010#\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b#\u0010$J1\u0010*\u001a\u00020)2\u0018\u0010'\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00100%j\u0002`&2\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020)H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020)H\u0002¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b9\u00106J\u0019\u0010:\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0006\u001a\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b>\u0010?J#\u0010@\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010\u0006\u001a\u00020\u0013H\u0002¢\u0006\u0004\bC\u0010DJ*\u0010F\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010E\u001a\u00020B2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0082\u0010¢\u0006\u0004\bF\u0010GJ)\u0010I\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010H\u001a\u00020B2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u0004\u0018\u00010B*\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020N2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u0004\u0018\u00010\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ\u0019\u0010T\u001a\u00020\u00102\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u0015¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0010H\u0014¢\u0006\u0004\bX\u0010YJ\u0011\u0010\\\u001a\u00060Zj\u0002`[¢\u0006\u0004\b\\\u0010]J#\u0010_\u001a\u00060Zj\u0002`[*\u00020\u000b2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010NH\u0004¢\u0006\u0004\b_\u0010`J'\u0010b\u001a\u00020a2\u0018\u0010'\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00100%j\u0002`&¢\u0006\u0004\bb\u0010cJ7\u0010e\u001a\u00020a2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010d\u001a\u00020\u00152\u0018\u0010'\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00100%j\u0002`&¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u00102\u0006\u0010-\u001a\u00020)H\u0000¢\u0006\u0004\bg\u00104J\u001f\u0010h\u001a\u00020\u00102\u000e\u0010\u001c\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[H\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020NH\u0014¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\bl\u0010mJ\u0015\u0010o\u001a\u00020\u00102\u0006\u0010n\u001a\u00020\u0003¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\bq\u0010 J\u0017\u0010r\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\br\u0010 J\u0019\u0010s\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\bs\u0010tJ\u0013\u0010u\u001a\u00060Zj\u0002`[H\u0016¢\u0006\u0004\bu\u0010]J\u001b\u0010v\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\bv\u00106J\u0015\u0010x\u001a\u00020w2\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010{\u001a\u00020\u00102\u0006\u0010z\u001a\u00020\u000bH\u0010¢\u0006\u0004\b{\u0010mJ\u0019\u0010|\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b|\u0010mJ\u0017\u0010}\u001a\u00020\u00152\u0006\u0010z\u001a\u00020\u000bH\u0014¢\u0006\u0004\b}\u0010 J\u0019\u0010~\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0080\u0001\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ\u0011\u0010\u0081\u0001\u001a\u00020NH\u0016¢\u0006\u0005\b\u0081\u0001\u0010kJ\u0011\u0010\u0082\u0001\u001a\u00020NH\u0007¢\u0006\u0005\b\u0082\u0001\u0010kJ\u0011\u0010\u0083\u0001\u001a\u00020NH\u0010¢\u0006\u0005\b\u0083\u0001\u0010kJ\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0017\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0004H\u0080@ø\u0001\u0000¢\u0006\u0005\b\u0086\u0001\u0010RR\u001e\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u00108R\u0019\u0010\u008c\u0001\u001a\u0007\u0012\u0002\b\u00030\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R.\u0010\u0092\u0001\u001a\u0004\u0018\u00010w2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010w8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0085\u0001R\u0016\u0010\u0094\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010WR\u0013\u0010\u0095\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010WR\u0013\u0010\u0097\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010WR\u0016\u0010\u0099\u0001\u001a\u00020\u00158PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010WR\u001b\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u009a\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u009f\u0001\u001a\u00020\u00158TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010WR\u0016\u0010¡\u0001\u001a\u00020\u00158PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010W\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006¦\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/o1;", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/c2;", "", "Lkotlinx/coroutines/JobSupport$c;", DefaultStatesBean.KEY_STATE, "proposedUpdate", "U", "(Lkotlinx/coroutines/JobSupport$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "Y", "(Lkotlinx/coroutines/JobSupport$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Lpf0/j;", "G", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lkotlinx/coroutines/j1;", "update", "", "C0", "(Lkotlinx/coroutines/j1;Ljava/lang/Object;)Z", "R", "(Lkotlinx/coroutines/j1;Ljava/lang/Object;)V", "Lkotlinx/coroutines/z1;", "list", "cause", "o0", "(Lkotlinx/coroutines/z1;Ljava/lang/Throwable;)V", "O", "(Ljava/lang/Throwable;)Z", "p0", "", "x0", "(Ljava/lang/Object;)I", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "onCancelling", "Lkotlinx/coroutines/u1;", "l0", "(Lyf0/l;Z)Lkotlinx/coroutines/u1;", "expect", "node", "F", "(Ljava/lang/Object;Lkotlinx/coroutines/z1;Lkotlinx/coroutines/u1;)Z", "Lkotlinx/coroutines/y0;", "t0", "(Lkotlinx/coroutines/y0;)V", "u0", "(Lkotlinx/coroutines/u1;)V", "N", "(Ljava/lang/Object;)Ljava/lang/Object;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Object;)Ljava/lang/Throwable;", "j0", "b0", "(Lkotlinx/coroutines/j1;)Lkotlinx/coroutines/z1;", "D0", "(Lkotlinx/coroutines/j1;Ljava/lang/Throwable;)Z", "E0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "F0", "(Lkotlinx/coroutines/j1;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/w;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lkotlinx/coroutines/j1;)Lkotlinx/coroutines/w;", "child", "G0", "(Lkotlinx/coroutines/JobSupport$c;Lkotlinx/coroutines/w;Ljava/lang/Object;)Z", "lastChild", ExifInterface.LATITUDE_SOUTH, "(Lkotlinx/coroutines/JobSupport$c;Lkotlinx/coroutines/w;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "n0", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/w;", "", "y0", "(Ljava/lang/Object;)Ljava/lang/String;", "J", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "parent", "g0", "(Lkotlinx/coroutines/o1;)V", "start", "()Z", "s0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "t", "()Ljava/util/concurrent/CancellationException;", HitTask.PushType.MESSAGE, "z0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/w0;", "r", "(Lyf0/l;)Lkotlinx/coroutines/w0;", "invokeImmediately", "y", "(ZZLyf0/l;)Lkotlinx/coroutines/w0;", "v0", "b", "(Ljava/util/concurrent/CancellationException;)V", "P", "()Ljava/lang/String;", "M", "(Ljava/lang/Throwable;)V", "parentJob", "i", "(Lkotlinx/coroutines/c2;)V", "Q", "K", "L", "(Ljava/lang/Object;)Z", "w", "k0", "Lkotlinx/coroutines/v;", "p", "(Lkotlinx/coroutines/x;)Lkotlinx/coroutines/v;", "exception", "f0", "q0", "e0", "r0", "(Ljava/lang/Object;)V", "H", "toString", "B0", "m0", ExifInterface.LONGITUDE_WEST, "()Ljava/lang/Object;", "I", "X", "exceptionOrNull", "Lkotlin/coroutines/CoroutineContext$b;", "getKey", "()Lkotlin/coroutines/CoroutineContext$b;", "key", "value", "c0", "()Lkotlinx/coroutines/v;", "w0", "(Lkotlinx/coroutines/v;)V", "parentHandle", "d0", "isActive", "isCompleted", "h0", "isCancelled", "a0", "onCancelComplete", "Lkotlin/sequences/g;", "a", "()Lkotlin/sequences/g;", "children", "i0", "isScopedCoroutine", "Z", "handlesException", "active", "<init>", "(Z)V", "c", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class JobSupport implements o1, x, c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f81241a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0014R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/JobSupport$a;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/q;", "Lkotlinx/coroutines/o1;", "parent", "", "t", "", "F", "Lkotlinx/coroutines/JobSupport;", "k", "Lkotlinx/coroutines/JobSupport;", "job", "Lkotlin/coroutines/c;", "delegate", "<init>", "(Lkotlin/coroutines/c;Lkotlinx/coroutines/JobSupport;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static final class a<T> extends q<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final JobSupport job;

        public a(kotlin.coroutines.c<? super T> cVar, JobSupport jobSupport) {
            super(cVar, 1);
            this.job = jobSupport;
        }

        @Override // kotlinx.coroutines.q
        protected String F() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.q
        public Throwable t(o1 parent) {
            Throwable thE;
            Object objD0 = this.job.d0();
            return (!(objD0 instanceof c) || (thE = ((c) objD0).e()) == null) ? objD0 instanceof a0 ? ((a0) objD0).cause : parent.t() : thE;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/JobSupport$b;", "Lkotlinx/coroutines/u1;", "", "cause", "Lpf0/j;", "x", "Lkotlinx/coroutines/JobSupport;", "e", "Lkotlinx/coroutines/JobSupport;", "parent", "Lkotlinx/coroutines/JobSupport$c;", "f", "Lkotlinx/coroutines/JobSupport$c;", DefaultStatesBean.KEY_STATE, "Lkotlinx/coroutines/w;", "g", "Lkotlinx/coroutines/w;", "child", "", "i", "Ljava/lang/Object;", "proposedUpdate", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$c;Lkotlinx/coroutines/w;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static final class b extends u1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final JobSupport parent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final w child;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final Object proposedUpdate;

        public b(JobSupport jobSupport, c cVar, w wVar, Object obj) {
            this.parent = jobSupport;
            this.state = cVar;
            this.child = wVar;
            this.proposedUpdate = obj;
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
            x(th2);
            return pf0.j.f86523a;
        }

        @Override // kotlinx.coroutines.c0
        public void x(Throwable th2) {
            this.parent.S(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\u0006\u0010$\u001a\u00020\u001f\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b.\u0010/J\u001f\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0010R\u0011\u0010*\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b)\u0010!R\u0011\u0010,\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b+\u0010!R\u0014\u0010-\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010!¨\u00060"}, d2 = {"Lkotlinx/coroutines/JobSupport$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/j1;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "()Ljava/util/ArrayList;", "proposedException", "", "i", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Lpf0/j;", "a", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/z1;", "Lkotlinx/coroutines/z1;", "c", "()Lkotlinx/coroutines/z1;", "list", "value", "d", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)V", "exceptionsHolder", "", "g", "()Z", "j", "(Z)V", "isCompleting", "e", "()Ljava/lang/Throwable;", "l", "rootCause", "h", "isSealed", "f", "isCancelling", "isActive", "<init>", "(Lkotlinx/coroutines/z1;ZLjava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private static final class c implements j1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final z1 list;

        public c(z1 z1Var, boolean z11, Throwable th2) {
            this.list = z1Var;
            this._isCompleting = z11 ? 1 : 0;
            this._rootCause = th2;
        }

        private final ArrayList<Throwable> b() {
            return new ArrayList<>(4);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        private final Object get_exceptionsHolder() {
            return this._exceptionsHolder;
        }

        private final void k(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void a(Throwable exception) {
            Throwable thE = e();
            if (thE == null) {
                l(exception);
                return;
            }
            if (exception == thE) {
                return;
            }
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                k(exception);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.jvm.internal.j.p("State is ", obj).toString());
                }
                ((ArrayList) obj).add(exception);
            } else {
                if (exception == obj) {
                    return;
                }
                ArrayList<Throwable> arrayListB = b();
                arrayListB.add(obj);
                arrayListB.add(exception);
                k(arrayListB);
            }
        }

        @Override // kotlinx.coroutines.j1
        /* JADX INFO: renamed from: c, reason: from getter */
        public z1 getList() {
            return this.list;
        }

        public final Throwable e() {
            return (Throwable) this._rootCause;
        }

        public final boolean f() {
            return e() != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean g() {
            return this._isCompleting;
        }

        public final boolean h() {
            return get_exceptionsHolder() == v1.f81577e;
        }

        public final List<Throwable> i(Throwable proposedException) {
            ArrayList<Throwable> arrayListB;
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                arrayListB = b();
            } else if (obj instanceof Throwable) {
                ArrayList<Throwable> arrayListB2 = b();
                arrayListB2.add(obj);
                arrayListB = arrayListB2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(kotlin.jvm.internal.j.p("State is ", obj).toString());
                }
                arrayListB = (ArrayList) obj;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListB.add(0, thE);
            }
            if (proposedException != null && !kotlin.jvm.internal.j.c(proposedException, thE)) {
                arrayListB.add(proposedException);
            }
            k(v1.f81577e);
            return arrayListB;
        }

        @Override // kotlinx.coroutines.j1
        /* JADX INFO: renamed from: isActive */
        public boolean getIsActive() {
            return e() == null;
        }

        public final void j(boolean z11) {
            this._isCompleting = z11 ? 1 : 0;
        }

        public final void l(Throwable th2) {
            this._rootCause = th2;
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + get_exceptionsHolder() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: compiled from: LockFreeLinkedList.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/JobSupport$d", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$a;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "i", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class d extends LockFreeLinkedListNode.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LockFreeLinkedListNode f81248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JobSupport f81249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f81250f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockFreeLinkedListNode lockFreeLinkedListNode, JobSupport jobSupport, Object obj) {
            super(lockFreeLinkedListNode);
            this.f81248d = lockFreeLinkedListNode;
            this.f81249e = jobSupport;
            this.f81250f = obj;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object g(LockFreeLinkedListNode affected) {
            if (this.f81249e.d0() == this.f81250f) {
                return null;
            }
            return kotlinx.coroutines.internal.n.a();
        }
    }

    public JobSupport(boolean z11) {
        this._state = z11 ? v1.f81579g : v1.f81578f;
        this._parentHandle = null;
    }

    public static /* synthetic */ CancellationException A0(JobSupport jobSupport, Throwable th2, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return jobSupport.z0(th2, str);
    }

    private final boolean C0(j1 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.a.a(f81241a, this, state, v1.g(update))) {
            return false;
        }
        q0(null);
        r0(update);
        R(state, update);
        return true;
    }

    private final boolean D0(j1 state, Throwable rootCause) throws Throwable {
        z1 z1VarB0 = b0(state);
        if (z1VarB0 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.a.a(f81241a, this, state, new c(z1VarB0, false, rootCause))) {
            return false;
        }
        o0(z1VarB0, rootCause);
        return true;
    }

    private final Object E0(Object state, Object proposedUpdate) {
        return !(state instanceof j1) ? v1.f81573a : ((!(state instanceof y0) && !(state instanceof u1)) || (state instanceof w) || (proposedUpdate instanceof a0)) ? F0((j1) state, proposedUpdate) : C0((j1) state, proposedUpdate) ? proposedUpdate : v1.f81575c;
    }

    private final boolean F(Object expect, z1 list, u1 node) {
        int iW;
        d dVar = new d(node, this, expect);
        do {
            iW = list.o().w(node, list, dVar);
            if (iW == 1) {
                return true;
            }
        } while (iW != 2);
        return false;
    }

    private final Object F0(j1 state, Object proposedUpdate) throws Throwable {
        z1 z1VarB0 = b0(state);
        if (z1VarB0 == null) {
            return v1.f81575c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(z1VarB0, false, null);
        }
        synchronized (cVar) {
            if (cVar.g()) {
                return v1.f81573a;
            }
            cVar.j(true);
            if (cVar != state && !androidx.concurrent.futures.a.a(f81241a, this, state, cVar)) {
                return v1.f81575c;
            }
            boolean zF = cVar.f();
            a0 a0Var = proposedUpdate instanceof a0 ? (a0) proposedUpdate : null;
            if (a0Var != null) {
                cVar.a(a0Var.cause);
            }
            Throwable thE = true ^ zF ? cVar.e() : null;
            pf0.j jVar = pf0.j.f86523a;
            if (thE != null) {
                o0(z1VarB0, thE);
            }
            w wVarV = V(state);
            return (wVarV == null || !G0(cVar, wVarV, proposedUpdate)) ? U(cVar, proposedUpdate) : v1.f81574b;
        }
    }

    private final void G(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th2 : exceptions) {
            if (th2 != rootCause && th2 != rootCause && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                pf0.b.a(rootCause, th2);
            }
        }
    }

    private final boolean G0(c state, w child, Object proposedUpdate) {
        while (o1.a.d(child.childJob, false, false, new b(this, state, child, proposedUpdate), 1, null) == a2.f81262a) {
            child = n0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    private final Object J(kotlin.coroutines.c<Object> cVar) {
        a aVar = new a(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), this);
        aVar.A();
        s.a(aVar, r(new e2(aVar)));
        Object objV = aVar.v();
        if (objV == kotlin.coroutines.intrinsics.b.d()) {
            kotlin.coroutines.jvm.internal.f.c(cVar);
        }
        return objV;
    }

    private final Object N(Object cause) {
        Object objE0;
        do {
            Object objD0 = d0();
            if (!(objD0 instanceof j1) || ((objD0 instanceof c) && ((c) objD0).g())) {
                return v1.f81573a;
            }
            objE0 = E0(objD0, new a0(T(cause), false, 2, null));
        } while (objE0 == v1.f81575c);
        return objE0;
    }

    private final boolean O(Throwable cause) {
        if (i0()) {
            return true;
        }
        boolean z11 = cause instanceof CancellationException;
        v vVarC0 = c0();
        return (vVarC0 == null || vVarC0 == a2.f81262a) ? z11 : vVarC0.b(cause) || z11;
    }

    private final void R(j1 state, Object update) throws Throwable {
        v vVarC0 = c0();
        if (vVarC0 != null) {
            vVarC0.dispose();
            w0(a2.f81262a);
        }
        a0 a0Var = update instanceof a0 ? (a0) update : null;
        Throwable th2 = a0Var != null ? a0Var.cause : null;
        if (!(state instanceof u1)) {
            z1 list = state.getList();
            if (list == null) {
                return;
            }
            p0(list, th2);
            return;
        }
        try {
            ((u1) state).x(th2);
        } catch (Throwable th3) {
            f0(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(c state, w lastChild, Object proposedUpdate) {
        w wVarN0 = n0(lastChild);
        if (wVarN0 == null || !G0(state, wVarN0, proposedUpdate)) {
            H(U(state, proposedUpdate));
        }
    }

    private final Throwable T(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th2 = (Throwable) cause;
            return th2 == null ? new JobCancellationException(P(), null, this) : th2;
        }
        if (cause != null) {
            return ((c2) cause).w();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object U(c state, Object proposedUpdate) throws Throwable {
        boolean zF;
        Throwable thY;
        a0 a0Var = proposedUpdate instanceof a0 ? (a0) proposedUpdate : null;
        Throwable th2 = a0Var == null ? null : a0Var.cause;
        synchronized (state) {
            zF = state.f();
            List<Throwable> listI = state.i(th2);
            thY = Y(state, listI);
            if (thY != null) {
                G(thY, listI);
            }
        }
        if (thY != null && thY != th2) {
            proposedUpdate = new a0(thY, false, 2, null);
        }
        if (thY != null) {
            if (O(thY) || e0(thY)) {
                if (proposedUpdate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((a0) proposedUpdate).b();
            }
        }
        if (!zF) {
            q0(thY);
        }
        r0(proposedUpdate);
        androidx.concurrent.futures.a.a(f81241a, this, state, v1.g(proposedUpdate));
        R(state, proposedUpdate);
        return proposedUpdate;
    }

    private final w V(j1 state) {
        w wVar = state instanceof w ? (w) state : null;
        if (wVar != null) {
            return wVar;
        }
        z1 list = state.getList();
        if (list == null) {
            return null;
        }
        return n0(list);
    }

    private final Throwable X(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var == null) {
            return null;
        }
        return a0Var.cause;
    }

    private final Throwable Y(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.f()) {
                return new JobCancellationException(P(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list = exceptions;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = exceptions.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th4 = (Throwable) next2;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    private final z1 b0(j1 state) {
        z1 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof y0) {
            return new z1();
        }
        if (!(state instanceof u1)) {
            throw new IllegalStateException(kotlin.jvm.internal.j.p("State should have list: ", state).toString());
        }
        u0((u1) state);
        return null;
    }

    private final Object j0(Object cause) throws Throwable {
        Throwable thT = null;
        while (true) {
            Object objD0 = d0();
            if (objD0 instanceof c) {
                synchronized (objD0) {
                    if (((c) objD0).h()) {
                        return v1.f81576d;
                    }
                    boolean zF = ((c) objD0).f();
                    if (cause != null || !zF) {
                        if (thT == null) {
                            thT = T(cause);
                        }
                        ((c) objD0).a(thT);
                    }
                    Throwable thE = zF ^ true ? ((c) objD0).e() : null;
                    if (thE != null) {
                        o0(((c) objD0).getList(), thE);
                    }
                    return v1.f81573a;
                }
            }
            if (!(objD0 instanceof j1)) {
                return v1.f81576d;
            }
            if (thT == null) {
                thT = T(cause);
            }
            j1 j1Var = (j1) objD0;
            if (!j1Var.getIsActive()) {
                Object objE0 = E0(objD0, new a0(thT, false, 2, null));
                if (objE0 == v1.f81573a) {
                    throw new IllegalStateException(kotlin.jvm.internal.j.p("Cannot happen in ", objD0).toString());
                }
                if (objE0 != v1.f81575c) {
                    return objE0;
                }
            } else if (D0(j1Var, thT)) {
                return v1.f81573a;
            }
        }
    }

    private final u1 l0(yf0.l<? super Throwable, pf0.j> handler, boolean onCancelling) {
        u1 n1Var;
        if (onCancelling) {
            n1Var = handler instanceof p1 ? (p1) handler : null;
            if (n1Var == null) {
                n1Var = new m1(handler);
            }
        } else {
            u1 u1Var = handler instanceof u1 ? (u1) handler : null;
            n1Var = u1Var != null ? u1Var : null;
            if (n1Var == null) {
                n1Var = new n1(handler);
            }
        }
        n1Var.z(this);
        return n1Var;
    }

    private final w n0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.r()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.o();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.n();
            if (!lockFreeLinkedListNode.r()) {
                if (lockFreeLinkedListNode instanceof w) {
                    return (w) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof z1) {
                    return null;
                }
            }
        }
    }

    private final void o0(z1 list, Throwable cause) throws Throwable {
        CompletionHandlerException completionHandlerException;
        q0(cause);
        CompletionHandlerException completionHandlerException2 = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeN = (LockFreeLinkedListNode) list.m(); !kotlin.jvm.internal.j.c(lockFreeLinkedListNodeN, list); lockFreeLinkedListNodeN = lockFreeLinkedListNodeN.n()) {
            if (lockFreeLinkedListNodeN instanceof p1) {
                u1 u1Var = (u1) lockFreeLinkedListNodeN;
                try {
                    u1Var.x(cause);
                } catch (Throwable th2) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        pf0.b.a(completionHandlerException2, th2);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + u1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException2 != null) {
            f0(completionHandlerException2);
        }
        O(cause);
    }

    private final void p0(z1 z1Var, Throwable th2) throws Throwable {
        CompletionHandlerException completionHandlerException;
        CompletionHandlerException completionHandlerException2 = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeN = (LockFreeLinkedListNode) z1Var.m(); !kotlin.jvm.internal.j.c(lockFreeLinkedListNodeN, z1Var); lockFreeLinkedListNodeN = lockFreeLinkedListNodeN.n()) {
            if (lockFreeLinkedListNodeN instanceof u1) {
                u1 u1Var = (u1) lockFreeLinkedListNodeN;
                try {
                    u1Var.x(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        pf0.b.a(completionHandlerException2, th3);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + u1Var + " for " + this, th3);
                    }
                }
            }
        }
        if (completionHandlerException2 == null) {
            return;
        }
        f0(completionHandlerException2);
    }

    private final void t0(y0 state) {
        z1 z1Var = new z1();
        Object i1Var = z1Var;
        if (!state.getIsActive()) {
            i1Var = new i1(z1Var);
        }
        androidx.concurrent.futures.a.a(f81241a, this, state, i1Var);
    }

    private final void u0(u1 state) {
        state.i(new z1());
        androidx.concurrent.futures.a.a(f81241a, this, state, state.n());
    }

    private final int x0(Object state) {
        if (state instanceof y0) {
            if (((y0) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.a.a(f81241a, this, state, v1.f81579g)) {
                return -1;
            }
            s0();
            return 1;
        }
        if (!(state instanceof i1)) {
            return 0;
        }
        if (!androidx.concurrent.futures.a.a(f81241a, this, state, ((i1) state).getList())) {
            return -1;
        }
        s0();
        return 1;
    }

    private final String y0(Object state) {
        if (!(state instanceof c)) {
            return state instanceof j1 ? ((j1) state).getIsActive() ? "Active" : "New" : state instanceof a0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        return cVar.f() ? "Cancelling" : cVar.g() ? "Completing" : "Active";
    }

    public final String B0() {
        return m0() + '{' + y0(d0()) + '}';
    }

    public final Object I(kotlin.coroutines.c<Object> cVar) throws Throwable {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof j1)) {
                if (objD0 instanceof a0) {
                    throw ((a0) objD0).cause;
                }
                return v1.h(objD0);
            }
        } while (x0(objD0) < 0);
        return J(cVar);
    }

    public final boolean K(Throwable cause) {
        return L(cause);
    }

    public final boolean L(Object cause) throws Throwable {
        Object objJ0 = v1.f81573a;
        if (a0() && (objJ0 = N(cause)) == v1.f81574b) {
            return true;
        }
        if (objJ0 == v1.f81573a) {
            objJ0 = j0(cause);
        }
        if (objJ0 == v1.f81573a || objJ0 == v1.f81574b) {
            return true;
        }
        if (objJ0 == v1.f81576d) {
            return false;
        }
        H(objJ0);
        return true;
    }

    public void M(Throwable cause) throws Throwable {
        L(cause);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String P() {
        return "Job was cancelled";
    }

    public boolean Q(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return L(cause) && getHandlesException();
    }

    public final Object W() throws Throwable {
        Object objD0 = d0();
        if (!(!(objD0 instanceof j1))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objD0 instanceof a0) {
            throw ((a0) objD0).cause;
        }
        return v1.h(objD0);
    }

    /* JADX INFO: renamed from: Z */
    public boolean getHandlesException() {
        return true;
    }

    @Override // kotlinx.coroutines.o1
    public final kotlin.sequences.g<o1> a() {
        return kotlin.sequences.k.b(new JobSupport$children$1(this, null));
    }

    public boolean a0() {
        return false;
    }

    @Override // kotlinx.coroutines.o1
    public void b(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(P(), null, this);
        }
        M(cause);
    }

    public final v c0() {
        return (v) this._parentHandle;
    }

    public final Object d0() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.t)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.t) obj).c(this);
        }
    }

    protected boolean e0(Throwable exception) {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r11, yf0.p<? super R, ? super CoroutineContext.a, ? extends R> pVar) {
        return (R) o1.a.b(this, r11, pVar);
    }

    protected final void g0(o1 parent) {
        if (parent == null) {
            w0(a2.f81262a);
            return;
        }
        parent.start();
        v vVarP = parent.p(this);
        w0(vVarP);
        if (isCompleted()) {
            vVarP.dispose();
            w0(a2.f81262a);
        }
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) o1.a.c(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public final CoroutineContext.b<?> getKey() {
        return o1.INSTANCE;
    }

    public final boolean h0() {
        Object objD0 = d0();
        return (objD0 instanceof a0) || ((objD0 instanceof c) && ((c) objD0).f());
    }

    @Override // kotlinx.coroutines.x
    public final void i(c2 parentJob) throws Throwable {
        L(parentJob);
    }

    protected boolean i0() {
        return false;
    }

    @Override // kotlinx.coroutines.o1
    public boolean isActive() {
        Object objD0 = d0();
        return (objD0 instanceof j1) && ((j1) objD0).getIsActive();
    }

    public final boolean isCompleted() {
        return !(d0() instanceof j1);
    }

    public final Object k0(Object proposedUpdate) {
        Object objE0;
        do {
            objE0 = E0(d0(), proposedUpdate);
            if (objE0 == v1.f81573a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, X(proposedUpdate));
            }
        } while (objE0 == v1.f81575c);
        return objE0;
    }

    public String m0() {
        return l0.a(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return o1.a.e(this, bVar);
    }

    @Override // kotlinx.coroutines.o1
    public final v p(x child) {
        return (v) o1.a.d(this, true, false, new w(child), 2, null);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return o1.a.f(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.o1
    public final w0 r(yf0.l<? super Throwable, pf0.j> handler) {
        return y(false, true, handler);
    }

    @Override // kotlinx.coroutines.o1
    public final boolean start() {
        int iX0;
        do {
            iX0 = x0(d0());
            if (iX0 == 0) {
                return false;
            }
        } while (iX0 != 1);
        return true;
    }

    @Override // kotlinx.coroutines.o1
    public final CancellationException t() {
        Object objD0 = d0();
        if (!(objD0 instanceof c)) {
            if (objD0 instanceof j1) {
                throw new IllegalStateException(kotlin.jvm.internal.j.p("Job is still new or active: ", this).toString());
            }
            return objD0 instanceof a0 ? A0(this, ((a0) objD0).cause, null, 1, null) : new JobCancellationException(kotlin.jvm.internal.j.p(l0.a(this), " has completed normally"), null, this);
        }
        Throwable thE = ((c) objD0).e();
        CancellationException cancellationExceptionZ0 = thE != null ? z0(thE, kotlin.jvm.internal.j.p(l0.a(this), " is cancelling")) : null;
        if (cancellationExceptionZ0 != null) {
            return cancellationExceptionZ0;
        }
        throw new IllegalStateException(kotlin.jvm.internal.j.p("Job is still new or active: ", this).toString());
    }

    public String toString() {
        return B0() + '@' + l0.b(this);
    }

    public final void v0(u1 node) {
        Object objD0;
        do {
            objD0 = d0();
            if (!(objD0 instanceof u1)) {
                if (!(objD0 instanceof j1) || ((j1) objD0).getList() == null) {
                    return;
                }
                node.s();
                return;
            }
            if (objD0 != node) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(f81241a, this, objD0, v1.f81579g));
    }

    @Override // kotlinx.coroutines.c2
    public CancellationException w() {
        Throwable thE;
        Object objD0 = d0();
        if (objD0 instanceof c) {
            thE = ((c) objD0).e();
        } else if (objD0 instanceof a0) {
            thE = ((a0) objD0).cause;
        } else {
            if (objD0 instanceof j1) {
                throw new IllegalStateException(kotlin.jvm.internal.j.p("Cannot be cancelling child in this state: ", objD0).toString());
            }
            thE = null;
        }
        CancellationException cancellationException = thE instanceof CancellationException ? (CancellationException) thE : null;
        return cancellationException == null ? new JobCancellationException(kotlin.jvm.internal.j.p("Parent job is ", y0(objD0)), thE, this) : cancellationException;
    }

    public final void w0(v vVar) {
        this._parentHandle = vVar;
    }

    @Override // kotlinx.coroutines.o1
    public final w0 y(boolean onCancelling, boolean invokeImmediately, yf0.l<? super Throwable, pf0.j> handler) {
        u1 u1VarL0 = l0(handler, onCancelling);
        while (true) {
            Object objD0 = d0();
            if (objD0 instanceof y0) {
                y0 y0Var = (y0) objD0;
                if (!y0Var.getIsActive()) {
                    t0(y0Var);
                } else if (androidx.concurrent.futures.a.a(f81241a, this, objD0, u1VarL0)) {
                    return u1VarL0;
                }
            } else {
                if (!(objD0 instanceof j1)) {
                    if (invokeImmediately) {
                        a0 a0Var = objD0 instanceof a0 ? (a0) objD0 : null;
                        handler.invoke(a0Var != null ? a0Var.cause : null);
                    }
                    return a2.f81262a;
                }
                z1 list = ((j1) objD0).getList();
                if (list != null) {
                    w0 w0Var = a2.f81262a;
                    if (onCancelling && (objD0 instanceof c)) {
                        synchronized (objD0) {
                            thE = ((c) objD0).e();
                            if (thE == null || ((handler instanceof w) && !((c) objD0).g())) {
                                if (F(objD0, list, u1VarL0)) {
                                    if (thE == null) {
                                        return u1VarL0;
                                    }
                                    w0Var = u1VarL0;
                                }
                            }
                            pf0.j jVar = pf0.j.f86523a;
                        }
                    }
                    if (thE != null) {
                        if (invokeImmediately) {
                            handler.invoke(thE);
                        }
                        return w0Var;
                    }
                    if (F(objD0, list, u1VarL0)) {
                        return u1VarL0;
                    }
                } else {
                    if (objD0 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    u0((u1) objD0);
                }
            }
        }
    }

    protected final CancellationException z0(Throwable th2, String str) {
        CancellationException jobCancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = P();
            }
            jobCancellationException = new JobCancellationException(str, th2, this);
        }
        return jobCancellationException;
    }

    protected void s0() {
    }

    protected void H(Object state) {
    }

    public void f0(Throwable exception) throws Throwable {
        throw exception;
    }

    protected void q0(Throwable cause) {
    }

    protected void r0(Object state) {
    }
}
