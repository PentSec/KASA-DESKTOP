package com.tplink.hellotp.features.device.camera.mediaplayer;

import com.tplink.hellotp.features.device.camera.clipplayer.CameraClipPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.AbstractCameraMediaPlayerFragment;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.snapshotplayer.CameraSnapshotPlayerFragment;

/* JADX INFO: compiled from: MediaPlayerFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraClipPlayerFragment f12667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CameraSnapshotPlayerFragment f12668b;

    public AbstractCameraMediaPlayerFragment a(CameraMediaData cameraMediaData, AbstractCameraMediaPlayerFragment.d dVar) {
        AbstractCameraMediaPlayerFragment abstractCameraMediaPlayerFragment;
        if (cameraMediaData.f() == CameraMediaData.MediaType.SNAP_SHOT) {
            if (this.f12668b == null) {
                this.f12668b = CameraSnapshotPlayerFragment.wf(cameraMediaData);
            }
            abstractCameraMediaPlayerFragment = this.f12668b;
        } else {
            if (this.f12667a == null) {
                this.f12667a = CameraClipPlayerFragment.jf(cameraMediaData);
            }
            abstractCameraMediaPlayerFragment = this.f12667a;
        }
        abstractCameraMediaPlayerFragment.me(dVar);
        return abstractCameraMediaPlayerFragment;
    }
}
