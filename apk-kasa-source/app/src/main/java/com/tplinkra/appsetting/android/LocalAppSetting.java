package com.tplinkra.appsetting.android;

import com.tplinkra.appsetting.AbstractAppSetting;
import com.tplinkra.appsetting.impl.CreateAppSettingRequest;
import com.tplinkra.appsetting.impl.CreateAppSettingResponse;
import com.tplinkra.appsetting.impl.DeleteAppSettingRequest;
import com.tplinkra.appsetting.impl.DeleteAppSettingResponse;
import com.tplinkra.appsetting.impl.ListAppSettingsRequest;
import com.tplinkra.appsetting.impl.ListAppSettingsResponse;
import com.tplinkra.appsetting.impl.RetrieveAppSettingRequest;
import com.tplinkra.appsetting.impl.RetrieveAppSettingResponse;
import com.tplinkra.appsetting.impl.UpdateAppSettingRequest;
import com.tplinkra.appsetting.impl.UpdateAppSettingResponse;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;

/* JADX INFO: loaded from: classes4.dex */
public class LocalAppSetting extends AbstractAppSetting {
    private CloudClient appSettingClient;

    public LocalAppSetting(MessageBroker messageBroker) {
        super(messageBroker);
        this.appSettingClient = ClientFactory.getAppSettingClient();
    }

    private void checkError(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            throw new GeneralException("Iot response is null");
        }
        if (iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
            if (iOTResponse.getErrorCode() != null) {
                throw new IOTRuntimeException(iOTResponse.getErrorCode(), iOTResponse.getMsg());
            }
            if (iOTResponse.getException() == null) {
                throw new GeneralException("Internal Server Error");
            }
            throw new GeneralException(iOTResponse.getException());
        }
    }

    @Override // com.tplinkra.appsetting.AbstractAppSetting
    public IOTResponse<CreateAppSettingResponse> createAppSetting(IOTRequest<CreateAppSettingRequest> iOTRequest) {
        try {
            CreateAppSettingRequest createAppSettingRequest = (CreateAppSettingRequest) iOTRequest.getData();
            IOTUtils.b(createAppSettingRequest, "data");
            AppSetting appSetting = createAppSettingRequest.getAppSetting();
            IOTUtils.b(appSetting, "appSetting");
            IOTUtils.b(appSetting.getSettings(), "appSetting.settings");
            IOTResponse iOTResponseInvoke = this.appSettingClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (CreateAppSettingResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.appsetting.AbstractAppSetting
    public IOTResponse<DeleteAppSettingResponse> deleteAppSetting(IOTRequest<DeleteAppSettingRequest> iOTRequest) {
        try {
            DeleteAppSettingRequest deleteAppSettingRequest = (DeleteAppSettingRequest) iOTRequest.getData();
            IOTUtils.b(deleteAppSettingRequest, "appSetting");
            IOTUtils.b(deleteAppSettingRequest.getKey(), "appSetting.key");
            IOTResponse iOTResponseInvoke = this.appSettingClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteAppSettingResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.appsetting.AbstractAppSetting
    public IOTResponse<ListAppSettingsResponse> listAppSettings(IOTRequest<ListAppSettingsRequest> iOTRequest) {
        try {
            IOTUtils.b((ListAppSettingsRequest) iOTRequest.getData(), "data");
            IOTResponse iOTResponseInvoke = this.appSettingClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListAppSettingsResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.appsetting.AbstractAppSetting
    public IOTResponse<RetrieveAppSettingResponse> retrieveAppSetting(IOTRequest<RetrieveAppSettingRequest> iOTRequest) {
        try {
            RetrieveAppSettingRequest retrieveAppSettingRequest = (RetrieveAppSettingRequest) iOTRequest.getData();
            IOTUtils.b(retrieveAppSettingRequest, "data");
            IOTUtils.b(retrieveAppSettingRequest.getKey(), "appSetting.key");
            IOTResponse iOTResponseInvoke = this.appSettingClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrieveAppSettingResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.appsetting.AbstractAppSetting
    public IOTResponse<UpdateAppSettingResponse> updateAppSetting(IOTRequest<UpdateAppSettingRequest> iOTRequest) {
        try {
            UpdateAppSettingRequest updateAppSettingRequest = (UpdateAppSettingRequest) iOTRequest.getData();
            IOTUtils.b(updateAppSettingRequest, "data");
            AppSetting appSetting = updateAppSettingRequest.getAppSetting();
            IOTUtils.b(appSetting, "appSetting");
            IOTUtils.b(appSetting.getKey(), "appSetting.key");
            IOTUtils.b(appSetting.getSettings(), "appSetting.settings");
            IOTResponse iOTResponseInvoke = this.appSettingClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (UpdateAppSettingResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
