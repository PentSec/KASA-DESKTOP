package com.tplink.hellotp.features.cvrsetting;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CVRSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.cvrsetting.CVRSettingPresenter$setCVRStatus$1", f = "CVRSettingPresenter.kt", l = {42}, m = "invokeSuspend")
final class CVRSettingPresenter$setCVRStatus$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $enabled;
    int label;
    final /* synthetic */ CVRSettingPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CVRSettingPresenter$setCVRStatus$1(CVRSettingPresenter cVRSettingPresenter, DeviceContext deviceContext, boolean z11, kotlin.coroutines.c<? super CVRSettingPresenter$setCVRStatus$1> cVar) {
        super(2, cVar);
        this.this$0 = cVRSettingPresenter;
        this.$deviceContext = deviceContext;
        this.$enabled = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CVRSettingPresenter$setCVRStatus$1(this.this$0, this.$deviceContext, this.$enabled, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                DeviceContext deviceContextH8 = this.this$0.H8(this.$deviceContext);
                com.tplink.hellotp.domain.cvr.onoffswitch.a aVar = this.this$0.cvrSwitchInteractor;
                boolean z11 = this.$enabled;
                this.label = 1;
                obj = aVar.M(deviceContextH8, z11, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            IOTUtils.a((IOTResponse) obj);
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            b bVar = (b) this.this$0.B8();
            if (bVar != null) {
                bVar.a(message);
            }
            b bVar2 = (b) this.this$0.B8();
            if (bVar2 != null) {
                bVar2.I8();
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CVRSettingPresenter$setCVRStatus$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
