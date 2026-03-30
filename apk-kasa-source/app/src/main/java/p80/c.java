package p80;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoSubCameraDeviceProvider;

/* JADX INFO: compiled from: EmptyTapoSubCameraDeviceProvider.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements iTapoSubCameraDeviceProvider {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("EmptyTapoSubCameraDeviceProvider init");
    }

    @Override // com.tplink.libtpnetwork.iprovider.base.iSubDeviceProvider
    public void h(@NonNull BaseALIoTDevice baseALIoTDevice) {
    }
}
