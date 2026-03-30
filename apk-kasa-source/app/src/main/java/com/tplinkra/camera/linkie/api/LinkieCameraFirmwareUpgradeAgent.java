package com.tplinkra.camera.linkie.api;

import com.tplinkra.camera.linkie.api.LinkieCameraCommand;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadStatus;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieCameraFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    private static final SDKLogger logger = SDKLogger.v(LinkieCameraFirmwareUpgradeAgent.class);
    private int flashTime;
    private int rebootTime;

    public LinkieCameraFirmwareUpgradeAgent(IOTRequest iOTRequest) {
        super(iOTRequest);
        this.flashTime = 30;
        this.rebootTime = 60;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        LinkieCameraCommand linkieCameraCommandNewUpgradeCommand = LinkieCameraUtils.newUpgradeCommand(LinkieCameraCommand.Upgrade.CameraDownloadFirmware.class);
        linkieCameraCommandNewUpgradeCommand.upgrade.set_download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(this.iotRequest, linkieCameraCommandNewUpgradeCommand).send();
        LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, response != null ? response.upgrade.set_download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
        this.flashTime = response.upgrade.set_download_firmware.flash_sec.intValue();
        this.rebootTime = response.upgrade.set_download_firmware.reboot_sec.intValue();
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(this.iotRequest, LinkieCameraUtils.newUpgradeCommand(DownloadStatus.class)).send();
        LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, response != null ? response.upgrade.get_download_status : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(!Utils.h0(iOTResponseCheckError.getMsg()) ? iOTResponseCheckError.getMsg() : "Unable to fetch download state");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(response.upgrade.get_download_status.ratio);
        firmwareDownloadProgress.setFwUpdateStatus(response.upgrade.get_download_status.status);
        firmwareDownloadProgress.setFlashTime(this.flashTime);
        firmwareDownloadProgress.setRebootTime(this.rebootTime);
        String str = response.upgrade.get_download_status.status;
        if (str.equalsIgnoreCase("done") || str.equalsIgnoreCase("idle")) {
            firmwareDownloadProgress.setDownloadProgress(100);
        } else if (!str.equalsIgnoreCase("downloading")) {
            firmwareDownloadProgress.setFailed(Boolean.TRUE);
        }
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
