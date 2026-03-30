package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$previewEffect$2", f = "CreateEditColorPaintingEffectPresenter.kt", l = {316}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$previewEffect$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $viewModelData;
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$previewEffect$2(String str, CustomEffectViewModelData customEffectViewModelData, DeviceContext deviceContext, CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, boolean z11, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$previewEffect$2> cVar) {
        super(2, cVar);
        this.$effectId = str;
        this.$viewModelData = customEffectViewModelData;
        this.$deviceContext = deviceContext;
        this.this$0 = createEditColorPaintingEffectPresenter;
        this.$editMode = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$previewEffect$2(this.$effectId, this.$viewModelData, this.$deviceContext, this.this$0, this.$editMode, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            r.a(CreateEditColorPaintingEffectPresenter.INSTANCE.a(), "previewEffect - id: " + this.$effectId + " + data: " + this.$viewModelData);
            DeviceContext deviceContextM129clone = this.$deviceContext.m129clone();
            kotlin.jvm.internal.j.f(deviceContextM129clone, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContextM129clone;
            deviceContextImpl.setProtocol(Protocol.UDP);
            com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b bVar = this.this$0.previewColorPaintingEffectInteractor;
            String str = this.$effectId;
            List<ColorPaintingSegment> listC = this.$viewModelData.c();
            boolean z11 = this.$editMode;
            this.label = 1;
            if (bVar.D0(deviceContextImpl, str, listC, z11, this) == objD) {
                return objD;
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
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditColorPaintingEffectPresenter$previewEffect$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
