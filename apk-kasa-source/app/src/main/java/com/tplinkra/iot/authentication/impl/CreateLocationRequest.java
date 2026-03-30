package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.AbstractAuthentication;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLocationRequest extends Request {
    private Location location;

    public Location getLocation() {
        return this.location;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractAuthentication.createLocation;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
