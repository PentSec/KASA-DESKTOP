package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Ke110BindTrvViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\n\u001a\u009e\u0001\u0012H\b\u0001\u0012D\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0007*\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00060\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006 \u0007*N\u0012H\b\u0001\u0012D\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0007*\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00060\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lze0/t;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class Ke110BindTrvViewModel$getTrvBoundInfo$1 extends Lambda implements yf0.l<BaseALIoTDevice, ze0.t<? extends HashMap<String, Boolean>>> {
    public static final Ke110BindTrvViewModel$getTrvBoundInfo$1 INSTANCE = new Ke110BindTrvViewModel$getTrvBoundInfo$1();

    Ke110BindTrvViewModel$getTrvBoundInfo$1() {
        super(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (HashMap) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends HashMap<String, Boolean>> invoke(final BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        ze0.q<TemperatureCorrectionBean> qVarO = k80.a.f80693b.o(device);
        final yf0.l<TemperatureCorrectionBean, HashMap<String, Boolean>> lVar = new yf0.l<TemperatureCorrectionBean, HashMap<String, Boolean>>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.Ke110BindTrvViewModel$getTrvBoundInfo$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public final HashMap<String, Boolean> invoke(TemperatureCorrectionBean it) {
                kotlin.jvm.internal.j.h(it, "it");
                HashMap<String, Boolean> map = new HashMap<>();
                String deviceId = device.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "device.deviceId");
                map.put(deviceId, Boolean.valueOf(it.getUseOtherTempSensor()));
                return map;
            }
        };
        return qVarO.i0(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.k0
            @Override // df0.l
            public final Object apply(Object obj) {
                return Ke110BindTrvViewModel$getTrvBoundInfo$1.b(lVar, obj);
            }
        });
    }
}
