package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "WIDTH_HEIGHT_4_3", "WIDTH_HEIGHT_16_9", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum VideoRatio {
    WIDTH_HEIGHT_4_3("4:3"),
    WIDTH_HEIGHT_16_9("16:9");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VideoRatio$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtapocameranetwork/model/VideoRatio;", "value", "", "getVideoRatio", "resolution", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final VideoRatio fromValue(String value) {
            if (value == null) {
                return VideoRatio.WIDTH_HEIGHT_16_9;
            }
            for (VideoRatio videoRatio : VideoRatio.values()) {
                VideoRatio videoRatio2 = VideoRatio.WIDTH_HEIGHT_4_3;
                if (j.c(value, videoRatio2.getValue())) {
                    return videoRatio2;
                }
            }
            return VideoRatio.WIDTH_HEIGHT_16_9;
        }

        public final VideoRatio getVideoRatio(String resolution) {
            j.h(resolution, "resolution");
            if (resolution.length() == 0) {
                return VideoRatio.WIDTH_HEIGHT_16_9;
            }
            List listM0 = StringsKt__StringsKt.m0(resolution, new String[]{"*"}, false, 0, 6, null);
            return Integer.parseInt((String) listM0.get(0)) / 4 == Integer.parseInt((String) listM0.get(1)) / 3 ? VideoRatio.WIDTH_HEIGHT_4_3 : VideoRatio.WIDTH_HEIGHT_16_9;
        }

        private Companion() {
        }
    }

    VideoRatio(String str) {
        this.value = str;
    }

    public static final VideoRatio fromValue(String str) {
        return INSTANCE.fromValue(str);
    }

    public static final VideoRatio getVideoRatio(String str) {
        return INSTANCE.getVideoRatio(str);
    }

    public final String getValue() {
        return this.value;
    }
}
