package com.tplink.iot.devicefeature.defaultstates;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: IoTDefaultStatesViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtapoiotnetwork/bean/bulb/DefaultStatesBean;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class IoTDefaultStatesViewModel$defaultStatesLiveData$2 extends Lambda implements yf0.a<LiveData<DefaultStatesBean>> {
    final /* synthetic */ IoTDefaultStatesViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IoTDefaultStatesViewModel$defaultStatesLiveData$2(IoTDefaultStatesViewModel ioTDefaultStatesViewModel) {
        super(0);
        this.this$0 = ioTDefaultStatesViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefaultStatesBean c(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.getDefaultStates();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DefaultStatesBean d(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.getDefaultStates();
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<DefaultStatesBean> invoke() {
        ThingBaseRepository thingBaseRepositoryH = c30.b.h(this.this$0.getMThingContext());
        return thingBaseRepositoryH instanceof AbstractThingRepository ? Transformations.map(((AbstractThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devicefeature.defaultstates.f
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDefaultStatesViewModel$defaultStatesLiveData$2.c((LocalIoTBaseDevice) obj);
            }
        }) : thingBaseRepositoryH instanceof AbstractSubThingRepository ? Transformations.map(((AbstractSubThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData(), new Function() { // from class: com.tplink.iot.devicefeature.defaultstates.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return IoTDefaultStatesViewModel$defaultStatesLiveData$2.d((LocalIoTBaseDevice) obj);
            }
        }) : new MutableLiveData();
    }
}
