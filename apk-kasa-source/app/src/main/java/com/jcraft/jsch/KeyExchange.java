package com.jcraft.jsch;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyExchange {
    static final int PROPOSAL_COMP_ALGS_CTOS = 6;
    static final int PROPOSAL_COMP_ALGS_STOC = 7;
    static final int PROPOSAL_ENC_ALGS_CTOS = 2;
    static final int PROPOSAL_ENC_ALGS_STOC = 3;
    static final int PROPOSAL_KEX_ALGS = 0;
    static final int PROPOSAL_LANG_CTOS = 8;
    static final int PROPOSAL_LANG_STOC = 9;
    static final int PROPOSAL_MAC_ALGS_CTOS = 4;
    static final int PROPOSAL_MAC_ALGS_STOC = 5;
    static final int PROPOSAL_MAX = 10;
    static final int PROPOSAL_SERVER_HOST_KEY_ALGS = 1;
    public static final int STATE_END = 0;
    static String enc_c2s = "blowfish-cbc";
    static String enc_s2c = "blowfish-cbc";
    static String kex = "diffie-hellman-group1-sha1";
    static String lang_c2s = "";
    static String lang_s2c = "";
    static String mac_c2s = "hmac-md5";
    static String mac_s2c = "hmac-md5";
    static String server_host_key = "ssh-rsa,ssh-dss";
    protected Session session = null;
    protected HASH sha = null;
    protected byte[] K = null;
    protected byte[] H = null;
    protected byte[] K_S = null;
    protected final int RSA = 0;
    protected final int DSS = 1;
    protected final int ECDSA = 2;
    private int type = 0;
    private String key_alg_name = "";

    protected static String[] guess(byte[] bArr, byte[] bArr2) {
        String[] strArr = new String[10];
        Buffer buffer = new Buffer(bArr);
        buffer.setOffSet(17);
        Buffer buffer2 = new Buffer(bArr2);
        buffer2.setOffSet(17);
        if (JSch.getLogger().isEnabled(1)) {
            for (int i11 = 0; i11 < 10; i11++) {
                JSch.getLogger().log(1, "kex: server: " + Util.byte2str(buffer.getString()));
            }
            for (int i12 = 0; i12 < 10; i12++) {
                JSch.getLogger().log(1, "kex: client: " + Util.byte2str(buffer2.getString()));
            }
            buffer.setOffSet(17);
            buffer2.setOffSet(17);
        }
        for (int i13 = 0; i13 < 10; i13++) {
            byte[] string = buffer.getString();
            byte[] string2 = buffer2.getString();
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i14 >= string2.length) {
                    break;
                }
                while (i14 < string2.length && string2[i14] != 44) {
                    i14++;
                }
                if (i15 == i14) {
                    return null;
                }
                String strByte2str = Util.byte2str(string2, i15, i14 - i15);
                int i16 = 0;
                int i17 = 0;
                while (i16 < string.length) {
                    while (i16 < string.length && string[i16] != 44) {
                        i16++;
                    }
                    if (i17 == i16) {
                        return null;
                    }
                    if (strByte2str.equals(Util.byte2str(string, i17, i16 - i17))) {
                        strArr[i13] = strByte2str;
                        break;
                    }
                    i17 = i16 + 1;
                    i16 = i17;
                }
                i15 = i14 + 1;
                i14 = i15;
            }
            if (i14 == 0) {
                strArr[i13] = "";
            } else if (strArr[i13] == null) {
                return null;
            }
        }
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "kex: server->client " + strArr[3] + SSLClient.WHITE_SPACE + strArr[5] + SSLClient.WHITE_SPACE + strArr[7]);
            JSch.getLogger().log(1, "kex: client->server " + strArr[2] + SSLClient.WHITE_SPACE + strArr[4] + SSLClient.WHITE_SPACE + strArr[6]);
        }
        return strArr;
    }

    public String getFingerPrint() {
        HASH hash;
        try {
            hash = (HASH) Class.forName(this.session.getConfig("md5")).newInstance();
        } catch (Exception e11) {
            System.err.println("getFingerPrint: " + e11);
            hash = null;
        }
        return Util.getFingerPrint(hash, getHostKey());
    }

    byte[] getH() {
        return this.H;
    }

    HASH getHash() {
        return this.sha;
    }

    byte[] getHostKey() {
        return this.K_S;
    }

    byte[] getK() {
        return this.K;
    }

    public String getKeyAlgorithName() {
        return this.key_alg_name;
    }

    public String getKeyType() {
        int i11 = this.type;
        return i11 == 1 ? "DSA" : i11 == 0 ? "RSA" : "ECDSA";
    }

    public abstract int getState();

    public abstract void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception;

    public abstract boolean next(Buffer buffer) throws Exception;

    protected byte[] normalize(byte[] bArr) {
        if (bArr.length <= 1 || bArr[0] != 0 || (bArr[1] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return normalize(bArr2);
    }

    protected boolean verify(String str, byte[] bArr, int i11, byte[] bArr2) throws Exception {
        SignatureECDSA signatureECDSA;
        SignatureDSA signatureDSA;
        SignatureRSA signatureRSA;
        SignatureECDSA signatureECDSA2 = null;
        SignatureRSA signatureRSA2 = null;
        SignatureDSA signatureDSA2 = null;
        if (str.equals("ssh-rsa")) {
            this.type = 0;
            this.key_alg_name = str;
            int i12 = i11 + 1;
            int i13 = i12 + 1;
            int i14 = ((bArr[i12] << 16) & 16711680) | ((bArr[i11] << 24) & ViewCompat.MEASURED_STATE_MASK);
            int i15 = i13 + 1;
            int i16 = i14 | ((bArr[i13] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            int i17 = i15 + 1;
            int i18 = i16 | (bArr[i15] & 255);
            byte[] bArr3 = new byte[i18];
            System.arraycopy(bArr, i17, bArr3, 0, i18);
            int i19 = i17 + i18;
            int i21 = i19 + 1;
            int i22 = i21 + 1;
            int i23 = ((bArr[i21] << 16) & 16711680) | ((bArr[i19] << 24) & ViewCompat.MEASURED_STATE_MASK);
            int i24 = i22 + 1;
            int i25 = i24 + 1;
            int i26 = i23 | (65280 & (bArr[i22] << 8)) | (bArr[i24] & 255);
            byte[] bArr4 = new byte[i26];
            System.arraycopy(bArr, i25, bArr4, 0, i26);
            try {
                signatureRSA = (SignatureRSA) Class.forName(this.session.getConfig("signature.rsa")).newInstance();
                try {
                    signatureRSA.init();
                } catch (Exception e11) {
                    e = e11;
                    signatureRSA2 = signatureRSA;
                    System.err.println(e);
                    signatureRSA = signatureRSA2;
                }
            } catch (Exception e12) {
                e = e12;
            }
            signatureRSA.setPubKey(bArr3, bArr4);
            signatureRSA.update(this.H);
            boolean zVerify = signatureRSA.verify(bArr2);
            if (!JSch.getLogger().isEnabled(1)) {
                return zVerify;
            }
            JSch.getLogger().log(1, "ssh_rsa_verify: signature " + zVerify);
            return zVerify;
        }
        if (!str.equals("ssh-dss")) {
            if (!str.equals("ecdsa-sha2-nistp256") && !str.equals("ecdsa-sha2-nistp384") && !str.equals("ecdsa-sha2-nistp521")) {
                System.err.println("unknown alg");
                return false;
            }
            this.type = 2;
            this.key_alg_name = str;
            int i27 = i11 + 1;
            int i28 = i27 + 1;
            int i29 = ((bArr[i11] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr[i27] << 16) & 16711680);
            int i31 = i28 + 1;
            int i32 = i29 | ((bArr[i28] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
            int i33 = i31 + 1;
            int i34 = i32 | (bArr[i31] & 255);
            System.arraycopy(bArr, i33, new byte[i34], 0, i34);
            int i35 = i33 + i34;
            int i36 = i35 + 1;
            int i37 = i36 + 1;
            int i38 = i37 + 1;
            int i39 = i38 + 1 + 1;
            int i41 = ((((((bArr[i36] << 16) & 16711680) | ((-16777216) & (bArr[i35] << 24))) | (65280 & (bArr[i37] << 8))) | (bArr[i38] & 255)) - 1) / 2;
            byte[] bArr5 = new byte[i41];
            System.arraycopy(bArr, i39, bArr5, 0, i41);
            byte[] bArr6 = new byte[i41];
            System.arraycopy(bArr, i39 + i41, bArr6, 0, i41);
            try {
                signatureECDSA = (SignatureECDSA) Class.forName(this.session.getConfig(str)).newInstance();
                try {
                    signatureECDSA.init();
                } catch (Exception e13) {
                    e = e13;
                    signatureECDSA2 = signatureECDSA;
                    System.err.println(e);
                    signatureECDSA = signatureECDSA2;
                }
            } catch (Exception e14) {
                e = e14;
            }
            signatureECDSA.setPubKey(bArr5, bArr6);
            signatureECDSA.update(this.H);
            return signatureECDSA.verify(bArr2);
        }
        this.type = 1;
        this.key_alg_name = str;
        int i42 = i11 + 1;
        int i43 = i42 + 1;
        int i44 = ((bArr[i42] << 16) & 16711680) | ((bArr[i11] << 24) & ViewCompat.MEASURED_STATE_MASK);
        int i45 = i43 + 1;
        int i46 = i44 | ((bArr[i43] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i47 = i45 + 1;
        int i48 = i46 | (bArr[i45] & 255);
        byte[] bArr7 = new byte[i48];
        System.arraycopy(bArr, i47, bArr7, 0, i48);
        int i49 = i47 + i48;
        int i51 = i49 + 1;
        int i52 = i51 + 1;
        int i53 = ((bArr[i51] << 16) & 16711680) | ((bArr[i49] << 24) & ViewCompat.MEASURED_STATE_MASK);
        int i54 = i52 + 1;
        int i55 = i53 | ((bArr[i52] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i56 = i54 + 1;
        int i57 = i55 | (bArr[i54] & 255);
        byte[] bArr8 = new byte[i57];
        System.arraycopy(bArr, i56, bArr8, 0, i57);
        int i58 = i56 + i57;
        int i59 = i58 + 1;
        int i61 = i59 + 1;
        int i62 = ((bArr[i59] << 16) & 16711680) | ((bArr[i58] << 24) & ViewCompat.MEASURED_STATE_MASK);
        int i63 = i61 + 1;
        int i64 = i62 | ((bArr[i61] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i65 = i63 + 1;
        int i66 = i64 | (bArr[i63] & 255);
        byte[] bArr9 = new byte[i66];
        System.arraycopy(bArr, i65, bArr9, 0, i66);
        int i67 = i65 + i66;
        int i68 = i67 + 1;
        int i69 = (-16777216) & (bArr[i67] << 24);
        int i71 = i68 + 1;
        int i72 = i71 + 1;
        int i73 = i72 + 1;
        int i74 = ((bArr[i68] << 16) & 16711680) | i69 | (65280 & (bArr[i71] << 8)) | (bArr[i72] & 255);
        byte[] bArr10 = new byte[i74];
        System.arraycopy(bArr, i73, bArr10, 0, i74);
        try {
            signatureDSA = (SignatureDSA) Class.forName(this.session.getConfig("signature.dss")).newInstance();
        } catch (Exception e15) {
            e = e15;
        }
        try {
            signatureDSA.init();
        } catch (Exception e16) {
            e = e16;
            signatureDSA2 = signatureDSA;
            System.err.println(e);
            signatureDSA = signatureDSA2;
        }
        signatureDSA.setPubKey(bArr10, bArr7, bArr8, bArr9);
        signatureDSA.update(this.H);
        boolean zVerify2 = signatureDSA.verify(bArr2);
        if (!JSch.getLogger().isEnabled(1)) {
            return zVerify2;
        }
        JSch.getLogger().log(1, "ssh_dss_verify: signature " + zVerify2);
        return zVerify2;
    }
}
