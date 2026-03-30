package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2", f = "KasaCareFreeStorageInfoRepository.kt", l = {103}, m = "invokeSuspend")
final class KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super List<IsFreeCloudStorageSupportedResponse>>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ KasaCareFreeStorageInfoRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2(KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl, CachePolicy.Type type, kotlin.coroutines.c<? super KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeStorageInfoRepositoryImpl;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2(this.this$0, this.$cachePolicyType, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0079 -> B:15:0x0081). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L2d
            if (r1 != r2) goto L25
            java.lang.Object r1 = r9.L$3
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r9.L$2
            com.tplink.hellotp.util.cache.CachePolicy$Type r3 = (com.tplink.hellotp.util.cache.CachePolicy.Type) r3
            java.lang.Object r4 = r9.L$1
            com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl r4 = (com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl) r4
            java.lang.Object r5 = r9.L$0
            java.util.List r5 = (java.util.List) r5
            pf0.g.b(r10)
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            goto L81
        L25:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2d:
            pf0.g.b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl r1 = r9.this$0
            com.tplink.hellotp.model.AppManager r1 = com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl.O0(r1)
            java.util.List r1 = r1.getCameraDevices()
            java.lang.String r3 = "kasaCareSupportDevices"
            kotlin.jvm.internal.j.g(r1, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl r3 = r9.this$0
            com.tplink.hellotp.util.cache.CachePolicy$Type r4 = r9.$cachePolicyType
            java.util.Iterator r1 = r1.iterator()
            r5 = r10
            r10 = r9
            r8 = r4
            r4 = r3
            r3 = r8
        L53:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L8d
            java.lang.Object r6 = r1.next()
            com.tplinkra.iot.devices.DeviceContext r6 = (com.tplinkra.iot.devices.DeviceContext) r6
            java.lang.String r6 = r6.getDeviceId()
            java.lang.String r7 = "it.deviceId"
            kotlin.jvm.internal.j.g(r6, r7)
            r10.L$0 = r5
            r10.L$1 = r4
            r10.L$2 = r3
            r10.L$3 = r1
            r10.label = r2
            java.lang.Object r6 = r4.o(r6, r3, r10)
            if (r6 != r0) goto L79
            return r0
        L79:
            r8 = r0
            r0 = r10
            r10 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r1
            r1 = r8
        L81:
            com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse r10 = (com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse) r10
            r6.add(r10)
            r10 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            goto L53
        L8d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super List<IsFreeCloudStorageSupportedResponse>> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
