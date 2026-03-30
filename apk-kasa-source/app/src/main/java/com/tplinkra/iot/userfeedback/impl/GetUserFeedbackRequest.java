package com.tplinkra.iot.userfeedback.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.userfeedback.AbstractUserFeedback;

/* JADX INFO: loaded from: classes7.dex */
public class GetUserFeedbackRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72972id;

    public Long getId() {
        return this.f72972id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractUserFeedback.getUserFeedback;
    }

    public void setId(Long l11) {
        this.f72972id = l11;
    }
}
