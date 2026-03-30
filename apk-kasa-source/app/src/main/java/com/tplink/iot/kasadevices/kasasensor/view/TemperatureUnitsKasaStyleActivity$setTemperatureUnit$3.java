package com.tplink.iot.kasadevices.kasasensor.view;

import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TemperatureUnitsKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TemperatureUnitsKasaStyleActivity$setTemperatureUnit$3 extends Lambda implements yf0.l<Throwable, pf0.j> {
    final /* synthetic */ TemperatureUnitsKasaStyleActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TemperatureUnitsKasaStyleActivity$setTemperatureUnit$3(TemperatureUnitsKasaStyleActivity temperatureUnitsKasaStyleActivity) {
        super(1);
        this.this$0 = temperatureUnitsKasaStyleActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TemperatureUnitsKasaStyleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        invoke2(th2);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th2) {
        final TemperatureUnitsKasaStyleActivity temperatureUnitsKasaStyleActivity = this.this$0;
        com.tplink.libbaseui.base.utils.f0.B(temperatureUnitsKasaStyleActivity, R.string.common_operation_failed, new f0.g() { // from class: com.tplink.iot.kasadevices.kasasensor.view.b1
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                TemperatureUnitsKasaStyleActivity$setTemperatureUnit$3.b(temperatureUnitsKasaStyleActivity);
            }
        });
    }
}
