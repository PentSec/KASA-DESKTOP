package com.tplink.libtpnetwork.iprovider.base;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import ze0.a;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface iDeviceProvider extends IProvider {
    q<Boolean> J(BaseALIoTDevice baseALIoTDevice);

    a P(BaseALIoTDevice baseALIoTDevice, boolean z11);

    q<Boolean> a0(BaseALIoTDevice baseALIoTDevice);

    q<Boolean> g(BaseALIoTDevice baseALIoTDevice);

    q<Boolean> w(BaseALIoTDevice baseALIoTDevice);
}
