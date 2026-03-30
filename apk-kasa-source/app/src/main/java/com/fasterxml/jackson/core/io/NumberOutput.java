package com.fasterxml.jackson.core.io;

import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes.dex */
public final class NumberOutput {
    private static int BILLION = 1000000000;
    private static long BILLION_L = 1000000000;
    private static long MAX_INT_AS_LONG = 2147483647L;
    private static int MILLION = 1000000;
    private static long MIN_INT_AS_LONG = -2147483648L;
    static final String SMALLEST_INT = String.valueOf(Integer.MIN_VALUE);
    static final String SMALLEST_LONG = String.valueOf(Long.MIN_VALUE);
    private static final int[] TRIPLET_TO_CHARS = new int[1000];
    private static final String[] sSmallIntStrs;
    private static final String[] sSmallIntStrs2;

    static {
        int i11 = 0;
        for (int i12 = 0; i12 < 10; i12++) {
            for (int i13 = 0; i13 < 10; i13++) {
                int i14 = 0;
                while (i14 < 10) {
                    TRIPLET_TO_CHARS[i11] = ((i12 + 48) << 16) | ((i13 + 48) << 8) | (i14 + 48);
                    i14++;
                    i11++;
                }
            }
        }
        sSmallIntStrs = new String[]{"0", "1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "10"};
        sSmallIntStrs2 = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int _full3(int i11, char[] cArr, int i12) {
        int i13 = TRIPLET_TO_CHARS[i11];
        int i14 = i12 + 1;
        cArr[i12] = (char) (i13 >> 16);
        int i15 = i14 + 1;
        cArr[i14] = (char) ((i13 >> 8) & BR.liveTagVisible);
        int i16 = i15 + 1;
        cArr[i15] = (char) (i13 & BR.liveTagVisible);
        return i16;
    }

    private static int _leading3(int i11, char[] cArr, int i12) {
        int i13 = TRIPLET_TO_CHARS[i11];
        if (i11 > 9) {
            if (i11 > 99) {
                cArr[i12] = (char) (i13 >> 16);
                i12++;
            }
            cArr[i12] = (char) ((i13 >> 8) & BR.liveTagVisible);
            i12++;
        }
        int i14 = i12 + 1;
        cArr[i12] = (char) (i13 & BR.liveTagVisible);
        return i14;
    }

    private static int _outputFullBillion(int i11, char[] cArr, int i12) {
        int i13 = i11 / 1000;
        int i14 = i11 - (i13 * 1000);
        int i15 = i13 / 1000;
        int[] iArr = TRIPLET_TO_CHARS;
        int i16 = iArr[i15];
        int i17 = i12 + 1;
        cArr[i12] = (char) (i16 >> 16);
        int i18 = i17 + 1;
        cArr[i17] = (char) ((i16 >> 8) & BR.liveTagVisible);
        int i19 = i18 + 1;
        cArr[i18] = (char) (i16 & BR.liveTagVisible);
        int i21 = iArr[i13 - (i15 * 1000)];
        int i22 = i19 + 1;
        cArr[i19] = (char) (i21 >> 16);
        int i23 = i22 + 1;
        cArr[i22] = (char) ((i21 >> 8) & BR.liveTagVisible);
        int i24 = i23 + 1;
        cArr[i23] = (char) (i21 & BR.liveTagVisible);
        int i25 = iArr[i14];
        int i26 = i24 + 1;
        cArr[i24] = (char) (i25 >> 16);
        int i27 = i26 + 1;
        cArr[i26] = (char) ((i25 >> 8) & BR.liveTagVisible);
        int i28 = i27 + 1;
        cArr[i27] = (char) (i25 & BR.liveTagVisible);
        return i28;
    }

    private static int _outputSmallestI(char[] cArr, int i11) {
        String str = SMALLEST_INT;
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        return i11 + length;
    }

    private static int _outputSmallestL(char[] cArr, int i11) {
        String str = SMALLEST_LONG;
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        return i11 + length;
    }

    private static int _outputUptoBillion(int i11, char[] cArr, int i12) {
        if (i11 < MILLION) {
            if (i11 < 1000) {
                return _leading3(i11, cArr, i12);
            }
            int i13 = i11 / 1000;
            return _outputUptoMillion(cArr, i12, i13, i11 - (i13 * 1000));
        }
        int i14 = i11 / 1000;
        int i15 = i11 - (i14 * 1000);
        int i16 = i14 / 1000;
        int i17 = i14 - (i16 * 1000);
        int i_leading3 = _leading3(i16, cArr, i12);
        int[] iArr = TRIPLET_TO_CHARS;
        int i18 = iArr[i17];
        int i19 = i_leading3 + 1;
        cArr[i_leading3] = (char) (i18 >> 16);
        int i21 = i19 + 1;
        cArr[i19] = (char) ((i18 >> 8) & BR.liveTagVisible);
        int i22 = i21 + 1;
        cArr[i21] = (char) (i18 & BR.liveTagVisible);
        int i23 = iArr[i15];
        int i24 = i22 + 1;
        cArr[i22] = (char) (i23 >> 16);
        int i25 = i24 + 1;
        cArr[i24] = (char) ((i23 >> 8) & BR.liveTagVisible);
        int i26 = i25 + 1;
        cArr[i25] = (char) (i23 & BR.liveTagVisible);
        return i26;
    }

    private static int _outputUptoMillion(char[] cArr, int i11, int i12, int i13) {
        int[] iArr = TRIPLET_TO_CHARS;
        int i14 = iArr[i12];
        if (i12 > 9) {
            if (i12 > 99) {
                cArr[i11] = (char) (i14 >> 16);
                i11++;
            }
            cArr[i11] = (char) ((i14 >> 8) & BR.liveTagVisible);
            i11++;
        }
        int i15 = i11 + 1;
        cArr[i11] = (char) (i14 & BR.liveTagVisible);
        int i16 = iArr[i13];
        int i17 = i15 + 1;
        cArr[i15] = (char) (i16 >> 16);
        int i18 = i17 + 1;
        cArr[i17] = (char) ((i16 >> 8) & BR.liveTagVisible);
        int i19 = i18 + 1;
        cArr[i18] = (char) (i16 & BR.liveTagVisible);
        return i19;
    }

    public static int outputInt(int i11, char[] cArr, int i12) {
        int i13;
        if (i11 < 0) {
            if (i11 == Integer.MIN_VALUE) {
                return _outputSmallestI(cArr, i12);
            }
            cArr[i12] = '-';
            i11 = -i11;
            i12++;
        }
        if (i11 < MILLION) {
            if (i11 >= 1000) {
                int i14 = i11 / 1000;
                return _full3(i11 - (i14 * 1000), cArr, _leading3(i14, cArr, i12));
            }
            if (i11 >= 10) {
                return _leading3(i11, cArr, i12);
            }
            cArr[i12] = (char) (i11 + 48);
            return i12 + 1;
        }
        int i15 = BILLION;
        if (i11 < i15) {
            int i16 = i11 / 1000;
            int i17 = i16 / 1000;
            return _full3(i11 - (i16 * 1000), cArr, _full3(i16 - (i17 * 1000), cArr, _leading3(i17, cArr, i12)));
        }
        int i18 = i11 - i15;
        if (i18 >= i15) {
            i18 -= i15;
            i13 = i12 + 1;
            cArr[i12] = '2';
        } else {
            i13 = i12 + 1;
            cArr[i12] = '1';
        }
        return _outputFullBillion(i18, cArr, i13);
    }

    public static int outputLong(long j11, char[] cArr, int i11) {
        int i_outputFullBillion;
        if (j11 < 0) {
            if (j11 > MIN_INT_AS_LONG) {
                return outputInt((int) j11, cArr, i11);
            }
            if (j11 == Long.MIN_VALUE) {
                return _outputSmallestL(cArr, i11);
            }
            cArr[i11] = '-';
            j11 = -j11;
            i11++;
        } else if (j11 <= MAX_INT_AS_LONG) {
            return outputInt((int) j11, cArr, i11);
        }
        long j12 = BILLION_L;
        long j13 = j11 / j12;
        long j14 = j11 - (j13 * j12);
        if (j13 < j12) {
            i_outputFullBillion = _outputUptoBillion((int) j13, cArr, i11);
        } else {
            long j15 = j13 / j12;
            int i_leading3 = _leading3((int) j15, cArr, i11);
            i_outputFullBillion = _outputFullBillion((int) (j13 - (j12 * j15)), cArr, i_leading3);
        }
        return _outputFullBillion((int) j14, cArr, i_outputFullBillion);
    }

    public static String toString(int i11) {
        String[] strArr = sSmallIntStrs;
        if (i11 < strArr.length) {
            if (i11 >= 0) {
                return strArr[i11];
            }
            int i12 = (-i11) - 1;
            String[] strArr2 = sSmallIntStrs2;
            if (i12 < strArr2.length) {
                return strArr2[i12];
            }
        }
        return Integer.toString(i11);
    }

    private static int _outputSmallestI(byte[] bArr, int i11) {
        int length = SMALLEST_INT.length();
        int i12 = 0;
        while (i12 < length) {
            bArr[i11] = (byte) SMALLEST_INT.charAt(i12);
            i12++;
            i11++;
        }
        return i11;
    }

    private static int _outputSmallestL(byte[] bArr, int i11) {
        int length = SMALLEST_LONG.length();
        int i12 = 0;
        while (i12 < length) {
            bArr[i11] = (byte) SMALLEST_LONG.charAt(i12);
            i12++;
            i11++;
        }
        return i11;
    }

    private static int _full3(int i11, byte[] bArr, int i12) {
        int i13 = TRIPLET_TO_CHARS[i11];
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 16);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 8);
        int i16 = i15 + 1;
        bArr[i15] = (byte) i13;
        return i16;
    }

    private static int _leading3(int i11, byte[] bArr, int i12) {
        int i13 = TRIPLET_TO_CHARS[i11];
        if (i11 > 9) {
            if (i11 > 99) {
                bArr[i12] = (byte) (i13 >> 16);
                i12++;
            }
            bArr[i12] = (byte) (i13 >> 8);
            i12++;
        }
        int i14 = i12 + 1;
        bArr[i12] = (byte) i13;
        return i14;
    }

    public static String toString(long j11) {
        if (j11 <= 2147483647L && j11 >= -2147483648L) {
            return toString((int) j11);
        }
        return Long.toString(j11);
    }

    public static String toString(double d11) {
        return Double.toString(d11);
    }

    private static int _outputUptoMillion(byte[] bArr, int i11, int i12, int i13) {
        int[] iArr = TRIPLET_TO_CHARS;
        int i14 = iArr[i12];
        if (i12 > 9) {
            if (i12 > 99) {
                bArr[i11] = (byte) (i14 >> 16);
                i11++;
            }
            bArr[i11] = (byte) (i14 >> 8);
            i11++;
        }
        int i15 = i11 + 1;
        bArr[i11] = (byte) i14;
        int i16 = iArr[i13];
        int i17 = i15 + 1;
        bArr[i15] = (byte) (i16 >> 16);
        int i18 = i17 + 1;
        bArr[i17] = (byte) (i16 >> 8);
        int i19 = i18 + 1;
        bArr[i18] = (byte) i16;
        return i19;
    }

    public static String toString(float f11) {
        return Float.toString(f11);
    }

    public static int outputLong(long j11, byte[] bArr, int i11) {
        int i_outputFullBillion;
        if (j11 < 0) {
            if (j11 > MIN_INT_AS_LONG) {
                return outputInt((int) j11, bArr, i11);
            }
            if (j11 == Long.MIN_VALUE) {
                return _outputSmallestL(bArr, i11);
            }
            bArr[i11] = 45;
            j11 = -j11;
            i11++;
        } else if (j11 <= MAX_INT_AS_LONG) {
            return outputInt((int) j11, bArr, i11);
        }
        long j12 = BILLION_L;
        long j13 = j11 / j12;
        long j14 = j11 - (j13 * j12);
        if (j13 < j12) {
            i_outputFullBillion = _outputUptoBillion((int) j13, bArr, i11);
        } else {
            long j15 = j13 / j12;
            int i_leading3 = _leading3((int) j15, bArr, i11);
            i_outputFullBillion = _outputFullBillion((int) (j13 - (j12 * j15)), bArr, i_leading3);
        }
        return _outputFullBillion((int) j14, bArr, i_outputFullBillion);
    }

    private static int _outputFullBillion(int i11, byte[] bArr, int i12) {
        int i13 = i11 / 1000;
        int i14 = i11 - (i13 * 1000);
        int i15 = i13 / 1000;
        int i16 = i13 - (i15 * 1000);
        int[] iArr = TRIPLET_TO_CHARS;
        int i17 = iArr[i15];
        int i18 = i12 + 1;
        bArr[i12] = (byte) (i17 >> 16);
        int i19 = i18 + 1;
        bArr[i18] = (byte) (i17 >> 8);
        int i21 = i19 + 1;
        bArr[i19] = (byte) i17;
        int i22 = iArr[i16];
        int i23 = i21 + 1;
        bArr[i21] = (byte) (i22 >> 16);
        int i24 = i23 + 1;
        bArr[i23] = (byte) (i22 >> 8);
        int i25 = i24 + 1;
        bArr[i24] = (byte) i22;
        int i26 = iArr[i14];
        int i27 = i25 + 1;
        bArr[i25] = (byte) (i26 >> 16);
        int i28 = i27 + 1;
        bArr[i27] = (byte) (i26 >> 8);
        int i29 = i28 + 1;
        bArr[i28] = (byte) i26;
        return i29;
    }

    private static int _outputUptoBillion(int i11, byte[] bArr, int i12) {
        if (i11 < MILLION) {
            if (i11 < 1000) {
                return _leading3(i11, bArr, i12);
            }
            int i13 = i11 / 1000;
            return _outputUptoMillion(bArr, i12, i13, i11 - (i13 * 1000));
        }
        int i14 = i11 / 1000;
        int i15 = i11 - (i14 * 1000);
        int i16 = i14 / 1000;
        int i17 = i14 - (i16 * 1000);
        int i_leading3 = _leading3(i16, bArr, i12);
        int[] iArr = TRIPLET_TO_CHARS;
        int i18 = iArr[i17];
        int i19 = i_leading3 + 1;
        bArr[i_leading3] = (byte) (i18 >> 16);
        int i21 = i19 + 1;
        bArr[i19] = (byte) (i18 >> 8);
        int i22 = i21 + 1;
        bArr[i21] = (byte) i18;
        int i23 = iArr[i15];
        int i24 = i22 + 1;
        bArr[i22] = (byte) (i23 >> 16);
        int i25 = i24 + 1;
        bArr[i24] = (byte) (i23 >> 8);
        int i26 = i25 + 1;
        bArr[i25] = (byte) i23;
        return i26;
    }

    public static int outputInt(int i11, byte[] bArr, int i12) {
        int i13;
        if (i11 < 0) {
            if (i11 == Integer.MIN_VALUE) {
                return _outputSmallestI(bArr, i12);
            }
            bArr[i12] = 45;
            i11 = -i11;
            i12++;
        }
        if (i11 < MILLION) {
            if (i11 >= 1000) {
                int i14 = i11 / 1000;
                return _full3(i11 - (i14 * 1000), bArr, _leading3(i14, bArr, i12));
            }
            if (i11 < 10) {
                int i15 = i12 + 1;
                bArr[i12] = (byte) (i11 + 48);
                return i15;
            }
            return _leading3(i11, bArr, i12);
        }
        int i16 = BILLION;
        if (i11 >= i16) {
            int i17 = i11 - i16;
            if (i17 >= i16) {
                i17 -= i16;
                i13 = i12 + 1;
                bArr[i12] = 50;
            } else {
                i13 = i12 + 1;
                bArr[i12] = 49;
            }
            return _outputFullBillion(i17, bArr, i13);
        }
        int i18 = i11 / 1000;
        int i19 = i18 / 1000;
        return _full3(i11 - (i18 * 1000), bArr, _full3(i18 - (i19 * 1000), bArr, _leading3(i19, bArr, i12)));
    }
}
