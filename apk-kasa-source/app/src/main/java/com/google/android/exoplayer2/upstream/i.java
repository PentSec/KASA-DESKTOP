package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6556d;

        public a(int numberOfLocations, int numberOfExcludedLocations, int numberOfTracks, int numberOfExcludedTracks) {
            this.f6553a = numberOfLocations;
            this.f6554b = numberOfExcludedLocations;
            this.f6555c = numberOfTracks;
            this.f6556d = numberOfExcludedTracks;
        }

        public boolean a(int type) {
            if (type == 1) {
                if (this.f6553a - this.f6554b <= 1) {
                    return false;
                }
            } else if (this.f6555c - this.f6556d <= 1) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6558b;

        public b(int type, long exclusionDurationMs) {
            com.google.android.exoplayer2.util.a.a(exclusionDurationMs >= 0);
            this.f6557a = type;
            this.f6558b = exclusionDurationMs;
        }
    }

    /* JADX INFO: compiled from: LoadErrorHandlingPolicy.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d3.h f6559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d3.i f6560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f6561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f6562d;

        public c(d3.h loadEventInfo, d3.i mediaLoadData, IOException exception, int errorCount) {
            this.f6559a = loadEventInfo;
            this.f6560b = mediaLoadData;
            this.f6561c = exception;
            this.f6562d = errorCount;
        }
    }

    long a(c loadErrorInfo);

    @Nullable
    b b(a fallbackOptions, c loadErrorInfo);

    int d(int dataType);

    default void c(long loadTaskId) {
    }
}
