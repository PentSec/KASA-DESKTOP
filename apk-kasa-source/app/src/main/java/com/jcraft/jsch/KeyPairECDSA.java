package com.jcraft.jsch;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairECDSA extends KeyPair {
    private int key_size;
    private byte[] name;
    private byte[] prv_array;
    private byte[] r_array;
    private byte[] s_array;
    private static byte[][] oids = {new byte[]{6, 8, 42, -122, 72, -50, HttpConstants.EQUALS, 3, 1, 7}, new byte[]{6, 5, 43, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 4, 0, 34}, new byte[]{6, 5, 43, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 4, 0, BinaryMemcacheOpcodes.GATK}};
    private static String[] names = {"nistp256", "nistp384", "nistp521"};
    private static final byte[] begin = Util.str2byte("-----BEGIN EC PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END EC PRIVATE KEY-----");

    public KeyPairECDSA(JSch jSch) {
        this(jSch, null, null, null, null);
    }

    static byte[][] fromPoint(byte[] bArr) {
        int i11 = 0;
        while (bArr[i11] != 4) {
            i11++;
        }
        int i12 = i11 + 1;
        int length = (bArr.length - i12) / 2;
        byte[] bArr2 = new byte[length];
        int length2 = (bArr.length - i12) / 2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, i12, bArr2, 0, length);
        System.arraycopy(bArr, i12 + length, bArr3, 0, length2);
        return new byte[][]{bArr2, bArr3};
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(5, "invalid key format");
        byte[] bArr = bytes[1];
        byte[][] bArrFromPoint = fromPoint(bytes[2]);
        KeyPairECDSA keyPairECDSA = new KeyPairECDSA(jSch, bArr, bArrFromPoint[0], bArrFromPoint[1], bytes[3]);
        keyPairECDSA.publicKeyComment = new String(bytes[4]);
        keyPairECDSA.vendor = 0;
        return keyPairECDSA;
    }

    static byte[] toPoint(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + 1 + bArr2.length];
        bArr3[0] = 4;
        System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length + 1, bArr2.length);
        return bArr3;
    }

    @Override // com.jcraft.jsch.KeyPair
    public void dispose() {
        super.dispose();
        Util.bzero(this.prv_array);
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] forSSHAgent() throws JSchException {
        if (isEncrypted()) {
            throw new JSchException("key is encrypted.");
        }
        Buffer buffer = new Buffer();
        buffer.putString(Util.str2byte("ecdsa-sha2-" + new String(this.name)));
        buffer.putString(this.name);
        buffer.putString(toPoint(this.r_array, this.s_array));
        buffer.putString(this.prv_array);
        buffer.putString(Util.str2byte(this.publicKeyComment));
        int length = buffer.getLength();
        byte[] bArr = new byte[length];
        buffer.getByte(bArr, 0, length);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    void generate(int i11) throws JSchException {
        this.key_size = i11;
        try {
            KeyPairGenECDSA keyPairGenECDSA = (KeyPairGenECDSA) Class.forName(JSch.getConfig("keypairgen.ecdsa")).newInstance();
            keyPairGenECDSA.init(i11);
            this.prv_array = keyPairGenECDSA.getD();
            this.r_array = keyPairGenECDSA.getR();
            this.s_array = keyPairGenECDSA.getS();
            String[] strArr = names;
            byte[] bArr = this.prv_array;
            this.name = Util.str2byte(strArr[bArr.length >= 64 ? (char) 2 : bArr.length >= 48 ? (char) 1 : (char) 0]);
        } catch (Exception e11) {
            throw new JSchException(e11.toString(), e11);
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getBegin() {
        return begin;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getEnd() {
        return end;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeySize() {
        return this.key_size;
    }

    @Override // com.jcraft.jsch.KeyPair
    public int getKeyType() {
        return 3;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getKeyTypeName() {
        return Util.str2byte("ecdsa-sha2-" + new String(this.name));
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getPrivateKey() {
        byte[] bArr = {1};
        byte[][] bArr2 = oids;
        byte[] bArr3 = this.r_array;
        byte[] bArr4 = bArr2[bArr3.length >= 64 ? (char) 2 : bArr3.length >= 48 ? (char) 1 : (char) 0];
        byte[] point = toPoint(bArr3, this.s_array);
        int i11 = ((point.length + 1) & 128) == 0 ? 3 : 4;
        int length = point.length + i11;
        byte[] bArr5 = new byte[length];
        System.arraycopy(point, 0, bArr5, i11, point.length);
        bArr5[0] = 3;
        if (i11 == 3) {
            bArr5[1] = (byte) (point.length + 1);
        } else {
            bArr5[1] = DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE;
            bArr5[2] = (byte) (point.length + 1);
        }
        int iCountLength = countLength(1) + 1 + 1 + 1 + countLength(this.prv_array.length) + this.prv_array.length + 1 + countLength(bArr4.length) + bArr4.length + 1 + countLength(length) + length;
        byte[] bArr6 = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeDATA(bArr6, (byte) -95, writeDATA(bArr6, (byte) -96, writeOCTETSTRING(bArr6, writeINTEGER(bArr6, writeSEQUENCE(bArr6, 0, iCountLength), bArr), this.prv_array), bArr4), bArr5);
        return bArr6;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        if (this.r_array == null) {
            return null;
        }
        byte[] bArr = this.r_array;
        byte[] bArr2 = new byte[bArr.length + 1 + this.s_array.length];
        byte[][] bArr3 = {Util.str2byte("ecdsa-sha2-" + new String(this.name)), this.name, bArr2};
        bArr2[0] = 4;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        byte[] bArr4 = this.s_array;
        System.arraycopy(bArr4, 0, bArr3[2], this.r_array.length + 1, bArr4.length);
        return Buffer.fromBytes(bArr3).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + new String(this.name))).newInstance();
            signatureECDSA.init();
            signatureECDSA.setPrvKey(this.prv_array);
            signatureECDSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{Util.str2byte("ecdsa-sha2-" + new String(this.name)), signatureECDSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + new String(this.name))).newInstance();
            signatureECDSA.init();
            if (this.r_array == null && this.s_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                buffer.getString();
                byte[][] bArrFromPoint = fromPoint(buffer.getString());
                this.r_array = bArrFromPoint[0];
                this.s_array = bArrFromPoint[1];
            }
            signatureECDSA.setPubKey(this.r_array, this.s_array);
            return signatureECDSA;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    boolean parse(byte[] bArr) {
        int i11;
        try {
            int i12 = this.vendor;
            if (i12 == 1 || i12 == 2 || bArr[0] != 48) {
                return false;
            }
            int i13 = bArr[1] & 255;
            if ((i13 & 128) != 0) {
                int i14 = i13 & BR.liveTagVisible;
                i11 = 2;
                while (true) {
                    int i15 = i14 - 1;
                    if (i14 <= 0) {
                        break;
                    }
                    int i16 = i11 + 1;
                    byte b11 = bArr[i11];
                    i11 = i16;
                    i14 = i15;
                }
            } else {
                i11 = 2;
            }
            if (bArr[i11] != 2) {
                return false;
            }
            int i17 = i11 + 1;
            int i18 = i17 + 1;
            int i19 = bArr[i17] & 255;
            if ((i19 & 128) != 0) {
                int i21 = i19 & BR.liveTagVisible;
                int i22 = 0;
                while (true) {
                    int i23 = i21 - 1;
                    if (i21 <= 0) {
                        break;
                    }
                    int i24 = i22 << 8;
                    int i25 = i18 + 1;
                    int i26 = (bArr[i18] & 255) + i24;
                    i21 = i23;
                    i22 = i26;
                    i18 = i25;
                }
                i19 = i22;
            }
            int i27 = i18 + i19 + 1;
            int i28 = i27 + 1;
            int i29 = bArr[i27] & 255;
            if ((i29 & 128) != 0) {
                int i31 = i29 & BR.liveTagVisible;
                int i32 = i28;
                int i33 = 0;
                while (true) {
                    int i34 = i31 - 1;
                    if (i31 <= 0) {
                        break;
                    }
                    int i35 = (i33 << 8) + (bArr[i32] & 255);
                    i32++;
                    i33 = i35;
                    i31 = i34;
                }
                i29 = i33;
                i28 = i32;
            }
            byte[] bArr2 = new byte[i29];
            this.prv_array = bArr2;
            System.arraycopy(bArr, i28, bArr2, 0, i29);
            int i36 = i28 + i29 + 1;
            int i37 = i36 + 1;
            int i38 = bArr[i36] & 255;
            if ((i38 & 128) != 0) {
                int i39 = i38 & BR.liveTagVisible;
                int i41 = 0;
                while (true) {
                    int i42 = i39 - 1;
                    if (i39 <= 0) {
                        break;
                    }
                    int i43 = i41 << 8;
                    int i44 = i37 + 1;
                    int i45 = (bArr[i37] & 255) + i43;
                    i39 = i42;
                    i41 = i45;
                    i37 = i44;
                }
                i38 = i41;
            }
            byte[] bArr3 = new byte[i38];
            System.arraycopy(bArr, i37, bArr3, 0, i38);
            int i46 = i37 + i38;
            int i47 = 0;
            while (true) {
                byte[][] bArr4 = oids;
                if (i47 >= bArr4.length) {
                    break;
                }
                if (Util.array_equals(bArr4[i47], bArr3)) {
                    this.name = Util.str2byte(names[i47]);
                    break;
                }
                i47++;
            }
            int i48 = i46 + 1;
            int i49 = i48 + 1;
            int i51 = bArr[i48] & 255;
            if ((i51 & 128) != 0) {
                int i52 = i51 & BR.liveTagVisible;
                int i53 = i49;
                int i54 = 0;
                while (true) {
                    int i55 = i52 - 1;
                    if (i52 <= 0) {
                        break;
                    }
                    int i56 = (i54 << 8) + (bArr[i53] & 255);
                    i53++;
                    i54 = i56;
                    i52 = i55;
                }
                i51 = i54;
                i49 = i53;
            }
            byte[] bArr5 = new byte[i51];
            System.arraycopy(bArr, i49, bArr5, 0, i51);
            byte[][] bArrFromPoint = fromPoint(bArr5);
            this.r_array = bArrFromPoint[0];
            this.s_array = bArrFromPoint[1];
            byte[] bArr6 = this.prv_array;
            if (bArr6 != null) {
                this.key_size = bArr6.length >= 64 ? 521 : bArr6.length >= 48 ? 384 : 256;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public KeyPairECDSA(JSch jSch, byte[] bArr) {
        this(jSch, null, null, null, null);
        if (bArr != null) {
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 11, bArr2, 0, 8);
            if (Util.array_equals(bArr2, Util.str2byte("nistp384"))) {
                this.key_size = 384;
                this.name = bArr2;
            }
            if (Util.array_equals(bArr2, Util.str2byte("nistp521"))) {
                this.key_size = 521;
                this.name = bArr2;
            }
        }
    }

    public KeyPairECDSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(jSch);
        this.name = Util.str2byte(names[0]);
        int i11 = 256;
        this.key_size = 256;
        if (bArr != null) {
            this.name = bArr;
        }
        this.r_array = bArr2;
        this.s_array = bArr3;
        this.prv_array = bArr4;
        if (bArr4 != null) {
            if (bArr4.length >= 64) {
                i11 = 521;
            } else if (bArr4.length >= 48) {
                i11 = 384;
            }
            this.key_size = i11;
        }
    }
}
