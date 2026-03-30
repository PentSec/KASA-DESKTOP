package km;

import android.text.TextUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.LocationSupplier;
import com.tplinkra.iot.authentication.TimezoneSupplier;
import com.tplinkra.iot.authentication.model.Location;
import java.util.TimeZone;

/* JADX INFO: compiled from: AppLocationTimeZoneSupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements LocationSupplier, TimezoneSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vm.f f81101a;

    public a(vm.f fVar) {
        this.f81101a = fVar;
    }

    @Override // com.tplinkra.iot.authentication.LocationSupplier
    public Location getLocation(IOTRequest iOTRequest, Long l11) {
        return getLocation(iOTRequest, l11, null);
    }

    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11) {
        return getTimezone(iOTRequest, l11, null);
    }

    @Override // com.tplinkra.iot.authentication.LocationSupplier
    public Location getLocation(IOTRequest iOTRequest, Long l11, Long l12) {
        return this.f81101a.g();
    }

    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11, Long l12) {
        Location location = getLocation(iOTRequest, l11);
        if (location == null || TextUtils.isEmpty(location.getTimezoneId())) {
            return null;
        }
        return TimeZone.getTimeZone(location.getTimezoneId());
    }
}
