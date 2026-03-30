package de0;

import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: TDPPacket.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f74678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f74679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f74680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f74681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f74682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f74683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected byte[] f74686i;

    public b(byte b11, short s11, byte b12, String str) {
        byte[] bytes;
        this.f74686i = new byte[0];
        this.f74678a = b11;
        this.f74679b = (byte) 0;
        this.f74680c = s11;
        if (str != null) {
            bytes = str.getBytes();
            this.f74681d = (short) bytes.length;
        } else {
            this.f74681d = (short) 0;
            bytes = null;
        }
        this.f74682e = b12;
        this.f74683f = (byte) 0;
        this.f74684g = c();
        this.f74685h = TDPDefine.TDP_CHECKSUM_DEFAULT;
        this.f74686i = new byte[this.f74681d + 16];
        b();
        if (bytes != null) {
            System.arraycopy(bytes, 0, this.f74686i, 16, this.f74681d);
        }
        a();
    }

    private void a() {
        CRC32 crc32 = new CRC32();
        crc32.update(this.f74686i);
        int value = (int) crc32.getValue();
        this.f74685h = value;
        System.arraycopy(vb0.a.c(value), 0, this.f74686i, 12, 4);
    }

    private void b() {
        byte[] bArr = this.f74686i;
        byte[] bArr2 = {this.f74678a};
        System.arraycopy(bArr2, 0, bArr, 0, 1);
        bArr2[0] = this.f74679b;
        System.arraycopy(bArr2, 0, bArr, 1, 1);
        System.arraycopy(vb0.a.d(this.f74680c), 0, bArr, 2, 2);
        byte[] bArrD = vb0.a.d(this.f74681d);
        System.arraycopy(bArrD, 0, bArr, 4, 2);
        bArrD[0] = this.f74682e;
        System.arraycopy(bArrD, 0, bArr, 6, 1);
        bArrD[0] = this.f74683f;
        System.arraycopy(bArrD, 0, bArr, 7, 1);
        System.arraycopy(vb0.a.c(this.f74684g), 0, bArr, 8, 4);
        System.arraycopy(vb0.a.c(TDPDefine.TDP_CHECKSUM_DEFAULT), 0, bArr, 12, 4);
    }

    private int c() {
        return new Random().nextInt(268435456) + 0;
    }

    public static int j(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return vb0.a.g(bArr);
    }

    public static short k(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        return vb0.a.h(bArr);
    }

    public int d() {
        return this.f74685h;
    }

    public byte[] e() {
        return this.f74686i;
    }

    public short f() {
        return this.f74681d;
    }

    public byte g() {
        return this.f74683f;
    }

    public int h() {
        return this.f74684g;
    }

    public byte i() {
        return this.f74678a;
    }

    public b(ByteBuffer byteBuffer) {
        this.f74686i = new byte[0];
        this.f74678a = byteBuffer.get();
        this.f74679b = byteBuffer.get();
        this.f74680c = k(byteBuffer);
        this.f74681d = k(byteBuffer);
        this.f74682e = byteBuffer.get();
        this.f74683f = byteBuffer.get();
        this.f74684g = j(byteBuffer);
        this.f74685h = j(byteBuffer);
    }
}
