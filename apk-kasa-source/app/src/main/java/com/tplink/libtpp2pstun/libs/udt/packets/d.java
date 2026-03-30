package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;

/* JADX INFO: compiled from: KeepAlive.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends ControlPacket {
    public d() {
        this.f71156a = ControlPacket.ControlPacketType.KEEP_ALIVE.ordinal();
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        return null;
    }
}
