package com.tplinkra.hub.kasa.api;

import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.tpcommon.tpclient.TPStubClient;
import java.util.Iterator;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHubStubClient extends TPStubClient {
    public KasaHubStubClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    private j getChildJsonObjectRoot(j jVar) {
        if (jVar.v("smartlife.hub.device")) {
            jVar = jVar.u("smartlife.hub.device");
        }
        if (jVar.v("control_device")) {
            jVar = jVar.u("control_device");
        }
        if (jVar.v("request_data")) {
            return jVar.u("request_data");
        }
        return null;
    }

    private String getStubPath(j jVar) {
        return !isControllingChildDevice(jVar) ? "/stubs/hub/" : "/stubs/camera/";
    }

    private boolean isControllingChildDevice(j jVar) {
        return getChildJsonObjectRoot(jVar) != null;
    }

    @Override // com.tplinkra.tpcommon.tpclient.TPStubClient
    protected String getStubLocation(String str) {
        String str2;
        j jVarS0 = Utils.s0(str);
        String stubPath = getStubPath(jVarS0);
        String str3 = isControllingChildDevice(jVarS0) ? "KC300" : DeviceRegistry.Hub.KH300;
        if (isControllingChildDevice(jVarS0)) {
            jVarS0 = getChildJsonObjectRoot(jVarS0);
        }
        Iterator<Map.Entry<String, h>> it = jVarS0.entrySet().iterator();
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
        return stubPath + str3 + MqttTopic.TOPIC_LEVEL_SEPARATOR + key + MqttTopic.TOPIC_LEVEL_SEPARATOR + str2 + ".json";
    }
}
