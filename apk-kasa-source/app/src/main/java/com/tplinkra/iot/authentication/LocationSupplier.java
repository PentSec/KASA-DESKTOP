package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.model.Location;

/* JADX INFO: loaded from: classes7.dex */
public interface LocationSupplier {
    Location getLocation(IOTRequest iOTRequest, Long l11);

    Location getLocation(IOTRequest iOTRequest, Long l11, Long l12);
}
