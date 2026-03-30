package t80;

import android.content.Context;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider;
import ze0.q;

/* JADX INFO: compiled from: EmptyTapoSwitchProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iTapoSwitchProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    @Nullable
    public DoubleClickInfoBean M(String str) {
        return null;
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    public q<DoubleClickInfoBean> Q(String str) {
        return q.K();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        return ze0.a.e();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.f("iTapoSwitchProvider", "EmptyTapoSwitchProvider init");
    }
}
