package e30;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libtpnetwork.iprovider.tapo.iot.sensor.iTapoSensorProvider;

/* JADX INFO: compiled from: TapoSensorProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapoiotsensor/deviceRequest")
public class c implements iTapoSensorProvider {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoSensorProvider init");
    }
}
