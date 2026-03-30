package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSirenConfig implements Serializable {
    private boolean isEnabled;
    private SirenDuration sirenDuration;
    private AlertSoundVolume.Setting sirenVolume;

    public CameraSirenConfig(boolean z11, AlertSoundVolume.Setting setting, int i11) {
        this.isEnabled = z11;
        this.sirenVolume = setting;
        this.sirenDuration = SirenDuration.fromValue(i11);
    }

    public SirenDuration getSirenDuration() {
        return this.sirenDuration;
    }

    public AlertSoundVolume.Setting getSirenVolume() {
        return this.sirenVolume;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }
}
