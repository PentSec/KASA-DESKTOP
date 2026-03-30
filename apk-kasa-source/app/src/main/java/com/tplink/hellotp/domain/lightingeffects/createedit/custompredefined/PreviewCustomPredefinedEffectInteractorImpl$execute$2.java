package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import com.tplink.hellotp.domain.lightingeffects.a;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PreviewCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/ExecuteLightingEffectResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.PreviewCustomPredefinedEffectInteractorImpl$execute$2", f = "PreviewCustomPredefinedEffectInteractor.kt", l = {43, 45}, m = "invokeSuspend")
final class PreviewCustomPredefinedEffectInteractorImpl$execute$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<ExecuteLightingEffectResponse>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $viewModelData;
    int label;
    final /* synthetic */ PreviewCustomPredefinedEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreviewCustomPredefinedEffectInteractorImpl$execute$2(PreviewCustomPredefinedEffectInteractorImpl previewCustomPredefinedEffectInteractorImpl, String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, DeviceContext deviceContext, c<? super PreviewCustomPredefinedEffectInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.this$0 = previewCustomPredefinedEffectInteractorImpl;
        this.$effectId = str;
        this.$viewModelData = customEffectViewModelData;
        this.$editMode = z11;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new PreviewCustomPredefinedEffectInteractorImpl$execute$2(this.this$0, this.$effectId, this.$viewModelData, this.$editMode, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            PreviewCustomPredefinedEffectInteractorImpl previewCustomPredefinedEffectInteractorImpl = this.this$0;
            String str = this.$effectId;
            CustomEffectViewModelData customEffectViewModelData = this.$viewModelData;
            boolean z11 = this.$editMode;
            this.label = 1;
            obj = previewCustomPredefinedEffectInteractorImpl.R0(str, customEffectViewModelData, z11, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                if (i11 == 2) {
                    g.b(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        CustomizedEffect customizedEffect = (CustomizedEffect) obj;
        if (customizedEffect == null) {
            IOTResponse iOTResponseClone = IOTRequest.builder().request(new ExecuteLightingEffectRequest()).build().clone(ErrorConstants.IOT_GENERAL_EXCEPTION, "Could not compile effect");
            kotlin.jvm.internal.j.g(iOTResponseClone, "iotRequest.clone<Execute…ould not compile effect\")");
            return iOTResponseClone;
        }
        PreviewCustomPredefinedEffectInteractorImpl previewCustomPredefinedEffectInteractorImpl2 = this.this$0;
        DeviceContext deviceContext = this.$deviceContext;
        com.tplink.hellotp.domain.lightingeffects.a aVar = previewCustomPredefinedEffectInteractorImpl2.applyLightingEffectInteractor;
        this.label = 2;
        obj = a.b.a(aVar, deviceContext, customizedEffect, null, this, 4, null);
        return obj == objD ? objD : obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<ExecuteLightingEffectResponse>> cVar) {
        return ((PreviewCustomPredefinedEffectInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
