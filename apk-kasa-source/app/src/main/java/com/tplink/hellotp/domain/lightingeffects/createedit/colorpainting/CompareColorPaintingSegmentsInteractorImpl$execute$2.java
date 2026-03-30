package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.data.lightingeffects.b;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.ExpansionStrategy;
import java.util.List;
import ko.Error;
import ko.Success;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CompareColorPaintingSegmentsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lko/b;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.CompareColorPaintingSegmentsInteractorImpl$execute$2", f = "CompareColorPaintingSegmentsInteractor.kt", l = {58}, m = "invokeSuspend")
final class CompareColorPaintingSegmentsInteractorImpl$execute$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super ko.b<Boolean, Exception>>, Object> {
    final /* synthetic */ LightState $defaultPaintValue;
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ int $lengthToCompare;
    final /* synthetic */ List<LightState> $updatedSelections;
    int label;
    final /* synthetic */ CompareColorPaintingSegmentsInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CompareColorPaintingSegmentsInteractorImpl$execute$2(boolean z11, String str, int i11, CompareColorPaintingSegmentsInteractorImpl compareColorPaintingSegmentsInteractorImpl, List<? extends LightState> list, LightState lightState, kotlin.coroutines.c<? super CompareColorPaintingSegmentsInteractorImpl$execute$2> cVar) {
        super(2, cVar);
        this.$editMode = z11;
        this.$effectId = str;
        this.$lengthToCompare = i11;
        this.this$0 = compareColorPaintingSegmentsInteractorImpl;
        this.$updatedSelections = list;
        this.$defaultPaintValue = lightState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CompareColorPaintingSegmentsInteractorImpl$execute$2(this.$editMode, this.$effectId, this.$lengthToCompare, this.this$0, this.$updatedSelections, this.$defaultPaintValue, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        boolean z11 = true;
        try {
            if (i11 == 0) {
                g.b(obj);
                if (!this.$editMode) {
                    if (!this.this$0.R0(this.$lengthToCompare, this.$updatedSelections.subList(0, this.$lengthToCompare), this.this$0.S0(this.$lengthToCompare, this.$defaultPaintValue))) {
                        z11 = false;
                    }
                    return new Success(kotlin.coroutines.jvm.internal.a.a(z11));
                }
                String str = this.$effectId;
                if (str != null) {
                    com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = this.this$0.getLightingEffectsRepository();
                    this.label = 1;
                    obj = b.a.a(lightingEffectsRepository, str, null, this, 2, null);
                    if (obj == objD) {
                        return objD;
                    }
                }
                return new Error(new IOTRuntimeException(kotlin.coroutines.jvm.internal.a.b(ErrorConstants.DB_OBJECT_NOT_FOUND), "Could not find effect: " + this.$effectId));
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            CustomizedEffect customizedEffect = (CustomizedEffect) obj;
            AbstractLightingEffect abstractLightingEffectQ = customizedEffect != null ? com.tplink.hellotp.domain.lightingeffects.c.q(customizedEffect) : null;
            if (abstractLightingEffectQ == null) {
                return new Error(new IOTRuntimeException(kotlin.coroutines.jvm.internal.a.b(ErrorConstants.DB_OBJECT_NOT_FOUND), "Could not find effect: " + this.$effectId));
            }
            int size = abstractLightingEffectQ.getSegments().size();
            int i12 = this.$lengthToCompare;
            if (i12 > size) {
                abstractLightingEffectQ = com.tplink.hellotp.domain.lightingeffects.c.f(abstractLightingEffectQ, i12, ExpansionStrategy.REPEAT);
            }
            if (!this.this$0.R0(this.$lengthToCompare, this.$updatedSelections.subList(0, this.$lengthToCompare), this.this$0.T0().convertFromStaticEffect(com.tplink.hellotp.domain.lightingeffects.c.r(abstractLightingEffectQ)).getLightStates().subList(0, this.$lengthToCompare))) {
                z11 = false;
            }
            return new Success(kotlin.coroutines.jvm.internal.a.a(z11));
        } catch (Exception e11) {
            return new Error(e11);
        }
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super ko.b<Boolean, Exception>> cVar) {
        return ((CompareColorPaintingSegmentsInteractorImpl$execute$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
