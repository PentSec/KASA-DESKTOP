package io.reactivex.internal.util;

import androidx.core.location.LocationRequestCompat;
import io.reactivex.internal.queue.SpscArrayQueue;
import ze0.v;

/* JADX INFO: compiled from: QueueDrainHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static <T, U> boolean a(boolean z11, boolean z12, v<?> vVar, boolean z13, gf0.i<?> iVar, io.reactivex.disposables.b bVar, f<T, U> fVar) {
        if (fVar.d()) {
            iVar.clear();
            bVar.dispose();
            return true;
        }
        if (!z11) {
            return false;
        }
        if (z13) {
            if (!z12) {
                return false;
            }
            if (bVar != null) {
                bVar.dispose();
            }
            Throwable thB = fVar.b();
            if (thB != null) {
                vVar.onError(thB);
            } else {
                vVar.onComplete();
            }
            return true;
        }
        Throwable thB2 = fVar.b();
        if (thB2 != null) {
            iVar.clear();
            if (bVar != null) {
                bVar.dispose();
            }
            vVar.onError(thB2);
            return true;
        }
        if (!z12) {
            return false;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        vVar.onComplete();
        return true;
    }

    public static <T> gf0.i<T> b(int i11) {
        return i11 < 0 ? new io.reactivex.internal.queue.a(-i11) : new SpscArrayQueue(i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        r1 = r15.c(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r1 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T, U> void c(gf0.h<T> r11, ze0.v<? super U> r12, boolean r13, io.reactivex.disposables.b r14, io.reactivex.internal.util.f<T, U> r15) {
        /*
            r0 = 1
            r1 = r0
        L2:
            boolean r2 = r15.L1()
            boolean r3 = r11.isEmpty()
            r4 = r12
            r5 = r13
            r6 = r11
            r7 = r14
            r8 = r15
            boolean r2 = a(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L16
            return
        L16:
            boolean r3 = r15.L1()
            java.lang.Object r2 = r11.poll()
            if (r2 != 0) goto L22
            r10 = r0
            goto L24
        L22:
            r4 = 0
            r10 = r4
        L24:
            r4 = r10
            r5 = r12
            r6 = r13
            r7 = r11
            r8 = r14
            r9 = r15
            boolean r3 = a(r3, r4, r5, r6, r7, r8, r9)
            if (r3 == 0) goto L31
            return
        L31:
            if (r10 == 0) goto L3b
            int r1 = -r1
            int r1 = r15.c(r1)
            if (r1 != 0) goto L2
            return
        L3b:
            r15.a(r12, r2)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.i.c(gf0.h, ze0.v, boolean, io.reactivex.disposables.b, io.reactivex.internal.util.f):void");
    }

    public static void d(uk0.c cVar, int i11) {
        cVar.request(i11 < 0 ? LocationRequestCompat.PASSIVE_INTERVAL : i11);
    }
}
