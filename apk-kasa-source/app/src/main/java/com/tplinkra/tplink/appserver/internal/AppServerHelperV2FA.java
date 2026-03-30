package com.tplinkra.tplink.appserver.internal;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlRequest;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlResponse;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.TokenExpiryHandler;
import com.tplinkra.tplink.appserver.impl.GetAccountInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetAccountInfoResponse;
import com.tplinkra.tplink.appserver.impl.GetDeviceInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceInfoResponse;
import com.tplinkra.tplink.appserver.impl.GetDeviceListRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceListResponse;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import com.tplinkra.tplink.appserver.impl.LoginRequest;
import com.tplinkra.tplink.appserver.impl.LoginResponse;
import com.tplinkra.tplink.appserver.impl.LogoutRequest;
import com.tplinkra.tplink.appserver.impl.LogoutResponse;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;
import com.tplinkra.tplink.appserver.impl.SetAliasRequest;
import com.tplinkra.tplink.appserver.impl.SetAliasResponse;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceRequest;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceResponse;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClient;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClientV2FA;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClientV2FAV2;
import java.util.ArrayList;
import java.util.Iterator;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerHelperV2FA extends AppServerHelper {
    public AppServerHelperV2FA(TPLINKAppServer tPLINKAppServer, AppServerParams appServerParams, TokenExpiryHandler tokenExpiryHandler) {
        super(tPLINKAppServer, appServerParams, tokenExpiryHandler);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) throws Exception {
        GetAccountInfoRequest getAccountInfoRequest = (GetAccountInfoRequest) iOTRequest.getData();
        GetAccountInfoReq getAccountInfoReq = new GetAccountInfoReq();
        String email = getAccountInfoRequest.getEmail();
        if (Utils.h0(email)) {
            email = IOTUtils.w(iOTRequest);
        }
        getAccountInfoReq.setCloudUserName(email);
        GetAccountInfoRes getAccountInfoRes = (GetAccountInfoRes) new AppServerHttpClientV2FA.BuilderV2FA().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/account/" + getAccountInfoRequest.getMethod()).request(getAccountInfoReq).responseClz(GetAccountInfoRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetAccountInfoResponse getAccountInfoResponse = new GetAccountInfoResponse();
        getAccountInfoResponse.setNickname(getAccountInfoRes.getNickname());
        getAccountInfoResponse.setRegTime(getAccountInfoRes.getRegTime());
        getAccountInfoResponse.setEmail(getAccountInfoRes.getEmail());
        getAccountInfoResponse.setPhone(getAccountInfoRes.getPhone());
        getAccountInfoResponse.setUsername(getAccountInfoRes.getUsername());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAccountInfoResponse);
    }

    public IOTResponse<GetAccountStatusAndUrlResponse> getAccountStatusAndUrl(IOTRequest<GetAccountStatusAndUrlRequest> iOTRequest) throws Exception {
        GetAccountStatusAndUrlRequest getAccountStatusAndUrlRequest = (GetAccountStatusAndUrlRequest) iOTRequest.getData();
        GetAccountStatusAndUrlReq getAccountStatusAndUrlReq = new GetAccountStatusAndUrlReq();
        getAccountStatusAndUrlReq.setAppType(getAccountStatusAndUrlRequest.getAppType());
        getAccountStatusAndUrlReq.setCloudUserName(getAccountStatusAndUrlRequest.getCloudUserName());
        getAccountStatusAndUrlReq.setRegionCode(getAccountStatusAndUrlRequest.getRegionCode());
        GetAccountStatusAndUrlRes getAccountStatusAndUrlRes = (GetAccountStatusAndUrlRes) new AppServerHttpClientV2FA.BuilderV2FA().appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/account/" + getAccountStatusAndUrlRequest.getMethod()).request(getAccountStatusAndUrlReq).responseClz(GetAccountStatusAndUrlRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetAccountStatusAndUrlResponse getAccountStatusAndUrlResponse = new GetAccountStatusAndUrlResponse();
        getAccountStatusAndUrlResponse.setStatus(getAccountStatusAndUrlRes.getStatus());
        getAccountStatusAndUrlResponse.setAppServerUrl(getAccountStatusAndUrlRes.getAppServerUrl());
        getAccountStatusAndUrlResponse.setDeletePending(getAccountStatusAndUrlRes.getDeletePending());
        getAccountStatusAndUrlResponse.setLockedMinutes(getAccountStatusAndUrlRes.getLockedMinutes());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAccountStatusAndUrlResponse);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest) throws Exception {
        GetDeviceInfoRequest getDeviceInfoRequest = (GetDeviceInfoRequest) iOTRequest.getData();
        GetDeviceInfoReq getDeviceInfoReq = new GetDeviceInfoReq();
        getDeviceInfoReq.setDeviceId(getDeviceInfoRequest.getDeviceId());
        GetDeviceInfoRes getDeviceInfoRes = (GetDeviceInfoRes) new AppServerHttpClientV2FA.BuilderV2FA().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/common/" + getDeviceInfoRequest.getMethod()).request(getDeviceInfoReq).responseClz(GetDeviceInfoRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetDeviceInfoResponse getDeviceInfoResponse = new GetDeviceInfoResponse();
        DeviceContextImpl deviceContextImplConvert = convert(getDeviceInfoRes);
        if (Utils.O(deviceContextImplConvert.isSameRegion(), true)) {
            getDeviceInfoResponse.setDevice(deviceContextImplConvert);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceInfoResponse);
        }
        getDeviceInfoRequest.setAppServerUrl(deviceContextImplConvert.getAppServerUrl());
        return getDeviceInfo(iOTRequest.clone(getDeviceInfoRequest));
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) throws Exception {
        GetDeviceListRequest getDeviceListRequest = (GetDeviceListRequest) iOTRequest.getData();
        GetDeviceListReq getDeviceListReq = new GetDeviceListReq();
        getDeviceListReq.setProtocol(getDeviceListRequest.getProtocol());
        getDeviceListReq.setDeviceType(getDeviceListRequest.getDeviceType());
        GetDeviceListRes getDeviceListRes = (GetDeviceListRes) new AppServerHttpClientV2FA.BuilderV2FA().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/common/" + getDeviceListRequest.getMethod()).request(getDeviceListReq).responseClz(GetDeviceListRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetDeviceListResponse getDeviceListResponse = new GetDeviceListResponse();
        ArrayList arrayList = new ArrayList();
        Iterator<C$Device> it = getDeviceListRes.getDeviceList().iterator();
        while (it.hasNext()) {
            try {
                DeviceContextImpl deviceContextImplConvert = convert(it.next());
                if (!Utils.O(deviceContextImplConvert.isSameRegion(), false)) {
                    GetDeviceInfoRequest getDeviceInfoRequest = new GetDeviceInfoRequest();
                    getDeviceInfoRequest.setDeviceId(deviceContextImplConvert.getDeviceId());
                    getDeviceInfoRequest.setAppServerUrl(deviceContextImplConvert.getAppServerUrl());
                    IOTResponse<GetDeviceInfoResponse> deviceInfo = getDeviceInfo(iOTRequest.cloneUsingBuilder().withRequest(getDeviceInfoRequest).withTimeout(IOTUtils.G(iOTRequest)).build());
                    if (deviceInfo.getStatus() == IOTResponseStatus.SUCCESS) {
                        deviceContextImplConvert = deviceInfo.getData().getDevice();
                    }
                }
                arrayList.add(deviceContextImplConvert);
            } catch (Exception e11) {
                a.e(e11.getMessage());
            }
        }
        getDeviceListResponse.setListing(arrayList);
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceListResponse);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<GetIntlFwListResponse> getIntlFwList(IOTRequest<GetIntlFwListRequest> iOTRequest) throws Exception {
        GetIntlFwListRequest getIntlFwListRequest = (GetIntlFwListRequest) iOTRequest.getData();
        GetIntlFwListReq getIntlFwListReq = new GetIntlFwListReq();
        getIntlFwListReq.setDeviceId(getIntlFwListRequest.getDeviceId());
        getIntlFwListReq.setFwId(getIntlFwListRequest.getFirmwareId());
        getIntlFwListReq.setHwId(getIntlFwListRequest.getHardwareId());
        getIntlFwListReq.setOemId(getIntlFwListRequest.getOemId());
        getIntlFwListReq.setDevFwCurrentVer(getIntlFwListRequest.getCurrentFirmwareVersion());
        getIntlFwListReq.setLocale(getIntlFwListRequest.getLocale());
        GetIntlFwListRes getIntlFwListRes = (GetIntlFwListRes) new AppServerHttpClientV2FA.BuilderV2FA().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/common/" + getIntlFwListRequest.getMethod()).request(getIntlFwListReq).responseClz(GetIntlFwListRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetIntlFwListResponse getIntlFwListResponse = new GetIntlFwListResponse();
        ArrayList arrayList = new ArrayList();
        getIntlFwListResponse.setListing(arrayList);
        Iterator<C$Firmware> it = getIntlFwListRes.getFwList().iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next()));
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getIntlFwListResponse);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) throws Exception {
        LoginRequest loginRequest = (LoginRequest) iOTRequest.getData();
        boolean zH0 = Utils.h0(loginRequest.getPassword());
        LoginReq loginReq = new LoginReq();
        loginReq.setCloudUserName(loginRequest.getEmail());
        loginReq.setCloudPassword(loginRequest.getPassword());
        loginReq.setAppType(loginRequest.getAppType());
        loginReq.setTerminalUUID(loginRequest.getTerminalId());
        loginReq.setPlatform(loginRequest.getPlatform());
        loginReq.setAppVersion(loginRequest.getAppVersion());
        loginReq.setRefreshTokenNeeded(loginRequest.getRefreshTokenNeeded());
        loginReq.setTerminalName(loginRequest.getTerminalName());
        loginReq.setTerminalMeta(loginRequest.getTerminalMeta());
        AppServerHttpClient.Builder builder = new AppServerHttpClientV2FAV2.BuilderV2FAV2().appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/account/" + loginRequest.getMethod()).request(loginReq).responseClz(LoginRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler);
        if (zH0) {
            builder.token(IOTUtils.h(iOTRequest));
        }
        AppServerRes appServerResPost = builder.timeout(IOTUtils.G(iOTRequest)).build().post();
        LoginRes loginRes = (LoginRes) appServerResPost.getResult();
        LoginResponse loginResponse = new LoginResponse();
        if (!zH0) {
            loginResponse.setErrorCode(loginRes.getErrorCode());
            loginResponse.setToken(loginRes.getToken());
            loginResponse.setEmail(loginRes.getEmail());
            loginResponse.setUsername(loginRes.getUsername());
            loginResponse.setPhone(loginRes.getPhone());
            loginResponse.setNickname(loginRes.getNickname());
            loginResponse.setRegTime(loginRes.getRegTime());
            loginResponse.setRefreshToken(loginRes.getRefreshToken());
            loginResponse.setFailedAttempts(loginRes.getFailedAttempts());
            loginResponse.setRemainAttempts(loginRes.getRemainAttempts());
            loginResponse.setLockedMinutes(loginRes.getLockedMinutes());
            loginResponse.setAppServerUrl(loginRes.getAppServerUrl());
            loginResponse.setMFAProcessId(loginRes.getMFAProcessId());
            loginResponse.setSupportedMFATypes(loginRes.getSupportedMFATypes());
            loginResponse.setAccountId(loginRes.getAccountId());
            loginResponse.setRegionCode(loginRes.getRegionCode());
        }
        return appServerResPost.getErrorCode().intValue() != 0 ? iOTRequest.clone(IOTResponseStatus.FAILED, loginResponse) : iOTRequest.clone(IOTResponseStatus.SUCCESS, loginResponse);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) throws Exception {
        LogoutRequest logoutRequest = (LogoutRequest) iOTRequest.getData();
        LogoutReq logoutReq = new LogoutReq();
        logoutReq.setCloudUserName(logoutRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new LogoutResponse());
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<PassthroughResponse> passthrough(IOTRequest<PassthroughRequest> iOTRequest) throws Exception {
        PassthroughRequest passthroughRequest = (PassthroughRequest) iOTRequest.getData();
        PassthroughReq passthroughReq = new PassthroughReq();
        passthroughReq.setDeviceId(passthroughRequest.getDeviceId());
        passthroughReq.setRequestData(passthroughRequest.getRequestData());
        PassthroughRes passthroughRes = (PassthroughRes) new AppServerHttpClientV2FA.BuilderV2FA().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v2/common/" + passthroughRequest.getMethod()).request(passthroughReq).responseClz(PassthroughRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        PassthroughResponse passthroughResponse = new PassthroughResponse();
        if (passthroughRes != null) {
            passthroughResponse.setResponseData(passthroughRes.getResponseData());
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, passthroughResponse);
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<SetAliasResponse> setAlias(IOTRequest<SetAliasRequest> iOTRequest) throws Exception {
        SetAliasRequest setAliasRequest = (SetAliasRequest) iOTRequest.getData();
        SetAliasReq setAliasReq = new SetAliasReq();
        setAliasReq.setDeviceId(setAliasRequest.getDeviceId());
        setAliasReq.setAlias(setAliasRequest.getAlias());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetAliasResponse());
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHelper
    public IOTResponse<UnbindDeviceResponse> unbindDevice(IOTRequest<UnbindDeviceRequest> iOTRequest) throws Exception {
        UnbindDeviceRequest unbindDeviceRequest = (UnbindDeviceRequest) iOTRequest.getData();
        UnbindDeviceReq unbindDeviceReq = new UnbindDeviceReq();
        unbindDeviceReq.setDeviceId(unbindDeviceRequest.getDeviceId());
        unbindDeviceReq.setCloudUserName(unbindDeviceRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindDeviceResponse());
    }
}
