package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionPresenter;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditCustomPredefinedEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.lightingeffects.createedit.custompredefined.CreateEditCustomPredefinedEffectPresenter$previewEffect$1", f = "CreateEditCustomPredefinedEffectPresenter.kt", l = {BR.presenter}, m = "invokeSuspend")
final class CreateEditCustomPredefinedEffectPresenter$previewEffect$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $viewModelData;
    int label;
    final /* synthetic */ CreateEditCustomPredefinedEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditCustomPredefinedEffectPresenter$previewEffect$1(CreateEditCustomPredefinedEffectPresenter createEditCustomPredefinedEffectPresenter, DeviceContext deviceContext, String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, c<? super CreateEditCustomPredefinedEffectPresenter$previewEffect$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditCustomPredefinedEffectPresenter;
        this.$deviceContext = deviceContext;
        this.$effectId = str;
        this.$viewModelData = customEffectViewModelData;
        this.$editMode = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new CreateEditCustomPredefinedEffectPresenter$previewEffect$1(this.this$0, this.$deviceContext, this.$effectId, this.$viewModelData, this.$editMode, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            this.this$0.rateLimiter.e(this.$deviceContext);
            if (this.this$0.rateLimiter.d()) {
                r.a(PredefinedEffectsSectionPresenter.INSTANCE.a(), "previewEffect - is rate limited");
                return j.f86523a;
            }
            r.a(PredefinedEffectsSectionPresenter.INSTANCE.a(), "previewEffect - id: " + this.$effectId + " + data: " + this.$viewModelData);
            DeviceContext deviceContextM129clone = this.$deviceContext.m129clone();
            kotlin.jvm.internal.j.f(deviceContextM129clone, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContextM129clone;
            deviceContextImpl.setProtocol(Protocol.UDP);
            String str = this.$effectId;
            if (str != null) {
                CreateEditCustomPredefinedEffectPresenter createEditCustomPredefinedEffectPresenter = this.this$0;
                CustomEffectViewModelData customEffectViewModelData = this.$viewModelData;
                boolean z11 = this.$editMode;
                com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.a aVar = createEditCustomPredefinedEffectPresenter.previewCustomPredefinedEffectInteractor;
                this.label = 1;
                if (aVar.B0(deviceContextImpl, str, customEffectViewModelData, z11, this) == objD) {
                    return objD;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((CreateEditCustomPredefinedEffectPresenter$previewEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
