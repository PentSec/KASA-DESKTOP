package com.tplink.hellotp.data.cvr;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.CoroutinesCache$cacheProviderResolver$3$1;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import eo.CachedItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.g;
import pf0.j;
import r8.SnapshotDownloadRequest;
import r8.b;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$get$1", f = "CVRSnapshotRepositoryImpl.kt", l = {96}, m = "invokeSuspend")
final class CVRSnapshotRepositoryImpl$get$1 extends SuspendLambda implements p<j0, c<? super IOTResponse<b>>, Object> {
    final /* synthetic */ IOTRequest<SnapshotDownloadRequest> $request;
    int label;
    final /* synthetic */ CVRSnapshotRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$get$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$get$1$1", f = "CVRSnapshotRepositoryImpl.kt", l = {97}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super IOTResponse<b>>, Object> {
        final /* synthetic */ CachePolicy.Type $cachePolicyType;
        final /* synthetic */ String $key;
        final /* synthetic */ l<c<? super o0<? extends IOTResponse<b>>>, Object> $source;
        int label;
        final /* synthetic */ CVRSnapshotRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl, l<? super c<? super o0<? extends IOTResponse<b>>>, ? extends Object> lVar, String str, CachePolicy.Type type, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = cVRSnapshotRepositoryImpl;
            this.$source = lVar;
            this.$key = str;
            this.$cachePolicyType = type;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$source, this.$key, this.$cachePolicyType, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            o0 o0VarB;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i11 = this.label;
            if (i11 == 0) {
                g.b(obj);
                CoroutinesCache coroutinesCacheU0 = this.this$0.U0();
                l<c<? super o0<? extends IOTResponse<b>>>, Object> lVar = this.$source;
                String str = this.$key;
                CachePolicy policy = this.$cachePolicyType.toPolicy();
                if (policy instanceof CachePolicy.TimeCache) {
                    CachePolicy.TimeCache timeCache = (CachePolicy.TimeCache) policy;
                    CachedItem cachedItemE = coroutinesCacheU0.getCacheIOHandler().e(str);
                    Object objD2 = (cachedItemE == null || !com.tplink.hellotp.util.cache.b.a(cachedItemE.getDate(), timeCache.getDuration(), timeCache.getTimeUnit())) ? null : coroutinesCacheU0.getCacheIOHandler().d(str, IOTResponse.class);
                    o0VarB = objD2 != null ? kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CVRSnapshotRepositoryImpl$get$1$1$invokeSuspend$$inlined$asyncCache$1(objD2, null), 3, null) : CoroutinesCache.h(coroutinesCacheU0, lVar, str, false, 4, null);
                } else {
                    if (!(policy instanceof CachePolicy.EvictProvider)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CachePolicy.EvictProvider evictProvider = (CachePolicy.EvictProvider) policy;
                    if (evictProvider.getFromSource()) {
                        o0VarB = kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CVRSnapshotRepositoryImpl$get$1$1$invokeSuspend$$inlined$asyncCache$2(coroutinesCacheU0, lVar, str, evictProvider, null), 3, null);
                    } else {
                        Object objD3 = coroutinesCacheU0.getCacheIOHandler().d(str, IOTResponse.class);
                        o0VarB = objD3 != null ? kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CVRSnapshotRepositoryImpl$get$1$1$invokeSuspend$$inlined$asyncCache$3(objD3, null), 3, null) : evictProvider.getUseFallback() ? CoroutinesCache.h(coroutinesCacheU0, lVar, str, false, 4, null) : kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CoroutinesCache$cacheProviderResolver$3$1(null), 3, null);
                    }
                }
                this.label = 1;
                obj = o0VarB.g(this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            IOTResponse iOTResponse = (IOTResponse) obj;
            return iOTResponse == null ? new IOTResponse(IOTResponseStatus.FAILED, kotlin.coroutines.jvm.internal.a.b(ErrorConstants.DB_OBJECT_NOT_FOUND), "Could not find object") : iOTResponse;
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<b>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CVRSnapshotRepositoryImpl$get$1(IOTRequest<SnapshotDownloadRequest> iOTRequest, CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl, c<? super CVRSnapshotRepositoryImpl$get$1> cVar) {
        super(2, cVar);
        this.$request = iOTRequest;
        this.this$0 = cVRSnapshotRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CVRSnapshotRepositoryImpl$get$1(this.$request, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            SnapshotDownloadRequest snapshotDownloadRequest = (SnapshotDownloadRequest) this.$request.getData();
            l lVarW0 = this.this$0.W0(this.$request);
            String strV0 = this.this$0.V0(snapshotDownloadRequest.getDeviceId(), snapshotDownloadRequest.getTimestamp());
            CachePolicy.Type type = CachePolicy.Type.CACHE_FIRST;
            CoroutineDispatcher coroutineDispatcherB = v0.b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, lVarW0, strV0, type, null);
            this.label = 1;
            obj = kotlinx.coroutines.j.g(coroutineDispatcherB, anonymousClass1, this);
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
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<b>> cVar) {
        return ((CVRSnapshotRepositoryImpl$get$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
