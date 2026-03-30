package vb;

import androidx.annotation.Nullable;
import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRStatus;

/* JADX INFO: compiled from: CameraCommonDetailContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j extends com.tplink.hellotp.ui.mvp.c {
    void B6(CVRStatus cVRStatus, CameraCVRStatus cameraCVRStatus);

    void Mc(@Nullable CameraCVRStatus cameraCVRStatus);

    void Ne();

    void S5(boolean z11);

    void Sc(String str);

    void Tg();

    void W5(CVRStatus cVRStatus);

    void X();

    void e(boolean z11);

    void nd();

    void q3(int i11);

    void y6(boolean z11);

    void z2(@Nullable CVRStatus cVRStatus);
}
