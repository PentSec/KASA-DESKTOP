package io.reactivex.internal.util;

import df0.n;

/* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f79481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f79482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f79483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f79484d;

    /* JADX INFO: renamed from: io.reactivex.internal.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
    public interface InterfaceC0549a<T> extends n<T> {
        @Override // df0.n
        boolean test(T t11);
    }

    public a(int i11) {
        this.f79481a = i11;
        Object[] objArr = new Object[i11 + 1];
        this.f79482b = objArr;
        this.f79483c = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(uk0.b<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f79482b
            int r1 = r4.f79481a
        L4:
            r2 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.a.a(uk0.b):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean b(ze0.v<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f79482b
            int r1 = r4.f79481a
        L4:
            r2 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.a.b(ze0.v):boolean");
    }

    public void c(T t11) {
        int i11 = this.f79481a;
        int i12 = this.f79484d;
        if (i12 == i11) {
            Object[] objArr = new Object[i11 + 1];
            this.f79483c[i11] = objArr;
            this.f79483c = objArr;
            i12 = 0;
        }
        this.f79483c[i12] = t11;
        this.f79484d = i12 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(io.reactivex.internal.util.a.InterfaceC0549a<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f79482b
            int r1 = r4.f79481a
        L4:
            if (r0 == 0) goto L1d
            r2 = 0
        L7:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L18
        Le:
            boolean r3 = r5.test(r3)
            if (r3 == 0) goto L15
            return
        L15:
            int r2 = r2 + 1
            goto L7
        L18:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.a.d(io.reactivex.internal.util.a$a):void");
    }

    public void e(T t11) {
        this.f79482b[0] = t11;
    }
}
