package com.tplinkra.tplink.appserver;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlRequest;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlResponse;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iot.util.IOTUtils;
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
import com.tplinkra.tplink.appserver.internal.AppServerHelperV2FA;
import com.tplinkra.tplink.appserver.internal.UnSubscribeNotificationRequest;
import com.tplinkra.tplink.appserver.internal.UnSubscribeNotificationResponse;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerService extends AbstractAppServer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile AppServerService f73713c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppServerHelperV2FA f73715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SDKLogger f73712b = SDKLogger.v(AppServerService.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f73714d = new Object();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MessageBroker f73716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TPLINKAppServer f73717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AppServerParams f73718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TokenExpiryHandler f73719d;

        b() {
        }

        private void b() {
            if (this.f73716a == null) {
                this.f73716a = MessageBrokerFactory.getDefaultMessageBroker();
            }
            if (this.f73717b == null) {
                this.f73717b = Configuration.getConfig().getTplinkAppServer();
            }
            IOTUtils.b(this.f73717b, "AppServerConfig");
            if (this.f73718c == null) {
                this.f73718c = this.f73717b.getEndpointParams();
            }
        }

        public AppServerService a() {
            if (AppServerService.f73713c == null) {
                synchronized (AppServerService.f73714d) {
                    b();
                    AppServerService unused = AppServerService.f73713c = new AppServerService(this.f73716a, this.f73717b, this.f73718c, this.f73719d);
                }
            } else {
                synchronized (AppServerService.f73714d) {
                    b();
                    AppServerService.f73713c.f73715a = new AppServerHelperV2FA(this.f73717b, this.f73718c, this.f73719d);
                }
            }
            return AppServerService.f73713c;
        }

        public b c(AppServerParams appServerParams) {
            this.f73718c = appServerParams;
            return this;
        }

        public b d(TokenExpiryHandler tokenExpiryHandler) {
            this.f73719d = tokenExpiryHandler;
            return this;
        }
    }

    static AppServerService N() {
        if (f73713c != null) {
            return f73713c;
        }
        throw new GeneralException("AppServer service not initialized");
    }

    static b O() {
        return new b();
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RemoveDeviceUserResponse> A(IOTRequest<RemoveDeviceUserRequest> iOTRequest) {
        try {
            return this.f73715a.removeDeviceUser(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ResendRegEmailResponse> B(IOTRequest<ResendRegEmailRequest> iOTRequest) {
        try {
            return this.f73715a.resendRegEmail(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ResetPasswordWithVerifyCodeResponse> C(IOTRequest<ResetPasswordWithVerifyCodeRequest> iOTRequest) {
        try {
            return this.f73715a.resetPasswordWithVerifyCode(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SetAliasResponse> D(IOTRequest<SetAliasRequest> iOTRequest) {
        try {
            return this.f73715a.setAlias(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SetBadgeResponse> E(IOTRequest<SetBadgeRequest> iOTRequest) {
        try {
            return this.f73715a.setBadge(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<SubscribeMsgResponse> F(IOTRequest<SubscribeMsgRequest> iOTRequest) {
        try {
            return this.f73715a.subscribeMsg(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<TransferDeviceOwnershipResponse> G(IOTRequest<TransferDeviceOwnershipRequest> iOTRequest) {
        try {
            return this.f73715a.transferDeviceOwnership(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UnbindDeviceResponse> H(IOTRequest<UnbindDeviceRequest> iOTRequest) {
        try {
            return this.f73715a.unbindDevice(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UnSubscribeNotificationResponse> I(IOTRequest<UnSubscribeNotificationRequest> iOTRequest) {
        return super.I(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer, com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<PassthroughResponse> c(IOTRequest<PassthroughRequest> iOTRequest) {
        try {
            return this.f73715a.passthrough(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<AddDeviceUserResponse> d(IOTRequest<AddDeviceUserRequest> iOTRequest) {
        try {
            return this.f73715a.addDeviceUser(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ChangeEmailResponse> e(IOTRequest<ChangeEmailRequest> iOTRequest) {
        try {
            return this.f73715a.changeEmail(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ChangePhoneResponse> f(IOTRequest<ChangePhoneRequest> iOTRequest) {
        try {
            return this.f73715a.changePhone(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<CheckPasswordResponse> g(IOTRequest<CheckPasswordRequest> iOTRequest) {
        try {
            return this.f73715a.checkPassword(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        try {
            return this.f73715a.getAccountInfo(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest) {
        try {
            return this.f73715a.getDeviceInfo(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer, com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) {
        try {
            return this.f73715a.getDeviceList(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<CheckVerifyCodeResponse> h(IOTRequest<CheckVerifyCodeRequest> iOTRequest) {
        try {
            return this.f73715a.checkVerifyCode(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAccountStatusAndUrlResponse> i(IOTRequest<GetAccountStatusAndUrlRequest> iOTRequest) {
        try {
            return this.f73715a.getAccountStatusAndUrl(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetAppVersionsResponse> j(IOTRequest<GetAppVersionsRequest> iOTRequest) {
        try {
            return this.f73715a.getAppVersions(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetCloudAccountStatusResponse> k(IOTRequest<GetCloudAccountStatusRequest> iOTRequest) {
        try {
            return this.f73715a.getCloudAccountStatus(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetDeviceUserInfoResponse> l(IOTRequest<GetDeviceUserInfoRequest> iOTRequest) {
        try {
            return this.f73715a.getDeviceUserInfo(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        try {
            return this.f73715a.login(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) {
        try {
            return this.f73715a.logout(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetIntlFwListResponse> n(IOTRequest<GetIntlFwListRequest> iOTRequest) {
        try {
            return this.f73715a.getIntlFwList(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetIntlFwVersionsResponse> o(IOTRequest<GetIntlFwVersionsRequest> iOTRequest) {
        try {
            return this.f73715a.getIntlFwVersions(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetNewestAppVersionResponse> q(IOTRequest<GetNewestAppVersionRequest> iOTRequest) {
        try {
            return this.f73715a.getNewestAppVersion(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetNoticeResponse> r(IOTRequest<GetNoticeRequest> iOTRequest) {
        try {
            return this.f73715a.getNotice(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest) {
        try {
            return this.f73715a.register(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetResetPasswordEmailResponse> s(IOTRequest<GetResetPasswordEmailRequest> iOTRequest) {
        try {
            return this.f73715a.getResetPasswordEmail(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetSubscribeMsgTypeResponse> t(IOTRequest<GetSubscribeMsgTypeRequest> iOTRequest) {
        try {
            return this.f73715a.getSubscribeMsgType(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<GetVerifyCodeResponse> u(IOTRequest<GetVerifyCodeRequest> iOTRequest) {
        try {
            return this.f73715a.getVerifyCode(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest) {
        try {
            return this.f73715a.updateAccountInfo(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<HelloCloudResponse> v(IOTRequest<HelloCloudRequest> iOTRequest) {
        try {
            return this.f73715a.helloCloud(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<ModifyCloudPasswordResponse> w(IOTRequest<ModifyCloudPasswordRequest> iOTRequest) {
        try {
            return this.f73715a.modifyCloudPassword(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<PostPushInfoResponse> x(IOTRequest<PostPushInfoRequest> iOTRequest) {
        try {
            return this.f73715a.postPushInfo(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RefreshTokenResponse> y(IOTRequest<RefreshTokenRequest> iOTRequest) {
        try {
            return this.f73715a.refreshToken(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.tplink.appserver.AbstractAppServer
    public IOTResponse<RegisterWithVerifyCodeResponse> z(IOTRequest<RegisterWithVerifyCodeRequest> iOTRequest) {
        try {
            return this.f73715a.registerWithVerifyCode(iOTRequest);
        } catch (Exception e11) {
            return iOTRequest.clone(e11);
        }
    }

    private AppServerService(MessageBroker messageBroker, TPLINKAppServer tPLINKAppServer, AppServerParams appServerParams, TokenExpiryHandler tokenExpiryHandler) {
        super(messageBroker);
        IOTUtils.b(tPLINKAppServer, "AppServerConfig");
        this.f73715a = new AppServerHelperV2FA(tPLINKAppServer, appServerParams == null ? tPLINKAppServer.getEndpointParams() : appServerParams, tokenExpiryHandler);
    }
}
