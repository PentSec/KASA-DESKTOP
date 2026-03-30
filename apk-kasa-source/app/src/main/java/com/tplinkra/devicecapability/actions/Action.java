package com.tplinkra.devicecapability.actions;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.devicecapability.actions.response.ActionResponse;
import com.tplinkra.devicecapability.state.State;
import com.tplinkra.iot.devices.common.Protocol;
import java.lang.reflect.Type;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(ActionDeserializer.class)
public class Action {
    private transient String description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72553id;
    private Protocol protocol;
    private ActionRequest request;
    private ActionRequestSupplier requestSupplier;
    private ActionResponse response;
    private State state;
    private transient String title;

    public static final class ActionDeserializer implements g<Action> {
        private static final SDKLogger logger = SDKLogger.v(ActionDeserializer.class);
        private static final Gson gson = new Gson();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public Action deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            Class<? extends ActionRequest> cls;
            j jVarF = hVar.f();
            ActionRequest actionRequest = null;
            if (jVarF.v(StreamControlType.REQUEST)) {
                j jVarF2 = jVarF.y(StreamControlType.REQUEST).f();
                if (jVarF2.v(ActionRequest.TYPE_URI)) {
                    try {
                        actionRequest = (ActionRequest) gson.g(jVarF2, Class.forName(Utils.W(jVarF2, ActionRequest.TYPE_URI).replaceAll("\\.device\\.capability\\.", ".devicecapability.")));
                    } catch (ClassNotFoundException e11) {
                        logger.n(e11.getMessage(), e11);
                    }
                } else {
                    String strW = Utils.W(jVarF, "id");
                    if (Utils.k0(strW) && (cls = ActionsRequestMapping.requestClzMap.get(strW)) != null) {
                        actionRequest = (ActionRequest) gson.g(jVarF2, cls);
                    }
                }
            }
            Action action = new Action();
            action.setId(Utils.W(jVarF, "id"));
            String strW2 = Utils.W(jVarF, "protocol");
            if (!Utils.h0(strW2)) {
                action.setProtocol(Protocol.valueOf(strW2));
            }
            action.setRequest(actionRequest);
            return action;
        }
    }

    public static final class Builder {
        private String description;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72554id;
        private Protocol protocol;
        private ActionRequest request;
        private ActionRequestSupplier requestSupplier;
        private ActionResponse response;
        private State state;
        private String title;

        private Builder() {
        }

        public static Builder anAction() {
            return new Builder();
        }

        public Action build() {
            Action action = new Action();
            action.setId(this.f72554id);
            action.setTitle(this.title);
            action.setDescription(this.description);
            action.setRequestSupplier(this.requestSupplier);
            action.setProtocol(this.protocol);
            action.setRequest(this.request);
            action.setResponse(this.response);
            action.setState(this.state);
            return action;
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder id(String str) {
            this.f72554id = str;
            return this;
        }

        public Builder protocol(Protocol protocol) {
            this.protocol = protocol;
            return this;
        }

        public Builder request(ActionRequest actionRequest) {
            this.request = actionRequest;
            return this;
        }

        public Builder requestSupplier(ActionRequestSupplier actionRequestSupplier) {
            this.requestSupplier = actionRequestSupplier;
            return this;
        }

        public Builder response(ActionResponse actionResponse) {
            this.response = actionResponse;
            return this;
        }

        public Builder state(State state) {
            this.state = state;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public static Builder builder() {
        return Builder.anAction();
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f72553id;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public ActionRequest getRequest() {
        return this.request;
    }

    public ActionRequestSupplier getRequestSupplier() {
        return this.requestSupplier;
    }

    public ActionResponse getResponse() {
        return this.response;
    }

    public State getState() {
        return this.state;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(String str) {
        this.f72553id = str;
    }

    public void setProtocol(Protocol protocol) {
        this.protocol = protocol;
    }

    public void setRequest(ActionRequest actionRequest) {
        this.request = actionRequest;
    }

    public void setRequestSupplier(ActionRequestSupplier actionRequestSupplier) {
        this.requestSupplier = actionRequestSupplier;
    }

    public void setResponse(ActionResponse actionResponse) {
        this.response = actionResponse;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
