package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import ae.f;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import uh.c;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$previewEffect$1", f = "CreateEditColorPaintingEffectPresenter.kt", l = {293}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$previewEffect$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ ColorPaintingSegment $colorPaintingSegment;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $force;
    final /* synthetic */ LightState $paintToolValue;
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$previewEffect$1(ColorPaintingSegment colorPaintingSegment, LightState lightState, boolean z11, CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$previewEffect$1> cVar) {
        super(2, cVar);
        this.$colorPaintingSegment = colorPaintingSegment;
        this.$paintToolValue = lightState;
        this.$force = z11;
        this.this$0 = createEditColorPaintingEffectPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$previewEffect$1(this.$colorPaintingSegment, this.$paintToolValue, this.$force, this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            if (!(f.i(this.$colorPaintingSegment.getLightState(), this.$paintToolValue) || this.$force)) {
                return j.f86523a;
            }
            this.$colorPaintingSegment.getLightState().merge(this.$paintToolValue);
            b bVar = (b) this.this$0.B8();
            if (bVar != null) {
                bVar.B8(new c.ApplyColorState(this.$colorPaintingSegment));
            }
            this.this$0.viewModelData.r(this.$colorPaintingSegment.getIndex(), this.$colorPaintingSegment);
            CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter = this.this$0;
            DeviceContext deviceContext = this.$deviceContext;
            ColorPaintingSegment colorPaintingSegment = this.$colorPaintingSegment;
            this.label = 1;
            if (createEditColorPaintingEffectPresenter.f9(deviceContext, colorPaintingSegment, this) == objD) {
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
        return ((CreateEditColorPaintingEffectPresenter$previewEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
