package com.tplinkra.iot.userfeedback.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.userfeedback.AbstractUserFeedback;
import com.tplinkra.iot.userfeedback.model.UserFeedback;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateUserFeedbackRequest extends Request {
    private UserFeedback feedback;

    public UserFeedback getFeedback() {
        return this.feedback;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractUserFeedback.updateUserFeedback;
    }

    public void setFeedback(UserFeedback userFeedback) {
        this.feedback = userFeedback;
    }
}
