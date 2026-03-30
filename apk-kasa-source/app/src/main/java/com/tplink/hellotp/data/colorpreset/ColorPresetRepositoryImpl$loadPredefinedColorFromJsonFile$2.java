package com.tplink.hellotp.data.colorpreset;

import android.text.TextUtils;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: ColorPresetRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.data.colorpreset.ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2", f = "ColorPresetRepository.kt", l = {}, m = "invokeSuspend")
final class ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2 extends SuspendLambda implements p<j0, c<? super List<ColorPreset>>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    int label;
    final /* synthetic */ ColorPresetRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2(ColorPresetRepositoryImpl colorPresetRepositoryImpl, DeviceContext deviceContext, c<? super ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2> cVar) {
        super(2, cVar);
        this.this$0 = colorPresetRepositoryImpl;
        this.$deviceContext = deviceContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2(this.this$0, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ColorPreset[] colorPresetArr;
        b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        ArrayList arrayList = new ArrayList();
        String strQ0 = this.this$0.Q0(this.$deviceContext);
        if (!TextUtils.isEmpty(strQ0) && (colorPresetArr = (ColorPreset[]) Utils.C(strQ0, ColorPreset[].class)) != null) {
            for (ColorPreset colorPreset : colorPresetArr) {
                arrayList.add(colorPreset);
            }
        }
        return arrayList;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super List<ColorPreset>> cVar) {
        return ((ColorPresetRepositoryImpl$loadPredefinedColorFromJsonFile$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
