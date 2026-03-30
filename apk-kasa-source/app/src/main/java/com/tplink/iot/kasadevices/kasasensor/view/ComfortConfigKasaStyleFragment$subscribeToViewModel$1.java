package com.tplink.iot.kasadevices.kasasensor.view;

import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ComfortConfigKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/ComfortTempConfigParams;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class ComfortConfigKasaStyleFragment$subscribeToViewModel$1 extends Lambda implements yf0.l<ComfortTempConfigParams, pf0.j> {
    final /* synthetic */ ComfortConfigKasaStyleFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComfortConfigKasaStyleFragment$subscribeToViewModel$1(ComfortConfigKasaStyleFragment comfortConfigKasaStyleFragment) {
        super(1);
        this.this$0 = comfortConfigKasaStyleFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(ComfortConfigKasaStyleFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ff();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(ComfortTempConfigParams comfortTempConfigParams) {
        invoke2(comfortTempConfigParams);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ComfortTempConfigParams comfortTempConfigParams) {
        if (comfortTempConfigParams != null) {
            final ComfortConfigKasaStyleFragment comfortConfigKasaStyleFragment = this.this$0;
            comfortConfigKasaStyleFragment.mUnitStr = comfortTempConfigParams.getTempUnit();
            comfortConfigKasaStyleFragment.originalMaxTemp = comfortTempConfigParams.getMaxTemp();
            comfortConfigKasaStyleFragment.originalMinTemp = comfortTempConfigParams.getMinTemp();
            comfortConfigKasaStyleFragment.mMaxValue = comfortConfigKasaStyleFragment.le(comfortConfigKasaStyleFragment.mUnitStr);
            comfortConfigKasaStyleFragment.mMinValue = comfortConfigKasaStyleFragment.ne(comfortConfigKasaStyleFragment.mUnitStr);
            comfortConfigKasaStyleFragment.mUnitChar = comfortConfigKasaStyleFragment.pe(comfortConfigKasaStyleFragment.mUnitStr);
            comfortConfigKasaStyleFragment.je().setUnitAndRange(comfortConfigKasaStyleFragment.mMinValue, comfortConfigKasaStyleFragment.mMaxValue, ag0.c.b(comfortTempConfigParams.getMaxTemp()), comfortConfigKasaStyleFragment.mUnitChar);
            comfortConfigKasaStyleFragment.me().setUnitAndRange(comfortConfigKasaStyleFragment.mMinValue, comfortConfigKasaStyleFragment.mMaxValue, ag0.c.b(comfortTempConfigParams.getMinTemp()), comfortConfigKasaStyleFragment.mUnitChar);
            comfortConfigKasaStyleFragment.je().setMinWithCheck(comfortConfigKasaStyleFragment.me().getValue() + 1);
            comfortConfigKasaStyleFragment.me().setMaxWithCheck(comfortConfigKasaStyleFragment.je().getValue() - 1);
            comfortConfigKasaStyleFragment.de().f35845c.post(new Runnable() { // from class: com.tplink.iot.kasadevices.kasasensor.view.g
                @Override // java.lang.Runnable
                public final void run() {
                    ComfortConfigKasaStyleFragment$subscribeToViewModel$1.b(comfortConfigKasaStyleFragment);
                }
            });
            comfortConfigKasaStyleFragment.de().f35847e.setChecked(comfortTempConfigParams.getNotification());
            comfortConfigKasaStyleFragment.Wd();
        }
    }
}
