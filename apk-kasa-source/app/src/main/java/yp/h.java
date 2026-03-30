package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.smart.common.GeofencingStatus;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.TerminalEvent;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: GeofencingApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface h {
    @cl0.f("{url}/v1/geofencing/place")
    q<PageListResult<Place>> B0(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("pageSize") int i12, @t("placeIds") List<String> list);

    @cl0.o("{url}/v1/terminals/events")
    ze0.a F0(@s(encoded = true, value = "url") String str, @cl0.a TerminalEvent terminalEvent);

    @cl0.f("{url}/v1/geofencing/status/{terminalId}")
    q<GeofencingStatus> N(@s(encoded = true, value = "url") String str, @s(encoded = true, value = "terminalId") String str2);

    @cl0.b("{url}/v1/geofencing/status/{terminalId}")
    ze0.a O0(@s(encoded = true, value = "url") String str, @s(encoded = true, value = "terminalId") String str2);

    @cl0.o("{url}/v1/geofencing/status/{terminalId}")
    ze0.a k0(@s(encoded = true, value = "url") String str, @s(encoded = true, value = "terminalId") String str2);

    @cl0.b("{url}/v1/geofencing/place")
    ze0.a n(@s(encoded = true, value = "url") String str, @t("placeId") String str2);
}
