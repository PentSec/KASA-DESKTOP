package com.tplink.iot.Utils.iot;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: CommonDeviceProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/commondevicehome/deviceRequest")
public class n implements iCommonDeviceProvider {
    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable R(Context context, String str) {
        return context.getDrawable(com.tplink.libbaseui.base.core.m.i() ? com.tplink.iot.view.smart.utils.g.b(str) : com.tplink.iot.view.smart.utils.h.p(str));
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable V(Context context, String str) {
        return q.d(context, str);
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public boolean Y(DeviceContext deviceContext) {
        return td0.b.s(deviceContext);
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable r(Context context, String str) {
        return context.getDrawable(PredefinedEffectsAdapter.d0(str).getImgId());
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
