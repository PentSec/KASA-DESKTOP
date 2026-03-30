package com.tplink.hellotp.features.device.detail.camera.cvr;

import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: CameraCVRPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRPresenter$queryCVREnabled$1", f = "CameraCVRPresenter.kt", l = {264}, m = "invokeSuspend")
final class CameraCVRPresenter$queryCVREnabled$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CameraCVRPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraCVRPresenter$queryCVREnabled$1(CameraCVRPresenter cameraCVRPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraCVRPresenter$queryCVREnabled$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraCVRPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        CameraCVRPresenter$queryCVREnabled$1 cameraCVRPresenter$queryCVREnabled$1 = new CameraCVRPresenter$queryCVREnabled$1(this.this$0, this.$deviceContext, cVar);
        cameraCVRPresenter$queryCVREnabled$1.L$0 = obj;
        return cameraCVRPresenter$queryCVREnabled$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        pf0.j jVar;
        i0 i0Var;
        i0 i0Var2;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            pf0.g.b(obj);
            kotlinx.coroutines.j0 j0Var = (kotlinx.coroutines.j0) this.L$0;
            com.tplink.hellotp.data.cvr.cvrstatus.a aVar = this.this$0.cameraCVRStatusRepository;
            DeviceContext deviceContext = this.$deviceContext;
            CachePolicy.Type type = CachePolicy.Type.NETWORK_ONLY;
            this.L$0 = j0Var;
            this.label = 1;
            obj = aVar.s(deviceContext, type, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pf0.g.b(obj);
        }
        CVRStatus cVRStatus = (CVRStatus) obj;
        if (cVRStatus != null) {
            CameraCVRPresenter cameraCVRPresenter = this.this$0;
            boolean z11 = cVRStatus.getEnabled() && cVRStatus.getSdCardStatus() == SDCardStatus.OK;
            if (cameraCVRPresenter.C8() && (i0Var2 = (i0) cameraCVRPresenter.B8()) != null) {
                i0Var2.b6(z11);
            }
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            CameraCVRPresenter cameraCVRPresenter2 = this.this$0;
            if (cameraCVRPresenter2.C8() && (i0Var = (i0) cameraCVRPresenter2.B8()) != null) {
                i0Var.b6(false);
            }
        }
        return pf0.j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((CameraCVRPresenter$queryCVREnabled$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
