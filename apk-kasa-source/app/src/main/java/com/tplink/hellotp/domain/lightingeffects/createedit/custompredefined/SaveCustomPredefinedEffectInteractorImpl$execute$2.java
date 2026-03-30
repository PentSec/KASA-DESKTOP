package com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SaveCustomPredefinedEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/common/Response;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.custompredefined.SaveCustomPredefinedEffectInteractorImpl$execute$2", f = "SaveCustomPredefinedEffectInteractor.kt", l = {55, 57}, m = "invokeSuspend")
final class SaveCustomPredefinedEffectInteractorImpl$execute$2 extends SuspendLambda implements p<j0, c<? super IOTResponse<? extends Response>>, Object> {
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $inputData;
    int label;
    final /* synthetic */ SaveCustomPredefinedEffectInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SaveCustomPredefinedEffectInteractorImpl$execute$2(boolean z11, SaveCustomPredefinedEffectInteractorImpl saveCustomPredefinedEffectInteractorImpl, String str, CustomEffectViewModelData customEffectViewModelData, c<? super SaveCustomPredefinedEffectInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.$editMode = z11;
        this.this$0 = saveCustomPredefinedEffectInteractorImpl;
        this.$effectId = str;
        this.$inputData = customEffectViewModelData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new SaveCustomPredefinedEffectInteractorImpl$execute$2(this.$editMode, this.this$0, this.$effectId, this.$inputData, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                g.b(obj);
            }
            if (i11 == 2) {
                g.b(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        if (this.$editMode) {
            SaveCustomPredefinedEffectInteractorImpl saveCustomPredefinedEffectInteractorImpl = this.this$0;
            String str = this.$effectId;
            CustomEffectViewModelData customEffectViewModelData = this.$inputData;
            this.label = 1;
            obj = saveCustomPredefinedEffectInteractorImpl.S0(str, customEffectViewModelData, this);
            return obj == objD ? objD : obj;
        }
        SaveCustomPredefinedEffectInteractorImpl saveCustomPredefinedEffectInteractorImpl2 = this.this$0;
        String str2 = this.$effectId;
        CustomEffectViewModelData customEffectViewModelData2 = this.$inputData;
        this.label = 2;
        obj = saveCustomPredefinedEffectInteractorImpl2.Q0(str2, customEffectViewModelData2, this);
        return obj == objD ? objD : obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<? extends Response>> cVar) {
        return ((SaveCustomPredefinedEffectInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
