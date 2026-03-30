package com.tplink.libtpp2pstun.libs.udt.packets;

import com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NegativeAcknowledgement.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends ControlPacket {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<Integer> f71181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ByteArrayOutputStream f71182g;

    public f() {
        this.f71182g = new ByteArrayOutputStream();
        this.f71156a = ControlPacket.ControlPacketType.NAK.ordinal();
    }

    private List<Integer> n(byte[] lossInfo) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(lossInfo);
        byte[] bArr = new byte[4];
        while (byteBufferWrap.remaining() > 0) {
            bArr[0] = byteBufferWrap.get();
            bArr[1] = byteBufferWrap.get();
            bArr[2] = byteBufferWrap.get();
            bArr[3] = byteBufferWrap.get();
            byte b11 = bArr[0];
            boolean z11 = (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
            bArr[0] = (byte) (b11 & 127);
            int i11 = ByteBuffer.wrap(bArr).getInt();
            if (z11) {
                int i12 = byteBufferWrap.getInt();
                while (i11 <= i12) {
                    arrayList.add(Integer.valueOf(i11));
                    i11++;
                }
            } else {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return arrayList;
    }

    @Override // com.tplink.libtpp2pstun.libs.udt.packets.ControlPacket
    public byte[] b() {
        try {
            return this.f71182g.toByteArray();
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
        f fVar = (f) obj;
        List<Integer> listN = this.f71181f;
        if (listN == null) {
            listN = n(this.f71182g.toByteArray());
        }
        List<Integer> listN2 = fVar.f71181f;
        if (listN2 == null) {
            listN2 = fVar.n(fVar.f71182g.toByteArray());
        }
        return listN.equals(listN2);
    }

    public void i(long singleSequenceNumber) {
        try {
            this.f71182g.write(ja0.c.e(false, singleSequenceNumber));
        } catch (IOException unused) {
        }
    }

    public void k(long firstSequenceNumber, long lastSequenceNumber) {
        if (lastSequenceNumber - firstSequenceNumber == 0) {
            i(firstSequenceNumber);
            return;
        }
        byte[] bArrE = ja0.c.e(true, firstSequenceNumber);
        byte[] bArrE2 = ja0.c.e(false, lastSequenceNumber);
        try {
            this.f71182g.write(bArrE);
            this.f71182g.write(bArrE2);
        } catch (IOException unused) {
        }
    }

    public void l(List<Long> sequenceNumbers) {
        int i11 = 0;
        do {
            long jLongValue = sequenceNumbers.get(i11).longValue();
            int i12 = 0;
            long jLongValue2 = 0;
            do {
                i12++;
                i11++;
                if (i11 < sequenceNumbers.size()) {
                    jLongValue2 = sequenceNumbers.get(i11).longValue();
                }
            } while (jLongValue2 - jLongValue == i12);
            if (jLongValue2 == 0) {
                i(jLongValue);
            } else {
                k(jLongValue, sequenceNumbers.get(i11 - 1).longValue());
            }
        } while (i11 < sequenceNumbers.size());
    }

    public List<Integer> p() {
        return this.f71181f;
    }

    public f(byte[] controlInformation) {
        this();
        this.f71181f = n(controlInformation);
    }
}
