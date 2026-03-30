package yp;

import cl0.s;
import com.tplink.iot.cloud.bean.push.params.IoTSubscribeMsgParams;

/* JADX INFO: compiled from: IoTMessagePushApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface j {
    @cl0.o("{url}/v1/events/subscriptions")
    ze0.a M0(@s(encoded = true, value = "url") String str, @cl0.a IoTSubscribeMsgParams ioTSubscribeMsgParams);
}
