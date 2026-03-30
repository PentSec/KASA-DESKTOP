package com.tplinkra.iot.common;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import java.lang.reflect.Type;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(ResponseDeserializer.class)
public abstract class Response {
    private String uri = getClass().getName();

    public static final class ResponseDeserializer implements g<Response> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final SDKLogger f72742a = SDKLogger.v(ResponseDeserializer.class);

        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF = hVar.f();
            if (!jVarF.v("data")) {
                return null;
            }
            j jVarU = jVarF.u("data");
            String strW = Utils.W(jVarU, ActionRequest.TYPE_URI);
            if (Utils.h0(strW)) {
                return null;
            }
            try {
                return (Response) Utils.B(jVarU, Class.forName(strW));
            } catch (ClassNotFoundException e11) {
                f72742a.n(Utils.A(e11), e11);
                return null;
            }
        }
    }

    public String getUri() {
        return this.uri;
    }
}
