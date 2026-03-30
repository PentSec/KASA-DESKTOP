package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: BoostBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001¨\u0006\u0006"}, d2 = {"getDurationFromEndTime", "", "endTime", "", "getEndTimeFromDuration", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class BoostBeanKt {
    public static final int getDurationFromEndTime(long j11) {
        long j12 = 1000;
        return (int) (((j11 * j12) - System.currentTimeMillis()) / j12);
    }

    public static final long getEndTimeFromDuration(int i11) {
        return (System.currentTimeMillis() / ((long) 1000)) + ((long) i11);
    }
}
