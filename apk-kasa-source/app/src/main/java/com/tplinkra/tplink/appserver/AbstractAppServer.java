package com.tplinkra.tplink.appserver;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlRequest;
import com.tplinkra.iot.authentication.impl.GetAccountStatusAndUrlResponse;
import com.tplinkra.iot.device.AbstractDevice;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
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
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractAppServer extends Base implements AppServer {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f73707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f73708b;

        a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f73707a = iOTRequest;
            this.f73708b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f73708b.handle(AbstractAppServer.this.invoke(this.f73707a));
        }
    }

    public AbstractAppServer(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new AppServerRequestFactory());
    }

    public IOTResponse<RemoveDeviceUserResponse> A(IOTRequest<RemoveDeviceUserRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ResendRegEmailResponse> B(IOTRequest<ResendRegEmailRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ResetPasswordWithVerifyCodeResponse> C(IOTRequest<ResetPasswordWithVerifyCodeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetAliasResponse> D(IOTRequest<SetAliasRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetBadgeResponse> E(IOTRequest<SetBadgeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SubscribeMsgResponse> F(IOTRequest<SubscribeMsgRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<TransferDeviceOwnershipResponse> G(IOTRequest<TransferDeviceOwnershipRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UnbindDeviceResponse> H(IOTRequest<UnbindDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UnSubscribeNotificationResponse> I(IOTRequest<UnSubscribeNotificationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<PassthroughResponse> c(IOTRequest<PassthroughRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<AddDeviceUserResponse> d(IOTRequest<AddDeviceUserRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ChangeEmailResponse> e(IOTRequest<ChangeEmailRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ChangePhoneResponse> f(IOTRequest<ChangePhoneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CheckPasswordResponse> g(IOTRequest<CheckPasswordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetAccountInfoResponse> getAccountInfo(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDeviceInfoResponse> getDeviceInfo(IOTRequest<GetDeviceInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.tplink.appserver.AppServer
    public IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "tplink-appserver";
    }

    public IOTResponse<CheckVerifyCodeResponse> h(IOTRequest<CheckVerifyCodeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetAccountStatusAndUrlResponse> i(IOTRequest<GetAccountStatusAndUrlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        if (responseHandler == null) {
            return;
        }
        new Thread(new a(iOTRequest, responseHandler)).start();
    }

    public IOTResponse<GetAppVersionsResponse> j(IOTRequest<GetAppVersionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCloudAccountStatusResponse> k(IOTRequest<GetCloudAccountStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDeviceUserInfoResponse> l(IOTRequest<GetDeviceUserInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetFwDownloadProgressResponse> m(IOTRequest<GetFwDownloadProgressRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetIntlFwListResponse> n(IOTRequest<GetIntlFwListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetIntlFwVersionsResponse> o(IOTRequest<GetIntlFwVersionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetLegalInfoResponse> p(IOTRequest<GetLegalInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetNewestAppVersionResponse> q(IOTRequest<GetNewestAppVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetNoticeResponse> r(IOTRequest<GetNoticeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RegisterResponse> register(IOTRequest<RegisterRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetResetPasswordEmailResponse> s(IOTRequest<GetResetPasswordEmailRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSubscribeMsgTypeResponse> t(IOTRequest<GetSubscribeMsgTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetVerifyCodeResponse> u(IOTRequest<GetVerifyCodeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAccountInfoResponse> updateAccountInfo(IOTRequest<UpdateAccountInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<HelloCloudResponse> v(IOTRequest<HelloCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ModifyCloudPasswordResponse> w(IOTRequest<ModifyCloudPasswordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PostPushInfoResponse> x(IOTRequest<PostPushInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RefreshTokenResponse> y(IOTRequest<RefreshTokenRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RegisterWithVerifyCodeResponse> z(IOTRequest<RegisterWithVerifyCodeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2112661924:
                if (method.equals("unsubscribeNotification")) {
                    b11 = 0;
                }
                break;
            case -1877413210:
                if (method.equals("getAppVersions")) {
                    b11 = 1;
                }
                break;
            case -1804763865:
                if (method.equals("getSubscribeMsgType")) {
                    b11 = 2;
                }
                break;
            case -1725648820:
                if (method.equals("unbindDevice")) {
                    b11 = 3;
                }
                break;
            case -1678699060:
                if (method.equals("changeEmail")) {
                    b11 = 4;
                }
                break;
            case -1669372733:
                if (method.equals("resendRegEmail")) {
                    b11 = 5;
                }
                break;
            case -1668675682:
                if (method.equals("changePhone")) {
                    b11 = 6;
                }
                break;
            case -1652866282:
                if (method.equals("resetPasswordWithVerifyCode")) {
                    b11 = 7;
                }
                break;
            case -1589375553:
                if (method.equals("getIntlFwVersions")) {
                    b11 = 8;
                }
                break;
            case -1572697981:
                if (method.equals("helloCloud")) {
                    b11 = 9;
                }
                break;
            case -1458789996:
                if (method.equals("passthrough")) {
                    b11 = 10;
                }
                break;
            case -1331266052:
                if (method.equals("getVerifyCode")) {
                    b11 = 11;
                }
                break;
            case -1097329270:
                if (method.equals("logout")) {
                    b11 = 12;
                }
                break;
            case -873103227:
                if (method.equals("getDeviceUserInfo")) {
                    b11 = 13;
                }
                break;
            case -695806296:
                if (method.equals("getResetPasswordEmail")) {
                    b11 = 14;
                }
                break;
            case -690213213:
                if (method.equals("register")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -663323709:
                if (method.equals("checkPassword")) {
                    b11 = 16;
                }
                break;
            case -610870413:
                if (method.equals("getNewestAppVersion")) {
                    b11 = 17;
                }
                break;
            case -476426687:
                if (method.equals("getAccountStatusAndUrl")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -273888270:
                if (method.equals(AbstractAuthentication.updateAccountInfo)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -56506402:
                if (method.equals("refreshToken")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 103149417:
                if (method.equals("login")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 170319150:
                if (method.equals("checkVerifyCode")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 225561413:
                if (method.equals("getAccountInfo")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 308589807:
                if (method.equals("registerWithVerifyCode")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 327800279:
                if (method.equals("subscribeMsg")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 483103770:
                if (method.equals(AbstractDevice.getDeviceInfo)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 483188746:
                if (method.equals(AbstractHub.getDeviceList)) {
                    b11 = 27;
                }
                break;
            case 656325070:
                if (method.equals("getNotice")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 801252034:
                if (method.equals("addDeviceUser")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 896033344:
                if (method.equals("getCloudAccountStatus")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 1184024488:
                if (method.equals("postPushInfo")) {
                    b11 = 31;
                }
                break;
            case 1345047118:
                if (method.equals("transferDeviceOwnership")) {
                    b11 = 32;
                }
                break;
            case 1351866300:
                if (method.equals("getFwDownloadProgress")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 1387616014:
                if (method.equals("setAlias")) {
                    b11 = 34;
                }
                break;
            case 1388207201:
                if (method.equals("setBadge")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 1816355557:
                if (method.equals("removeDeviceUser")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 1860666844:
                if (method.equals("getSecureFwList")) {
                    b11 = 37;
                }
                break;
            case 2052205910:
                if (method.equals("modifyCloudPassword")) {
                    b11 = 38;
                }
                break;
            case 2086643793:
                if (method.equals("getLegalInfo")) {
                    b11 = 39;
                }
                break;
        }
        switch (b11) {
            case 0:
                return I(iOTRequest);
            case 1:
                return j(iOTRequest);
            case 2:
                return t(iOTRequest);
            case 3:
                return H(iOTRequest);
            case 4:
                return e(iOTRequest);
            case 5:
                return B(iOTRequest);
            case 6:
                return f(iOTRequest);
            case 7:
                return C(iOTRequest);
            case 8:
                return o(iOTRequest);
            case 9:
                return v(iOTRequest);
            case 10:
                return c(iOTRequest);
            case 11:
                return u(iOTRequest);
            case 12:
                return logout(iOTRequest);
            case 13:
                return l(iOTRequest);
            case 14:
                return s(iOTRequest);
            case 15:
                return register(iOTRequest);
            case 16:
                return g(iOTRequest);
            case 17:
                return q(iOTRequest);
            case 18:
                return i(iOTRequest);
            case 19:
                return updateAccountInfo(iOTRequest);
            case 20:
                return y(iOTRequest);
            case 21:
                return login(iOTRequest);
            case 22:
                return h(iOTRequest);
            case 23:
                return getAccountInfo(iOTRequest);
            case 24:
                return z(iOTRequest);
            case 25:
                return F(iOTRequest);
            case 26:
                return getDeviceInfo(iOTRequest);
            case 27:
                return getDeviceList(iOTRequest);
            case 28:
                return r(iOTRequest);
            case 29:
                return d(iOTRequest);
            case 30:
                return k(iOTRequest);
            case 31:
                return x(iOTRequest);
            case 32:
                return G(iOTRequest);
            case 33:
                return m(iOTRequest);
            case 34:
                return D(iOTRequest);
            case 35:
                return E(iOTRequest);
            case 36:
                return A(iOTRequest);
            case 37:
                return n(iOTRequest);
            case 38:
                return w(iOTRequest);
            case 39:
                return p(iOTRequest);
            default:
                return null;
        }
    }
}
