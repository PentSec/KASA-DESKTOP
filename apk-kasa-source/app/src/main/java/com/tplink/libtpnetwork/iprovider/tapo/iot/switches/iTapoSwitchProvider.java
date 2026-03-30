package com.tplink.libtpnetwork.iprovider.tapo.iot.switches;

import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import ze0.a;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface iTapoSwitchProvider extends IProvider {
    @Nullable
    DoubleClickInfoBean M(String str);

    q<DoubleClickInfoBean> Q(String str);

    a a(BaseALIoTDevice baseALIoTDevice, int i11);
}
