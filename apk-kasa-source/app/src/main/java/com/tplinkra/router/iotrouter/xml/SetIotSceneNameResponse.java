package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "set_iot_scene_nameResponse")
public class SetIotSceneNameResponse {

    @Element(name = "set_iot_scene_nameResult", required = false)
    private String setIotSceneNameResult;

    public String getSetIotSceneNameResult() {
        return this.setIotSceneNameResult;
    }

    public void setSetIotSceneNameResult(String str) {
        this.setIotSceneNameResult = str;
    }
}
