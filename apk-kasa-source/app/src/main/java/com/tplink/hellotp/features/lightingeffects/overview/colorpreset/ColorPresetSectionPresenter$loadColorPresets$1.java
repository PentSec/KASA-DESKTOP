package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.e;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ColorPresetSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionPresenter$loadColorPresets$1", f = "ColorPresetSectionPresenter.kt", l = {29}, m = "invokeSuspend")
final class ColorPresetSectionPresenter$loadColorPresets$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ ColorPresetSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ColorPresetSectionPresenter$loadColorPresets$1(ColorPresetSectionPresenter colorPresetSectionPresenter, DeviceContext deviceContext, kotlin.coroutines.c<? super ColorPresetSectionPresenter$loadColorPresets$1> cVar) {
        super(2, cVar);
        this.this$0 = colorPresetSectionPresenter;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ColorPresetSectionPresenter$loadColorPresets$1(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                pf0.g.b(obj);
                com.tplink.hellotp.data.colorpreset.a aVar = this.this$0.colorPresetRepository;
                DeviceContext deviceContext = this.$deviceContext;
                this.label = 1;
                obj = aVar.p0(deviceContext, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pf0.g.b(obj);
            }
            List listG8 = this.this$0.G8((List) obj, this.$deviceContext);
            c cVar = (c) this.this$0.B8();
            if (cVar != null) {
                cVar.I6(new e.DataState(listG8));
            }
        } catch (Exception e11) {
            c cVar2 = (c) this.this$0.B8();
            if (cVar2 != null) {
                cVar2.I6(new e.ErrorState(e11));
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((ColorPresetSectionPresenter$loadColorPresets$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
