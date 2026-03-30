package io;

import androidx.exifinterface.media.ExifInterface;
import gg0.d;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j2;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.v0;
import yf0.p;

/* JADX INFO: compiled from: CoroutinesExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aX\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\u000f\u001a\u00020\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u001a\u0006\u0010\u0010\u001a\u00020\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/CoroutineStart;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "block", "Ldo/b;", "a", "(Lkotlinx/coroutines/j0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lyf0/p;)Ldo/b;", "Lkotlinx/coroutines/o1;", "job", "d", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final <T> p000do.b<T> a(j0 j0Var, CoroutineContext context, CoroutineStart start, p<? super j0, ? super c<? super T>, ? extends Object> block) {
        j.h(j0Var, "<this>");
        j.h(context, "context");
        j.h(start, "start");
        j.h(block, "block");
        p000do.b<T> bVarA = p000do.a.a(d.a(j0Var, context, start, block));
        j.g(bVarA, "from(this.future(context, start, block))");
        return bVarA;
    }

    public static /* synthetic */ p000do.b b(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return a(j0Var, coroutineContext, coroutineStart, pVar);
    }

    public static final o1 c() {
        return j2.b(null, 1, null);
    }

    public static final j0 d(o1 o1Var) {
        return o1Var != null ? k0.a(o1Var.plus(v0.c())) : k0.b();
    }

    public static /* synthetic */ j0 e(o1 o1Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            o1Var = null;
        }
        return d(o1Var);
    }
}
