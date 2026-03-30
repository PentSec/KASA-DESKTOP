package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "add_iot_scene_action")
public class AddIotSceneAction {

    @Element(name = "Action", required = false)
    private DeviceProperties action;

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "scene_id", required = false)
    private Integer sceneId;

    public DeviceProperties getAction() {
        return this.action;
    }

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public Integer getSceneId() {
        return this.sceneId;
    }

    public void setAction(DeviceProperties deviceProperties) {
        this.action = deviceProperties;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setSceneId(Integer num) {
        this.sceneId = num;
    }
}
