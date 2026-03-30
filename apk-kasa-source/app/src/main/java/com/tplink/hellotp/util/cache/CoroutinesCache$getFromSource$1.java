package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j2;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: CoroutinesCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1", f = "CoroutinesCache.kt", l = {110}, m = "invokeSuspend")
final class CoroutinesCache$getFromSource$1<T> extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super T>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ l<kotlin.coroutines.c<? super o0<? extends T>>, Object> $source;
    final /* synthetic */ boolean $useFallback;
    int label;
    final /* synthetic */ CoroutinesCache this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CoroutinesCache.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1$1", f = "CoroutinesCache.kt", l = {112, 115}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super T>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ l<kotlin.coroutines.c<? super o0<? extends T>>, Object> $source;
        final /* synthetic */ boolean $useFallback;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CoroutinesCache this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(boolean z11, l<? super kotlin.coroutines.c<? super o0<? extends T>>, ? extends Object> lVar, CoroutinesCache coroutinesCache, String str, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$useFallback = z11;
            this.$source = lVar;
            this.this$0 = coroutinesCache;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$useFallback, this.$source, this.this$0, this.$key, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:6:0x000f, B:22:0x0049, B:10:0x001b, B:18:0x003c, B:15:0x0028), top: B:28:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                pf0.g.b(r7)     // Catch: java.lang.Exception -> L1f
                goto L47
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                pf0.g.b(r7)     // Catch: java.lang.Exception -> L1f
                goto L3c
            L1f:
                r7 = move-exception
                goto L51
            L21:
                pf0.g.b(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.j0 r7 = (kotlinx.coroutines.j0) r7
                kotlin.coroutines.CoroutineContext r7 = r7.getCoroutineContext()     // Catch: java.lang.Exception -> L1f
                com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1$1$deferred$1 r1 = new com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1$1$deferred$1     // Catch: java.lang.Exception -> L1f
                yf0.l<kotlin.coroutines.c<? super kotlinx.coroutines.o0<? extends T>>, java.lang.Object> r5 = r6.$source     // Catch: java.lang.Exception -> L1f
                r1.<init>(r5, r2)     // Catch: java.lang.Exception -> L1f
                r6.label = r4     // Catch: java.lang.Exception -> L1f
                java.lang.Object r7 = kotlinx.coroutines.j.g(r7, r1, r6)     // Catch: java.lang.Exception -> L1f
                if (r7 != r0) goto L3c
                return r0
            L3c:
                kotlinx.coroutines.o0 r7 = (kotlinx.coroutines.o0) r7     // Catch: java.lang.Exception -> L1f
                r6.label = r3     // Catch: java.lang.Exception -> L1f
                java.lang.Object r7 = r7.g(r6)     // Catch: java.lang.Exception -> L1f
                if (r7 != r0) goto L47
                return r0
            L47:
                if (r7 == 0) goto L50
                com.tplink.hellotp.util.cache.CoroutinesCache r0 = r6.this$0     // Catch: java.lang.Exception -> L1f
                java.lang.String r1 = r6.$key     // Catch: java.lang.Exception -> L1f
                com.tplink.hellotp.util.cache.CoroutinesCache.b(r0, r1, r7)     // Catch: java.lang.Exception -> L1f
            L50:
                return r7
            L51:
                boolean r0 = r6.$useFallback
                if (r0 == 0) goto L56
                return r2
            L56:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super T> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CoroutinesCache$getFromSource$1(boolean z11, l<? super kotlin.coroutines.c<? super o0<? extends T>>, ? extends Object> lVar, CoroutinesCache coroutinesCache, String str, kotlin.coroutines.c<? super CoroutinesCache$getFromSource$1> cVar) {
        super(2, cVar);
        this.$useFallback = z11;
        this.$source = lVar;
        this.this$0 = coroutinesCache;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CoroutinesCache$getFromSource$1(this.$useFallback, this.$source, this.this$0, this.$key, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$useFallback, this.$source, this.this$0, this.$key, null);
            this.label = 1;
            obj = j2.c(anonymousClass1, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super T> cVar) {
        return ((CoroutinesCache$getFromSource$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
