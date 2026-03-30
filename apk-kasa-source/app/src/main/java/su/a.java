package su;

import cl0.o;
import cl0.s;
import com.tplink.iot.tapocarenotification.network.bean.params.UpdateNotificationStatusParams;

/* JADX INFO: compiled from: TapoCareNotificationApi.java */
/* JADX INFO: loaded from: classes5.dex */
public interface a {
    @o("{url}/v1/notificationSwitch/updateNotificationStatus")
    ze0.a a(@s(encoded = true, value = "url") String str, @cl0.a UpdateNotificationStatusParams updateNotificationStatusParams);
}
