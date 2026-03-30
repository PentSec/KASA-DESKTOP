package com.tplink.libtpnetwork.iprovider.commondevice;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes6.dex */
public interface iCommonDeviceProvider extends IProvider {
    Drawable R(Context context, String str);

    Drawable V(Context context, String str);

    boolean Y(DeviceContext deviceContext);

    Drawable r(Context context, String str);
}
