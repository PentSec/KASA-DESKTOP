package com.tplinkra.smartplug.linkie.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.smartplug.linkie.api.LinkieSmartPlugCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadFirmware;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieSmartPlugFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    private static final SDKLogger logger = SDKLogger.v(LinkieSmartPlugFirmwareUpgradeAgent.class);

    public LinkieSmartPlugFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest) {
        super(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        LinkieSmartPlugCommand linkieSmartPlugCommandNewSystemCommand = LinkieSmartPlugUtils.newSystemCommand(DownloadFirmware.class);
        linkieSmartPlugCommandNewSystemCommand.system.download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = LinkieSmartPlugUtils.getClient(this.iotRequest, linkieSmartPlugCommandNewSystemCommand).send();
        LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = LinkieSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        TPDeviceResponse tPDeviceResponseSend = LinkieSmartPlugUtils.getClient(this.iotRequest, LinkieSmartPlugUtils.newSystemCommand(LinkieSmartPlugCommand.LinkieSystem.DownloadStatus.class)).send();
        LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = LinkieSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_download_status : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(!Utils.h0(iOTResponseCheckError.getMsg()) ? iOTResponseCheckError.getMsg() : "Unable to fetch download state");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(tPSmartPlugResponse.system.get_download_status.ratio);
        firmwareDownloadProgress.setFlashTime(tPSmartPlugResponse.system.get_download_status.flash_sec.intValue());
        firmwareDownloadProgress.setRebootTime(tPSmartPlugResponse.system.get_download_status.reboot_sec.intValue());
        firmwareDownloadProgress.setFwUpdateStatus(tPSmartPlugResponse.system.get_download_status.status);
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
