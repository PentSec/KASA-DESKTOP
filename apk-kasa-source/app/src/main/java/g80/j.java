package g80;

import com.tplink.iot.cloud.bean.thing.common.ThingEventMessage;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libtpnetwork.robotnetwork.thingcloud.bean.ThingMapData;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: compiled from: MqttLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {
    public static void a(boolean z11) {
        d("checkEventSubscribe", "" + z11);
    }

    public static void b(boolean z11) {
        d("checkMapTopicSubscribe", "" + z11);
    }

    public static void c(boolean z11) {
        d("checkShadowSubscribe", "" + z11);
    }

    public static void d(String str, String str2) {
        qb0.a.d("MqttDebug", str + "--" + str2);
    }

    public static void e() {
        d("doConnectMapTopicSubscribe", "");
    }

    public static void f(ThingEventMessage thingEventMessage) {
        d("logErrorEvent", xc0.b.i(thingEventMessage));
    }

    public static void g(ThingMapData thingMapData) {
        d("logMapUpdate", xc0.b.i(thingMapData));
    }

    public static void h(String str, MqttMessage mqttMessage) {
        d("logMqttReceived", str + "  " + mqttMessage);
    }

    public static void i(ThingShadow thingShadow) {
        d("logShadowUpdate", xc0.b.i(thingShadow));
    }

    public static void j() {
        d("unSubscribeMapTopic", "map----");
    }
}
