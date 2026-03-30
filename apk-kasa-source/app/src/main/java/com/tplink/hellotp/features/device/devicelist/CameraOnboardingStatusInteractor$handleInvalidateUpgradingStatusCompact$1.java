package com.tplink.hellotp.features.device.devicelist;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraOnboardingStatusInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lkotlinx/coroutines/o1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1", f = "CameraOnboardingStatusInteractor.kt", l = {25}, m = "invokeSuspend")
final class CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super o1>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraOnboardingStatusInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1(CameraOnboardingStatusInteractor cameraOnboardingStatusInteractor, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraOnboardingStatusInteractor;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            CameraOnboardingStatusInteractor cameraOnboardingStatusInteractor = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            this.label = 1;
            obj = cameraOnboardingStatusInteractor.Q0(deviceContext, this);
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
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super o1> cVar) {
        return ((CameraOnboardingStatusInteractor$handleInvalidateUpgradingStatusCompact$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
