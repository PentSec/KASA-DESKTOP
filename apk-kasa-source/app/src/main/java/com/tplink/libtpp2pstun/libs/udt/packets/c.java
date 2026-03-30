package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import ia0.k;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: ConnectionHandshake.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends ControlPacket {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f71171g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f71172i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f71173k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f71174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f71175p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f71176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f71177r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long[] f71178s;

    public c() {
        this.f71170f = 4L;
        this.f71171g = 1L;
        this.f71172i = 0L;
        this.f71175p = 1L;
        this.f71177r = 0L;
        this.f71178s = new long[4];
        this.f71156a = ControlPacket.ControlPacketType.CONNECTION_HANDSHAKE.ordinal();
    }

    public void B(long[] srv) {
        this.f71178s = srv;
    }

    public void C(long socketID) {
        this.f71176q = socketID;
    }

    public void D(long socketType) {
        this.f71171g = socketType;
    }

    public void E(long udtVersion) {
        this.f71170f = udtVersion;
    }

    public void F(long cookie) {
        this.f71177r = cookie;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(24);
            byteArrayOutputStream.write(ja0.c.c(this.f71170f));
            byteArrayOutputStream.write(ja0.c.c(this.f71171g));
            byteArrayOutputStream.write(ja0.c.c(this.f71172i));
            byteArrayOutputStream.write(ja0.c.c(this.f71173k));
            byteArrayOutputStream.write(ja0.c.c(this.f71174o));
            byteArrayOutputStream.write(ja0.c.c(this.f71175p));
            byteArrayOutputStream.write(ja0.c.c(this.f71176q));
            byteArrayOutputStream.write(ja0.c.c(this.f71177r));
            for (int i11 = 0; i11 < 4; i11++) {
                byteArrayOutputStream.write(ja0.c.c(this.f71178s[i11]));
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f71175p == cVar.f71175p && this.f71172i == cVar.f71172i && this.f71174o == cVar.f71174o && this.f71173k == cVar.f71173k && this.f71176q == cVar.f71176q && this.f71171g == cVar.f71171g && this.f71170f == cVar.f71170f;
    }

    void i(byte[] data) {
        this.f71170f = ja0.c.a(data, 0);
        this.f71171g = ja0.c.a(data, 4);
        this.f71172i = ja0.c.a(data, 8);
        this.f71173k = ja0.c.a(data, 12);
        this.f71174o = ja0.c.a(data, 16);
        this.f71175p = ja0.c.a(data, 20);
        this.f71176q = ja0.c.a(data, 24);
        if (data.length > 28) {
            this.f71177r = ja0.c.a(data, 28);
        }
        if (data.length > 32) {
            this.f71178s[0] = ja0.c.a(data, 32);
            this.f71178s[1] = ja0.c.a(data, 34);
            this.f71178s[2] = ja0.c.a(data, 40);
            this.f71178s[3] = ja0.c.a(data, 44);
        }
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket, ia0.h
    public boolean j() {
        return true;
    }

    public long k() {
        return this.f71175p;
    }

    public long l() {
        return this.f71172i;
    }

    public long n() {
        return this.f71174o;
    }

    public long p() {
        return this.f71173k;
    }

    public long[] q() {
        return this.f71178s;
    }

    public long r() {
        return this.f71176q;
    }

    public long t() {
        return this.f71177r;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ConnectionHandshake [");
        sb2.append("connectionType=");
        sb2.append(this.f71175p);
        k session = getSession();
        if (session != null) {
            sb2.append(", ");
            sb2.append(session.d());
        }
        sb2.append(", mySocketID=");
        sb2.append(this.f71176q);
        sb2.append(", initialSeqNo=");
        sb2.append(this.f71172i);
        sb2.append(", packetSize=");
        sb2.append(this.f71173k);
        sb2.append(", maxFlowWndSize=");
        sb2.append(this.f71174o);
        sb2.append(", socketType=");
        sb2.append(this.f71171g);
        sb2.append(", destSocketID=");
        sb2.append(this.f71158c);
        if (this.f71177r > 0) {
            sb2.append(", cookie=");
            sb2.append(this.f71177r);
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void u(long connectionType) {
        this.f71175p = connectionType;
    }

    public void v(long initialSeqNo) {
        this.f71172i = initialSeqNo;
    }

    public void w(long maxFlowWndSize) {
        this.f71174o = maxFlowWndSize;
    }

    public void x(long packetSize) {
        this.f71173k = packetSize;
    }

    public void z(String addr) {
        if (addr.contains("0.0.0.0")) {
            try {
                addr = ma0.g.a().getHostAddress();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        this.f71178s = ma0.g.d(addr);
    }

    public c(byte[] controlInformation) {
        this();
        i(controlInformation);
    }
}
