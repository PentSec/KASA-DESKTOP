package n90;

/* JADX INFO: compiled from: TPString.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {
    private static int a(final String pucASCII) {
        char cCharAt;
        int iCharAt;
        int i11 = 0;
        for (int i12 = 0; i12 < 2; i12++) {
            i11 <<= 4;
            if (pucASCII.charAt(i12) < '0' || pucASCII.charAt(i12) > '9') {
                char c11 = 'A';
                if (pucASCII.charAt(i12) < 'A' || pucASCII.charAt(i12) > 'F') {
                    c11 = 'a';
                    if (pucASCII.charAt(i12) >= 'a' && pucASCII.charAt(i12) <= 'f') {
                        cCharAt = pucASCII.charAt(i12);
                    }
                } else {
                    cCharAt = pucASCII.charAt(i12);
                }
                iCharAt = (cCharAt - c11) + 10;
            } else {
                iCharAt = pucASCII.charAt(i12) - '0';
            }
            i11 += iCharAt;
        }
        return i11;
    }

    public static String b(final String pcIn) {
        StringBuilder sb2 = new StringBuilder("");
        if (pcIn == null) {
            return null;
        }
        int length = pcIn.length();
        int i11 = 0;
        while (i11 < length) {
            if (pcIn.charAt(i11) == '%') {
                int i12 = i11 + 1;
                sb2.append((char) a(pcIn.substring(i12)));
                i11 = i12 + 2;
            } else {
                if (pcIn.charAt(i11) == '+') {
                    sb2.append(' ');
                } else {
                    sb2.append(pcIn.charAt(i11));
                }
                i11++;
            }
        }
        return sb2.toString();
    }
}
