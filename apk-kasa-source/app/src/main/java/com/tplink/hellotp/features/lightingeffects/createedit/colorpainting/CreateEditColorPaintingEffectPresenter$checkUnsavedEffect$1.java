package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ko.Error;
import ko.Success;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1", f = "CreateEditColorPaintingEffectPresenter.kt", l = {330}, m = "invokeSuspend")
final class CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ LightState $defaultPaintValue;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ boolean $editMode;
    final /* synthetic */ String $effectId;
    final /* synthetic */ CustomEffectViewModelData $viewModelData;
    int label;
    final /* synthetic */ CreateEditColorPaintingEffectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1(DeviceContext deviceContext, CustomEffectViewModelData customEffectViewModelData, CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, String str, LightState lightState, boolean z11, kotlin.coroutines.c<? super CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1> cVar) {
        super(2, cVar);
        this.$deviceContext = deviceContext;
        this.$viewModelData = customEffectViewModelData;
        this.this$0 = createEditColorPaintingEffectPresenter;
        this.$effectId = str;
        this.$defaultPaintValue = lightState;
        this.$editMode = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1(this.$deviceContext, this.$viewModelData, this.this$0, this.$effectId, this.$defaultPaintValue, this.$editMode, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(this.$deviceContext, LightDeviceState.class);
            Integer length = lightDeviceState != null ? lightDeviceState.getLength() : null;
            int iIntValue = length == null ? 8 : length.intValue();
            List<ColorPaintingSegment> listC = this.$viewModelData.c();
            ArrayList arrayList = new ArrayList(s.s(listC, 10));
            Iterator<T> it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(((ColorPaintingSegment) it.next()).getLightState());
            }
            List<? extends LightState> listSubList = arrayList.subList(0, iIntValue);
            com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a aVar = this.this$0.compareColorPaintingSegmentsInteractor;
            String str = this.$effectId;
            LightState lightState = this.$defaultPaintValue;
            boolean z11 = this.$editMode;
            this.label = 1;
            obj = aVar.y(iIntValue, listSubList, str, lightState, z11, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        ko.b bVar = (ko.b) obj;
        if (bVar instanceof Success) {
            b bVar2 = (b) this.this$0.B8();
            if (bVar2 != null) {
                bVar2.X3(new e.ExitScreenState(((Boolean) ((Success) bVar).b()).booleanValue()));
            }
        } else if (bVar instanceof Error) {
            r.b(CreateEditColorPaintingEffectPresenter.INSTANCE.a(), r.d((Throwable) ((Error) bVar).b()));
            b bVar3 = (b) this.this$0.B8();
            if (bVar3 != null) {
                bVar3.X3(new e.ExitScreenState(false, 1, null));
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
