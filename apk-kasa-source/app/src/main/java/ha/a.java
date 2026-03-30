package ha;

import android.content.Context;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;

/* JADX INFO: compiled from: AppSettingLocationContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void j8(Context context, List<DeviceContext> list);

    int l0(String str, String str2);

    Location u1();

    void w7(String str, String str2);
}
