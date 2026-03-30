package com.tplink.iot.devices.ths.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: THSComfortConfigFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortHumidityConfigParams;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class THSComfortConfigFragment$subscribeToViewModel$2 extends Lambda implements yf0.l<ComfortHumidityConfigParams, pf0.j> {
    final /* synthetic */ THSComfortConfigFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    THSComfortConfigFragment$subscribeToViewModel$2(THSComfortConfigFragment tHSComfortConfigFragment) {
        super(1);
        this.this$0 = tHSComfortConfigFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(THSComfortConfigFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ff();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(ComfortHumidityConfigParams comfortHumidityConfigParams) {
        invoke2(comfortHumidityConfigParams);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ComfortHumidityConfigParams comfortHumidityConfigParams) {
        if (comfortHumidityConfigParams != null) {
            final THSComfortConfigFragment tHSComfortConfigFragment = this.this$0;
            tHSComfortConfigFragment.je().setUnitAndRange(0, 100, comfortHumidityConfigParams.getMaxHumidity(), "%");
            tHSComfortConfigFragment.me().setUnitAndRange(0, 100, comfortHumidityConfigParams.getMinHumidity(), "%");
            tHSComfortConfigFragment.je().setMinWithCheck(tHSComfortConfigFragment.me().getValue() + 1);
            tHSComfortConfigFragment.me().setMaxWithCheck(tHSComfortConfigFragment.je().getValue() - 1);
            tHSComfortConfigFragment.de().f35832c.post(new Runnable() { // from class: com.tplink.iot.devices.ths.view.o
                @Override // java.lang.Runnable
                public final void run() {
                    THSComfortConfigFragment$subscribeToViewModel$2.b(tHSComfortConfigFragment);
                }
            });
            tHSComfortConfigFragment.de().f35834e.setChecked(comfortHumidityConfigParams.getNotification());
        }
    }
}
