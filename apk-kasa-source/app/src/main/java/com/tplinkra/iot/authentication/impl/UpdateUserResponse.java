package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.User;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateUserResponse extends Response {
    private User user;

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
