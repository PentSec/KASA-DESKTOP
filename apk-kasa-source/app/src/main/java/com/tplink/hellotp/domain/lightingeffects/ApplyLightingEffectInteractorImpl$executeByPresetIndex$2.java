package com.tplink.hellotp.domain.lightingeffects;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.light.impl.ApplyPresetRequest;
import com.tplinkra.iot.devices.light.impl.ApplyPresetResponse;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/light/impl/ApplyPresetResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.domain.lightingeffects.ApplyLightingEffectInteractorImpl$executeByPresetIndex$2", f = "ApplyLightingEffectInteractor.kt", l = {BR.streamBitrateEventSubject}, m = "invokeSuspend")
final class ApplyLightingEffectInteractorImpl$executeByPresetIndex$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<ApplyPresetResponse>>, Object> {
    final /* synthetic */ IOTRequest<ApplyPresetRequest> $iotRequest;
    int label;
    final /* synthetic */ ApplyLightingEffectInteractorImpl this$0;

    /* JADX INFO: compiled from: ApplyLightingEffectInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/lightingeffects/ApplyLightingEffectInteractorImpl$executeByPresetIndex$2$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplyLightingEffectInteractorImpl$executeByPresetIndex$2(IOTRequest<ApplyPresetRequest> iOTRequest, ApplyLightingEffectInteractorImpl applyLightingEffectInteractorImpl, kotlin.coroutines.c<? super ApplyLightingEffectInteractorImpl$executeByPresetIndex$2> cVar) {
        super(2, cVar);
        this.$iotRequest = iOTRequest;
        this.this$0 = applyLightingEffectInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ApplyLightingEffectInteractorImpl$executeByPresetIndex$2(this.$iotRequest, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            a aVar = new a(new b.C0358b().g(this.$iotRequest.getIotContext().getDeviceContext()).j(td0.c.o(this.this$0.getAppConfig())).i(kotlin.coroutines.jvm.internal.a.a(false)).f());
            ApplyLightingEffectInteractorImpl applyLightingEffectInteractorImpl = this.this$0;
            IOTRequest<ApplyPresetRequest> iOTRequest = this.$iotRequest;
            this.label = 1;
            obj = applyLightingEffectInteractorImpl.p(iOTRequest, aVar, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return (IOTResponse) obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<ApplyPresetResponse>> cVar) {
        return ((ApplyLightingEffectInteractorImpl$executeByPresetIndex$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
