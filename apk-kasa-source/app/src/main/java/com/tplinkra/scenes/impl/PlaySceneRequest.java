package com.tplinkra.scenes.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.common.DeviceCondition;
import com.tplinkra.scenes.AbstractScene;

/* JADX INFO: loaded from: classes7.dex */
public class PlaySceneRequest extends Request {

    @Deprecated
    private String _id;
    private DeviceCondition exclude;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73513id;

    @Deprecated
    private IOTScene iotScene;

    @Deprecated
    public String _id() {
        return this._id;
    }

    public DeviceCondition getExclude() {
        return this.exclude;
    }

    public Long getId() {
        return this.f73513id;
    }

    @Deprecated
    public IOTScene getIotScene() {
        return this.iotScene;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractScene.playScene;
    }

    public void setExclude(DeviceCondition deviceCondition) {
        this.exclude = deviceCondition;
    }

    public void setId(Long l11) {
        this.f73513id = l11;
    }

    @Deprecated
    public void setIotScene(IOTScene iOTScene) {
        this.iotScene = iOTScene;
    }

    @Deprecated
    public void _id(String str) {
        this._id = str;
    }
}
