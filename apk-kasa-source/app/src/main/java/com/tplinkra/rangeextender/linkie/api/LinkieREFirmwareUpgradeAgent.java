package com.tplinkra.rangeextender.linkie.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.rangeextender.linkie.api.LinkieRECommand;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadFirmware;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieREFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    private static final SDKLogger logger = SDKLogger.v(LinkieREFirmwareUpgradeAgent.class);

    public LinkieREFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest) {
        super(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        LinkieRECommand linkieRECommandNewSystemCommand = LinkieREUtils.newSystemCommand(DownloadFirmware.class);
        linkieRECommandNewSystemCommand.system.download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(this.iotRequest, linkieRECommandNewSystemCommand).send();
        LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPREResponse != null ? tPREResponse.system.download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(this.iotRequest, LinkieREUtils.newSystemCommand(LinkieRECommand.RESystem.DownloadStatus.class)).send();
        LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPREResponse != null ? tPREResponse.system.get_download_status : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(!Utils.h0(iOTResponseCheckError.getMsg()) ? iOTResponseCheckError.getMsg() : "Unable to fetch download state");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(tPREResponse.system.get_download_status.ratio);
        firmwareDownloadProgress.setFlashTime(tPREResponse.system.get_download_status.flash_sec.intValue());
        firmwareDownloadProgress.setRebootTime(tPREResponse.system.get_download_status.reboot_sec.intValue());
        firmwareDownloadProgress.setFwUpdateStatus(tPREResponse.system.get_download_status.status);
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
