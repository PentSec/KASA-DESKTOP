package com.tplink.libtpp2pstun.libs.udt.packets;

import ia0.k;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ControlPacket implements ia0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f71156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f71157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f71158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected byte[] f71159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f71160e;

    public enum ControlPacketType {
        CONNECTION_HANDSHAKE,
        KEEP_ALIVE,
        ACK,
        NAK,
        UNUNSED_1,
        SHUTDOWN,
        ACK2,
        MESSAGE_DROP_REQUEST,
        UNUNSED_2,
        UNUNSED_3,
        UNUNSED_4,
        UNUNSED_5,
        UNUNSED_6,
        UNUNSED_7,
        UNUNSED_8,
        USER_DEFINED
    }

    @Override // ia0.h
    public boolean A() {
        return true;
    }

    @Override // ia0.h
    public boolean K() {
        return true;
    }

    @Override // ia0.h
    public int N() {
        return this.f71156a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ia0.h other) {
        return (int) (m() - other.m());
    }

    public abstract byte[] b();

    protected long c() {
        return 0L;
    }

    byte[] d() {
        byte[] bArr = new byte[16];
        System.arraycopy(ja0.c.d(this.f71156a), 0, bArr, 0, 4);
        System.arraycopy(ja0.c.c(c()), 0, bArr, 4, 4);
        System.arraycopy(ja0.c.c(this.f71157b), 0, bArr, 8, 4);
        System.arraycopy(ja0.c.c(this.f71158c), 0, bArr, 12, 4);
        return bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ControlPacket controlPacket = (ControlPacket) obj;
        return this.f71156a == controlPacket.f71156a && this.f71158c == controlPacket.f71158c && this.f71157b == controlPacket.f71157b;
    }

    public void f(long destinationID) {
        this.f71158c = destinationID;
    }

    public void g(k session) {
        this.f71160e = session;
    }

    @Override // ia0.h
    public byte[] getEncoded() {
        byte[] bArrD = d();
        byte[] bArrB = b();
        int length = bArrD.length;
        if (bArrB != null) {
            length += bArrB.length;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(bArrD, 0, bArr, 0, bArrD.length);
        if (bArrB != null) {
            System.arraycopy(bArrB, 0, bArr, bArrD.length, bArrB.length);
        }
        return bArr;
    }

    @Override // ia0.h
    public k getSession() {
        return this.f71160e;
    }

    public void h(long timeStamp) {
        this.f71157b = timeStamp;
    }

    @Override // ia0.h
    public boolean j() {
        return false;
    }

    @Override // ia0.h
    public long m() {
        return -1L;
    }

    @Override // ia0.h
    public long s() {
        return this.f71158c;
    }
}
