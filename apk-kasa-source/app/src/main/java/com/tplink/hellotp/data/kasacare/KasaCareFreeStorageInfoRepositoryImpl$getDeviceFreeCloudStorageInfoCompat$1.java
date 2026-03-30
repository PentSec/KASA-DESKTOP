package com.tplink.hellotp.data.kasacare;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1", f = "KasaCareFreeStorageInfoRepository.kt", l = {BR.needCleaning}, m = "invokeSuspend")
final class KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ String $deviceId;
    int label;
    final /* synthetic */ KasaCareFreeStorageInfoRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1(KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl, String str, CachePolicy.Type type, kotlin.coroutines.c<? super KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeStorageInfoRepositoryImpl;
        this.$deviceId = str;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1(this.this$0, this.$deviceId, this.$cachePolicyType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl = this.this$0;
            String str = this.$deviceId;
            CachePolicy.Type type = this.$cachePolicyType;
            this.label = 1;
            obj = kasaCareFreeStorageInfoRepositoryImpl.o(str, type, this);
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
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
