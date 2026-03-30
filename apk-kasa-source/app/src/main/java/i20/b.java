package i20;

import android.content.Context;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.iprovider.tapo.camera.iTapoSubCameraDeviceProvider;

/* JADX INFO: compiled from: TapoSubCameraDeviceProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/tapocamerasubcamera/deviceRequest")
public class b implements iTapoSubCameraDeviceProvider {
    @Override // com.tplink.libtpnetwork.iprovider.base.iSubDeviceProvider
    public void h(@NonNull BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice instanceof ALCameraDevice) {
            ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDevice;
            ((CommonCameraRepository) d.e(baseALIoTDevice.getDeviceIdMD5(), CommonCameraRepository.class)).i1(aLCameraDevice.getHardwareVersion(), aLCameraDevice.getCameraComponent());
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.b("TapoSubCameraDeviceProvider init");
    }
}
