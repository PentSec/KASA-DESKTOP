package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.CoroutinesCache$cacheProviderResolver$3$1;
import com.tplinkra.iot.devices.DeviceContext;
import eo.CachedItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$getCVRStatus$2", f = "CameraCVRStatusRepository.kt", l = {85, 87}, m = "invokeSuspend")
final class CameraCVRStatusRepositoryImpl$getCVRStatus$2 extends SuspendLambda implements p<j0, c<? super CVRStatus>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraCVRStatusRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRStatusRepositoryImpl$getCVRStatus$2(CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl, DeviceContext deviceContext, CachePolicy.Type type, c<? super CameraCVRStatusRepositoryImpl$getCVRStatus$2> cVar) {
        super(2, cVar);
        this.this$0 = cameraCVRStatusRepositoryImpl;
        this.$deviceContext = deviceContext;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CameraCVRStatusRepositoryImpl$getCVRStatus$2(this.this$0, this.$deviceContext, this.$cachePolicyType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        o0 o0VarB;
        Object objD = b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl = this.this$0;
                DeviceContext deviceContext = this.$deviceContext;
                this.label = 1;
                obj = cameraCVRStatusRepositoryImpl.T0(deviceContext, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.b(obj);
                    return (CVRStatus) obj;
                }
                g.b(obj);
            }
            l lVar = (l) obj;
            CoroutinesCache coroutinesCacheU0 = this.this$0.U0();
            String deviceId = this.$deviceContext.getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "deviceContext.deviceId");
            CachePolicy policy = this.$cachePolicyType.toPolicy();
            if (policy instanceof CachePolicy.TimeCache) {
                CachePolicy.TimeCache timeCache = (CachePolicy.TimeCache) policy;
                CachedItem cachedItemE = coroutinesCacheU0.getCacheIOHandler().e(deviceId);
                Object objD2 = (cachedItemE == null || !com.tplink.hellotp.util.cache.b.a(cachedItemE.getDate(), timeCache.getDuration(), timeCache.getTimeUnit())) ? null : coroutinesCacheU0.getCacheIOHandler().d(deviceId, CVRStatus.class);
                o0VarB = objD2 != null ? kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CameraCVRStatusRepositoryImpl$getCVRStatus$2$invokeSuspend$$inlined$asyncCache$1(objD2, null), 3, null) : CoroutinesCache.h(coroutinesCacheU0, lVar, deviceId, false, 4, null);
            } else {
                if (!(policy instanceof CachePolicy.EvictProvider)) {
                    throw new NoWhenBranchMatchedException();
                }
                CachePolicy.EvictProvider evictProvider = (CachePolicy.EvictProvider) policy;
                if (evictProvider.getFromSource()) {
                    o0VarB = kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CameraCVRStatusRepositoryImpl$getCVRStatus$2$invokeSuspend$$inlined$asyncCache$2(coroutinesCacheU0, lVar, deviceId, evictProvider, null), 3, null);
                } else {
                    Object objD3 = coroutinesCacheU0.getCacheIOHandler().d(deviceId, CVRStatus.class);
                    o0VarB = objD3 != null ? kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CameraCVRStatusRepositoryImpl$getCVRStatus$2$invokeSuspend$$inlined$asyncCache$3(objD3, null), 3, null) : evictProvider.getUseFallback() ? CoroutinesCache.h(coroutinesCacheU0, lVar, deviceId, false, 4, null) : kotlinx.coroutines.l.b(coroutinesCacheU0, null, null, new CoroutinesCache$cacheProviderResolver$3$1(null), 3, null);
                }
            }
            this.label = 2;
            obj = o0VarB.g(this);
            if (obj == objD) {
                return objD;
            }
            return (CVRStatus) obj;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super CVRStatus> cVar) {
        return ((CameraCVRStatusRepositoryImpl$getCVRStatus$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
