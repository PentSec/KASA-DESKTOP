package com.tplink.libtpnetwork.iprovider.tapo.iot.bulb;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import ze0.a;

/* JADX INFO: loaded from: classes6.dex */
public interface iTapoBulbProvider extends IProvider {
    a a(BaseALIoTDevice baseALIoTDevice, int i11);

    a n(BaseALIoTDevice baseALIoTDevice, AutoLightBean autoLightBean);

    a q(@NonNull BaseALIoTDevice baseALIoTDevice, @Nullable LightingEffectData lightingEffectData);

    a s(BaseALIoTDevice baseALIoTDevice, LightStateBean lightStateBean);
}
