package com.tplink.iot.viewmodel.iothub;

import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements df0.l {
    @Override // df0.l
    public final Object apply(Object obj) {
        return Boolean.valueOf(((LatestFirmwareInfo) obj).needToUpgrade());
    }
}
