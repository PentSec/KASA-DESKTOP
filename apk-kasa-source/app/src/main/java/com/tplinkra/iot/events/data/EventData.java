package com.tplinkra.iot.events.data;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.google.gson.m;
import com.google.gson.n;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Type;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class EventData {

    @c("device_name")
    private String deviceName;
    private Boolean manual;
    private String source;
    private String typeUri = getClass().getName();
    private String userPlaceId;

    public static final class EventDataDeserializer implements g<EventData> {
        private static final SDKLogger logger = SDKLogger.v(EventDataDeserializer.class);
        private static final Gson gson = new Gson();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public EventData deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            Class cls;
            Class<?> cls2;
            EventData eventData;
            j jVarF = hVar.f();
            String strW = Utils.W(jVarF, "typeUri");
            if (strW == null && jVarF.v("video") && jVarF.v(RetrieveActivityRequest.DATA_TYPE_SNAPSHOT)) {
                strW = CameraEventData.class.getCanonicalName();
            }
            cls = EventData.class;
            if (Utils.h0(strW)) {
                eventData = (EventData) gson.g(jVarF, cls);
            } else {
                try {
                    cls2 = Class.forName(strW);
                } catch (ClassNotFoundException e11) {
                    logger.n(e11.getMessage(), e11);
                    cls2 = null;
                }
                eventData = (EventData) gson.g(jVarF, cls2 != null ? cls2 : EventData.class);
            }
            if (jVarF.v("device_name")) {
                String strM = Utils.M(Utils.W(jVarF, "device_name"), null);
                if (Utils.k0(strM)) {
                    if (eventData == null) {
                        eventData = new EventData();
                    }
                    if (Utils.h0(eventData.getDeviceName())) {
                        eventData.setDeviceName(strM);
                    }
                }
            }
            return eventData;
        }
    }

    public static final class EventDataSerializer implements n<EventData> {
        private static final Gson gson = new Gson();

        @Override // com.google.gson.n
        public h serialize(EventData eventData, Type type, m mVar) {
            return gson.A(eventData);
        }
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public Boolean getManual() {
        return this.manual;
    }

    public String getSource() {
        return this.source;
    }

    public String getTypeUri() {
        return this.typeUri;
    }

    public String getUserPlaceId() {
        return this.userPlaceId;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setManual(Boolean bool) {
        this.manual = bool;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setTypeUri(String str) {
        this.typeUri = str;
    }

    public void setUserPlaceId(String str) {
        this.userPlaceId = str;
    }
}
