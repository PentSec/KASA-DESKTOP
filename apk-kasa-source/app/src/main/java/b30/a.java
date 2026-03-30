package b30;

import c30.b;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.parent.AbstractThingRepository;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;

/* JADX INFO: compiled from: TapoIoTLocationApi.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static LocalIoTBaseDevice a(ThingContext thingContext) {
        ThingBaseRepository thingBaseRepositoryH = b.h(thingContext);
        if (thingBaseRepositoryH instanceof AbstractThingRepository) {
            return ((AbstractThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData().getValue();
        }
        if (!(thingBaseRepositoryH instanceof AbstractSubThingRepository)) {
            return null;
        }
        ALIoTDevice ioTDevice = thingContext.getIoTDevice();
        return (ioTDevice == null || !(ioTDevice.getLocalIoTDevice() instanceof LocalIoTBaseDevice)) ? ((AbstractSubThingRepository) thingBaseRepositoryH).getDeviceInfoLiveData().getValue() : (LocalIoTBaseDevice) ioTDevice.getLocalIoTDevice();
    }

    public static ze0.a b(ThingContext thingContext, String str) {
        AbstractThingRepository abstractThingRepository;
        ThingBaseRepository thingBaseRepositoryH = b.h(thingContext);
        AbstractSubThingRepository abstractSubThingRepository = null;
        if (thingBaseRepositoryH instanceof AbstractThingRepository) {
            abstractThingRepository = (AbstractThingRepository) thingBaseRepositoryH;
        } else if (thingBaseRepositoryH instanceof AbstractSubThingRepository) {
            abstractThingRepository = null;
            abstractSubThingRepository = (AbstractSubThingRepository) thingBaseRepositoryH;
        } else {
            abstractThingRepository = (AbstractThingRepository) d.c(thingContext, PlugRepository.class);
        }
        return abstractSubThingRepository != null ? abstractSubThingRepository.setDeviceTime(str) : abstractThingRepository != null ? abstractThingRepository.setDeviceTime(str) : ze0.a.p(new Throwable("Null Device Repository"));
    }

    public static ze0.a c(ThingContext thingContext, int i11, int i12) {
        AbstractThingRepository abstractThingRepository;
        ThingBaseRepository thingBaseRepositoryH = b.h(thingContext);
        AbstractSubThingRepository abstractSubThingRepository = null;
        if (thingBaseRepositoryH instanceof AbstractThingRepository) {
            abstractThingRepository = (AbstractThingRepository) thingBaseRepositoryH;
        } else if (thingBaseRepositoryH instanceof AbstractSubThingRepository) {
            abstractThingRepository = null;
            abstractSubThingRepository = (AbstractSubThingRepository) thingBaseRepositoryH;
        } else {
            abstractThingRepository = (AbstractThingRepository) d.c(thingContext, PlugRepository.class);
        }
        return abstractSubThingRepository != null ? abstractSubThingRepository.setGeographicLocation(i11, i12) : abstractThingRepository != null ? abstractThingRepository.setGeographicLocation(i11, i12) : ze0.a.p(new Throwable("Null Device Repository"));
    }
}
