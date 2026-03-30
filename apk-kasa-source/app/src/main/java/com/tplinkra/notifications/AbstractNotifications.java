package com.tplinkra.notifications;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsRequest;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsResponse;
import com.tplinkra.notifications.impl.IsNotifiableRequest;
import com.tplinkra.notifications.impl.IsNotifiableResponse;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.SendNotificationRequest;
import com.tplinkra.notifications.impl.SendNotificationResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractNotifications extends ComplianceService implements Notifications {
    public AbstractNotifications(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new NotificationsRequestFactory());
    }

    public IOTResponse<CreateNotificationSettingsResponse> d(IOTRequest<CreateNotificationSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteNotificationSettingsResponse> e(IOTRequest<DeleteNotificationSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<IsNotifiableResponse> f(IOTRequest<IsNotifiableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveNotificationSettingsResponse> g(IOTRequest<RetrieveNotificationSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "notifications";
    }

    public IOTResponse<SendNotificationResponse> h(IOTRequest<SendNotificationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateNotificationSettingsResponse> i(IOTRequest<UpdateNotificationSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "createNotificationSettings":
                return d(iOTRequest);
            case "updateNotificationSettings":
                return i(iOTRequest);
            case "retrieveNotificationSettings":
                return g(iOTRequest);
            case "sendNotification":
                return h(iOTRequest);
            case "isNotifiable":
                return f(iOTRequest);
            case "deleteNotificationSettings":
                return e(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
