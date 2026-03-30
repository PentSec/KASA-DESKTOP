package m80;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: EmptyCommonDeviceProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iCommonDeviceProvider {
    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable R(Context context, String str) {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable V(Context context, String str) {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public boolean Y(DeviceContext deviceContext) {
        return false;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyCommonDeviceProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.commondevice.iCommonDeviceProvider
    public Drawable r(Context context, String str) {
        return null;
    }
}
