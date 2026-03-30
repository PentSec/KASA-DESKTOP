package org.libpag;

import lk0.a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGMovie extends PAGImage {
    static {
        a.d("libpag");
        nativeInit();
    }

    private PAGMovie(long j11) {
        super(j11);
    }

    public static PAGMovie FromComposition(PAGComposition pAGComposition) {
        long jMakeFromComposition = MakeFromComposition(pAGComposition);
        if (jMakeFromComposition == 0) {
            return null;
        }
        return new PAGMovie(jMakeFromComposition);
    }

    public static PAGMovie FromVideoPath(String str) {
        long jMakeFromVideoPath = MakeFromVideoPath(str);
        if (jMakeFromVideoPath == 0) {
            return null;
        }
        return new PAGMovie(jMakeFromVideoPath);
    }

    private static native long MakeFromComposition(PAGComposition pAGComposition);

    private static native long MakeFromVideoPath(String str);

    private static native long MakeFromVideoPath(String str, long j11, long j12);

    private static native void nativeInit();

    public native long duration();

    public static PAGMovie FromVideoPath(String str, long j11, long j12) {
        long jMakeFromVideoPath = MakeFromVideoPath(str, j11, j12);
        if (jMakeFromVideoPath == 0) {
            return null;
        }
        return new PAGMovie(jMakeFromVideoPath);
    }
}
