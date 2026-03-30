package com.tplink.hellotp.features.device.schedule.builder.light;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: LightScheduleBuilderPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.device.schedule.builder.light.LightScheduleBuilderPresenter$editRule$1", f = "LightScheduleBuilderPresenter.kt", l = {62}, m = "invokeSuspend")
final class LightScheduleBuilderPresenter$editRule$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ String $action;
    final /* synthetic */ DeviceContext $deviceContext;
    final /* synthetic */ Schedule $schedule;
    int label;
    final /* synthetic */ LightScheduleBuilderPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LightScheduleBuilderPresenter$editRule$1(LightScheduleBuilderPresenter lightScheduleBuilderPresenter, Schedule schedule, DeviceContext deviceContext, String str, c<? super LightScheduleBuilderPresenter$editRule$1> cVar) {
        super(2, cVar);
        this.this$0 = lightScheduleBuilderPresenter;
        this.$schedule = schedule;
        this.$deviceContext = deviceContext;
        this.$action = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new LightScheduleBuilderPresenter$editRule$1(this.this$0, this.$schedule, this.$deviceContext, this.$action, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                LightScheduleBuilderPresenter lightScheduleBuilderPresenter = this.this$0;
                Schedule schedule = this.$schedule;
                this.label = 1;
                if (lightScheduleBuilderPresenter.N8(schedule, this) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            super/*oe.c*/.r0(this.$deviceContext, this.$schedule, this.$action);
        } catch (Exception e11) {
            r.b(LightScheduleBuilderPresenter.INSTANCE.a(), r.d(e11));
            oe.b bVar = (oe.b) this.this$0.B8();
            if (bVar != null) {
                bVar.k0(new IOTResponse(IOTResponseStatus.FAILED, e11));
            }
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((LightScheduleBuilderPresenter$editRule$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
