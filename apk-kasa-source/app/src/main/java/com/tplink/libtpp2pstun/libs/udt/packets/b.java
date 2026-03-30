package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;

/* JADX INFO: compiled from: Acknowledgment2.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends ControlPacket {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f71168g = new byte[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71169f;

    public b() {
        this.f71156a = ControlPacket.ControlPacketType.ACK2.ordinal();
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket, ia0.h
    public boolean A() {
        return false;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        return f71168g;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    protected long c() {
        return this.f71169f;
    }

    public long k() {
        return this.f71169f;
    }

    public void l(long ackSequenceNumber) {
        this.f71169f = ackSequenceNumber;
    }

    public b(long ackSeqNo, byte[] controlInformation) {
        this();
        this.f71169f = ackSeqNo;
        i(controlInformation);
    }

    void i(byte[] data) {
    }
}
