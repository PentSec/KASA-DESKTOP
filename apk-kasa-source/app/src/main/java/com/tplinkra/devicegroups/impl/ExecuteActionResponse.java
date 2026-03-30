package com.tplinkra.devicegroups.impl;

import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicegroups.DeviceGroupsUtils;
import com.tplinkra.iot.common.Response;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(Deserializer.class)
public class ExecuteActionResponse extends Response {
    private List<ActionResponse> completedActions;
    private List<ActionResponse> failedActions;

    public static final class Deserializer implements g<ExecuteActionResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public ExecuteActionResponse deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF;
            if (hVar == null || (jVarF = hVar.f()) == null) {
                return null;
            }
            e eVarE = jVarF.v("completedActions") ? jVarF.y("completedActions").e() : null;
            e eVarE2 = jVarF.v("failedActions") ? jVarF.y("failedActions").e() : null;
            ExecuteActionResponse executeActionResponse = new ExecuteActionResponse();
            List<ActionResponse> arrayList = new ArrayList<>();
            List<ActionResponse> arrayList2 = new ArrayList<>();
            if (!Utils.g0(eVarE)) {
                arrayList = DeviceGroupsUtils.c(eVarE);
            }
            if (!Utils.g0(eVarE2)) {
                arrayList2 = DeviceGroupsUtils.c(eVarE2);
            }
            executeActionResponse.setCompletedActions(arrayList);
            executeActionResponse.setFailedActions(arrayList2);
            return executeActionResponse;
        }
    }

    public List<ActionResponse> getCompletedActions() {
        return this.completedActions;
    }

    public List<ActionResponse> getFailedActions() {
        return this.failedActions;
    }

    public void setCompletedActions(List<ActionResponse> list) {
        this.completedActions = list;
    }

    public void setFailedActions(List<ActionResponse> list) {
        this.failedActions = list;
    }
}
