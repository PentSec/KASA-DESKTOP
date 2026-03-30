package r80;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider;

/* JADX INFO: compiled from: EmptyTapoBulbProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements iTapoBulbProvider {
    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a a(BaseALIoTDevice baseALIoTDevice, int i11) {
        return ze0.a.e();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyTapoBulbProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a n(BaseALIoTDevice baseALIoTDevice, AutoLightBean autoLightBean) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a q(@NonNull BaseALIoTDevice baseALIoTDevice, @Nullable LightingEffectData lightingEffectData) {
        return ze0.a.e();
    }

    @Override // com.tplink.libtpnetwork.iprovider.tapo.iot.bulb.iTapoBulbProvider
    public ze0.a s(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean) {
        return ze0.a.e();
    }
}
