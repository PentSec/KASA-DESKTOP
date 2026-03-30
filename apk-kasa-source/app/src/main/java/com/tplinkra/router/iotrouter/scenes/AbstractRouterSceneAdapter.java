package com.tplinkra.router.iotrouter.scenes;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.router.iotrouter.scenes.impl.GetSoapMessageRequest;
import com.tplinkra.router.iotrouter.scenes.impl.GetSoapMessageResponse;
import com.tplinkra.router.iotrouter.scenes.impl.ListScenesRequest;
import com.tplinkra.router.iotrouter.scenes.impl.ListScenesResponse;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRouterSceneAdapter extends Base implements RouterSceneAdapter {
    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "scenes/iotrouter";
    }

    public IOTResponse<GetSoapMessageResponse> getSoapMessage(IOTRequest<GetSoapMessageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListScenesResponse> listScenes(IOTRequest<ListScenesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals("getSoapMessage")) {
            return getSoapMessage(iOTRequest);
        }
        if (method.equals(AbstractScene.listScenes)) {
            return listScenes(iOTRequest);
        }
        return null;
    }
}
