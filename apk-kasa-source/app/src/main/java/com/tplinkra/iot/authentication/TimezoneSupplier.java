package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public interface TimezoneSupplier {
    TimeZone getTimezone(IOTRequest iOTRequest, Long l11);

    TimeZone getTimezone(IOTRequest iOTRequest, Long l11, Long l12);
}
