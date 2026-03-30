package com.tplinkra.smartplug.linkie.api;

import com.google.gson.h;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.tpcommon.tpclient.TPStubClient;
import java.util.Iterator;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieSmartPlugStubClient extends TPStubClient {
    public LinkieSmartPlugStubClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    @Override // com.tplinkra.tpcommon.tpclient.TPStubClient
    protected String getStubLocation(String str) {
        String str2;
        Iterator<Map.Entry<String, h>> it = Utils.s0(str).entrySet().iterator();
        String key = null;
        if (it.hasNext()) {
            Map.Entry<String, h> next = it.next();
            String key2 = next.getKey();
            h value = next.getValue();
            if (value != null) {
                Iterator<Map.Entry<String, h>> it2 = value.f().entrySet().iterator();
                if (it2.hasNext()) {
                    key = it2.next().getKey();
                }
            }
            str2 = key;
            key = key2;
        } else {
            str2 = null;
        }
        String model = this.iotContext.getDeviceContext().getModel();
        return "/stubs/smartplug/" + (!Utils.h0(model) ? model.trim().toLowerCase() : "linkie") + MqttTopic.TOPIC_LEVEL_SEPARATOR + key + MqttTopic.TOPIC_LEVEL_SEPARATOR + str2 + ".json";
    }
}
