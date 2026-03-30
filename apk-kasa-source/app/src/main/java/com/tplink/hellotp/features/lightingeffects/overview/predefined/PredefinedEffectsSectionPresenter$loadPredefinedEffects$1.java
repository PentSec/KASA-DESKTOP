package com.tplink.hellotp.features.lightingeffects.overview.predefined;

import com.tplink.hellotp.data.lightingeffects.b;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.d;
import com.tplink.hellotp.util.b0;
import com.tplink.hellotp.util.r;
import com.tplinkra.lightingeffects.model.PredefinedEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionPresenter$loadPredefinedEffects$1", f = "PredefinedEffectsSectionPresenter.kt", l = {53}, m = "invokeSuspend")
final class PredefinedEffectsSectionPresenter$loadPredefinedEffects$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ List<LightingEffectItemViewModel> $existingViewModels;
    final /* synthetic */ w8.e $filter;
    final /* synthetic */ boolean $pickerMode;
    int label;
    final /* synthetic */ PredefinedEffectsSectionPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PredefinedEffectsSectionPresenter$loadPredefinedEffects$1(PredefinedEffectsSectionPresenter predefinedEffectsSectionPresenter, boolean z11, w8.e eVar, List<LightingEffectItemViewModel> list, kotlin.coroutines.c<? super PredefinedEffectsSectionPresenter$loadPredefinedEffects$1> cVar) {
        super(2, cVar);
        this.this$0 = predefinedEffectsSectionPresenter;
        this.$pickerMode = z11;
        this.$filter = eVar;
        this.$existingViewModels = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new PredefinedEffectsSectionPresenter$loadPredefinedEffects$1(this.this$0, this.$pickerMode, this.$filter, this.$existingViewModels, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        Object objD2 = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        String str = null;
        try {
            if (i11 == 0) {
                g.b(obj);
                com.tplink.hellotp.data.lightingeffects.b bVar = this.this$0.lightingEffectsRepository;
                this.label = 1;
                objD = b.a.d(bVar, null, this, 1, null);
                if (objD == objD2) {
                    return objD2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                objD = obj;
            }
            ArrayList<LightingEffectItemViewModel> arrayList = new ArrayList();
            for (PredefinedEffect predefinedEffect : (List) objD) {
                String imageUrl = predefinedEffect.getMeta().getImageUrl();
                String strA = imageUrl != null ? b0.INSTANCE.a(imageUrl, this.this$0.appConfig.Y()) : str;
                String alias = predefinedEffect.getMeta().getAlias();
                String id2 = predefinedEffect.getId();
                kotlin.jvm.internal.j.g(id2, "predefinedEffect.id");
                LightingEffectItemViewModel lightingEffectItemViewModel = new LightingEffectItemViewModel(alias, strA, id2, false, false, 0, predefinedEffect, 56, null);
                if (this.$pickerMode) {
                    lightingEffectItemViewModel.l(0);
                }
                if (this.$filter.a(predefinedEffect)) {
                    lightingEffectItemViewModel.selected = true;
                }
                arrayList.add(lightingEffectItemViewModel);
                str = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (LightingEffectItemViewModel lightingEffectItemViewModel2 : this.$existingViewModels) {
                if (lightingEffectItemViewModel2.getIsSelected()) {
                    arrayList2.add(lightingEffectItemViewModel2.id);
                }
            }
            if (!arrayList2.isEmpty()) {
                for (LightingEffectItemViewModel lightingEffectItemViewModel3 : arrayList) {
                    lightingEffectItemViewModel3.selected = arrayList2.contains(lightingEffectItemViewModel3.id);
                }
            }
            b bVar2 = (b) this.this$0.B8();
            if (bVar2 != null) {
                bVar2.eb(new d.DataState(arrayList));
            }
        } catch (Exception e11) {
            r.b(PredefinedEffectsSectionPresenter.INSTANCE.a(), r.d(e11));
            b bVar3 = (b) this.this$0.B8();
            if (bVar3 != null) {
                bVar3.eb(new d.ErrorState(e11));
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((PredefinedEffectsSectionPresenter$loadPredefinedEffects$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
