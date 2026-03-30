package com.tplinkra.iot.networks;

/* JADX INFO: loaded from: classes7.dex */
public enum ExternalNetwork {
    tplink(true),
    google,
    nest,
    facebook,
    honeywell,
    ifttt,
    stripe,
    amazon,
    mock,
    samsung_smartthings,
    sapient;

    private boolean internal;

    ExternalNetwork() {
        this.internal = false;
    }

    public boolean isInternal() {
        return this.internal;
    }

    ExternalNetwork(boolean z11) {
        this.internal = z11;
    }
}
