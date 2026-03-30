package com.tplink.hellotp.data.kasacare;

import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedRequest;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$invoke$2", f = "KasaCareFreeStorageInfoRepository.kt", l = {}, m = "invokeSuspend")
final class KasaCareFreeStorageInfoRepositoryImpl$invoke$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse>, Object> {
    final /* synthetic */ String $deviceId;
    int label;
    final /* synthetic */ KasaCareFreeStorageInfoRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeStorageInfoRepositoryImpl$invoke$2(String str, KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl, kotlin.coroutines.c<? super KasaCareFreeStorageInfoRepositoryImpl$invoke$2> cVar) {
        super(2, cVar);
        this.$deviceId = str;
        this.this$0 = kasaCareFreeStorageInfoRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$invoke$2(this.$deviceId, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        IsFreeCloudStorageSupportedRequest isFreeCloudStorageSupportedRequest = new IsFreeCloudStorageSupportedRequest();
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(this.$deviceId);
        Object data = this.this$0.cameraStorageClient.invoke(new IOTRequest.RequestBuilder().request(isFreeCloudStorageSupportedRequest).userContext(td0.c.o(this.this$0.appConfig)).deviceContext(deviceContextImpl).build()).getData();
        if (data instanceof IsFreeCloudStorageSupportedResponse) {
            return (IsFreeCloudStorageSupportedResponse) data;
        }
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$invoke$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
