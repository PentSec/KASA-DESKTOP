package com.tplinkra.iot.userfeedback.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.userfeedback.model.UserFeedback;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateUserFeedbackResponse extends Response {
    private UserFeedback feedback;

    public UserFeedback getFeedback() {
        return this.feedback;
    }

    public void setFeedback(UserFeedback userFeedback) {
        this.feedback = userFeedback;
    }
}
