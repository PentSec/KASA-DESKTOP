package com.tplinkra.iot.device;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.device.impl.AssociateAccountWithFFSSessionRequest;
import com.tplinkra.iot.device.impl.AssociateAccountWithFFSSessionResponse;
import com.tplinkra.iot.device.impl.BindDeviceRequest;
import com.tplinkra.iot.device.impl.BindDeviceResponse;
import com.tplinkra.iot.device.impl.CheckFFSBindStatusRequest;
import com.tplinkra.iot.device.impl.CheckFFSBindStatusResponse;
import com.tplinkra.iot.device.impl.CollectDeviceLogsRequest;
import com.tplinkra.iot.device.impl.CollectDeviceLogsResponse;
import com.tplinkra.iot.device.impl.CompleteFFSSessionRequest;
import com.tplinkra.iot.device.impl.CompleteFFSSessionResponse;
import com.tplinkra.iot.device.impl.CreateAccountDeviceRequest;
import com.tplinkra.iot.device.impl.CreateAccountDeviceResponse;
import com.tplinkra.iot.device.impl.CreateCameraRegistryRequest;
import com.tplinkra.iot.device.impl.CreateCameraRegistryResponse;
import com.tplinkra.iot.device.impl.CreateDeviceRequest;
import com.tplinkra.iot.device.impl.CreateDeviceResponse;
import com.tplinkra.iot.device.impl.CreateFFSSessionRequest;
import com.tplinkra.iot.device.impl.CreateFFSSessionResponse;
import com.tplinkra.iot.device.impl.CreateHelloIotCloudConfigRequest;
import com.tplinkra.iot.device.impl.CreateHelloIotCloudConfigResponse;
import com.tplinkra.iot.device.impl.DeleteAccountDeviceRequest;
import com.tplinkra.iot.device.impl.DeleteAccountDeviceResponse;
import com.tplinkra.iot.device.impl.DeleteCameraRegistryRequest;
import com.tplinkra.iot.device.impl.DeleteCameraRegistryResponse;
import com.tplinkra.iot.device.impl.DeleteDeviceRequest;
import com.tplinkra.iot.device.impl.DeleteDeviceResponse;
import com.tplinkra.iot.device.impl.DeleteFFSSessionRequest;
import com.tplinkra.iot.device.impl.DeleteFFSSessionResponse;
import com.tplinkra.iot.device.impl.DeleteHelloIotCloudConfigRequest;
import com.tplinkra.iot.device.impl.DeleteHelloIotCloudConfigResponse;
import com.tplinkra.iot.device.impl.GetDeviceFirstBindDateRequest;
import com.tplinkra.iot.device.impl.GetDeviceFirstBindDateResponse;
import com.tplinkra.iot.device.impl.GetDeviceInfoRequest;
import com.tplinkra.iot.device.impl.GetDeviceInfoResponse;
import com.tplinkra.iot.device.impl.GetDeviceLogsUrlRequest;
import com.tplinkra.iot.device.impl.GetDeviceLogsUrlResponse;
import com.tplinkra.iot.device.impl.GetDeviceRegionRequest;
import com.tplinkra.iot.device.impl.GetDeviceRegionResponse;
import com.tplinkra.iot.device.impl.HelloIotCloudRequest;
import com.tplinkra.iot.device.impl.HelloIotCloudResponse;
import com.tplinkra.iot.device.impl.ListAccountDeviceRequest;
import com.tplinkra.iot.device.impl.ListAccountDeviceResponse;
import com.tplinkra.iot.device.impl.ListCameraRegistriesRequest;
import com.tplinkra.iot.device.impl.ListCameraRegistriesResponse;
import com.tplinkra.iot.device.impl.ListChildDevicesRequest;
import com.tplinkra.iot.device.impl.ListChildDevicesResponse;
import com.tplinkra.iot.device.impl.ListDevicesRequest;
import com.tplinkra.iot.device.impl.ListDevicesResponse;
import com.tplinkra.iot.device.impl.ListFFSSessionsRequest;
import com.tplinkra.iot.device.impl.ListFFSSessionsResponse;
import com.tplinkra.iot.device.impl.ListHelloIotCloudConfigRequest;
import com.tplinkra.iot.device.impl.ListHelloIotCloudConfigResponse;
import com.tplinkra.iot.device.impl.RefreshDeviceTokenRequest;
import com.tplinkra.iot.device.impl.RefreshDeviceTokenResponse;
import com.tplinkra.iot.device.impl.RegisterAppleHomekitTokenRequest;
import com.tplinkra.iot.device.impl.RegisterAppleHomekitTokenResponse;
import com.tplinkra.iot.device.impl.ResetDeviceRequest;
import com.tplinkra.iot.device.impl.ResetDeviceResponse;
import com.tplinkra.iot.device.impl.RetrieveAccountDeviceRequest;
import com.tplinkra.iot.device.impl.RetrieveAccountDeviceResponse;
import com.tplinkra.iot.device.impl.RetrieveAppleHomekitTokenRequest;
import com.tplinkra.iot.device.impl.RetrieveAppleHomekitTokenResponse;
import com.tplinkra.iot.device.impl.RetrieveCameraRegistryRequest;
import com.tplinkra.iot.device.impl.RetrieveCameraRegistryResponse;
import com.tplinkra.iot.device.impl.RetrieveDeviceRequest;
import com.tplinkra.iot.device.impl.RetrieveDeviceResponse;
import com.tplinkra.iot.device.impl.RetrieveFFSSessionRequest;
import com.tplinkra.iot.device.impl.RetrieveFFSSessionResponse;
import com.tplinkra.iot.device.impl.RetrieveHelloIotCloudConfigRequest;
import com.tplinkra.iot.device.impl.RetrieveHelloIotCloudConfigResponse;
import com.tplinkra.iot.device.impl.UnBindDeviceRequest;
import com.tplinkra.iot.device.impl.UnBindDeviceResponse;
import com.tplinkra.iot.device.impl.UpdateAccountDeviceRequest;
import com.tplinkra.iot.device.impl.UpdateAccountDeviceResponse;
import com.tplinkra.iot.device.impl.UpdateCameraRegistryRequest;
import com.tplinkra.iot.device.impl.UpdateCameraRegistryResponse;
import com.tplinkra.iot.device.impl.UpdateCloudStatusRequest;
import com.tplinkra.iot.device.impl.UpdateCloudStatusResponse;
import com.tplinkra.iot.device.impl.UpdateDeviceAliasRequest;
import com.tplinkra.iot.device.impl.UpdateDeviceAliasResponse;
import com.tplinkra.iot.device.impl.UpdateDeviceRegionRequest;
import com.tplinkra.iot.device.impl.UpdateDeviceRegionResponse;
import com.tplinkra.iot.device.impl.UpdateDeviceRequest;
import com.tplinkra.iot.device.impl.UpdateDeviceResponse;
import com.tplinkra.iot.device.impl.UpdateFFSSessionRequest;
import com.tplinkra.iot.device.impl.UpdateFFSSessionResponse;
import com.tplinkra.iot.device.impl.UpdateHelloIotCloudConfigRequest;
import com.tplinkra.iot.device.impl.UpdateHelloIotCloudConfigResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface Device {
    IOTResponse<AssociateAccountWithFFSSessionResponse> associateAccountWithFFSSession(IOTRequest<AssociateAccountWithFFSSessionRequest> iOTRequest);

    IOTResponse<BindDeviceResponse> bindDevice(IOTRequest<BindDeviceRequest> iOTRequest);

    IOTResponse<CheckFFSBindStatusResponse> checkFFSBindStatus(IOTRequest<CheckFFSBindStatusRequest> iOTRequest);

    IOTResponse<CollectDeviceLogsResponse> collectDeviceLogs(IOTRequest<CollectDeviceLogsRequest> iOTRequest);

    IOTResponse<CompleteFFSSessionResponse> completeFFSSession(IOTRequest<CompleteFFSSessionRequest> iOTRequest);

    IOTResponse<CreateAccountDeviceResponse> createAccountDevice(IOTRequest<CreateAccountDeviceRequest> iOTRequest);

    IOTResponse<CreateCameraRegistryResponse> createCameraRegistry(IOTRequest<CreateCameraRegistryRequest> iOTRequest);

    IOTResponse<CreateDeviceResponse> createDevice(IOTRequest<CreateDeviceRequest> iOTRequest);

    IOTResponse<CreateFFSSessionResponse> createFFSSession(IOTRequest<CreateFFSSessionRequest> iOTRequest);

    IOTResponse<CreateHelloIotCloudConfigResponse> createHelloIotCloudConfig(IOTRequest<CreateHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<DeleteAccountDeviceResponse> deleteAccountDevice(IOTRequest<DeleteAccountDeviceRequest> iOTRequest);

    IOTResponse<DeleteCameraRegistryResponse> deleteCameraRegistry(IOTRequest<DeleteCameraRegistryRequest> iOTRequest);

    IOTResponse<DeleteDeviceResponse> deleteDevice(IOTRequest<DeleteDeviceRequest> iOTRequest);

    IOTResponse<DeleteFFSSessionResponse> deleteFFSSession(IOTRequest<DeleteFFSSessionRequest> iOTRequest);

    IOTResponse<DeleteHelloIotCloudConfigResponse> deleteHelloIotCloudConfig(IOTRequest<DeleteHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<GetDeviceFirstBindDateResponse> getDeviceFirstBindDate(IOTRequest<GetDeviceFirstBindDateRequest> iOTRequest);

    IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest);

    IOTResponse<GetDeviceLogsUrlResponse> getDeviceLogsUrl(IOTRequest<GetDeviceLogsUrlRequest> iOTRequest);

    IOTResponse<GetDeviceRegionResponse> getDeviceRegion(IOTRequest<GetDeviceRegionRequest> iOTRequest);

    IOTResponse<HelloIotCloudResponse> helloIotCloud(IOTRequest<HelloIotCloudRequest> iOTRequest);

    IOTResponse<ListAccountDeviceResponse> listAccountDevices(IOTRequest<ListAccountDeviceRequest> iOTRequest);

    IOTResponse<ListCameraRegistriesResponse> listCameraRegistries(IOTRequest<ListCameraRegistriesRequest> iOTRequest);

    IOTResponse<ListChildDevicesResponse> listChildDevices(IOTRequest<ListChildDevicesRequest> iOTRequest);

    IOTResponse<ListDevicesResponse> listDevices(IOTRequest<ListDevicesRequest> iOTRequest);

    IOTResponse<ListFFSSessionsResponse> listFFSSessions(IOTRequest<ListFFSSessionsRequest> iOTRequest);

    IOTResponse<ListHelloIotCloudConfigResponse> listHelloIotCloudConfig(IOTRequest<ListHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<RefreshDeviceTokenResponse> refreshDeviceToken(IOTRequest<RefreshDeviceTokenRequest> iOTRequest);

    IOTResponse<RegisterAppleHomekitTokenResponse> registerAppleHomekitToken(IOTRequest<RegisterAppleHomekitTokenRequest> iOTRequest);

    IOTResponse<ResetDeviceResponse> resetDevice(IOTRequest<ResetDeviceRequest> iOTRequest);

    IOTResponse<RetrieveAccountDeviceResponse> retrieveAccountDevice(IOTRequest<RetrieveAccountDeviceRequest> iOTRequest);

    IOTResponse<RetrieveAppleHomekitTokenResponse> retrieveAppleHomekitToken(IOTRequest<RetrieveAppleHomekitTokenRequest> iOTRequest);

    IOTResponse<RetrieveCameraRegistryResponse> retrieveCameraRegistry(IOTRequest<RetrieveCameraRegistryRequest> iOTRequest);

    IOTResponse<RetrieveDeviceResponse> retrieveDevice(IOTRequest<RetrieveDeviceRequest> iOTRequest);

    IOTResponse<RetrieveFFSSessionResponse> retrieveFFSSession(IOTRequest<RetrieveFFSSessionRequest> iOTRequest);

    IOTResponse<RetrieveHelloIotCloudConfigResponse> retrieveHelloIotCloudConfig(IOTRequest<RetrieveHelloIotCloudConfigRequest> iOTRequest);

    IOTResponse<UnBindDeviceResponse> unBindDevice(IOTRequest<UnBindDeviceRequest> iOTRequest);

    IOTResponse<UpdateAccountDeviceResponse> updateAccountDevice(IOTRequest<UpdateAccountDeviceRequest> iOTRequest);

    IOTResponse<UpdateCameraRegistryResponse> updateCameraRegistry(IOTRequest<UpdateCameraRegistryRequest> iOTRequest);

    IOTResponse<UpdateCloudStatusResponse> updateCloudStatus(IOTRequest<UpdateCloudStatusRequest> iOTRequest);

    IOTResponse<UpdateDeviceResponse> updateDevice(IOTRequest<UpdateDeviceRequest> iOTRequest);

    IOTResponse<UpdateDeviceAliasResponse> updateDeviceAlias(IOTRequest<UpdateDeviceAliasRequest> iOTRequest);

    IOTResponse<UpdateDeviceRegionResponse> updateDeviceRegion(IOTRequest<UpdateDeviceRegionRequest> iOTRequest);

    IOTResponse<UpdateFFSSessionResponse> updateFFSSession(IOTRequest<UpdateFFSSessionRequest> iOTRequest);

    IOTResponse<UpdateHelloIotCloudConfigResponse> updateHelloIotCloudConfig(IOTRequest<UpdateHelloIotCloudConfigRequest> iOTRequest);
}
