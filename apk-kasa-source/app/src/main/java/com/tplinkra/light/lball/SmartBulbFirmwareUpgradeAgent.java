package com.tplinkra.light.lball;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.light.lball.api.TPSmartBulbCommand;
import com.tplinkra.light.lball.api.TPSmartBulbUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.common.setupgradewarmodule.methods.SetUpgradeWar;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadFirmware;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.GetDownloadState;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class SmartBulbFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f73268a = SDKLogger.v(SmartBulbFirmwareUpgradeAgent.class);

    public SmartBulbFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest) {
        super(iOTRequest);
    }

    private boolean shouldApplySetUpgradeWar() {
        DeviceContext deviceContext = this.iotContext.getDeviceContext();
        return !TextUtils.a(deviceContext.getSoftwareVersion()) && Utils.r("1.4.0", Utils.X(deviceContext.getSoftwareVersion())) > 0;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        TPSmartBulbCommand tPSmartBulbCommandNewSystemCommand = TPSmartBulbUtils.newSystemCommand(DownloadFirmware.class);
        tPSmartBulbCommandNewSystemCommand.system.download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(this.iotRequest, tPSmartBulbCommandNewSystemCommand).send();
        TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(this.iotRequest, TPSmartBulbUtils.newSystemCommand(GetDownloadState.class)).send();
        TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.system.get_download_state : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(tPSmartBulbResponse.system.get_download_state.ratio);
        firmwareDownloadProgress.setFlashTime(tPSmartBulbResponse.system.get_download_state.flash_time.intValue());
        firmwareDownloadProgress.setRebootTime(tPSmartBulbResponse.system.get_download_state.reboot_time.intValue());
        firmwareDownloadProgress.setFwUpdateStatus(TPSmartBulbUtils.resolveFwUpdateErrorCode(tPSmartBulbResponse.system.get_download_state.status));
        String strResolveFwUpdateErrorCode = TPSmartBulbUtils.resolveFwUpdateErrorCode(tPSmartBulbResponse.system.get_download_state.status);
        if (strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_DONE") || strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_IDLE")) {
            firmwareDownloadProgress.setDownloadProgress(100);
        } else if (!strResolveFwUpdateErrorCode.equalsIgnoreCase("OTA_UPGRADE_STATE_DOWNLOADING")) {
            firmwareDownloadProgress.setFailed(Boolean.TRUE);
            firmwareDownloadProgress.setFwUpdateStatus(strResolveFwUpdateErrorCode);
        }
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent, com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void prepareFirmwareUpgrade() {
        TPSmartBulbCommand tPSmartBulbCommandNewSetFirmwareWarCommand;
        if (shouldApplySetUpgradeWar() && (tPSmartBulbCommandNewSetFirmwareWarCommand = TPSmartBulbUtils.newSetFirmwareWarCommand(SetUpgradeWar.class)) != null) {
            tPSmartBulbCommandNewSetFirmwareWarCommand.setUpgradeWarModule.set_upgrade_war.value = 0;
            TPDeviceResponse tPDeviceResponseSend = TPSmartBulbUtils.getClient(this.iotRequest, tPSmartBulbCommandNewSetFirmwareWarCommand).send();
            TPSmartBulbCommand tPSmartBulbResponse = TPSmartBulbUtils.getTPSmartBulbResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, tPSmartBulbResponse != null ? tPSmartBulbResponse.setUpgradeWarModule.set_upgrade_war : null);
            if (iOTResponseCheckError != null) {
                f73268a.m(iOTResponseCheckError.getMsg());
            }
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
