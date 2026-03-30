package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "delete_iot_scene_actions")
public class DeleteIotSceneActions {

    @Element(name = "action_list", required = false)
    private String actionList;

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "scene_id", required = false)
    private Integer sceneId;

    public String getActionList() {
        return this.actionList;
    }

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public Integer getSceneId() {
        return this.sceneId;
    }

    public void setActionList(String str) {
        this.actionList = str;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setSceneId(Integer num) {
        this.sceneId = num;
    }
}
