package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$saveEffect$1", f = "CreateEditColorPaintingEffectPresenter.kt", l = {BR.mainViewModel, BR.name}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$saveEffect$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $viewModelData;
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$saveEffect$1(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$saveEffect$1> cVar) {
        super(2, cVar);
        this.this$0 = createEditColorPaintingEffectPresenter;
        this.$effectId = str;
        this.$viewModelData = customEffectViewModelData;
        this.$editMode = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$saveEffect$1(this.this$0, this.$effectId, this.$viewModelData, this.$editMode, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$saveEffect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditColorPaintingEffectPresenter$saveEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
