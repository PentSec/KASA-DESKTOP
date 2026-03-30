package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.Comparable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlinx.coroutines.internal.d0;

/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b&\u0010'J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082\u0010¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR$\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\u000f\u0010\nR\u0011\u0010%\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lkotlinx/coroutines/internal/c0;", "Lkotlinx/coroutines/internal/d0;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "i", "Lpf0/j;", "l", "(I)V", "k", "", "f", "()[Lkotlinx/coroutines/internal/d0;", "j", "m", "(II)V", "e", "()Lkotlinx/coroutines/internal/d0;", "node", "", "g", "(Lkotlinx/coroutines/internal/d0;)Z", "b", FirebaseAnalytics.Param.INDEX, "h", "(I)Lkotlinx/coroutines/internal/d0;", "a", "(Lkotlinx/coroutines/internal/d0;)V", "[Lkotlinx/coroutines/internal/d0;", "value", "c", "()I", "size", "d", "()Z", "isEmpty", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class c0<T extends d0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;
    private T[] a;

    private final T[] f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new d0[4];
            this.a = tArr2;
            return tArr2;
        }
        if (get_size() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, get_size() * 2);
        kotlin.jvm.internal.j.g(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((d0[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void j(int i11) {
        this._size = i11;
    }

    private final void k(int i11) {
        while (true) {
            int i12 = (i11 * 2) + 1;
            if (i12 >= get_size()) {
                return;
            }
            T[] tArr = this.a;
            kotlin.jvm.internal.j.e(tArr);
            int i13 = i12 + 1;
            if (i13 < get_size()) {
                T t11 = tArr[i13];
                kotlin.jvm.internal.j.e(t11);
                T t12 = tArr[i12];
                kotlin.jvm.internal.j.e(t12);
                if (((Comparable) t11).compareTo(t12) < 0) {
                    i12 = i13;
                }
            }
            T t13 = tArr[i11];
            kotlin.jvm.internal.j.e(t13);
            T t14 = tArr[i12];
            kotlin.jvm.internal.j.e(t14);
            if (((Comparable) t13).compareTo(t14) <= 0) {
                return;
            }
            m(i11, i12);
            i11 = i12;
        }
    }

    private final void l(int i11) {
        while (i11 > 0) {
            T[] tArr = this.a;
            kotlin.jvm.internal.j.e(tArr);
            int i12 = (i11 - 1) / 2;
            T t11 = tArr[i12];
            kotlin.jvm.internal.j.e(t11);
            T t12 = tArr[i11];
            kotlin.jvm.internal.j.e(t12);
            if (((Comparable) t11).compareTo(t12) <= 0) {
                return;
            }
            m(i11, i12);
            i11 = i12;
        }
    }

    private final void m(int i11, int j11) {
        T[] tArr = this.a;
        kotlin.jvm.internal.j.e(tArr);
        T t11 = tArr[j11];
        kotlin.jvm.internal.j.e(t11);
        T t12 = tArr[i11];
        kotlin.jvm.internal.j.e(t12);
        tArr[i11] = t11;
        tArr[j11] = t12;
        t11.setIndex(i11);
        t12.setIndex(j11);
    }

    public final void a(T node) {
        node.a(this);
        d0[] d0VarArrF = f();
        int i11 = get_size();
        j(i11 + 1);
        d0VarArrF[i11] = node;
        node.setIndex(i11);
        l(i11);
    }

    public final T b() {
        T[] tArr = this.a;
        if (tArr == null) {
            return null;
        }
        return tArr[0];
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    public final boolean d() {
        return get_size() == 0;
    }

    public final T e() {
        T t11;
        synchronized (this) {
            t11 = (T) b();
        }
        return t11;
    }

    public final boolean g(T node) {
        boolean z11;
        synchronized (this) {
            if (node.c() == null) {
                z11 = false;
            } else {
                h(node.getIndex());
                z11 = true;
            }
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T h(int r6) {
        /*
            r5 = this;
            T extends kotlinx.coroutines.internal.d0 & java.lang.Comparable<? super T>[] r0 = r5.a
            kotlin.jvm.internal.j.e(r0)
            int r1 = r5.get_size()
            r2 = -1
            int r1 = r1 + r2
            r5.j(r1)
            int r1 = r5.get_size()
            if (r6 >= r1) goto L3d
            int r1 = r5.get_size()
            r5.m(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            kotlin.jvm.internal.j.e(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.j.e(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.m(r6, r1)
            r5.l(r1)
            goto L3d
        L3a:
            r5.k(r6)
        L3d:
            int r6 = r5.get_size()
            r6 = r0[r6]
            kotlin.jvm.internal.j.e(r6)
            r1 = 0
            r6.a(r1)
            r6.setIndex(r2)
            int r2 = r5.get_size()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.c0.h(int):kotlinx.coroutines.internal.d0");
    }

    public final T i() {
        T t11;
        synchronized (this) {
            t11 = get_size() > 0 ? (T) h(0) : null;
        }
        return t11;
    }
}
