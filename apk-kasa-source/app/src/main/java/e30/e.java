package e30;

import android.content.Context;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider;
import ze0.q;

/* JADX INFO: compiled from: TapoSwitchProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapoiotswitch/deviceRequest")
public class e implements iTapoSwitchProvider {
    private WiFiSwitchRepository f0(BaseALIoTDevice baseALIoTDevice) {
        return (WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), WiFiSwitchRepository.class);
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    @Nullable
    public DoubleClickInfoBean M(String str) {
        return d30.b.c(str).p().getValue();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    public q<DoubleClickInfoBean> Q(String str) {
        return d30.b.c(str).o();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.switches.iTapoSwitchProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        return baseALIoTDevice.isTapoRemodelKasaDimmer() ? f0(baseALIoTDevice).D3(i11) : ze0.a.e();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.f("iTapoSwitchProvider", "TapoSwitchProvider init");
    }
}
