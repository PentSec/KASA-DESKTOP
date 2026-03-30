package u90;

import com.tplink.libtpp2prelay.bean.response.cloudrelay.RelayResponseBean;
import com.tplink.libtpp2prelay.bean.response.cloudrelay.RelayResponseParams;
import com.tplink.libtpp2prelay.bean.response.cloudrelay.RelayResponseWrapper;
import n90.f;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: RelayResponseBodyParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(m90.a cloudInfo, String resp) {
        RelayResponseWrapper relayResponseWrapper = (RelayResponseWrapper) n90.a.b(resp, RelayResponseWrapper.class);
        if (!relayResponseWrapper.isMsgNull()) {
            return "-1////" + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR;
        }
        RelayResponseParams responseData = (cloudInfo.g() == 1 ? relayResponseWrapper.getOutputParams() : relayResponseWrapper.getResult()).getResponseData();
        if (responseData.getErrorCode() != 0) {
            return "-1////" + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        }
        RelayResponseBean result = responseData.getResult();
        int prepared = result.getPrepared();
        String sid = result.getSid();
        int encrypted = result.getEncrypted();
        String strB = f.b(result.getCookie());
        if (prepared != 1) {
            return prepared + MqttTopic.TOPIC_LEVEL_SEPARATOR + sid + "///" + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        }
        return prepared + MqttTopic.TOPIC_LEVEL_SEPARATOR + sid + MqttTopic.TOPIC_LEVEL_SEPARATOR + encrypted + MqttTopic.TOPIC_LEVEL_SEPARATOR + strB + MqttTopic.TOPIC_LEVEL_SEPARATOR + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
    }

    public static String b(m90.a cloudInfo, String resp) {
        RelayResponseWrapper relayResponseWrapper = (RelayResponseWrapper) n90.a.b(resp, RelayResponseWrapper.class);
        if (!relayResponseWrapper.isMsgNull()) {
            return "-1////" + relayResponseWrapper.getErrorCode() + "/0";
        }
        RelayResponseParams responseData = (cloudInfo.g() == 1 ? relayResponseWrapper.getOutputParams() : relayResponseWrapper.getResult()).getResponseData();
        if (responseData.getErrorCode() != 0) {
            return "-1////" + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        }
        RelayResponseBean result = responseData.getResult();
        int prepared = result.getPrepared();
        String sid = result.getSid();
        int encrypted = result.getEncrypted();
        String strB = f.b(result.getCookie());
        if (prepared != 1) {
            return prepared + MqttTopic.TOPIC_LEVEL_SEPARATOR + sid + "///" + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        }
        return prepared + MqttTopic.TOPIC_LEVEL_SEPARATOR + sid + MqttTopic.TOPIC_LEVEL_SEPARATOR + encrypted + MqttTopic.TOPIC_LEVEL_SEPARATOR + strB + MqttTopic.TOPIC_LEVEL_SEPARATOR + relayResponseWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
    }
}
