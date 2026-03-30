package com.tplink.libtapoiotnetwork.bean.common.result;

import com.tplink.iot.cloud.bean.thing.common.ThingComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ComponentBean implements Serializable {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private EnumIoTComponent f67955id;

    @c("ver_code")
    private int version;

    public ComponentBean() {
    }

    public EnumIoTComponent getId() {
        return this.f67955id;
    }

    public int getVersion() {
        return this.version;
    }

    public void setId(EnumIoTComponent enumIoTComponent) {
        this.f67955id = enumIoTComponent;
    }

    public void setVersion(int i11) {
        this.version = i11;
    }

    public ComponentBean(ThingComponent thingComponent) {
        this.f67955id = EnumIoTComponent.fromComponentName(thingComponent.getId());
        this.version = thingComponent.getVerCode();
    }
}
