package com.tplink.hellotp.data.kasacare;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: CoroutinesCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "com/tplink/hellotp/util/cache/CoroutinesCache$asyncCache$$inlined$asyncCache$2", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.util.cache.CoroutinesCache$cacheProviderResolver$1", f = "CoroutinesCache.kt", l = {84}, m = "invokeSuspend")
public final class KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse>, Object> {
    final /* synthetic */ CachePolicy.EvictProvider $cachePolicy;
    final /* synthetic */ String $key;
    final /* synthetic */ l $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CoroutinesCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2(CoroutinesCache coroutinesCache, l lVar, String str, CachePolicy.EvictProvider evictProvider, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.this$0 = coroutinesCache;
        this.$source = lVar;
        this.$key = str;
        this.$cachePolicy = evictProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2 kasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2 = new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2(this.this$0, this.$source, this.$key, this.$cachePolicy, cVar);
        kasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2.L$0 = obj;
        return kasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            j0 j0Var = (j0) this.L$0;
            o0 o0VarG = this.this$0.g(this.$source, this.$key, this.$cachePolicy.getUseFallback());
            this.L$0 = j0Var;
            this.label = 1;
            obj = o0VarG.g(this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        if (obj != null) {
            return obj;
        }
        CachePolicy.EvictProvider evictProvider = this.$cachePolicy;
        CoroutinesCache coroutinesCache = this.this$0;
        String str = this.$key;
        if (evictProvider.getUseFallback()) {
            return coroutinesCache.getCacheIOHandler().d(str, IsFreeCloudStorageSupportedResponse.class);
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
