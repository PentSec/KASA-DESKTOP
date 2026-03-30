package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;

/* JADX INFO: compiled from: Shutdown.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends ControlPacket {
    public h() {
        this.f71156a = ControlPacket.ControlPacketType.SHUTDOWN.ordinal();
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket, ia0.h
    public boolean A() {
        return false;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        return null;
    }
}
