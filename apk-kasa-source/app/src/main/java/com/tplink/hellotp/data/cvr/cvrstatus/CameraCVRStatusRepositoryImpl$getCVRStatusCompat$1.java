package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1", f = "CameraCVRStatusRepository.kt", l = {95}, m = "invokeSuspend")
final class CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1 extends SuspendLambda implements p<j0, c<? super CVRStatus>, Object> {
    final /* synthetic */ CachePolicy.Type $cachePolicyType;
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraCVRStatusRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1(CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl, DeviceContext deviceContext, CachePolicy.Type type, c<? super CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraCVRStatusRepositoryImpl;
        this.$deviceContext = deviceContext;
        this.$cachePolicyType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1(this.this$0, this.$deviceContext, this.$cachePolicyType, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            CameraCVRStatusRepositoryImpl cameraCVRStatusRepositoryImpl = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            CachePolicy.Type type = this.$cachePolicyType;
            this.label = 1;
            obj = cameraCVRStatusRepositoryImpl.s(deviceContext, type, this);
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
    public final Object mo6invoke(j0 j0Var, c<? super CVRStatus> cVar) {
        return ((CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
