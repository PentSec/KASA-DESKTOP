package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.util.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class AdsMediaSource$AdLoadException extends IOException {
    public static final int TYPE_AD = 0;
    public static final int TYPE_AD_GROUP = 1;
    public static final int TYPE_ALL_ADS = 2;
    public static final int TYPE_UNEXPECTED = 3;
    public final int type;

    private AdsMediaSource$AdLoadException(int type, Exception cause) {
        super(cause);
        this.type = type;
    }

    public static AdsMediaSource$AdLoadException createForAd(Exception error) {
        return new AdsMediaSource$AdLoadException(0, error);
    }

    public static AdsMediaSource$AdLoadException createForAdGroup(Exception error, int adGroupIndex) {
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("Failed to load ad group ");
        sb2.append(adGroupIndex);
        return new AdsMediaSource$AdLoadException(1, new IOException(sb2.toString(), error));
    }

    public static AdsMediaSource$AdLoadException createForAllAds(Exception error) {
        return new AdsMediaSource$AdLoadException(2, error);
    }

    public static AdsMediaSource$AdLoadException createForUnexpected(RuntimeException error) {
        return new AdsMediaSource$AdLoadException(3, error);
    }

    public RuntimeException getRuntimeExceptionForUnexpected() {
        a.g(this.type == 3);
        return (RuntimeException) a.e(getCause());
    }
}
