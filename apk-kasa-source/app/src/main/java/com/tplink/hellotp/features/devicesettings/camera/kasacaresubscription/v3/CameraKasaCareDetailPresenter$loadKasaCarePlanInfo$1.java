package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3;

import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CameraKasaCareDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1", f = "CameraKasaCareDetailPresenter.kt", l = {50}, m = "invokeSuspend")
final class CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ CameraKasaCareDetailPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1(CameraKasaCareDetailPresenter cameraKasaCareDetailPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = cameraKasaCareDetailPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            b bVar = (b) this.this$0.B8();
            if (bVar != null) {
                bVar.g(true);
            }
            if (!kotlin.jvm.internal.j.c("v3", this.this$0.kasaCareInfoPersistence.i())) {
                if (kotlin.jvm.internal.j.c("v2", this.this$0.kasaCareInfoPersistence.i())) {
                    this.this$0.J8(this.$deviceContext);
                }
                return j.f86523a;
            }
            com.tplink.hellotp.data.kasacare.d dVar = this.this$0.kasaCareRepository;
            CachePolicy.Type type = CachePolicy.Type.CACHE_FIRST;
            this.label = 1;
            obj = dVar.q0(type, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        KasaCarePlan kasaCarePlan = (KasaCarePlan) obj;
        b bVar2 = (b) this.this$0.B8();
        if (bVar2 != null) {
            bVar2.g(false);
        }
        b bVar3 = (b) this.this$0.B8();
        if (bVar3 != null) {
            bVar3.v6(kasaCarePlan);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
