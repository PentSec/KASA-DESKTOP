package com.tplink.libtpmediakitutility;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: loaded from: classes6.dex */
public class DecoderProperty {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f69889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f69890b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f69891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f69892b;

        public int a() {
            return this.f69892b;
        }

        public int b() {
            return this.f69891a;
        }

        public void c(int height) {
            this.f69892b = height;
        }

        public void d(int width) {
            this.f69891a = width;
        }
    }

    static {
        System.loadLibrary("native-utils-lib");
        f69889a = new byte[]{0, 0, 0, 1, 103, 77, 64, 40, -90, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE, 120, 2, 39, -27, -101, 32, 0, 0, 3, 0, 32, 0, 0, 3, 3, -48, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE};
        f69890b = new byte[]{0, 0, 0, 1, 104, -18, 60, DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE};
    }

    private native int[] parseH264Resolution(byte[] sps, int spsLength);

    private native int[] parseH265Resolution(byte[] sps, int spsLength);

    public void a(byte[] sps, a propertyVO) {
        int[] h264Resolution = parseH264Resolution(sps, sps.length);
        propertyVO.d(h264Resolution[0]);
        propertyVO.c(h264Resolution[1]);
    }

    public void b(byte[] sps, a propertyVO) {
        int[] h265Resolution = parseH265Resolution(sps, sps.length);
        propertyVO.d(h265Resolution[0]);
        propertyVO.c(h265Resolution[1]);
    }
}
