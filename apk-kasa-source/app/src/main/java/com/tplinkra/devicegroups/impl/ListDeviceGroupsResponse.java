package com.tplinkra.devicegroups.impl;

import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.devicegroups.DeviceGroupsUtils;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.common.ListingResponse;
import java.lang.reflect.Type;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(Deserializer.class)
public class ListDeviceGroupsResponse extends ListingResponse<DeviceGroup> {

    public static final class Deserializer implements g<ListDeviceGroupsResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public ListDeviceGroupsResponse deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF;
            if (hVar == null || (jVarF = hVar.f()) == null) {
                return null;
            }
            e eVarE = jVarF.v("listing") ? jVarF.y("listing").e() : null;
            ListDeviceGroupsResponse listDeviceGroupsResponse = new ListDeviceGroupsResponse();
            if (eVarE != null) {
                listDeviceGroupsResponse.setListing(DeviceGroupsUtils.d(eVarE));
            }
            return listDeviceGroupsResponse;
        }
    }
}
