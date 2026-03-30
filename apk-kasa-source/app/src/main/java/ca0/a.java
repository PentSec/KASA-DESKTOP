package ca0;

import com.tplink.libtpp2pstun.bean.response.cloudstun.StunRespBean;
import com.tplink.libtpp2pstun.bean.response.cloudstun.StunRespBeanWrapper;
import com.tplink.libtpp2pstun.bean.response.cloudstun.StunRespData;
import com.tplink.libtpp2pstun.bean.response.cloudstun.StunRespWrapper;
import n90.f;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: StunResponseBodyParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(m90.a cloudInfo, String resp) throws Exception {
        StunRespBean result;
        int iIntValue;
        StunRespWrapper stunRespWrapper = (StunRespWrapper) n90.a.b(resp, StunRespWrapper.class);
        if (!stunRespWrapper.isMsgNull()) {
            return "-1/" + stunRespWrapper.getMsg() + "//" + stunRespWrapper.getErrorCode() + "/0";
        }
        StunRespData responseData = (cloudInfo.g() == 1 ? stunRespWrapper.getOutputParams() : stunRespWrapper.getResult()).getResponseData();
        if (responseData.getErrorCode() != 0) {
            return "-1///" + stunRespWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        }
        if (responseData.getKasa() != null) {
            StunRespBeanWrapper kasa = responseData.getKasa();
            result = kasa.getRequestP2p() != null ? kasa.getRequestP2p() : kasa.getIsReady();
            iIntValue = result.getLocalServerPort().intValue();
        } else {
            result = responseData.getResult();
            iIntValue = -1;
        }
        String strB = f.b(result.getPublicIp());
        String strB2 = f.b(result.getPrivateIp());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(result.getIsReady());
        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        sb2.append(result.getSid() != null ? result.getSid() : "no-sid-because-cloud-server-not-provided");
        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        String string = sb2.toString();
        if (result.getIsReady() == 1) {
            string = string + "\n" + strB + "\n" + result.getPublicPort() + "\n" + strB2 + "\n" + result.getPrivatePort() + "\n" + result.getNatType();
        }
        String str = string + MqttTopic.TOPIC_LEVEL_SEPARATOR + stunRespWrapper.getErrorCode() + MqttTopic.TOPIC_LEVEL_SEPARATOR + responseData.getErrorCode();
        if (iIntValue == -1) {
            return str;
        }
        return str + MqttTopic.TOPIC_LEVEL_SEPARATOR + iIntValue;
    }
}
