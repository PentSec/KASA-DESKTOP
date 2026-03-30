package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: Acknowledgement.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends ControlPacket {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f71162g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f71163i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f71164k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f71165o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f71166p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f71167q;

    public a() {
        this.f71156a = ControlPacket.ControlPacketType.ACK.ordinal();
    }

    public void B(long roundTripTimeVar) {
        this.f71164k = roundTripTimeVar;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(ja0.c.c(this.f71162g));
            byteArrayOutputStream.write(ja0.c.c(this.f71163i));
            byteArrayOutputStream.write(ja0.c.c(this.f71164k));
            byteArrayOutputStream.write(ja0.c.c(this.f71165o));
            byteArrayOutputStream.write(ja0.c.c(this.f71166p));
            byteArrayOutputStream.write(ja0.c.c(this.f71167q));
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    protected long c() {
        return this.f71161f;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f71162g == aVar.f71162g && this.f71163i == aVar.f71163i && this.f71164k == aVar.f71164k && this.f71165o == aVar.f71165o && this.f71167q == aVar.f71167q && this.f71166p == aVar.f71166p;
    }

    void i(byte[] data) {
        this.f71162g = ja0.c.a(data, 0);
        if (data.length > 4) {
            this.f71163i = ja0.c.a(data, 4);
            this.f71164k = ja0.c.a(data, 8);
            this.f71165o = ja0.c.a(data, 12);
        }
        if (data.length > 16) {
            this.f71166p = ja0.c.a(data, 16);
            this.f71167q = ja0.c.a(data, 20);
        }
    }

    public long k() {
        return this.f71162g;
    }

    public long l() {
        return this.f71161f;
    }

    public long n() {
        return this.f71167q;
    }

    public long p() {
        return this.f71166p;
    }

    public long q() {
        return this.f71163i;
    }

    public long r() {
        return this.f71164k;
    }

    public void t(long ackNumber) {
        this.f71162g = ackNumber;
    }

    public void u(long ackSequenceNumber) {
        this.f71161f = ackSequenceNumber;
    }

    public void v(long bufferSiZe) {
        this.f71165o = bufferSiZe;
    }

    public void w(long estimatedLinkCapacity) {
        this.f71167q = estimatedLinkCapacity;
    }

    public void x(long packetReceiveRate) {
        this.f71166p = packetReceiveRate;
    }

    public void z(long RoundTripTime) {
        this.f71163i = RoundTripTime;
    }

    public a(long ackSeqNo, byte[] controlInformation) {
        this();
        this.f71161f = ackSeqNo;
        i(controlInformation);
    }
}
