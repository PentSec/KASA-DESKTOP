package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1", f = "CreateEditColorPaintingEffectPresenter.kt", l = {112}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditColorPaintingEffectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter = this.this$0;
                this.label = 1;
                obj = CreateEditColorPaintingEffectPresenter.h9(createEditColorPaintingEffectPresenter, null, false, this, 1, null);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            List listI = r.i();
            Integer brightness = this.this$0.paintTool.getBrightness();
            kotlin.jvm.internal.j.g(brightness, "paintTool.brightness");
            int iIntValue = brightness.intValue();
            CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter2 = this.this$0;
            CustomEffectViewModelData customEffectViewModelData = new CustomEffectViewModelData((String) obj, listI, 0, iIntValue, CreateEditColorPaintingEffectPresenter.Y8(createEditColorPaintingEffectPresenter2, createEditColorPaintingEffectPresenter2.deviceContext, null, 2, null));
            b bVar = (b) this.this$0.B8();
            if (bVar != null) {
                bVar.X3(new e.DataState(customEffectViewModelData, false, 2, null));
            }
        } catch (Exception e11) {
            com.tplink.hellotp.util.r.b(CreateEditColorPaintingEffectPresenter.INSTANCE.a(), com.tplink.hellotp.util.r.d(e11));
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
