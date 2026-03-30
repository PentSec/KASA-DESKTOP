package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: compiled from: PacketFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static ControlPacket a(byte[] encodedData, int length) {
        int iB = ja0.c.b(encodedData, 0);
        long jA = ja0.c.a(encodedData, 4);
        long jA2 = ja0.c.a(encodedData, 8);
        long jA3 = ja0.c.a(encodedData, 12);
        int i11 = length - 16;
        byte[] bArr = new byte[i11];
        System.arraycopy(encodedData, 16, bArr, 0, i11);
        ControlPacket cVar = ControlPacket.ControlPacketType.CONNECTION_HANDSHAKE.ordinal() == iB ? new c(bArr) : ControlPacket.ControlPacketType.KEEP_ALIVE.ordinal() == iB ? new d() : ControlPacket.ControlPacketType.ACK.ordinal() == iB ? new a(jA, bArr) : ControlPacket.ControlPacketType.NAK.ordinal() == iB ? new f(bArr) : ControlPacket.ControlPacketType.SHUTDOWN.ordinal() == iB ? new h() : ControlPacket.ControlPacketType.ACK2.ordinal() == iB ? new b(jA, bArr) : ControlPacket.ControlPacketType.MESSAGE_DROP_REQUEST.ordinal() == iB ? new e(bArr) : ControlPacket.ControlPacketType.USER_DEFINED.ordinal() == iB ? new i(bArr) : null;
        if (cVar != null) {
            cVar.h(jA2);
            cVar.f(jA3);
        }
        return cVar;
    }

    public static ia0.h b(byte[] encodedData, int length) {
        return (encodedData[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? a(encodedData, length) : new ja0.a(encodedData, length);
    }
}
