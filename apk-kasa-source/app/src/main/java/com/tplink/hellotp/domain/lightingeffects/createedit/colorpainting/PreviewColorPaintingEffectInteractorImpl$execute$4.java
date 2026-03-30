package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.device.light.a;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightStateGroup;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PreviewColorPaintingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/light/impl/TransitionLightStateResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.PreviewColorPaintingEffectInteractorImpl$execute$4", f = "PreviewColorPaintingEffectInteractor.kt", l = {75}, m = "invokeSuspend")
final class PreviewColorPaintingEffectInteractorImpl$execute$4 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super IOTResponse<TransitionLightStateResponse>>, Object> {
    final /* synthetic */ List<ColorPaintingSegment> $colorPaintingSegments;
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ PreviewColorPaintingEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreviewColorPaintingEffectInteractorImpl$execute$4(List<ColorPaintingSegment> list, PreviewColorPaintingEffectInteractorImpl previewColorPaintingEffectInteractorImpl, DeviceContext deviceContext, kotlin.coroutines.c<? super PreviewColorPaintingEffectInteractorImpl$execute$4> cVar) {
        super(2, cVar);
        this.$colorPaintingSegments = list;
        this.this$0 = previewColorPaintingEffectInteractorImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new PreviewColorPaintingEffectInteractorImpl$execute$4(this.$colorPaintingSegments, this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            List<ColorPaintingSegment> list = this.$colorPaintingSegments;
            ArrayList arrayList = new ArrayList(s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ColorPaintingSegment) it.next()).getLightState());
            }
            LightStateGroup lightStateGroup = LightStateGroup.builder().relayState(kotlin.coroutines.jvm.internal.a.b(1)).lightStates(arrayList).build();
            com.tplink.hellotp.domain.device.light.a aVar = this.this$0.applyLightStateInteractor;
            DeviceContext deviceContext = this.$deviceContext;
            kotlin.jvm.internal.j.g(lightStateGroup, "lightStateGroup");
            this.label = 1;
            obj = a.C0226a.b(aVar, deviceContext, lightStateGroup, null, this, 4, null);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        kotlin.jvm.internal.j.f(obj, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse>");
        return (IOTResponse) obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super IOTResponse<TransitionLightStateResponse>> cVar) {
        return ((PreviewColorPaintingEffectInteractorImpl$execute$4) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
