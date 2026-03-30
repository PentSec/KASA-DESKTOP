package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "execute_iot_sceneResponse")
public class ExecuteIotSceneResponse {

    @Element(name = "execute_iot_sceneResult", required = false)
    private String executeIotSceneResult;

    public String getExecuteIotSceneResult() {
        return this.executeIotSceneResult;
    }

    public void setExecuteIotSceneResult(String str) {
        this.executeIotSceneResult = str;
    }
}
