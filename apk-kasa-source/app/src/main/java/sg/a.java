package sg;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplinkra.iot.devices.common.LightMode;

/* JADX INFO: compiled from: CustomActionContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void V4(CustomAction customAction);

    void z4(CustomAction customAction, LightMode lightMode, @Nullable Integer num);
}
