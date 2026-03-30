package z40;

/* JADX INFO: compiled from: G711EncoderUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final short[] f93565a = {255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short[] f93566b = {63, 127, 255, 511, 1023, 2047, 4095, 8191};

    public static byte[] a(byte[] code, int size) {
        int i11 = size / 2;
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 * 2;
            bArr[i12] = b((short) (((code[i13 + 1] & 255) << 8) | (code[i13] & 255)));
        }
        return bArr;
    }

    private static byte b(short pcm_val) {
        char c11;
        int i11;
        if (pcm_val >= 0) {
            c11 = 213;
        } else {
            pcm_val = (short) ((-pcm_val) - 1);
            c11 = 'U';
            if (pcm_val < 0) {
                pcm_val = Short.MAX_VALUE;
            }
        }
        short sC = c(pcm_val, f93565a, (short) 8);
        if (sC >= 8) {
            i11 = c11 ^ 127;
        } else {
            i11 = ((char) (((sC < 2 ? pcm_val >> 4 : pcm_val >> (sC + 3)) & 15) | ((char) (sC << 4)))) ^ c11;
        }
        return (byte) i11;
    }

    private static short c(short val, short[] table, short size) {
        for (short s11 = 0; s11 < size; s11 = (short) (s11 + 1)) {
            if (val <= table[s11]) {
                return s11;
            }
        }
        return size;
    }
}
