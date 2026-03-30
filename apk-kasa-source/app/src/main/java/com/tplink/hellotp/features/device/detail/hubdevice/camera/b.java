package com.tplink.hellotp.features.device.detail.hubdevice.camera;

import com.tplink.hellotp.features.device.detail.hubdevice.camera.alertsound.AlertSoundState;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.hub.impl.AudioFile;
import java.util.List;
import rb.d;

/* JADX INFO: compiled from: CameraHubDetailContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends d {
    void B0(boolean z11);

    void Cc(AlertSoundState alertSoundState);

    void T(IOTResponse iOTResponse);

    /* JADX INFO: renamed from: if */
    void mo87if(List<AudioFile> list);

    void k6(boolean z11);
}
