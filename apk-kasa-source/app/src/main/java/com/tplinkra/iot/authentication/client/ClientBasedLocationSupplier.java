package com.tplinkra.iot.authentication.client;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.LocationSupplier;
import com.tplinkra.iot.authentication.TimezoneSupplier;
import com.tplinkra.iot.authentication.impl.RetrieveLocationRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.iotclient.Invoker;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class ClientBasedLocationSupplier implements TimezoneSupplier, LocationSupplier {
    private CloudClient client;
    private Boolean usingSdkClientIdSecret;

    public static final class ClientBasedLocationSupplierBuilder {
        private CloudClient authenticationClient;
        private Boolean usingSdkClientIdSecret;

        public static ClientBasedLocationSupplierBuilder aClientBasedLocationSupplier() {
            return new ClientBasedLocationSupplierBuilder();
        }

        public ClientBasedLocationSupplierBuilder authenticationClient(CloudClient cloudClient) {
            this.authenticationClient = cloudClient;
            return this;
        }

        public ClientBasedLocationSupplier build() {
            IOTUtils.b(this.authenticationClient, "authenticationClient");
            ClientBasedLocationSupplier clientBasedLocationSupplier = new ClientBasedLocationSupplier();
            clientBasedLocationSupplier.client = this.authenticationClient;
            if (this.usingSdkClientIdSecret == null) {
                this.usingSdkClientIdSecret = Boolean.FALSE;
            }
            clientBasedLocationSupplier.usingSdkClientIdSecret = this.usingSdkClientIdSecret;
            return clientBasedLocationSupplier;
        }

        public ClientBasedLocationSupplierBuilder usingSdkClientIdSecret(Boolean bool) {
            this.usingSdkClientIdSecret = bool;
            return this;
        }

        private ClientBasedLocationSupplierBuilder() {
        }
    }

    public static ClientBasedLocationSupplierBuilder builder() {
        return new ClientBasedLocationSupplierBuilder();
    }

    @Override // com.tplinkra.iot.authentication.LocationSupplier
    public Location getLocation(IOTRequest iOTRequest, Long l11) {
        return getLocation(iOTRequest, l11, null);
    }

    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11) {
        return getTimezone(iOTRequest, l11, null);
    }

    private ClientBasedLocationSupplier() {
    }

    @Override // com.tplinkra.iot.authentication.LocationSupplier
    public Location getLocation(IOTRequest iOTRequest, Long l11, Long l12) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withAccountId(l11).withRequestId(iOTRequest.getRequestId()).withRequest(new RetrieveLocationRequest()).build();
        Invoker invokerM = this.client.invoker().m(iOTRequestBuild);
        if (this.usingSdkClientIdSecret.booleanValue()) {
            invokerM.g();
        } else {
            String strH = IOTUtils.h(iOTRequest);
            if (!Utils.h0(strH)) {
                iOTRequestBuild.setAccountToken(strH);
            }
            String strV = IOTUtils.v(iOTRequest);
            if (!Utils.h0(strV)) {
                iOTRequestBuild.setDeviceToken(strV);
            }
            String strD = IOTUtils.D(iOTRequest);
            if (strD != null) {
                iOTRequestBuild.setParentDeviceToken(strD);
            }
        }
        IOTResponse iOTResponseL = invokerM.l();
        IOTUtils.a(iOTResponseL);
        return ((RetrieveLocationResponse) iOTResponseL.getData()).getLocation();
    }

    @Override // com.tplinkra.iot.authentication.TimezoneSupplier
    public TimeZone getTimezone(IOTRequest iOTRequest, Long l11, Long l12) {
        Location location = getLocation(iOTRequest, l11, l12);
        if (location == null || Utils.h0(location.getTimezoneId())) {
            return null;
        }
        return TimeZone.getTimeZone(location.getTimezoneId());
    }
}
