package com.tplink.iot.Utils;

import com.google.android.gms.common.internal.ImagesContract;

/* JADX INFO: compiled from: EventUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {
    public static String a(int i11) {
        return i11 != 0 ? i11 != 256 ? i11 != 16 ? i11 != 17 ? "invalid" : "upnp" : "P2P" : ImagesContract.LOCAL : "relay";
    }
}
