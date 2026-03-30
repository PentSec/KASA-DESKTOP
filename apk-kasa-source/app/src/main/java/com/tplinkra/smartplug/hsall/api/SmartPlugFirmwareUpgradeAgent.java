package com.tplinkra.smartplug.hsall.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class SmartPlugFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    private static final SDKLogger logger = SDKLogger.v(SmartPlugFirmwareUpgradeAgent.class);
    private FirmwareUpgradeVersion fwUpdateVersion;

    public enum FirmwareUpgradeVersion {
        v1,
        v2
    }

    public SmartPlugFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest, FirmwareUpgradeVersion firmwareUpgradeVersion) {
        super(iOTRequest);
        this.fwUpdateVersion = firmwareUpgradeVersion;
    }

    private boolean shouldApplySetUpgradeWar() {
        DeviceContext deviceContext = this.iotContext.getDeviceContext();
        return !TextUtils.a(deviceContext.getModel()) && deviceContext.getModel().startsWith(DeviceRegistry.SmartPlug.HS105) && !TextUtils.a(deviceContext.getSoftwareVersion()) && Utils.r("1.2.0", Utils.X(deviceContext.getSoftwareVersion())) > 0;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.DownloadFirmware.class);
        tPSmartPlugCommandNewSystemCommand.system.download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(this.iotRequest, tPSmartPlugCommandNewSystemCommand).send();
        TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
        if (FirmwareUpgradeVersion.v2.equals(this.fwUpdateVersion)) {
            return;
        }
        TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(this.iotRequest, new TPSmartPlugCommand(new TPSmartPlugCommand.System(new TPSmartPlugCommand.System.FlashFirmware()))).send();
        TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.flash_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        Integer num;
        TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(this.iotRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetDownloadState.class)).send();
        TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_download_state : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(!Utils.h0(iOTResponseCheckError.getMsg()) ? iOTResponseCheckError.getMsg() : "Unable to fetch download state");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(tPSmartPlugResponse.system.get_download_state.ratio);
        firmwareDownloadProgress.setFlashTime(Utils.J(tPSmartPlugResponse.system.get_download_state.flash_time, 0));
        firmwareDownloadProgress.setRebootTime(Utils.J(tPSmartPlugResponse.system.get_download_state.reboot_time, 10));
        if (FirmwareUpgradeVersion.v2.equals(this.fwUpdateVersion) && (num = tPSmartPlugResponse.system.get_download_state.status) != null) {
            String strResolveFwUpdateErrorCode = TPSmartPlugUtils.resolveFwUpdateErrorCode(num);
            if (strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_DONE") || strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_IDLE")) {
                firmwareDownloadProgress.setDownloadProgress(100);
            } else if (!strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_DOWNLOADING")) {
                firmwareDownloadProgress.setFailed(Boolean.TRUE);
                firmwareDownloadProgress.setFwUpdateStatus(strResolveFwUpdateErrorCode);
            }
        }
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent, com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void prepareFirmwareUpgrade() {
        TPSmartPlugCommand tPSmartPlugCommandNewSetUpgradeWarCommand;
        if (shouldApplySetUpgradeWar() && (tPSmartPlugCommandNewSetUpgradeWarCommand = TPSmartPlugUtils.newSetUpgradeWarCommand(TPSmartPlugCommand.SetUpgradeWarModule.SetUpgradeWar.class)) != null) {
            tPSmartPlugCommandNewSetUpgradeWarCommand.setUpgradeWarModule.set_upgrade_war.value = 0;
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(this.iotRequest, tPSmartPlugCommandNewSetUpgradeWarCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.setUpgradeWarModule.set_upgrade_war : null);
            if (iOTResponseCheckError != null) {
                logger.m(iOTResponseCheckError.getMsg());
            }
        }
    }
}
