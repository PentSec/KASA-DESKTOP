package com.tplinkra.scenes;

import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.scenes.impl.SceneControl;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public class InvokeSceneControl implements Callable<IOTResponse> {
    private SceneControl sceneControl;

    public InvokeSceneControl(SceneControl sceneControl) {
        this.sceneControl = sceneControl;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public IOTResponse call() throws Exception {
        IOTResponse iOTResponseInvoke = ((AbstractSmartDevice) DeviceFactory.resolve(this.sceneControl.getIotContext().getDeviceContext().getDeviceType(), this.sceneControl.getIotContext().getDeviceContext().getModel())).invoke(this.sceneControl);
        iOTResponseInvoke.setRequest(this.sceneControl);
        iOTResponseInvoke.setRequestId(this.sceneControl.getRequestId());
        return iOTResponseInvoke;
    }
}
