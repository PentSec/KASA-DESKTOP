package ab;

import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.mediaplayer.NavDirection;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;

/* JADX INFO: compiled from: MediaPlayerContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void D0(CameraMediaData cameraMediaData, NavDirection navDirection);

    void g1(CameraMediaData cameraMediaData, CameraActivityOptions cameraActivityOptions);

    void s0(CameraMediaData cameraMediaData);

    void t0(String str);
}
