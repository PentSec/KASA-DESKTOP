package com.tplinkra.tpcommon.discovery.tdp;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes7.dex */
public class TDPPacket {
    private int checksum;
    protected byte[] data;
    private byte flags;
    private short operationCode;
    private short payloadLen;
    private byte reserved;
    private byte result;

    /* JADX INFO: renamed from: sn, reason: collision with root package name */
    private int f73660sn;
    private byte version;

    public TDPPacket(byte b11, byte b12) {
        this.data = new byte[0];
        this.version = b11;
        this.reserved = (byte) 0;
        if (b11 == 1) {
            this.operationCode = (short) 2;
        } else {
            this.operationCode = (short) 1;
        }
        this.payloadLen = (short) 0;
        this.flags = b12;
        this.result = (byte) 0;
        this.f73660sn = generateSN();
        this.checksum = TDPDefine.TDP_CHECKSUM_DEFAULT;
        this.data = new byte[16];
        fillHeader();
        fillChecksum();
    }

    private void fillChecksum() {
        CRC32 crc32 = new CRC32();
        crc32.update(this.data);
        int value = (int) crc32.getValue();
        this.checksum = value;
        System.arraycopy(ByteOrderUtils.htonl(value), 0, this.data, 12, 4);
    }

    private void fillHeader() {
        byte[] bArr = this.data;
        byte[] bArr2 = {this.version};
        System.arraycopy(bArr2, 0, bArr, 0, 1);
        bArr2[0] = this.reserved;
        System.arraycopy(bArr2, 0, bArr, 1, 1);
        System.arraycopy(ByteOrderUtils.htons(this.operationCode), 0, bArr, 2, 2);
        byte[] bArrHtons = ByteOrderUtils.htons(this.payloadLen);
        System.arraycopy(bArrHtons, 0, bArr, 4, 2);
        bArrHtons[0] = this.flags;
        System.arraycopy(bArrHtons, 0, bArr, 6, 1);
        bArrHtons[0] = this.result;
        System.arraycopy(bArrHtons, 0, bArr, 7, 1);
        System.arraycopy(ByteOrderUtils.htonl(this.f73660sn), 0, bArr, 8, 4);
        System.arraycopy(ByteOrderUtils.htonl(TDPDefine.TDP_CHECKSUM_DEFAULT), 0, bArr, 12, 4);
    }

    private int generateSN() {
        return new Random().nextInt(268435456) + 0;
    }

    public static int readIntField(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, i11, bArr2, 0, 4);
        return ByteOrderUtils.ntohl(bArr2);
    }

    public static short readShortField(byte[] bArr, int i11) {
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, i11, bArr2, 0, 2);
        return ByteOrderUtils.ntohs(bArr2);
    }

    public static String readStringField(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        try {
            return new String(bArr2, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public int getChecksum() {
        return this.checksum;
    }

    public byte[] getData() {
        return this.data;
    }

    public byte getFlags() {
        return this.flags;
    }

    public short getOperationCode() {
        return this.operationCode;
    }

    public short getPayloadLen() {
        return this.payloadLen;
    }

    public byte getReserved() {
        return this.reserved;
    }

    public byte getResult() {
        return this.result;
    }

    public int getSn() {
        return this.f73660sn;
    }

    public byte getVersion() {
        return this.version;
    }

    public void setChecksum(int i11) {
        this.checksum = i11;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setFlags(byte b11) {
        this.flags = b11;
    }

    public void setOperationCode(short s11) {
        this.operationCode = s11;
    }

    public void setPayloadLen(short s11) {
        this.payloadLen = s11;
    }

    public void setReserved(byte b11) {
        this.reserved = b11;
    }

    public void setResult(byte b11) {
        this.result = b11;
    }

    public void setSn(int i11) {
        this.f73660sn = i11;
    }

    public void setVersion(byte b11) {
        this.version = b11;
    }

    public static int readIntField(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ByteOrderUtils.ntohl(bArr);
    }

    public static short readShortField(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        return ByteOrderUtils.ntohs(bArr);
    }

    public TDPPacket(byte b11, byte b12, String str) {
        byte[] bytes;
        this.data = new byte[0];
        this.version = b11;
        this.reserved = (byte) 0;
        if (b11 == 1) {
            this.operationCode = (short) 2;
        } else {
            this.operationCode = (short) 1;
        }
        if (str != null) {
            bytes = str.getBytes();
            this.payloadLen = (short) bytes.length;
        } else {
            this.payloadLen = (short) 0;
            bytes = null;
        }
        this.flags = b12;
        this.result = (byte) 0;
        this.f73660sn = generateSN();
        this.checksum = TDPDefine.TDP_CHECKSUM_DEFAULT;
        this.data = new byte[this.payloadLen + 16];
        fillHeader();
        if (bytes != null) {
            System.arraycopy(bytes, 0, this.data, 16, this.payloadLen);
        }
        fillChecksum();
    }

    public TDPPacket(ByteBuffer byteBuffer) {
        this.data = new byte[0];
        this.version = byteBuffer.get();
        this.reserved = byteBuffer.get();
        this.operationCode = readShortField(byteBuffer);
        this.payloadLen = readShortField(byteBuffer);
        this.flags = byteBuffer.get();
        this.result = byteBuffer.get();
        this.f73660sn = readIntField(byteBuffer);
        this.checksum = readIntField(byteBuffer);
    }
}
