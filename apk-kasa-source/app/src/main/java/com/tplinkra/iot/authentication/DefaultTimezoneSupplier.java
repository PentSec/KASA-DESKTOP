package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultTimezoneSupplier implements TimezoneSupplier {
    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11) {
        return TimeZone.getDefault();
    }

    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11, Long l12) {
        return TimeZone.getDefault();
    }
}
