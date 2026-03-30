package com.tplinkra.iot.util;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class JsonIotRequestExtractor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f72976a;

    public JsonIotRequestExtractor(j jVar) {
        this.f72976a = jVar;
    }

    private void a(j jVar) {
        if (jVar == null || jVar.v("parentDeviceContext") || !jVar.v("parent")) {
            return;
        }
        jVar.o("parentDeviceContext", jVar.y("parent").f());
    }

    public j getActorContext() {
        if (this.f72976a == null) {
            return null;
        }
        j iotContext = getIotContext();
        if (iotContext != null) {
            if (iotContext.v("actorContext")) {
                return iotContext.u("actorContext");
            }
            if (iotContext.v("actor")) {
                return iotContext.u("actor");
            }
            return null;
        }
        if (this.f72976a.v("actorContext")) {
            return this.f72976a.u("actorContext");
        }
        if (this.f72976a.v("actor")) {
            return this.f72976a.u("actor");
        }
        return null;
    }

    public j getAdminContext() {
        if (this.f72976a == null) {
            return null;
        }
        j iotContext = getIotContext();
        if (iotContext != null) {
            if (iotContext.v("adminContext")) {
                return iotContext.u("adminContext");
            }
            if (iotContext.v("admin")) {
                return iotContext.u("admin");
            }
            return null;
        }
        if (this.f72976a.v("admin")) {
            return this.f72976a.u("admin");
        }
        if (this.f72976a.v("adminContext")) {
            return this.f72976a.u("adminContext");
        }
        return null;
    }

    public String getCorrelationId() {
        return Utils.W(this.f72976a, "correlationId");
    }

    public j getDeviceContext() {
        j jVarU = null;
        if (this.f72976a == null) {
            return null;
        }
        j iotContext = getIotContext();
        if (iotContext != null) {
            if (iotContext.v("deviceContext")) {
                jVarU = iotContext.u("deviceContext");
            } else if (iotContext.v("device")) {
                jVarU = iotContext.u("device");
            }
        } else if (this.f72976a.v("deviceContext")) {
            jVarU = this.f72976a.u("deviceContext");
        } else if (this.f72976a.v("device")) {
            jVarU = this.f72976a.u("device");
        }
        a(jVarU);
        return jVarU;
    }

    public j getIotContext() {
        j jVar = this.f72976a;
        if (jVar != null && jVar.v("iotContext")) {
            return this.f72976a.u("iotContext");
        }
        return null;
    }

    public j getJsonRequest() {
        return this.f72976a;
    }

    public String getMethod() {
        return Utils.W(this.f72976a, FirebaseAnalytics.Param.METHOD);
    }

    public String getModule() {
        return Utils.W(this.f72976a, "module");
    }

    public String getRequestId() {
        return Utils.W(this.f72976a, "requestId");
    }

    public j getTestContext() {
        j jVar = this.f72976a;
        if (jVar == null) {
            return null;
        }
        if (jVar.v("testContext")) {
            return this.f72976a.u("testContext");
        }
        if (this.f72976a.v(PlaySelectAudioParams.TYPE_TEST)) {
            return this.f72976a.u(PlaySelectAudioParams.TYPE_TEST);
        }
        return null;
    }

    public j getUserContext() {
        if (this.f72976a == null) {
            return null;
        }
        j iotContext = getIotContext();
        if (iotContext != null) {
            if (iotContext.v("userContext")) {
                return iotContext.u("userContext");
            }
            if (iotContext.v("user")) {
                return iotContext.u("user");
            }
            return null;
        }
        if (this.f72976a.v("user")) {
            return this.f72976a.u("user");
        }
        if (this.f72976a.v("userContext")) {
            return this.f72976a.u("userContext");
        }
        return null;
    }
}
