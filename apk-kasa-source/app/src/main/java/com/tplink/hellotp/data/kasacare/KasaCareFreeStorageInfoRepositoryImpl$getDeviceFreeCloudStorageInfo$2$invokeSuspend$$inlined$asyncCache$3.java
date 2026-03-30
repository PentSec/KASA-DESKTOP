package com.tplink.hellotp.data.kasacare;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CoroutinesCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "com/tplink/hellotp/util/cache/CoroutinesCache$asyncCache$$inlined$asyncCache$3", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.util.cache.CoroutinesCache$cacheProviderResolver$2$1", f = "CoroutinesCache.kt", l = {}, m = "invokeSuspend")
public final class KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$3 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse>, Object> {
    final /* synthetic */ Object $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$3(Object obj, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.$it = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$3(this.$it, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        return this.$it;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2$invokeSuspend$$inlined$asyncCache$3) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
