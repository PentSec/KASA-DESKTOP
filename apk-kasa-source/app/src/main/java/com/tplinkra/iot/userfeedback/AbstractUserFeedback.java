package com.tplinkra.iot.userfeedback;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.userfeedback.impl.DeleteUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.impl.DeleteUserFeedbackResponse;
import com.tplinkra.iot.userfeedback.impl.GetUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.impl.GetUserFeedbackResponse;
import com.tplinkra.iot.userfeedback.impl.ListUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.impl.ListUserFeedbackResponse;
import com.tplinkra.iot.userfeedback.impl.SendUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.impl.SendUserFeedbackResponse;
import com.tplinkra.iot.userfeedback.impl.UpdateUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.impl.UpdateUserFeedbackResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractUserFeedback extends ComplianceService implements UserFeedback {
    public static final String MODULE = "userfeedback";
    public static final String deleteUserFeedback = "deleteUserFeedback";
    public static final String getUserFeedback = "getUserFeedback";
    public static final String listUserFeedback = "listUserFeedback";
    public static final String sendUserFeedback = "sendUserFeedback";
    public static final String updateUserFeedback = "updateUserFeedback";

    public AbstractUserFeedback(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.iot.userfeedback.UserFeedback
    public IOTResponse<DeleteUserFeedbackResponse> deleteUserFeedback(IOTRequest<DeleteUserFeedbackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.userfeedback.UserFeedback
    public IOTResponse<GetUserFeedbackResponse> getUserFeedback(IOTRequest<GetUserFeedbackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "updateUserFeedback":
                return updateUserFeedback(iOTRequest);
            case "sendUserFeedback":
                return sendUserFeedback(iOTRequest);
            case "getUserFeedback":
                return getUserFeedback(iOTRequest);
            case "listUserFeedback":
                return listUserFeedback(iOTRequest);
            case "deleteUserFeedback":
                return deleteUserFeedback(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.userfeedback.UserFeedback
    public IOTResponse<ListUserFeedbackResponse> listUserFeedback(IOTRequest<ListUserFeedbackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.userfeedback.UserFeedback
    public IOTResponse<SendUserFeedbackResponse> sendUserFeedback(IOTRequest<SendUserFeedbackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.userfeedback.UserFeedback
    public IOTResponse<UpdateUserFeedbackResponse> updateUserFeedback(IOTRequest<UpdateUserFeedbackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }
}
