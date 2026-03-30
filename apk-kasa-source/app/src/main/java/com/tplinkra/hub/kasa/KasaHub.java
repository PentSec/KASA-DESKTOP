package com.tplinkra.hub.kasa;

import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.hub.kasa.api.KasaHubCommand;
import com.tplinkra.hub.kasa.api.KasaHubFirmwareUpgradeAgent;
import com.tplinkra.hub.kasa.api.KasaHubUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceCipher;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.GetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetLocalPasswordRequest;
import com.tplinkra.iot.devices.common.SetLocalPasswordResponse;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.devices.hub.impl.AddAudioFileRequest;
import com.tplinkra.iot.devices.hub.impl.AddAudioFileResponse;
import com.tplinkra.iot.devices.hub.impl.AudioFile;
import com.tplinkra.iot.devices.hub.impl.ControlDeviceRequest;
import com.tplinkra.iot.devices.hub.impl.ControlDeviceResponse;
import com.tplinkra.iot.devices.hub.impl.DeleteAudioFileRequest;
import com.tplinkra.iot.devices.hub.impl.DeleteAudioFileResponse;
import com.tplinkra.iot.devices.hub.impl.DeleteDeviceRequest;
import com.tplinkra.iot.devices.hub.impl.DeleteDeviceResponse;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioConfigResponse;
import com.tplinkra.iot.devices.hub.impl.GetAudioFilesRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioFilesResponse;
import com.tplinkra.iot.devices.hub.impl.GetAudioStateRequest;
import com.tplinkra.iot.devices.hub.impl.GetAudioStateResponse;
import com.tplinkra.iot.devices.hub.impl.GetDeviceListRequest;
import com.tplinkra.iot.devices.hub.impl.GetDeviceListResponse;
import com.tplinkra.iot.devices.hub.impl.GetDiscoveryResultRequest;
import com.tplinkra.iot.devices.hub.impl.GetDiscoveryResultResponse;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import com.tplinkra.iot.devices.hub.impl.SetAudioConfigRequest;
import com.tplinkra.iot.devices.hub.impl.SetAudioConfigResponse;
import com.tplinkra.iot.devices.hub.impl.SetAudioStateRequest;
import com.tplinkra.iot.devices.hub.impl.SetAudioStateResponse;
import com.tplinkra.iot.devices.hub.impl.StartDiscoveryRequest;
import com.tplinkra.iot.devices.hub.impl.StartDiscoveryResponse;
import com.tplinkra.iot.devices.router.impl.SetTimeResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTime;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTimeZone;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.SetTimeZone;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHub extends AbstractHub {
    private static SDKLogger logger = SDKLogger.v(KasaHub.class);
    private KasaHubHelper helper;

    public KasaHub(MessageBroker messageBroker) {
        super(messageBroker);
        this.helper = new KasaHubHelper();
    }

    private DeviceCipher getDeviceCipher(j jVar) {
        DeviceCipher deviceCipher = new DeviceCipher();
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        if (!jVarU.v("c_opt")) {
            return deviceCipher;
        }
        try {
            e eVarT = jVarU.t("c_opt");
            if (eVarT == null) {
                return deviceCipher;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = eVarT.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().c()));
            }
            return this.helper.getDeviceCipherFrom(arrayList);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return deviceCipher;
        }
    }

    private DeviceState getDeviceState(j jVar) {
        HubDeviceState hubDeviceState = new HubDeviceState();
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        if (jVarU.v("system_time")) {
            hubDeviceState.setSystemTime(Utils.V(jVarU, "system_time"));
        }
        if (jVarU.v("updating")) {
            hubDeviceState.setUpdating(Utils.R(jVarU, "updating"));
        }
        if (jVarU.v("child_num")) {
            hubDeviceState.setChildNum(Utils.U(jVarU, "child_num"));
        }
        return hubDeviceState;
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<AddAudioFileResponse> addAudioFile(IOTRequest<AddAudioFileRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewAudioCommand = KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.AddAudioFile.class);
            AddAudioFileRequest addAudioFileRequest = (AddAudioFileRequest) iOTRequest.getData();
            if (kasaHubCommandNewAudioCommand != null) {
                kasaHubCommandNewAudioCommand.audio.add_audio_file.name = addAudioFileRequest.getName();
                kasaHubCommandNewAudioCommand.audio.add_audio_file.url = addAudioFileRequest.getUrl();
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewAudioCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AddAudioFileResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.add_audio_file : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AddAudioFileResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewCloudCommand = KasaHubUtils.newCloudCommand(KasaHubCommand.Cloud.SetBind.class);
            kasaHubCommandNewCloudCommand.cloud.set_bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            kasaHubCommandNewCloudCommand.cloud.set_bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewCloudCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.set_bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<ControlDeviceResponse> controlDevice(IOTRequest<ControlDeviceRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ControlDeviceRequest controlDeviceRequest = (ControlDeviceRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewDeviceCommand = KasaHubUtils.newDeviceCommand(KasaHubCommand.HubDevice.ControlDevice.class);
            DeviceContext deviceContextT = IOTUtils.t(iOTRequest);
            KasaHubCommand.HubDevice.Context context = new KasaHubCommand.HubDevice.Context();
            kasaHubCommandNewDeviceCommand.device.control_device.context = context;
            context.deviceId = deviceContextT.getDeviceId();
            context.source = deviceContextT.getSource();
            kasaHubCommandNewDeviceCommand.device.control_device.request_data = controlDeviceRequest.getRequestData();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest.clone(new ControlDeviceRequest()).cloneUsingBuilder().withDeviceContext(deviceContextT.getParentDeviceContext()).build(), kasaHubCommandNewDeviceCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ControlDeviceResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, response != null ? response.device.control_device : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            j jVar = response.device.control_device.response_data;
            ControlDeviceResponse controlDeviceResponse = new ControlDeviceResponse();
            controlDeviceResponse.setResponseData(jVar);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, controlDeviceResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<DeleteAudioFileResponse> deleteAudioFile(IOTRequest<DeleteAudioFileRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewAudioCommand = KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.DeleteAudioFile.class);
            DeleteAudioFileRequest deleteAudioFileRequest = (DeleteAudioFileRequest) iOTRequest.getData();
            if (kasaHubCommandNewAudioCommand != null) {
                kasaHubCommandNewAudioCommand.audio.delete_audio_file.f72691id = deleteAudioFileRequest.getId();
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewAudioCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAudioFileResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.delete_audio_file : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAudioFileResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<DeleteDeviceResponse> deleteDevice(IOTRequest<DeleteDeviceRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewDeviceCommand = KasaHubUtils.newDeviceCommand(KasaHubCommand.HubDevice.DeleteDevice.class);
            kasaHubCommandNewDeviceCommand.device.delete_device.deviceId = ((DeleteDeviceRequest) iOTRequest.getData()).getDeviceId();
            kasaHubCommandNewDeviceCommand.device.delete_device.reset = ((DeleteDeviceRequest) iOTRequest.getData()).getReset();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewDeviceCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteDeviceResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.device.delete_device : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteDeviceResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetAudioConfigResponse> getAudioConfig(IOTRequest<GetAudioConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.GetConfig.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetAudioConfigResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetAudioConfigResponse getAudioConfigResponse = new GetAudioConfigResponse();
            getAudioConfigResponse.setEnable(response.audio.get_config.enable);
            getAudioConfigResponse.setVolume(response.audio.get_config.volume);
            getAudioConfigResponse.setId(response.audio.get_config.id_default);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAudioConfigResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetAudioFilesResponse> getAudioFiles(IOTRequest<GetAudioFilesRequest> iOTRequest) {
        KasaHubCommand.Audio.GetAudioFiles getAudioFiles;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.GetAudioFiles.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetAudioFilesResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.get_audio_files : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetAudioFilesResponse getAudioFilesResponse = new GetAudioFilesResponse();
            if (response != null && (getAudioFiles = response.audio.get_audio_files) != null) {
                getAudioFilesResponse.setMaxFiles(getAudioFiles.max_files);
                ArrayList arrayList = new ArrayList();
                List<KasaHubCommand.Audio.AudioFile> list = getAudioFiles.files;
                if (list != null) {
                    for (KasaHubCommand.Audio.AudioFile audioFile : list) {
                        AudioFile audioFile2 = new AudioFile();
                        audioFile2.setId(audioFile.f72690id);
                        audioFile2.setLength(audioFile.length);
                        audioFile2.setName(audioFile.name);
                        audioFile2.setType(audioFile.type);
                        audioFile2.setState(audioFile.state);
                        arrayList.add(audioFile2);
                    }
                }
                getAudioFilesResponse.setFiles(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAudioFilesResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetAudioStateResponse> getAudioState(IOTRequest<GetAudioStateRequest> iOTRequest) {
        KasaHubCommand.Audio.GetState getState;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.GetState.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetAudioStateResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.get_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetAudioStateResponse getAudioStateResponse = new GetAudioStateResponse();
            if (response != null && (getState = response.audio.get_state) != null) {
                getAudioStateResponse.setValue(Integer.valueOf("on".equalsIgnoreCase(getState.value) ? 1 : 0));
                getAudioStateResponse.setTimeLeft(getState.time_left);
                AudioFile audioFile = new AudioFile();
                audioFile.setId(getState.f72692id);
                audioFile.setType(getState.type);
                audioFile.setName(getState.name);
                audioFile.setLength(getState.length);
                audioFile.setRepeat(getState.repeat);
                audioFile.setInterval(getState.interval);
                audioFile.setVolume(getState.volume);
                getAudioStateResponse.setAudioFile(audioFile);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAudioStateResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        KasaHubCommand.Cloud cloud;
        KasaHubCommand.Cloud.GetInfo getInfo;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newCloudCommand(KasaHubCommand.Cloud.GetInfo.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            if (response != null && (cloud = response.cloud) != null && (getInfo = cloud.get_info) != null) {
                getCloudInfoResponse.setCertificationStatus(getInfo.illegal_type);
                getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fw_dl_page);
                getCloudInfoResponse.setFwNotifyType(getInfo.fw_notify_type);
                getCloudInfoResponse.setIsBinded(getInfo.binded);
                getCloudInfoResponse.setIsCloudConnectionActive(getInfo.cld_connection);
                getCloudInfoResponse.setServer(getInfo.default_svr);
                getCloudInfoResponse.setStopConnect(getInfo.stop_connect);
                getCloudInfoResponse.setTcspInfo(getInfo.tcsp_info);
                getCloudInfoResponse.setTcspStatus(getInfo.tcsp_status);
                getCloudInfoResponse.setUsername(getInfo.username);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_HUB;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        deviceContext.setDeviceState((HubDeviceState) getDeviceState(jVarS0));
        deviceContext.setIPAddress(Utils.W(jVarS0, Device.IP_ADDRESS));
        deviceContext.setDeviceCipher(getDeviceCipher(jVarS0));
        return deviceContext;
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeviceContext deviceContext = iOTRequest.getIotContext().getDeviceContext();
            GetDeviceListRequest getDeviceListRequest = (GetDeviceListRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewDeviceCommand = KasaHubUtils.newDeviceCommand(KasaHubCommand.HubDevice.GetSysInfo.class);
            kasaHubCommandNewDeviceCommand.device.get_sysinfo.verbose = Boolean.valueOf(Utils.O(getDeviceListRequest.getVerbose(), false));
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewDeviceCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDeviceListResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, response != null ? response.device.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            KasaHubCommand.HubDevice.GetSysInfo getSysInfo = response.device.get_sysinfo;
            ArrayList arrayList = new ArrayList();
            Iterator<KasaHubCommand.SysInfo.System> it = getSysInfo.system.iterator();
            while (it.hasNext()) {
                arrayList.add(this.helper.convertChild(deviceContext, it.next()));
            }
            GetDeviceListResponse getDeviceListResponse = new GetDeviceListResponse();
            getDeviceListResponse.setListing(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceListResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOT_HUB;
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetDiscoveryResultResponse> getDiscoveryResult(IOTRequest<GetDiscoveryResultRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeviceContext deviceContext = iOTRequest.getIotContext().getDeviceContext();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newDeviceCommand(KasaHubCommand.HubDevice.GetDiscoveryResult.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDiscoveryResultResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, response != null ? response.device.get_discovery_result : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            KasaHubCommand.HubDevice.GetDiscoveryResult getDiscoveryResult = response.device.get_discovery_result;
            ArrayList arrayList = new ArrayList();
            Iterator<KasaHubCommand.SysInfo.System> it = getDiscoveryResult.devices.iterator();
            while (it.hasNext()) {
                arrayList.add(this.helper.convertChild(deviceContext, it.next()));
            }
            GetDiscoveryResultResponse getDiscoveryResultResponse = new GetDiscoveryResultResponse();
            getDiscoveryResultResponse.setListing(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDiscoveryResultResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewLedCommand = KasaHubUtils.newLedCommand(KasaHubCommand.LED.GetStatus.class);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewLedCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLedResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, kasaHubCommandNewLedCommand != null ? response.led.get_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLedResponse getLedResponse = new GetLedResponse();
            getLedResponse.setEnable(Integer.valueOf(response.led.get_status.value.equalsIgnoreCase("on") ? 1 : 0));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLedResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetOnboardingStatusResponse> getOnboardingStatus(IOTRequest<GetOnboardingStatusRequest> iOTRequest) {
        KasaHubCommand.HubSystem.GetOnboardingStatus getOnboardingStatus;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newSystemCommand(KasaHubCommand.HubSystem.GetOnboardingStatus.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetOnboardingStatusResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.system.get_onboarding_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetOnboardingStatusResponse getOnboardingStatusResponse = new GetOnboardingStatusResponse();
            if (response != null && (getOnboardingStatus = response.system.get_onboarding_status) != null) {
                getOnboardingStatusResponse.setStatus(getOnboardingStatus.value);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getOnboardingStatusResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenConfigResponse> getSirenConfig(IOTRequest<GetSirenConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newSirenCommand(KasaHubCommand.HubSiren.GetConfig.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSirenConfigResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.hubSiren.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSirenConfigResponse getSirenConfigResponse = new GetSirenConfigResponse();
            getSirenConfigResponse.setEnable(response.hubSiren.get_config.enable);
            getSirenConfigResponse.setVolume(response.hubSiren.get_config.volume);
            getSirenConfigResponse.setDuration(response.hubSiren.get_config.duration);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSirenConfigResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenStateResponse> getSirenState(IOTRequest<GetSirenStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newSirenCommand(KasaHubCommand.HubSiren.GetState.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSirenStateResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.hubSiren.get_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSirenStateResponse getSirenStateResponse = new GetSirenStateResponse();
            getSirenStateResponse.setState(Integer.valueOf("on".equalsIgnoreCase(response.hubSiren.get_state.value) ? 1 : 0));
            getSirenStateResponse.setTimeLeft(response.hubSiren.get_state.time_left);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSirenStateResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        KasaHubCommand.HubDateTime hubDateTime;
        GetTime getTime;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newDateTimeCommand(GetTime.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            IOTResponse<GetTimeZoneResponse> timeZone = getTimeZone(iOTRequest.clone(new GetTimeZoneRequest()));
            IOTUtils.a(timeZone);
            GetTimeZoneResponse data = timeZone.getData();
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            if (response != null && (hubDateTime = response.dateTime) != null && (getTime = hubDateTime.get_time) != null) {
                DateTime dateTime = new DateTime(getTime.epoch_sec.longValue() * 1000);
                if (Utils.k0(data.getTimezoneId())) {
                    dateTime = dateTime.withZone(DateTimeZone.forID(data.getTimezoneId()));
                }
                getTimeResponse.setYear(Integer.valueOf(dateTime.getYear()));
                getTimeResponse.setMonth(Integer.valueOf(dateTime.getMonthOfYear()));
                getTimeResponse.setDay(Integer.valueOf(dateTime.getDayOfMonth()));
                getTimeResponse.setHour(Integer.valueOf(dateTime.getHourOfDay()));
                getTimeResponse.setMinutes(Integer.valueOf(dateTime.getMinuteOfHour()));
                getTimeResponse.setSeconds(Integer.valueOf(dateTime.getSecondOfMinute()));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        KasaHubCommand.HubDateTime hubDateTime;
        GetTimeZone getTimeZone;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newDateTimeCommand(GetTimeZone.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.get_time_zone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            if (response != null && (hubDateTime = response.dateTime) != null && (getTimeZone = hubDateTime.get_time_zone) != null && Utils.k0(getTimeZone.area)) {
                getTimeZoneResponse.setTimezoneId(getTimeZone.area);
                getTimeZoneResponse.setUtcOffset(TimeZone.getOffsetFromStandardId(getTimeZone.area));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<SetAudioConfigResponse> setAudioConfig(IOTRequest<SetAudioConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetAudioConfigRequest setAudioConfigRequest = (SetAudioConfigRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewAudioCommand = KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.SetConfig.class);
            if (setAudioConfigRequest.getEnable() != null) {
                kasaHubCommandNewAudioCommand.audio.set_config.enable = setAudioConfigRequest.getEnable();
            }
            if (setAudioConfigRequest.getVolume() != null) {
                kasaHubCommandNewAudioCommand.audio.set_config.volume = setAudioConfigRequest.getVolume();
            }
            if (setAudioConfigRequest.getId() != null) {
                kasaHubCommandNewAudioCommand.audio.set_config.id_default = setAudioConfigRequest.getId();
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewAudioCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetAudioConfigResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_config : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetAudioConfigResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<SetAudioStateResponse> setAudioState(IOTRequest<SetAudioStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewAudioCommand = KasaHubUtils.newAudioCommand(KasaHubCommand.Audio.SetState.class);
            SetAudioStateRequest setAudioStateRequest = (SetAudioStateRequest) iOTRequest.getData();
            if (kasaHubCommandNewAudioCommand != null) {
                if (setAudioStateRequest.getValue() == null || setAudioStateRequest.getValue().intValue() != 1) {
                    kasaHubCommandNewAudioCommand.audio.set_state.value = "off";
                } else {
                    kasaHubCommandNewAudioCommand.audio.set_state.value = "on";
                }
                if (setAudioStateRequest.getVolume() != null) {
                    kasaHubCommandNewAudioCommand.audio.set_state.volume = setAudioStateRequest.getVolume();
                }
                if (setAudioStateRequest.getRepeat() != null) {
                    kasaHubCommandNewAudioCommand.audio.set_state.repeat = setAudioStateRequest.getRepeat();
                }
                if (setAudioStateRequest.getInterval() != null) {
                    kasaHubCommandNewAudioCommand.audio.set_state.interval = setAudioStateRequest.getInterval();
                }
                if (!TextUtils.a(setAudioStateRequest.getId())) {
                    kasaHubCommandNewAudioCommand.audio.set_state.f72693id = setAudioStateRequest.getId();
                }
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewAudioCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetAudioStateResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetAudioStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewSystemCommand = KasaHubUtils.newSystemCommand(KasaHubCommand.HubSystem.SetAlias.class);
            kasaHubCommandNewSystemCommand.system.set_alias.value = ((SetDeviceAliasRequest) iOTRequest.getData()).getAlias();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSystemCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceAliasResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_alias : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewSystemCommand = KasaHubUtils.newSystemCommand(KasaHubCommand.HubSystem.SetDevLocation.class);
            SetDeviceLocationRequest setDeviceLocationRequest = (SetDeviceLocationRequest) iOTRequest.getData();
            kasaHubCommandNewSystemCommand.system.set_dev_location.latitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLatitude().doubleValue() * 1000000.0d) / 1000000.0d);
            kasaHubCommandNewSystemCommand.system.set_dev_location.longitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLongitude().doubleValue() * 1000000.0d) / 1000000.0d);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSystemCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceLocationResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_dev_location : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceLocationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewCloudCommand = KasaHubUtils.newCloudCommand(KasaHubCommand.Cloud.SetServerMod.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            kasaHubCommandNewCloudCommand.cloud.set_server_mod.mode = AppEnvironment.DIST;
            if (deviceServer.contains("devs-beta")) {
                kasaHubCommandNewCloudCommand.cloud.set_server_mod.mode = AppEnvironment.BETA;
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewCloudCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceServerResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.set_server_mod : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetLedRequest setLedRequest = (SetLedRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewLedCommand = KasaHubUtils.newLedCommand(KasaHubCommand.LED.SetStatus.class);
            if (kasaHubCommandNewLedCommand != null && setLedRequest.getEnable() != null && setLedRequest.getEnable().intValue() == 1) {
                kasaHubCommandNewLedCommand.led.set_status.value = "on";
            } else if (kasaHubCommandNewLedCommand != null) {
                kasaHubCommandNewLedCommand.led.set_status.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewLedCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLedResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.led.set_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLedResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<SetLocalPasswordResponse> setLocalPassword(IOTRequest<SetLocalPasswordRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewSystemCommand = KasaHubUtils.newSystemCommand(KasaHubCommand.HubSystem.SetChangeLocalPassword.class);
            SetLocalPasswordRequest setLocalPasswordRequest = (SetLocalPasswordRequest) iOTRequest.getData();
            if (setLocalPasswordRequest != null) {
                kasaHubCommandNewSystemCommand.system.set_change_local_password.c_opt = setLocalPasswordRequest.getCipherType();
                kasaHubCommandNewSystemCommand.system.set_change_local_password.passphrase = setLocalPasswordRequest.getSecuredPassword();
            }
            iOTRequest.getIotContext().getDeviceContext().setIsLocal(Boolean.FALSE);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSystemCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLocalPasswordResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_change_local_password : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLocalPasswordResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetOnboardingStatusResponse> setOnboardingStatus(IOTRequest<SetOnboardingStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewSystemCommand = KasaHubUtils.newSystemCommand(KasaHubCommand.HubSystem.SetOnboardingStatus.class);
            kasaHubCommandNewSystemCommand.system.set_onboarding_status.value = ((SetOnboardingStatusRequest) iOTRequest.getData()).getStatus();
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSystemCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetOnboardingStatusResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_onboarding_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetOnboardingStatusResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenConfigResponse> setSirenConfig(IOTRequest<SetSirenConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSirenConfigRequest setSirenConfigRequest = (SetSirenConfigRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewSirenCommand = KasaHubUtils.newSirenCommand(KasaHubCommand.HubSiren.SetConfig.class);
            if (setSirenConfigRequest.getEnable() != null) {
                kasaHubCommandNewSirenCommand.hubSiren.set_config.enable = setSirenConfigRequest.getEnable();
            }
            if (setSirenConfigRequest.getVolume() != null) {
                kasaHubCommandNewSirenCommand.hubSiren.set_config.volume = setSirenConfigRequest.getVolume();
            }
            if (setSirenConfigRequest.getDuration() != null) {
                kasaHubCommandNewSirenCommand.hubSiren.set_config.duration = setSirenConfigRequest.getDuration();
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSirenCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSirenConfigResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.hubSiren.set_config : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSirenConfigResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateResponse> setSirenState(IOTRequest<SetSirenStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSirenStateRequest setSirenStateRequest = (SetSirenStateRequest) iOTRequest.getData();
            KasaHubCommand kasaHubCommandNewSirenCommand = KasaHubUtils.newSirenCommand(KasaHubCommand.HubSiren.SetState.class);
            if (kasaHubCommandNewSirenCommand != null && setSirenStateRequest.getState() != null && setSirenStateRequest.getState().intValue() == 1) {
                kasaHubCommandNewSirenCommand.hubSiren.set_state.value = "on";
            } else if (kasaHubCommandNewSirenCommand != null) {
                kasaHubCommandNewSirenCommand.hubSiren.set_state.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewSirenCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSirenStateResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.hubSiren.set_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSirenStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            IOTUtils.b(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            KasaHubCommand kasaHubCommandNewDateTimeCommand = KasaHubUtils.newDateTimeCommand(SetTimeZone.class);
            String timezoneId = ((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId();
            kasaHubCommandNewDateTimeCommand.dateTime.set_time_zone.area = ((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId();
            kasaHubCommandNewDateTimeCommand.dateTime.set_time_zone.timezone = TimeZone.getOffsetFromStandardId(timezoneId);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewDateTimeCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.set_time_zone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.hub.AbstractHub, com.tplinkra.iot.devices.hub.Hub
    public IOTResponse<StartDiscoveryResponse> startDiscovery(IOTRequest<StartDiscoveryRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            KasaHubCommand kasaHubCommandNewDeviceCommand = KasaHubUtils.newDeviceCommand(KasaHubCommand.HubDevice.SetDiscoveryMode.class);
            if (((StartDiscoveryRequest) iOTRequest.getData()).getOnboardingMethod() != null) {
                kasaHubCommandNewDeviceCommand.device.set_discovery_mode.method = ((StartDiscoveryRequest) iOTRequest.getData()).getOnboardingMethod().getValue();
            }
            if (((StartDiscoveryRequest) iOTRequest.getData()).getTimeout() != null) {
                kasaHubCommandNewDeviceCommand.device.set_discovery_mode.timeout = ((StartDiscoveryRequest) iOTRequest.getData()).getTimeout();
            }
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, kasaHubCommandNewDeviceCommand).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StartDiscoveryResponse> iOTResponseCheckError = KasaHubUtils.checkError(tPDeviceResponseSend, response != null ? response.device.set_discovery_mode : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new StartDiscoveryResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return new KasaHubFirmwareUpgradeAgent(iOTRequest).send();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(iOTRequest, KasaHubUtils.newSysInfoCommand(KasaHubCommand.SysInfo.GetSysInfo.class)).send();
            KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDeviceContextResponse> iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponseSend, response != null ? response.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            DeviceContext deviceContextConvertParent = this.helper.convertParent(response.sysInfo.get_sysinfo.system);
            ((DeviceContextImpl) deviceContextConvertParent).setIsParent(Boolean.TRUE);
            GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
            getDeviceContextResponse.setDeviceContext(deviceContextConvertParent);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceContextResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
