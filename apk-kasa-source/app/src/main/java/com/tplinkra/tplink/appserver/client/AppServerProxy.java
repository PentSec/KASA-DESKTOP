package com.tplinkra.tplink.appserver.client;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlRequest;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.tplink.appserver.AbstractAppServer;
import com.tplinkra.tplink.appserver.impl.AddDeviceUserRequest;
import com.tplinkra.tplink.appserver.impl.AddDeviceUserResponse;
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
import com.tplinkra.tplink.appserver.impl.GetFwDownloadProgressRequest;
import com.tplinkra.tplink.appserver.impl.GetFwDownloadProgressResponse;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import com.tplinkra.tplink.appserver.impl.GetIntlFwVersionsRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwVersionsResponse;
import com.tplinkra.tplink.appserver.impl.GetLegalInfoRequest;
import com.tplinkra.tplink.appserver.impl.GetLegalInfoResponse;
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
import com.tplinkra.tplink.appserver.internal.UnSubscribeNotificationRequest;
import com.tplinkra.tplink.appserver.internal.UnSubscribeNotificationResponse;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerProxy extends AbstractAppServer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppServerClient f73721a;

    public AppServerProxy(MessageBroker messageBroker, AppServerClient appServerClient) {
        super(messageBroker);
        this.f73721a = appServerClient;
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RemoveDeviceUserResponse> A(IOTRequest<RemoveDeviceUserRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ResendRegEmailResponse> B(IOTRequest<ResendRegEmailRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ResetPasswordWithVerifyCodeResponse> C(IOTRequest<ResetPasswordWithVerifyCodeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SetAliasResponse> D(IOTRequest<SetAliasRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SetBadgeResponse> E(IOTRequest<SetBadgeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SubscribeMsgResponse> F(IOTRequest<SubscribeMsgRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<TransferDeviceOwnershipResponse> G(IOTRequest<TransferDeviceOwnershipRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UnbindDeviceResponse> H(IOTRequest<UnbindDeviceRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UnSubscribeNotificationResponse> I(IOTRequest<UnSubscribeNotificationRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer, com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<PassthroughResponse> c(IOTRequest<PassthroughRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<AddDeviceUserResponse> d(IOTRequest<AddDeviceUserRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ChangeEmailResponse> e(IOTRequest<ChangeEmailRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ChangePhoneResponse> f(IOTRequest<ChangePhoneRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<CheckPasswordResponse> g(IOTRequest<CheckPasswordRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer, com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<CheckVerifyCodeResponse> h(IOTRequest<CheckVerifyCodeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAccountStatusAndUrlResponse> i(IOTRequest<GetAccountStatusAndUrlRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAppVersionsResponse> j(IOTRequest<GetAppVersionsRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetCloudAccountStatusResponse> k(IOTRequest<GetCloudAccountStatusRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetDeviceUserInfoResponse> l(IOTRequest<GetDeviceUserInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetFwDownloadProgressResponse> m(IOTRequest<GetFwDownloadProgressRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetIntlFwListResponse> n(IOTRequest<GetIntlFwListRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetIntlFwVersionsResponse> o(IOTRequest<GetIntlFwVersionsRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetLegalInfoResponse> p(IOTRequest<GetLegalInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetNewestAppVersionResponse> q(IOTRequest<GetNewestAppVersionRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetNoticeResponse> r(IOTRequest<GetNoticeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetResetPasswordEmailResponse> s(IOTRequest<GetResetPasswordEmailRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetSubscribeMsgTypeResponse> t(IOTRequest<GetSubscribeMsgTypeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetVerifyCodeResponse> u(IOTRequest<GetVerifyCodeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<HelloCloudResponse> v(IOTRequest<HelloCloudRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ModifyCloudPasswordResponse> w(IOTRequest<ModifyCloudPasswordRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<PostPushInfoResponse> x(IOTRequest<PostPushInfoRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RefreshTokenResponse> y(IOTRequest<RefreshTokenRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RegisterWithVerifyCodeResponse> z(IOTRequest<RegisterWithVerifyCodeRequest> iOTRequest) {
        return this.f73721a.invoke(iOTRequest);
    }
}
