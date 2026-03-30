package com.jcraft.jsch;

import androidx.databinding.library.baseAdapters.BR;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairDSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN DSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END DSA PRIVATE KEY-----");
    private static final byte[] sshdss = Util.str2byte("ssh-dss");
    private byte[] G_array;
    private byte[] P_array;
    private byte[] Q_array;
    private int key_size;
    private byte[] prv_array;
    private byte[] pub_array;

    public KeyPairDSA(JSch jSch) {
        this(jSch, null, null, null, null, null);
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(7, "invalid key format");
        KeyPairDSA keyPairDSA = new KeyPairDSA(jSch, bytes[1], bytes[2], bytes[3], bytes[4], bytes[5]);
        keyPairDSA.publicKeyComment = new String(bytes[6]);
        keyPairDSA.vendor = 0;
        return keyPairDSA;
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
        buffer.putString(sshdss);
        buffer.putString(this.P_array);
        buffer.putString(this.Q_array);
        buffer.putString(this.G_array);
        buffer.putString(this.pub_array);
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
            KeyPairGenDSA keyPairGenDSA = (KeyPairGenDSA) Class.forName(JSch.getConfig("keypairgen.dsa")).newInstance();
            keyPairGenDSA.init(i11);
            this.P_array = keyPairGenDSA.getP();
            this.Q_array = keyPairGenDSA.getQ();
            this.G_array = keyPairGenDSA.getG();
            this.pub_array = keyPairGenDSA.getY();
            this.prv_array = keyPairGenDSA.getX();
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
        return 1;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getKeyTypeName() {
        return sshdss;
    }

    @Override // com.jcraft.jsch.KeyPair
    byte[] getPrivateKey() {
        int iCountLength = countLength(1) + 1 + 1 + 1 + countLength(this.P_array.length) + this.P_array.length + 1 + countLength(this.Q_array.length) + this.Q_array.length + 1 + countLength(this.G_array.length) + this.G_array.length + 1 + countLength(this.pub_array.length) + this.pub_array.length + 1 + countLength(this.prv_array.length) + this.prv_array.length;
        byte[] bArr = new byte[countLength(iCountLength) + 1 + iCountLength];
        writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeSEQUENCE(bArr, 0, iCountLength), new byte[1]), this.P_array), this.Q_array), this.G_array), this.pub_array), this.prv_array);
        return bArr;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        byte[] bArr = this.P_array;
        if (bArr == null) {
            return null;
        }
        return Buffer.fromBytes(new byte[][]{sshdss, bArr, this.Q_array, this.G_array, this.pub_array}).buffer;
    }

    @Override // com.jcraft.jsch.KeyPair
    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureDSA signatureDSA = (SignatureDSA) Class.forName(JSch.getConfig("signature.dss")).newInstance();
            signatureDSA.init();
            signatureDSA.setPrvKey(this.prv_array, this.P_array, this.Q_array, this.G_array);
            signatureDSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{sshdss, signatureDSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    public Signature getVerifier() {
        try {
            SignatureDSA signatureDSA = (SignatureDSA) Class.forName(JSch.getConfig("signature.dss")).newInstance();
            signatureDSA.init();
            if (this.pub_array == null && this.P_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                this.P_array = buffer.getString();
                this.Q_array = buffer.getString();
                this.G_array = buffer.getString();
                this.pub_array = buffer.getString();
            }
            signatureDSA.setPubKey(this.pub_array, this.P_array, this.Q_array, this.G_array);
            return signatureDSA;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.jcraft.jsch.KeyPair
    boolean parse(byte[] bArr) {
        int i11;
        try {
            int i12 = this.vendor;
            if (i12 == 1) {
                if (bArr[0] == 48) {
                    return false;
                }
                Buffer buffer = new Buffer(bArr);
                buffer.getInt();
                this.P_array = buffer.getMPIntBits();
                this.G_array = buffer.getMPIntBits();
                this.Q_array = buffer.getMPIntBits();
                this.pub_array = buffer.getMPIntBits();
                this.prv_array = buffer.getMPIntBits();
                if (this.P_array != null) {
                    this.key_size = new BigInteger(this.P_array).bitLength();
                }
                return true;
            }
            if (i12 == 2) {
                Buffer buffer2 = new Buffer(bArr);
                buffer2.skip(bArr.length);
                try {
                    this.prv_array = buffer2.getBytes(1, "")[0];
                    return true;
                } catch (JSchException unused) {
                    return false;
                }
            }
            if (bArr[0] != 48) {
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
            this.P_array = bArr2;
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
            this.Q_array = bArr3;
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
            this.G_array = bArr4;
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
            this.pub_array = bArr5;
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
            this.prv_array = bArr6;
            System.arraycopy(bArr, i66, bArr6, 0, i67);
            if (this.P_array != null) {
                this.key_size = new BigInteger(this.P_array).bitLength();
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }

    public KeyPairDSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(jSch);
        this.key_size = 1024;
        this.P_array = bArr;
        this.Q_array = bArr2;
        this.G_array = bArr3;
        this.pub_array = bArr4;
        this.prv_array = bArr5;
        if (bArr != null) {
            this.key_size = new BigInteger(bArr).bitLength();
        }
    }
}
