package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;

/* JADX INFO: loaded from: classes7.dex */
public class SDKConfigBasedRegionSupplier implements RegionSupplier {
    @Override // com.tplinkra.iot.authentication.RegionSupplier
    public String getRegion(IOTRequest iOTRequest, Long l11) {
        return Configuration.getConfig().getIot().getIotCloud().getRegion();
    }
}
