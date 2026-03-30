package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.domain.device.light.preset.b;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SmartBulbSelectDefaultStatePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates.SmartBulbSelectDefaultStatePresenter$loadPresets$1$1", f = "SmartBulbSelectDefaultStatePresenter.kt", l = {BR.openQuestion3}, m = "invokeSuspend")
final class SmartBulbSelectDefaultStatePresenter$loadPresets$1$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ DeviceContext $it;
    int label;
    final /* synthetic */ SmartBulbSelectDefaultStatePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartBulbSelectDefaultStatePresenter$loadPresets$1$1(SmartBulbSelectDefaultStatePresenter smartBulbSelectDefaultStatePresenter, DeviceContext deviceContext, DeviceContext deviceContext2, kotlin.coroutines.c<? super SmartBulbSelectDefaultStatePresenter$loadPresets$1$1> cVar) {
        super(2, cVar);
        this.this$0 = smartBulbSelectDefaultStatePresenter;
        this.$it = deviceContext;
        this.$deviceContext = deviceContext2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SmartBulbSelectDefaultStatePresenter$loadPresets$1$1(this.this$0, this.$it, this.$deviceContext, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<? extends LightState> list;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.domain.device.light.preset.b bVar = this.this$0.getLightPresetsInteractor;
            if (bVar == null) {
                list = null;
                this.this$0.F8(this.$deviceContext, list);
                return j.f86523a;
            }
            DeviceContext deviceContext = this.$it;
            this.label = 1;
            obj = b.C0228b.a(bVar, deviceContext, false, this, 2, null);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        list = (List) obj;
        this.this$0.F8(this.$deviceContext, list);
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((SmartBulbSelectDefaultStatePresenter$loadPresets$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
