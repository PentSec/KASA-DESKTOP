package com.tplinkra.devicegroups;

import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicegroups.exceptions.DeviceGroupsGeneralException;
import com.tplinkra.devicegroups.impl.ActionResponse;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.factory.JsonIotRequestBuilder;
import com.tplinkra.kasadevicecapability.KasaDeviceRequestSupplier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceGroupsUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72605a = SDKLogger.v(DeviceGroupsUtils.class);

    public static IOTRequest a(Action action, DeviceContext deviceContext, UserContext userContext) {
        try {
            return KasaDeviceRequestSupplier.m(action, deviceContext, userContext);
        } catch (Exception e11) {
            if (!(e11 instanceof UnknownDeviceException)) {
                throw new DeviceGroupsGeneralException(e11.getMessage());
            }
            f72605a.m("##EXECUTE_ACTION_ERROR: Unable to resolve device in a group. " + e11.getMessage());
            return null;
        }
    }

    public static List<IOTResponse> b(e eVar) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            j jVarF = eVar.s(i11).f();
            IOTRequest iOTRequestBuild = JsonIotRequestBuilder.c().e(jVarF.y(StreamControlType.REQUEST).f()).d().build();
            IOTResponse iOTResponse = (IOTResponse) Utils.B(jVarF, IOTResponse.class);
            iOTResponse.setRequest(iOTRequestBuild);
            arrayList.add(iOTResponse);
        }
        return arrayList;
    }

    public static List<ActionResponse> c(e eVar) {
        if (Utils.g0(eVar)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            j jVarF = eVar.s(i11).f();
            if (jVarF != null && jVarF.v("actionIotResponses")) {
                e eVarE = jVarF.s("actionIotResponses").e();
                ActionResponse actionResponse = new ActionResponse();
                actionResponse.setActionIotResponses(b(eVarE));
                arrayList.add(actionResponse);
            }
        }
        return arrayList;
    }

    public static List<DeviceGroup> d(e eVar) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            arrayList.add((DeviceGroup) Utils.B(eVar.s(i11).f(), DeviceGroup.class));
        }
        return arrayList;
    }
}
