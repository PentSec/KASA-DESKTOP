package q80;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.iprovider.tapo.iot.iTapoSubIoTDeviceProvider;

/* JADX INFO: compiled from: EmptyTapoSubIoTDeviceProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements iTapoSubIoTDeviceProvider {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyTapoSubDeviceProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iSubDeviceProvider
    public void h(@NonNull BaseALIoTDevice baseALIoTDevice) {
    }
}
