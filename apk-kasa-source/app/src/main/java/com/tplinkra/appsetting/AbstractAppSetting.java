package com.tplinkra.appsetting;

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
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractAppSetting extends ComplianceService implements AppSetting {
    public static final String MODULE = "app-setting";
    public static final String createAppSetting = "createAppSetting";
    public static final String deleteAppSetting = "deleteAppSetting";
    public static final String listAppSettings = "listAppSettings";
    public static final String retrieveAppSetting = "retrieveAppSetting";
    public static final String updateAppSetting = "updateAppSetting";

    public AbstractAppSetting(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new AppSettingRequestFactory());
    }

    public IOTResponse<CreateAppSettingResponse> createAppSetting(IOTRequest<CreateAppSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAppSettingResponse> deleteAppSetting(IOTRequest<DeleteAppSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListAppSettingsResponse> listAppSettings(IOTRequest<ListAppSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveAppSettingResponse> retrieveAppSetting(IOTRequest<RetrieveAppSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAppSettingResponse> updateAppSetting(IOTRequest<UpdateAppSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "retrieveAppSetting":
                return retrieveAppSetting(iOTRequest);
            case "listAppSettings":
                return listAppSettings(iOTRequest);
            case "createAppSetting":
                return createAppSetting(iOTRequest);
            case "deleteAppSetting":
                return deleteAppSetting(iOTRequest);
            case "updateAppSetting":
                return updateAppSetting(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
