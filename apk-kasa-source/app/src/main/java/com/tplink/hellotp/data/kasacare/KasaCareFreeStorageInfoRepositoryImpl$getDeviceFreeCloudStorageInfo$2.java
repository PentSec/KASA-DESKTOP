package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.CoroutinesCache$cacheProviderResolver$3$1;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import eo.CachedItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2", f = "KasaCareFreeStorageInfoRepository.kt", l = {116, 118}, m = "invokeSuspend")
final class KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ String $deviceId;
    int label;
    final /* synthetic */ KasaCareFreeStorageInfoRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2(KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl, String str, CachePolicy.Type type, kotlin.coroutines.c<? super KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeStorageInfoRepositoryImpl;
        this.$deviceId = str;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2(this.this$0, this.$deviceId, this.$cachePolicyType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        o0 o0VarB;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl = this.this$0;
                String str = this.$deviceId;
                this.label = 1;
                obj = kasaCareFreeStorageInfoRepositoryImpl.X0(str, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    if (i11 == 2) {
                        g.b(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            l lVar = (l) obj;
            CoroutinesCache coroutinesCacheW0 = this.this$0.W0();
            String str2 = this.$deviceId;
            CachePolicy policy = this.$cachePolicyType.toPolicy();
            if (policy instanceof CachePolicy.TimeCache) {
                CachePolicy.TimeCache timeCache = (CachePolicy.TimeCache) policy;
                CachedItem cachedItemE = coroutinesCacheW0.getCacheIOHandler().e(str2);
                Object objD2 = (cachedItemE == null || !com.tplink.hellotp.util.cache.b.a(cachedItemE.getDate(), timeCache.getDuration(), timeCache.getTimeUnit())) ? null : coroutinesCacheW0.getCacheIOHandler().d(str2, IsFreeCloudStorageSupportedResponse.class);
                o0VarB = objD2 != null ? kotlinx.coroutines.l.b(coroutinesCacheW0, null, null, new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$1(objD2, null), 3, null) : CoroutinesCache.h(coroutinesCacheW0, lVar, str2, false, 4, null);
            } else {
                if (!(policy instanceof CachePolicy.EvictProvider)) {
                    throw new NoWhenBranchMatchedException();
                }
                CachePolicy.EvictProvider evictProvider = (CachePolicy.EvictProvider) policy;
                if (evictProvider.getFromSource()) {
                    o0VarB = kotlinx.coroutines.l.b(coroutinesCacheW0, null, null, new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2(coroutinesCacheW0, lVar, str2, evictProvider, null), 3, null);
                } else {
                    Object objD3 = coroutinesCacheW0.getCacheIOHandler().d(str2, IsFreeCloudStorageSupportedResponse.class);
                    o0VarB = objD3 != null ? kotlinx.coroutines.l.b(coroutinesCacheW0, null, null, new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$3(objD3, null), 3, null) : evictProvider.getUseFallback() ? CoroutinesCache.h(coroutinesCacheW0, lVar, str2, false, 4, null) : kotlinx.coroutines.l.b(coroutinesCacheW0, null, null, new CoroutinesCache$cacheProviderResolver$3$1(null), 3, null);
                }
            }
            this.label = 2;
            obj = o0VarB.g(this);
            return obj == objD ? objD : obj;
        } catch (Exception e11) {
            r.b(KasaCareFreeStorageInfoRepositoryImpl.f10759r, r.d(e11));
            return null;
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
