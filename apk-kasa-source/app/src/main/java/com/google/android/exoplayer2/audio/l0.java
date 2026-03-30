package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: OpusUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class l0 {
    public static List<byte[]> a(byte[] header) {
        long jE = e(d(header));
        long jE2 = e(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(header);
        arrayList.add(b(jE));
        arrayList.add(b(jE2));
        return arrayList;
    }

    private static byte[] b(long value) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(value).array();
    }

    public static int c(byte[] header) {
        return header[9] & 255;
    }

    private static int d(byte[] header) {
        return (header[10] & 255) | ((header[11] & 255) << 8);
    }

    private static long e(long sampleCount) {
        return (sampleCount * 1000000000) / 48000;
    }
}
