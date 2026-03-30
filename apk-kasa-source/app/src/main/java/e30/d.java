package e30;

import android.content.Context;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotapi.repository.child.SwitchRepository;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoSubIoTDeviceProvider;

/* JADX INFO: compiled from: TapoSubIoTDeviceProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapoiotsubiot/deviceRequest")
public class d implements iTapoSubIoTDeviceProvider {
    @Override // com.tplink.libtpnetwork.iprovider.base.iSubDeviceProvider
    public void h(@NonNull BaseALIoTDevice baseALIoTDevice) {
        AbstractSubThingRepository abstractSubThingRepository = baseALIoTDevice.isTapoProtocolSwitch() ? (AbstractSubThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), SwitchRepository.class) : baseALIoTDevice.isTapoSensor() ? (AbstractSubThingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), SensorRepository.class) : null;
        if (abstractSubThingRepository != null) {
            abstractSubThingRepository.K1();
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoSubDeviceProvider init");
    }
}
