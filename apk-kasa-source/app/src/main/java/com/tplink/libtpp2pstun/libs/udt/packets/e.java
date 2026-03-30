package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: MessageDropRequest.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends ControlPacket {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f71180g;

    public e() {
        this.f71156a = ControlPacket.ControlPacketType.MESSAGE_DROP_REQUEST.ordinal();
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(ja0.c.c(this.f71179f));
            byteArrayOutputStream.write(ja0.c.c(this.f71180g));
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
        e eVar = (e) obj;
        return this.f71179f == eVar.f71179f && this.f71180g == eVar.f71180g;
    }

    void i(byte[] data) {
        this.f71179f = ja0.c.a(data, 0);
        this.f71180g = ja0.c.a(data, 4);
    }

    public e(byte[] controlInformation) {
        this();
        i(controlInformation);
    }
}
