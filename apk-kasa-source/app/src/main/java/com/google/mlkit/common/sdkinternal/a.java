package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.sdkinternal.a;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue<Object> f8324a = new ReferenceQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<b> f8325b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.google.mlkit.common.sdkinternal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public interface InterfaceC0168a {
        @KeepForSdk
        void a();
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    static class b extends PhantomReference<Object> implements InterfaceC0168a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<b> f8326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f8327b;

        private b(Object obj, ReferenceQueue<? super Object> referenceQueue, Set<b> set, Runnable runnable) {
            super(obj, referenceQueue);
            this.f8326a = set;
            this.f8327b = runnable;
        }

        @Override // com.google.mlkit.common.sdkinternal.a.InterfaceC0168a
        public final void a() {
            if (this.f8326a.remove(this)) {
                clear();
                this.f8327b.run();
            }
        }
    }

    private a() {
    }

    @KeepForSdk
    public static a a() {
        ThreadFactory threadFactory = n.f8355a;
        a aVar = new a();
        aVar.b(aVar, p.f8358a);
        final ReferenceQueue<Object> referenceQueue = aVar.f8324a;
        final Set<b> set = aVar.f8325b;
        threadFactory.newThread(new Runnable(referenceQueue, set) { // from class: com.google.mlkit.common.sdkinternal.o

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ReferenceQueue f8356a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Set f8357b;

            {
                this.f8356a = referenceQueue;
                this.f8357b = set;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = this.f8356a;
                Set set2 = this.f8357b;
                while (!set2.isEmpty()) {
                    try {
                        ((a.b) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }).start();
        return aVar;
    }

    @KeepForSdk
    public InterfaceC0168a b(Object obj, Runnable runnable) {
        b bVar = new b(obj, this.f8324a, this.f8325b, runnable);
        this.f8325b.add(bVar);
        return bVar;
    }
}
