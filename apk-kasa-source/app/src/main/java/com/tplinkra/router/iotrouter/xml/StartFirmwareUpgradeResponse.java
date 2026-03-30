package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "start_firmware_upgradeResponse")
public class StartFirmwareUpgradeResponse {

    @Element(name = "start_firmware_upgradeResult", required = false)
    private String startFirmwareUpgradeResult;

    public String getStartFirmwareUpgradeResult() {
        return this.startFirmwareUpgradeResult;
    }

    public void setStartFirmwareUpgradeResult(String str) {
        this.startFirmwareUpgradeResult = str;
    }
}
