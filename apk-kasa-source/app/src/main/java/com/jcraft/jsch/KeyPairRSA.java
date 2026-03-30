package com.jcraft.jsch;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairRSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN RSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END RSA PRIVATE KEY-----");
    private static final byte[] sshrsa = Util.str2byte("ssh-rsa");
    private byte[] c_array;
    private byte[] ep_array;
    private byte[] eq_array;
    private int key_size;
    private byte[] n_array;
    private byte[] p_array;
    private byte[] prv_array;
    private byte[] pub_array;
    private byte[] q_array;

    public KeyPairRSA(JSch jSch) {
        this(jSch, null, null, null);
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(8, "invalid key format");
        KeyPairRSA keyPairRSA = new KeyPairRSA(jSch, bytes[1], bytes[2], bytes[3]);
        keyPairRSA.c_array = bytes[4];
        keyPairRSA.p_array = bytes[5];
        keyPairRSA.q_array = bytes[6];
        keyPairRSA.publicKeyComment = new String(bytes[7]);
        keyPairRSA.vendor = 0;
        return keyPairRSA;
    }

    private byte[] getCArray() {
        if (this.c_array == null) {
            this.c_array = new BigInteger(this.q_array).modInverse(new BigInteger(this.p_array)).toByteArray();
        }
        return this.c_array;
    }

    private byte[] getEPArray() {
        if (this.ep_array == null) {
            this.ep_array = new BigInteger(this.prv_array).mod(new BigInteger(this.p_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.ep_array;
    }

    private byte[] getEQArray() {
        if (this.eq_array == null) {
            this.eq_array = new BigInteger(this.prv_array).mod(new BigInteger(this.q_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.eq_array;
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
        buffer.putString(sshrsa);
        buffer.putString(this.n_array);
        buffer.putString(this.pub_array);
        buffer.putString(this.prv_array);
        buffer.putString(getCArray());
        buffer.putString(this.p_array);
        buffer.putString(this.q_array);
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
            KeyPairGenRSA keyPairGenRSA = (KeyPairGenRSA) Class.forName(JSch.getConfig("keypairgen.rsa")).newInstance();
            keyPairGenRSA.init(i11);
            this.pub_array = keyPairGenRSA.getE();
            this.prv_array = keyPairGenRSA.getD();
            this.n_array = keyPairGenRSA.getN();
            this.p_array = keyPairGenRSA.getP();
            this.q_array = keyPairGenRSA.getQ();
            this.ep_array = keyPairGenRSA.getEP();
            this.eq_array = keyPairGenRSA.getEQ();
            this.c_array = keyPairGenRSA.getC();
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
        return 2;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getKeyTypeName() {
        return sshrsa;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getPrivateKey() {
        int iCountLength = countLength(1) + 1 + 1 + 1 + countLength(this.n_array.length) + this.n_array.length + 1 + countLength(this.pub_array.length) + this.pub_array.length + 1 + countLength(this.prv_array.length) + this.prv_array.length + 1 + countLength(this.p_array.length) + this.p_array.length + 1 + countLength(this.q_array.length) + this.q_array.length + 1 + countLength(this.ep_array.length) + this.ep_array.length + 1 + countLength(this.eq_array.length) + this.eq_array.length + 1 + countLength(this.c_array.length) + this.c_array.length;
        byte[] bArr = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeSEQUENCE(bArr, 0, iCountLength), new byte[1]), this.n_array), this.pub_array), this.prv_array), this.p_array), this.q_array), this.ep_array), this.eq_array), this.c_array);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        byte[] bArr = this.pub_array;
        if (bArr == null) {
            return null;
        }
        return Buffer.fromBytes(new byte[][]{sshrsa, bArr, this.n_array}).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            signatureRSA.setPrvKey(this.prv_array, this.n_array);
            signatureRSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{sshrsa, signatureRSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            if (this.pub_array == null && this.n_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                this.pub_array = buffer.getString();
                this.n_array = buffer.getString();
            }
            signatureRSA.setPubKey(this.pub_array, this.n_array);
            return signatureRSA;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    boolean parse(byte[] bArr) {
        int i11;
        try {
            int i12 = this.vendor;
            if (i12 == 2) {
                Buffer buffer = new Buffer(bArr);
                buffer.skip(bArr.length);
                try {
                    byte[][] bytes = buffer.getBytes(4, "");
                    this.prv_array = bytes[0];
                    this.p_array = bytes[1];
                    this.q_array = bytes[2];
                    this.c_array = bytes[3];
                    getEPArray();
                    getEQArray();
                    return true;
                } catch (JSchException unused) {
                    return false;
                }
            }
            if (i12 == 1) {
                if (bArr[0] == 48) {
                    return false;
                }
                Buffer buffer2 = new Buffer(bArr);
                this.pub_array = buffer2.getMPIntBits();
                this.prv_array = buffer2.getMPIntBits();
                this.n_array = buffer2.getMPIntBits();
                buffer2.getMPIntBits();
                this.p_array = buffer2.getMPIntBits();
                this.q_array = buffer2.getMPIntBits();
                if (this.n_array != null) {
                    this.key_size = new BigInteger(this.n_array).bitLength();
                }
                getEPArray();
                getEQArray();
                getCArray();
                return true;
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
            this.n_array = bArr2;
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
            this.pub_array = bArr3;
            System.arraycopy(bArr, i37, bArr3, 0, i38);
            int i46 = i37 + i38 + 1;
            int i47 = i46 + 1;
            int i48 = bArr[i46] & 255;
            if ((i48 & 128) != 0) {
                int i49 = i48 & BR.liveTagVisible;
                int i51 = i47;
                int i52 = 0;
                while (true) {
                    int i53 = i49 - 1;
                    if (i49 <= 0) {
                        break;
                    }
                    int i54 = (i52 << 8) + (bArr[i51] & 255);
                    i51++;
                    i52 = i54;
                    i49 = i53;
                }
                i48 = i52;
                i47 = i51;
            }
            byte[] bArr4 = new byte[i48];
            this.prv_array = bArr4;
            System.arraycopy(bArr, i47, bArr4, 0, i48);
            int i55 = i47 + i48 + 1;
            int i56 = i55 + 1;
            int i57 = bArr[i55] & 255;
            if ((i57 & 128) != 0) {
                int i58 = i57 & BR.liveTagVisible;
                int i59 = 0;
                while (true) {
                    int i61 = i58 - 1;
                    if (i58 <= 0) {
                        break;
                    }
                    int i62 = i59 << 8;
                    int i63 = i56 + 1;
                    int i64 = (bArr[i56] & 255) + i62;
                    i58 = i61;
                    i59 = i64;
                    i56 = i63;
                }
                i57 = i59;
            }
            byte[] bArr5 = new byte[i57];
            this.p_array = bArr5;
            System.arraycopy(bArr, i56, bArr5, 0, i57);
            int i65 = i56 + i57 + 1;
            int i66 = i65 + 1;
            int i67 = bArr[i65] & 255;
            if ((i67 & 128) != 0) {
                int i68 = i67 & BR.liveTagVisible;
                int i69 = i66;
                int i71 = 0;
                while (true) {
                    int i72 = i68 - 1;
                    if (i68 <= 0) {
                        break;
                    }
                    int i73 = (i71 << 8) + (bArr[i69] & 255);
                    i69++;
                    i71 = i73;
                    i68 = i72;
                }
                i67 = i71;
                i66 = i69;
            }
            byte[] bArr6 = new byte[i67];
            this.q_array = bArr6;
            System.arraycopy(bArr, i66, bArr6, 0, i67);
            int i74 = i66 + i67 + 1;
            int i75 = i74 + 1;
            int i76 = bArr[i74] & 255;
            if ((i76 & 128) != 0) {
                int i77 = i76 & BR.liveTagVisible;
                int i78 = 0;
                while (true) {
                    int i79 = i77 - 1;
                    if (i77 <= 0) {
                        break;
                    }
                    int i81 = i78 << 8;
                    int i82 = i75 + 1;
                    int i83 = (bArr[i75] & 255) + i81;
                    i77 = i79;
                    i78 = i83;
                    i75 = i82;
                }
                i76 = i78;
            }
            byte[] bArr7 = new byte[i76];
            this.ep_array = bArr7;
            System.arraycopy(bArr, i75, bArr7, 0, i76);
            int i84 = i75 + i76 + 1;
            int i85 = i84 + 1;
            int i86 = bArr[i84] & 255;
            if ((i86 & 128) != 0) {
                int i87 = i86 & BR.liveTagVisible;
                int i88 = i85;
                int i89 = 0;
                while (true) {
                    int i91 = i87 - 1;
                    if (i87 <= 0) {
                        break;
                    }
                    int i92 = (i89 << 8) + (bArr[i88] & 255);
                    i88++;
                    i89 = i92;
                    i87 = i91;
                }
                i86 = i89;
                i85 = i88;
            }
            byte[] bArr8 = new byte[i86];
            this.eq_array = bArr8;
            System.arraycopy(bArr, i85, bArr8, 0, i86);
            int i93 = i85 + i86 + 1;
            int i94 = i93 + 1;
            int i95 = bArr[i93] & 255;
            if ((i95 & 128) != 0) {
                int i96 = i95 & BR.liveTagVisible;
                int i97 = 0;
                while (true) {
                    int i98 = i96 - 1;
                    if (i96 <= 0) {
                        break;
                    }
                    int i99 = i97 << 8;
                    int i100 = i94 + 1;
                    int i101 = (bArr[i94] & 255) + i99;
                    i96 = i98;
                    i97 = i101;
                    i94 = i100;
                }
                i95 = i97;
            }
            byte[] bArr9 = new byte[i95];
            this.c_array = bArr9;
            System.arraycopy(bArr, i94, bArr9, 0, i95);
            if (this.n_array != null) {
                this.key_size = new BigInteger(this.n_array).bitLength();
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public KeyPairRSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(jSch);
        this.key_size = 1024;
        this.n_array = bArr;
        this.pub_array = bArr2;
        this.prv_array = bArr3;
        if (bArr != null) {
            this.key_size = new BigInteger(bArr).bitLength();
        }
    }
}
