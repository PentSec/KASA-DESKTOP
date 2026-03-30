package com.tplinkra.tplink.appserver.internal;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.app.AppVersionInfo;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.TokenExpiryHandler;
import com.tplinkra.tplink.appserver.impl.AddDeviceUserRequest;
import com.tplinkra.tplink.appserver.impl.AddDeviceUserResponse;
import com.tplinkra.tplink.appserver.impl.AppServerRequest;
import com.tplinkra.tplink.appserver.impl.ChangeEmailRequest;
import com.tplinkra.tplink.appserver.impl.ChangeEmailResponse;
import com.tplinkra.tplink.appserver.impl.ChangePhoneRequest;
import com.tplinkra.tplink.appserver.impl.ChangePhoneResponse;
import com.tplinkra.tplink.appserver.impl.CheckPasswordRequest;
import com.tplinkra.tplink.appserver.impl.CheckPasswordResponse;
import com.tplinkra.tplink.appserver.impl.CheckVerifyCodeRequest;
import com.tplinkra.tplink.appserver.impl.CheckVerifyCodeResponse;
import com.tplinkra.tplink.appserver.impl.GetAccountInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetAccountInfoResponse;
import com.tplinkra.tplink.appserver.impl.GetAppVersionsRequest;
import com.tplinkra.tplink.appserver.impl.GetAppVersionsResponse;
import com.tplinkra.tplink.appserver.impl.GetCloudAccountStatusRequest;
import com.tplinkra.tplink.appserver.impl.GetCloudAccountStatusResponse;
import com.tplinkra.tplink.appserver.impl.GetDeviceInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceInfoResponse;
import com.tplinkra.tplink.appserver.impl.GetDeviceListRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceListResponse;
import com.tplinkra.tplink.appserver.impl.GetDeviceUserInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceUserInfoResponse;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import com.tplinkra.tplink.appserver.impl.GetIntlFwVersionsRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwVersionsResponse;
import com.tplinkra.tplink.appserver.impl.GetNewestAppVersionRequest;
import com.tplinkra.tplink.appserver.impl.GetNewestAppVersionResponse;
import com.tplinkra.tplink.appserver.impl.GetNoticeRequest;
import com.tplinkra.tplink.appserver.impl.GetNoticeResponse;
import com.tplinkra.tplink.appserver.impl.GetResetPasswordEmailRequest;
import com.tplinkra.tplink.appserver.impl.GetResetPasswordEmailResponse;
import com.tplinkra.tplink.appserver.impl.GetSubscribeMsgTypeRequest;
import com.tplinkra.tplink.appserver.impl.GetSubscribeMsgTypeResponse;
import com.tplinkra.tplink.appserver.impl.GetVerifyCodeRequest;
import com.tplinkra.tplink.appserver.impl.GetVerifyCodeResponse;
import com.tplinkra.tplink.appserver.impl.HelloCloudRequest;
import com.tplinkra.tplink.appserver.impl.HelloCloudResponse;
import com.tplinkra.tplink.appserver.impl.LoginRequest;
import com.tplinkra.tplink.appserver.impl.LoginResponse;
import com.tplinkra.tplink.appserver.impl.LogoutRequest;
import com.tplinkra.tplink.appserver.impl.LogoutResponse;
import com.tplinkra.tplink.appserver.impl.ModifyCloudPasswordRequest;
import com.tplinkra.tplink.appserver.impl.ModifyCloudPasswordResponse;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;
import com.tplinkra.tplink.appserver.impl.PostPushInfoRequest;
import com.tplinkra.tplink.appserver.impl.PostPushInfoResponse;
import com.tplinkra.tplink.appserver.impl.RefreshTokenRequest;
import com.tplinkra.tplink.appserver.impl.RefreshTokenResponse;
import com.tplinkra.tplink.appserver.impl.RegisterRequest;
import com.tplinkra.tplink.appserver.impl.RegisterResponse;
import com.tplinkra.tplink.appserver.impl.RegisterWithVerifyCodeRequest;
import com.tplinkra.tplink.appserver.impl.RegisterWithVerifyCodeResponse;
import com.tplinkra.tplink.appserver.impl.RemoveDeviceUserRequest;
import com.tplinkra.tplink.appserver.impl.RemoveDeviceUserResponse;
import com.tplinkra.tplink.appserver.impl.ResendRegEmailRequest;
import com.tplinkra.tplink.appserver.impl.ResendRegEmailResponse;
import com.tplinkra.tplink.appserver.impl.ResetPasswordWithVerifyCodeRequest;
import com.tplinkra.tplink.appserver.impl.ResetPasswordWithVerifyCodeResponse;
import com.tplinkra.tplink.appserver.impl.SetAliasRequest;
import com.tplinkra.tplink.appserver.impl.SetAliasResponse;
import com.tplinkra.tplink.appserver.impl.SetBadgeRequest;
import com.tplinkra.tplink.appserver.impl.SetBadgeResponse;
import com.tplinkra.tplink.appserver.impl.SubscribeMsgRequest;
import com.tplinkra.tplink.appserver.impl.SubscribeMsgResponse;
import com.tplinkra.tplink.appserver.impl.TransferDeviceOwnershipRequest;
import com.tplinkra.tplink.appserver.impl.TransferDeviceOwnershipResponse;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceRequest;
import com.tplinkra.tplink.appserver.impl.UnbindDeviceResponse;
import com.tplinkra.tplink.appserver.impl.UpdateAccountInfoRequest;
import com.tplinkra.tplink.appserver.impl.UpdateAccountInfoResponse;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClient;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClientV2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerHelper {
    private static final SDKLogger logger = SDKLogger.v(AppServerHelper.class);
    protected TPLINKAppServer appServerConfig;
    protected AppServerParams appServerParams;
    protected TokenExpiryHandler tokenExpiryHandler;

    public AppServerHelper(TPLINKAppServer tPLINKAppServer, AppServerParams appServerParams, TokenExpiryHandler tokenExpiryHandler) {
        this.appServerConfig = tPLINKAppServer;
        this.appServerParams = appServerParams;
        this.tokenExpiryHandler = tokenExpiryHandler;
    }

    public IOTResponse<AddDeviceUserResponse> addDeviceUser(IOTRequest<AddDeviceUserRequest> iOTRequest) throws Exception {
        AddDeviceUserRequest addDeviceUserRequest = (AddDeviceUserRequest) iOTRequest.getData();
        AddDeviceUserReq addDeviceUserReq = new AddDeviceUserReq();
        addDeviceUserReq.setDeviceId(addDeviceUserRequest.getDeviceId());
        addDeviceUserReq.setOwnerAccount(addDeviceUserRequest.getOwnerEmail());
        addDeviceUserReq.setUserAccount(addDeviceUserRequest.getUserEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AddDeviceUserResponse());
    }

    public IOTResponse<ChangeEmailResponse> changeEmail(IOTRequest<ChangeEmailRequest> iOTRequest) throws Exception {
        ChangeEmailRequest changeEmailRequest = (ChangeEmailRequest) iOTRequest.getData();
        ChangeEmailReq changeEmailReq = new ChangeEmailReq();
        changeEmailReq.setCloudUserName(changeEmailRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ChangeEmailResponse());
    }

    public IOTResponse<ChangePhoneResponse> changePhone(IOTRequest<ChangePhoneRequest> iOTRequest) throws Exception {
        ChangePhoneRequest changePhoneRequest = (ChangePhoneRequest) iOTRequest.getData();
        ChangePhoneReq changePhoneReq = new ChangePhoneReq();
        changePhoneReq.setCloudUserName(changePhoneRequest.getEmail());
        changePhoneReq.setCloudPassword(changePhoneRequest.getPassword());
        changePhoneReq.setPhone(changePhoneRequest.getPhone());
        changePhoneReq.setCountryCode(changePhoneRequest.getCountryCode());
        changePhoneReq.setCountry(changePhoneRequest.getCountry());
        changePhoneReq.setVerifyCode(changePhoneRequest.getVerifyCode());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ChangePhoneResponse());
    }

    public IOTResponse<CheckPasswordResponse> checkPassword(IOTRequest<CheckPasswordRequest> iOTRequest) throws Exception {
        CheckPasswordRequest checkPasswordRequest = (CheckPasswordRequest) iOTRequest.getData();
        CheckPasswordReq checkPasswordReq = new CheckPasswordReq();
        checkPasswordReq.setCloudUserName(checkPasswordRequest.getEmail());
        checkPasswordReq.setCloudPassword(checkPasswordRequest.getPassword());
        AppServerRes appServerResPost = new AppServerHttpClientV2.BuilderV2().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v1/account").request(checkPasswordReq).responseClz(CheckPasswordRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post();
        CheckPasswordRes checkPasswordRes = (CheckPasswordRes) appServerResPost.getResult();
        CheckPasswordResponse checkPasswordResponse = new CheckPasswordResponse();
        checkPasswordResponse.setErrorCode(checkPasswordRes.getErrorCode());
        checkPasswordResponse.setEmail(checkPasswordRes.getEmail());
        checkPasswordResponse.setFailedAttempts(checkPasswordRes.getFailedAttempts());
        checkPasswordResponse.setRemainAttempts(checkPasswordRes.getRemainAttempts());
        checkPasswordResponse.setLockedMinutes(checkPasswordRes.getLockedMinutes());
        try {
            checkPasswordResponse.setPlatformAccountId(Long.valueOf(checkPasswordRes.getAccountId()));
        } catch (Exception e11) {
            logger.n(Utils.A(e11), e11);
        }
        return appServerResPost.getErrorCode().intValue() != 0 ? iOTRequest.clone(IOTResponseStatus.FAILED, checkPasswordResponse) : iOTRequest.clone(IOTResponseStatus.SUCCESS, checkPasswordResponse);
    }

    public IOTResponse<CheckVerifyCodeResponse> checkVerifyCode(IOTRequest<CheckVerifyCodeRequest> iOTRequest) throws Exception {
        CheckVerifyCodeRequest checkVerifyCodeRequest = (CheckVerifyCodeRequest) iOTRequest.getData();
        CheckVerifyCodeReq checkVerifyCodeReq = new CheckVerifyCodeReq();
        checkVerifyCodeReq.setCloudUserName(checkVerifyCodeRequest.getEmail());
        checkVerifyCodeReq.setAction(checkVerifyCodeRequest.getAction());
        checkVerifyCodeReq.setVerifyCode(checkVerifyCodeRequest.getVerifyCode());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CheckVerifyCodeResponse());
    }

    public DeviceContextImpl convert(C$Device c$Device) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setDeviceId(c$Device.getDeviceId());
        deviceContextImpl.setCloudStatus(c$Device.getStatus());
        deviceContextImpl.setDeviceName(c$Device.getDeviceName());
        deviceContextImpl.setDeviceType(DiscoveryUtils.b(c$Device.getDeviceType()));
        deviceContextImpl.setDeviceAlias(c$Device.getAlias());
        deviceContextImpl.setDeviceAddress(Utils.o(c$Device.getDeviceMac()));
        deviceContextImpl.setHardwareId(c$Device.getHwId());
        deviceContextImpl.setModel(DiscoveryUtils.a(c$Device.getDeviceModel(), c$Device.getDeviceHwVer()));
        deviceContextImpl.setDeviceModel(c$Device.getDeviceModel());
        deviceContextImpl.setHardwareVersion(c$Device.getDeviceHwVer());
        deviceContextImpl.setFirmwareId(c$Device.getFwId());
        deviceContextImpl.setOemId(c$Device.getOemId());
        deviceContextImpl.setSoftwareVersion(c$Device.getFwVer());
        deviceContextImpl.setAppServerUrl(c$Device.getAppServerUrl());
        deviceContextImpl.setIsSameRegion(c$Device.getSameRegion());
        deviceContextImpl.setRole(c$Device.getRole());
        deviceContextImpl.setIsBoundToCloud(Boolean.TRUE);
        return deviceContextImpl;
    }

    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) throws Exception {
        GetAccountInfoRequest getAccountInfoRequest = (GetAccountInfoRequest) iOTRequest.getData();
        GetAccountInfoReq getAccountInfoReq = new GetAccountInfoReq();
        String email = getAccountInfoRequest.getEmail();
        if (Utils.h0(email)) {
            email = IOTUtils.w(iOTRequest);
        }
        getAccountInfoReq.setCloudUserName(email);
        GetAccountInfoRes getAccountInfoRes = (GetAccountInfoRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getAccountInfoReq).responseClz(GetAccountInfoRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetAccountInfoResponse getAccountInfoResponse = new GetAccountInfoResponse();
        getAccountInfoResponse.setNickname(getAccountInfoRes.getNickname());
        getAccountInfoResponse.setRegTime(getAccountInfoRes.getRegTime());
        getAccountInfoResponse.setEmail(getAccountInfoRes.getEmail());
        getAccountInfoResponse.setPhone(getAccountInfoRes.getPhone());
        getAccountInfoResponse.setUsername(getAccountInfoRes.getUsername());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAccountInfoResponse);
    }

    public String getAppServerUrl(IOTRequest iOTRequest) {
        UserContext userContextH;
        AppServerRequest appServerRequest = (AppServerRequest) iOTRequest.getData();
        String appServerUrl = appServerRequest != null ? appServerRequest.getAppServerUrl() : null;
        if (!Utils.h0(appServerUrl)) {
            return appServerUrl;
        }
        DeviceContext deviceContextT = IOTUtils.t(iOTRequest);
        if (deviceContextT != null) {
            appServerUrl = deviceContextT.getAppServerUrl();
        }
        return (Utils.h0(appServerUrl) && (userContextH = IOTUtils.H(iOTRequest)) != null) ? userContextH.getAppServerUrl() : appServerUrl;
    }

    public IOTResponse<GetAppVersionsResponse> getAppVersions(IOTRequest<GetAppVersionsRequest> iOTRequest) throws Exception {
        GetAppVersionsRequest getAppVersionsRequest = (GetAppVersionsRequest) iOTRequest.getData();
        GetAppVersionsReq getAppVersionsReq = new GetAppVersionsReq();
        getAppVersionsReq.setAppPackageName(getAppVersionsRequest.getAppPackageName());
        getAppVersionsReq.setVersionCode(getAppVersionsRequest.getVersionCode());
        getAppVersionsReq.setPlatform(getAppVersionsRequest.getPlatform());
        getAppVersionsReq.setLocale(getAppVersionsRequest.getLocale());
        GetAppVersionsRes getAppVersionsRes = (GetAppVersionsRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getAppVersionsReq).responseClz(GetAppVersionsRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetAppVersionsResponse getAppVersionsResponse = new GetAppVersionsResponse();
        ArrayList arrayList = new ArrayList();
        getAppVersionsResponse.setListing(arrayList);
        Iterator<C$AppVersionInfo> it = getAppVersionsRes.getAppVersions().iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next()));
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAppVersionsResponse);
    }

    public IOTResponse<GetCloudAccountStatusResponse> getCloudAccountStatus(IOTRequest<GetCloudAccountStatusRequest> iOTRequest) throws Exception {
        GetCloudAccountStatusRequest getCloudAccountStatusRequest = (GetCloudAccountStatusRequest) iOTRequest.getData();
        GetCloudAccountStatusReq getCloudAccountStatusReq = new GetCloudAccountStatusReq();
        getCloudAccountStatusReq.setCloudUserName(getCloudAccountStatusRequest.getEmail());
        GetCloudAccountStatusRes getCloudAccountStatusRes = (GetCloudAccountStatusRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getCloudAccountStatusReq).responseClz(GetCloudAccountStatusRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetCloudAccountStatusResponse getCloudAccountStatusResponse = new GetCloudAccountStatusResponse();
        getCloudAccountStatusResponse.setStatus(getCloudAccountStatusRes.getStatus());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudAccountStatusResponse);
    }

    public IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest) throws Exception {
        GetDeviceInfoRequest getDeviceInfoRequest = (GetDeviceInfoRequest) iOTRequest.getData();
        GetDeviceInfoReq getDeviceInfoReq = new GetDeviceInfoReq();
        getDeviceInfoReq.setDeviceId(getDeviceInfoRequest.getDeviceId());
        GetDeviceInfoRes getDeviceInfoRes = (GetDeviceInfoRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getDeviceInfoReq).responseClz(GetDeviceInfoRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetDeviceInfoResponse getDeviceInfoResponse = new GetDeviceInfoResponse();
        DeviceContextImpl deviceContextImplConvert = convert(getDeviceInfoRes);
        if (Utils.O(deviceContextImplConvert.isSameRegion(), true)) {
            getDeviceInfoResponse.setDevice(deviceContextImplConvert);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceInfoResponse);
        }
        getDeviceInfoRequest.setAppServerUrl(deviceContextImplConvert.getAppServerUrl());
        return getDeviceInfo(iOTRequest.clone(getDeviceInfoRequest));
    }

    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) throws Exception {
        GetDeviceListRequest getDeviceListRequest = (GetDeviceListRequest) iOTRequest.getData();
        GetDeviceListReq getDeviceListReq = new GetDeviceListReq();
        getDeviceListReq.setProtocol(getDeviceListRequest.getProtocol());
        getDeviceListReq.setDeviceType(getDeviceListRequest.getDeviceType());
        GetDeviceListRes getDeviceListRes = (GetDeviceListRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getDeviceListReq).responseClz(GetDeviceListRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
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
                logger.n(e11.getMessage(), e11);
            }
        }
        getDeviceListResponse.setListing(arrayList);
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceListResponse);
    }

    public IOTResponse<GetDeviceUserInfoResponse> getDeviceUserInfo(IOTRequest<GetDeviceUserInfoRequest> iOTRequest) throws Exception {
        GetDeviceUserInfoRequest getDeviceUserInfoRequest = (GetDeviceUserInfoRequest) iOTRequest.getData();
        GetDeviceUserInfoReq getDeviceUserInfoReq = new GetDeviceUserInfoReq();
        getDeviceUserInfoReq.setDeviceId(getDeviceUserInfoRequest.getDeviceId());
        GetDeviceUserInfoRes getDeviceUserInfoRes = (GetDeviceUserInfoRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getDeviceUserInfoReq).responseClz(GetDeviceUserInfoRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetDeviceUserInfoResponse getDeviceUserInfoResponse = new GetDeviceUserInfoResponse();
        getDeviceUserInfoResponse.setMargin(getDeviceUserInfoRes.getMargin());
        ArrayList arrayList = new ArrayList();
        getDeviceUserInfoResponse.setUserList(arrayList);
        Iterator<C$UserInfo> it = getDeviceUserInfoRes.getUserList().iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next()));
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceUserInfoResponse);
    }

    public IOTResponse<GetIntlFwListResponse> getIntlFwList(IOTRequest<GetIntlFwListRequest> iOTRequest) throws Exception {
        GetIntlFwListRequest getIntlFwListRequest = (GetIntlFwListRequest) iOTRequest.getData();
        GetIntlFwListReq getIntlFwListReq = new GetIntlFwListReq();
        getIntlFwListReq.setDeviceId(getIntlFwListRequest.getDeviceId());
        getIntlFwListReq.setFwId(getIntlFwListRequest.getFirmwareId());
        getIntlFwListReq.setHwId(getIntlFwListRequest.getHardwareId());
        getIntlFwListReq.setOemId(getIntlFwListRequest.getOemId());
        getIntlFwListReq.setDevFwCurrentVer(getIntlFwListRequest.getCurrentFirmwareVersion());
        getIntlFwListReq.setLocale(getIntlFwListRequest.getLocale());
        GetIntlFwListRes getIntlFwListRes = (GetIntlFwListRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getIntlFwListReq).responseClz(GetIntlFwListRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetIntlFwListResponse getIntlFwListResponse = new GetIntlFwListResponse();
        ArrayList arrayList = new ArrayList();
        getIntlFwListResponse.setListing(arrayList);
        Iterator<C$Firmware> it = getIntlFwListRes.getFwList().iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next()));
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getIntlFwListResponse);
    }

    public IOTResponse<GetIntlFwVersionsResponse> getIntlFwVersions(IOTRequest<GetIntlFwVersionsRequest> iOTRequest) throws Exception {
        GetIntlFwVersionsRequest getIntlFwVersionsRequest = (GetIntlFwVersionsRequest) iOTRequest.getData();
        GetIntlFwVersionsReq getIntlFwVersionsReq = new GetIntlFwVersionsReq();
        getIntlFwVersionsReq.setDeviceId(getIntlFwVersionsRequest.getDeviceId());
        getIntlFwVersionsReq.setFwId(getIntlFwVersionsRequest.getFirmwareId());
        getIntlFwVersionsReq.setHwId(getIntlFwVersionsRequest.getHardwareId());
        getIntlFwVersionsReq.setOemId(getIntlFwVersionsRequest.getOemId());
        getIntlFwVersionsReq.setDevFwCurrentVer(getIntlFwVersionsRequest.getCurrentFirmwareVersion());
        getIntlFwVersionsReq.setLocale(getIntlFwVersionsRequest.getLocale());
        GetIntlFwVersionsRes getIntlFwVersionsRes = (GetIntlFwVersionsRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getIntlFwVersionsReq).responseClz(GetIntlFwVersionsRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetIntlFwVersionsResponse getIntlFwVersionsResponse = new GetIntlFwVersionsResponse();
        ArrayList arrayList = new ArrayList();
        getIntlFwVersionsResponse.setListing(arrayList);
        Iterator<C$Firmware> it = getIntlFwVersionsRes.getFwVersions().iterator();
        while (it.hasNext()) {
            arrayList.add(convert(it.next()));
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getIntlFwVersionsResponse);
    }

    public IOTResponse<GetNewestAppVersionResponse> getNewestAppVersion(IOTRequest<GetNewestAppVersionRequest> iOTRequest) throws Exception {
        GetNewestAppVersionRequest getNewestAppVersionRequest = (GetNewestAppVersionRequest) iOTRequest.getData();
        GetNewestAppVersionReq getNewestAppVersionReq = new GetNewestAppVersionReq();
        getNewestAppVersionReq.setAppPackageName(getNewestAppVersionRequest.getAppPackageName());
        getNewestAppVersionReq.setPlatform(getNewestAppVersionReq.getPlatform());
        getNewestAppVersionReq.setLocale(getNewestAppVersionReq.getLocale());
        GetNewestAppVersionRes getNewestAppVersionRes = (GetNewestAppVersionRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getNewestAppVersionReq).responseClz(GetNewestAppVersionRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetNewestAppVersionResponse getNewestAppVersionResponse = new GetNewestAppVersionResponse();
        getNewestAppVersionResponse.setAppVersion(convert(getNewestAppVersionRes));
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNewestAppVersionResponse);
    }

    public IOTResponse<GetNoticeResponse> getNotice(IOTRequest<GetNoticeRequest> iOTRequest) throws Exception {
        GetNoticeRes getNoticeRes = (GetNoticeRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(new GetNoticeReq()).responseClz(GetNoticeRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetNoticeResponse getNoticeResponse = new GetNoticeResponse();
        getNoticeResponse.setShow(getNoticeRes.getShow());
        getNoticeResponse.setHref(getNoticeRes.getHref());
        getNoticeResponse.setUpgradeLevel(getNoticeRes.getUpgradeLevel());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNoticeResponse);
    }

    public IOTResponse<GetResetPasswordEmailResponse> getResetPasswordEmail(IOTRequest<GetResetPasswordEmailRequest> iOTRequest) throws Exception {
        GetResetPasswordEmailRequest getResetPasswordEmailRequest = (GetResetPasswordEmailRequest) iOTRequest.getData();
        GetResetPasswordEmailReq getResetPasswordEmailReq = new GetResetPasswordEmailReq();
        getResetPasswordEmailReq.setEmail(getResetPasswordEmailRequest.getEmail());
        getResetPasswordEmailReq.setLocale(getResetPasswordEmailRequest.getLocale());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new GetResetPasswordEmailResponse());
    }

    public IOTResponse<GetSubscribeMsgTypeResponse> getSubscribeMsgType(IOTRequest<GetSubscribeMsgTypeRequest> iOTRequest) throws Exception {
        GetSubscribeMsgTypeRequest getSubscribeMsgTypeRequest = (GetSubscribeMsgTypeRequest) iOTRequest.getData();
        GetSubscribeMsgTypeReq getSubscribeMsgTypeReq = new GetSubscribeMsgTypeReq();
        getSubscribeMsgTypeReq.setAppType(getSubscribeMsgTypeRequest.getAppType());
        getSubscribeMsgTypeReq.setDeviceToken(getSubscribeMsgTypeRequest.getDeviceToken());
        GetSubscribeMsgTypeRes getSubscribeMsgTypeRes = (GetSubscribeMsgTypeRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(getSubscribeMsgTypeReq).responseClz(GetSubscribeMsgTypeRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        GetSubscribeMsgTypeResponse getSubscribeMsgTypeResponse = new GetSubscribeMsgTypeResponse();
        getSubscribeMsgTypeResponse.setSubscribeMsgType(getSubscribeMsgTypeRes.getSubscribeMsgType());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSubscribeMsgTypeResponse);
    }

    public IOTResponse<GetVerifyCodeResponse> getVerifyCode(IOTRequest<GetVerifyCodeRequest> iOTRequest) throws Exception {
        GetVerifyCodeRequest getVerifyCodeRequest = (GetVerifyCodeRequest) iOTRequest.getData();
        GetVerifyCodeReq getVerifyCodeReq = new GetVerifyCodeReq();
        getVerifyCodeReq.setAction(getVerifyCodeRequest.getAction());
        getVerifyCodeReq.setCloudUserName(getVerifyCodeRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new GetVerifyCodeResponse());
    }

    public IOTResponse<HelloCloudResponse> helloCloud(IOTRequest<HelloCloudRequest> iOTRequest) throws Exception {
        HelloCloudRequest helloCloudRequest = (HelloCloudRequest) iOTRequest.getData();
        HelloCloudReq helloCloudReq = new HelloCloudReq();
        helloCloudReq.setAppType(helloCloudRequest.getAppType());
        helloCloudReq.setAppPackageName(helloCloudRequest.getAppPackageName());
        helloCloudReq.setTcspVer(helloCloudRequest.getTcspVer());
        helloCloudReq.setTerminalUUID(helloCloudRequest.getTerminalId());
        HelloCloudRes helloCloudRes = (HelloCloudRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(helloCloudReq).responseClz(HelloCloudRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        HelloCloudResponse helloCloudResponse = new HelloCloudResponse();
        helloCloudResponse.setAppUrl(helloCloudRes.getAppUrl());
        helloCloudResponse.setTcspInfo(helloCloudRes.getTcspInfo());
        helloCloudResponse.setTcspStatus(helloCloudRes.getTcspStatus());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, helloCloudResponse);
    }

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
        AppServerHttpClient.Builder builder = new AppServerHttpClientV2.BuilderV2().appServerUrl(getAppServerUrl(iOTRequest)).appServerUrlPath("/api/v1/account").request(loginReq).responseClz(LoginRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler);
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
            loginResponse.setAccountId(loginRes.getAccountId());
        }
        return appServerResPost.getErrorCode().intValue() != 0 ? iOTRequest.clone(IOTResponseStatus.FAILED, loginResponse) : iOTRequest.clone(IOTResponseStatus.SUCCESS, loginResponse);
    }

    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) throws Exception {
        LogoutRequest logoutRequest = (LogoutRequest) iOTRequest.getData();
        LogoutReq logoutReq = new LogoutReq();
        logoutReq.setCloudUserName(logoutRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new LogoutResponse());
    }

    public IOTResponse<ModifyCloudPasswordResponse> modifyCloudPassword(IOTRequest<ModifyCloudPasswordRequest> iOTRequest) throws Exception {
        ModifyCloudPasswordRequest modifyCloudPasswordRequest = (ModifyCloudPasswordRequest) iOTRequest.getData();
        ModifyCloudPasswordReq modifyCloudPasswordReq = new ModifyCloudPasswordReq();
        modifyCloudPasswordReq.setCloudUserName(modifyCloudPasswordRequest.getEmail());
        modifyCloudPasswordReq.setOldCloudPassword(modifyCloudPasswordRequest.getOldPassword());
        modifyCloudPasswordReq.setNewCloudPassword(modifyCloudPasswordRequest.getNewPassword());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ModifyCloudPasswordResponse());
    }

    public IOTResponse<PassthroughResponse> passthrough(IOTRequest<PassthroughRequest> iOTRequest) throws Exception {
        PassthroughRequest passthroughRequest = (PassthroughRequest) iOTRequest.getData();
        PassthroughReq passthroughReq = new PassthroughReq();
        passthroughReq.setDeviceId(passthroughRequest.getDeviceId());
        passthroughReq.setRequestData(passthroughRequest.getRequestData());
        PassthroughRes passthroughRes = (PassthroughRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(passthroughReq).responseClz(PassthroughRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        PassthroughResponse passthroughResponse = new PassthroughResponse();
        if (passthroughRes != null) {
            passthroughResponse.setResponseData(passthroughRes.getResponseData());
        }
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, passthroughResponse);
    }

    public IOTResponse<PostPushInfoResponse> postPushInfo(IOTRequest<PostPushInfoRequest> iOTRequest) throws Exception {
        PostPushInfoRequest postPushInfoRequest = (PostPushInfoRequest) iOTRequest.getData();
        PostPushInfoReq postPushInfoReq = new PostPushInfoReq();
        postPushInfoReq.setMobileType(postPushInfoRequest.getMobileType());
        postPushInfoReq.setVersionCode(postPushInfoRequest.getVersionCode());
        postPushInfoReq.setAppPackageName(postPushInfoRequest.getAppPackageName());
        postPushInfoReq.setDeviceToken(postPushInfoRequest.getDeviceToken());
        postPushInfoReq.setAppType(postPushInfoRequest.getAppType());
        postPushInfoReq.setLocale(postPushInfoRequest.getLocale());
        postPushInfoReq.setTerminalUUID(postPushInfoRequest.getTerminalUUID());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new PostPushInfoResponse());
    }

    public IOTResponse<RefreshTokenResponse> refreshToken(IOTRequest<RefreshTokenRequest> iOTRequest) throws Exception {
        RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) iOTRequest.getData();
        RefreshTokenReq refreshTokenReq = new RefreshTokenReq();
        refreshTokenReq.setRefreshToken(refreshTokenRequest.getRefreshToken());
        refreshTokenReq.setAppType(refreshTokenRequest.getAppType());
        refreshTokenReq.setTerminalUUID(refreshTokenRequest.getTerminalId());
        RefreshTokenRes refreshTokenRes = (RefreshTokenRes) new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(refreshTokenReq).responseClz(RefreshTokenRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post().getResult();
        RefreshTokenResponse refreshTokenResponse = new RefreshTokenResponse();
        refreshTokenResponse.setToken(refreshTokenRes.getToken());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, refreshTokenResponse);
    }

    public IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest) throws Exception {
        RegisterRequest registerRequest = (RegisterRequest) iOTRequest.getData();
        RegisterReq registerReq = new RegisterReq();
        registerReq.setEmail(registerRequest.getEmail());
        registerReq.setCloudPassword(registerRequest.getPassword());
        registerReq.setLocale(registerRequest.getLocale());
        new AppServerHttpClient.Builder().token(IOTUtils.h(iOTRequest)).appServerUrl(getAppServerUrl(iOTRequest)).request(registerReq).responseClz(RegisterRes.class).method(iOTRequest.getMethod()).requestId(iOTRequest.getRequestId()).appServerConfig(this.appServerConfig).appServerParams(this.appServerParams).tokenExpiryHandler(this.tokenExpiryHandler).timeout(IOTUtils.G(iOTRequest)).build().post();
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RegisterResponse());
    }

    public IOTResponse<RegisterWithVerifyCodeResponse> registerWithVerifyCode(IOTRequest<RegisterWithVerifyCodeRequest> iOTRequest) throws Exception {
        RegisterWithVerifyCodeRequest registerWithVerifyCodeRequest = (RegisterWithVerifyCodeRequest) iOTRequest.getData();
        RegisterWithVerifyCodeReq registerWithVerifyCodeReq = new RegisterWithVerifyCodeReq();
        registerWithVerifyCodeReq.setPhone(registerWithVerifyCodeRequest.getPhone());
        registerWithVerifyCodeReq.setCountryCode(registerWithVerifyCodeRequest.getCountryCode());
        registerWithVerifyCodeReq.setCountry(registerWithVerifyCodeRequest.getCountry());
        registerWithVerifyCodeReq.setCloudPassword(registerWithVerifyCodeRequest.getPassword());
        registerWithVerifyCodeReq.setNickname(registerWithVerifyCodeRequest.getNickname());
        registerWithVerifyCodeReq.setVerifyCode(registerWithVerifyCodeRequest.getVerifyCode());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RegisterWithVerifyCodeResponse());
    }

    public IOTResponse<RemoveDeviceUserResponse> removeDeviceUser(IOTRequest<RemoveDeviceUserRequest> iOTRequest) throws Exception {
        RemoveDeviceUserRequest removeDeviceUserRequest = (RemoveDeviceUserRequest) iOTRequest.getData();
        RemoveDeviceUserReq removeDeviceUserReq = new RemoveDeviceUserReq();
        removeDeviceUserReq.setDeviceId(removeDeviceUserRequest.getDeviceId());
        removeDeviceUserReq.setOwnerAccount(removeDeviceUserRequest.getOwnerEmail());
        removeDeviceUserReq.setUserAccount(removeDeviceUserRequest.getUserEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RemoveDeviceUserResponse());
    }

    public IOTResponse<ResendRegEmailResponse> resendRegEmail(IOTRequest<ResendRegEmailRequest> iOTRequest) throws Exception {
        ResendRegEmailRequest resendRegEmailRequest = (ResendRegEmailRequest) iOTRequest.getData();
        ResendRegEmailReq resendRegEmailReq = new ResendRegEmailReq();
        resendRegEmailReq.setEmail(resendRegEmailRequest.getEmail());
        resendRegEmailReq.setLocale(resendRegEmailRequest.getLocale());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResendRegEmailResponse());
    }

    public IOTResponse<ResetPasswordWithVerifyCodeResponse> resetPasswordWithVerifyCode(IOTRequest<ResetPasswordWithVerifyCodeRequest> iOTRequest) throws Exception {
        ResetPasswordWithVerifyCodeRequest resetPasswordWithVerifyCodeRequest = (ResetPasswordWithVerifyCodeRequest) iOTRequest.getData();
        ResetPasswordWithVerifyCodeReq resetPasswordWithVerifyCodeReq = new ResetPasswordWithVerifyCodeReq();
        resetPasswordWithVerifyCodeReq.setCloudPassword(resetPasswordWithVerifyCodeRequest.getEmail());
        resetPasswordWithVerifyCodeReq.setCloudPassword(resetPasswordWithVerifyCodeRequest.getPassword());
        resetPasswordWithVerifyCodeReq.setVerifyCode(resetPasswordWithVerifyCodeRequest.getVerifyCode());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetPasswordWithVerifyCodeResponse());
    }

    public IOTResponse<SetAliasResponse> setAlias(IOTRequest<SetAliasRequest> iOTRequest) throws Exception {
        SetAliasRequest setAliasRequest = (SetAliasRequest) iOTRequest.getData();
        SetAliasReq setAliasReq = new SetAliasReq();
        setAliasReq.setDeviceId(setAliasRequest.getDeviceId());
        setAliasReq.setAlias(setAliasRequest.getAlias());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetAliasResponse());
    }

    public IOTResponse<SetBadgeResponse> setBadge(IOTRequest<SetBadgeRequest> iOTRequest) throws Exception {
        SetBadgeRequest setBadgeRequest = (SetBadgeRequest) iOTRequest.getData();
        SetBadgeReq setBadgeReq = new SetBadgeReq();
        setBadgeReq.setBadge(setBadgeRequest.getBadge());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetBadgeResponse());
    }

    public IOTResponse<SubscribeMsgResponse> subscribeMsg(IOTRequest<SubscribeMsgRequest> iOTRequest) throws Exception {
        SubscribeMsgRequest subscribeMsgRequest = (SubscribeMsgRequest) iOTRequest.getData();
        SubscribeMsgReq subscribeMsgReq = new SubscribeMsgReq();
        subscribeMsgReq.setSubscribeMsgType(subscribeMsgRequest.getSubscribeMsgType());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SubscribeMsgResponse());
    }

    public IOTResponse<TransferDeviceOwnershipResponse> transferDeviceOwnership(IOTRequest<TransferDeviceOwnershipRequest> iOTRequest) throws Exception {
        TransferDeviceOwnershipRequest transferDeviceOwnershipRequest = (TransferDeviceOwnershipRequest) iOTRequest.getData();
        TransferDeviceOwnershipReq transferDeviceOwnershipReq = new TransferDeviceOwnershipReq();
        transferDeviceOwnershipReq.setDeviceId(transferDeviceOwnershipRequest.getDeviceId());
        transferDeviceOwnershipReq.setOldOwnerAccount(transferDeviceOwnershipRequest.getOldOwnerEmail());
        transferDeviceOwnershipReq.setNewOwnerAccount(transferDeviceOwnershipRequest.getNewOwnerEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new TransferDeviceOwnershipResponse());
    }

    public IOTResponse<UnbindDeviceResponse> unbindDevice(IOTRequest<UnbindDeviceRequest> iOTRequest) throws Exception {
        UnbindDeviceRequest unbindDeviceRequest = (UnbindDeviceRequest) iOTRequest.getData();
        UnbindDeviceReq unbindDeviceReq = new UnbindDeviceReq();
        unbindDeviceReq.setDeviceId(unbindDeviceRequest.getDeviceId());
        unbindDeviceReq.setCloudUserName(unbindDeviceRequest.getEmail());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindDeviceResponse());
    }

    public IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest) throws Exception {
        UpdateAccountInfoRequest updateAccountInfoRequest = (UpdateAccountInfoRequest) iOTRequest.getData();
        UpdateAccountInfoReq updateAccountInfoReq = new UpdateAccountInfoReq();
        updateAccountInfoReq.setCloudUserName(updateAccountInfoRequest.getEmail());
        updateAccountInfoReq.setNickname(updateAccountInfoRequest.getNickname());
        updateAccountInfoReq.setCountryCode(updateAccountInfoRequest.getRegionCode());
        return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UpdateAccountInfoResponse());
    }

    public GetDeviceUserInfoResponse.UserInfo convert(C$UserInfo c$UserInfo) {
        GetDeviceUserInfoResponse.UserInfo userInfo = new GetDeviceUserInfoResponse.UserInfo();
        userInfo.setEmail(c$UserInfo.getCloudUserName());
        userInfo.setNickname(c$UserInfo.getNickname());
        userInfo.setBindingTime(c$UserInfo.getBindingTime());
        userInfo.setRole(c$UserInfo.getRole());
        return userInfo;
    }

    public Firmware convert(C$Firmware c$Firmware) {
        Firmware firmware = new Firmware();
        firmware.setFwType(c$Firmware.getFwType());
        firmware.setFwVersion(c$Firmware.getFwVer());
        firmware.setFwReleaseDate(c$Firmware.getFwReleaseDate());
        firmware.setFwUrl(c$Firmware.getFwUrl());
        firmware.setFwTitle(c$Firmware.getFwTitle());
        firmware.setFwReleaseLog(c$Firmware.getFwReleaseLog());
        firmware.setFwReleaseLogUrl(c$Firmware.getFwReleaseLogUrl());
        firmware.setFwLocation(c$Firmware.getFwLocation());
        return firmware;
    }

    private AppVersionInfo convert(C$AppVersionInfo c$AppVersionInfo) {
        AppVersionInfo appVersionInfo = new AppVersionInfo();
        appVersionInfo.setAppUpdateType(c$AppVersionInfo.getAppUpdateType());
        appVersionInfo.setVersionCode(c$AppVersionInfo.getVersionCode());
        appVersionInfo.setVersionName(c$AppVersionInfo.getVersionName());
        appVersionInfo.setVersionLog(c$AppVersionInfo.getVersionLog());
        appVersionInfo.setAppUrl(c$AppVersionInfo.getAppUrl());
        appVersionInfo.setSize(c$AppVersionInfo.getSize());
        return appVersionInfo;
    }
}
