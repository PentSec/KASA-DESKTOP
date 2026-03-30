package okhttp3.internal.tls;

import androidx.databinding.library.baseAdapters.BR;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes8.dex */
final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;

    /* JADX INFO: renamed from: dn, reason: collision with root package name */
    private final String f84224dn;
    private int end;
    private final int length;
    private int pos;

    DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f84224dn = name;
        this.length = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.beg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.end - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String escapedAV() {
        /*
            r8 = this;
            int r0 = r8.pos
            r8.beg = r0
            r8.end = r0
        L6:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.chars
            int r2 = r8.beg
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            char[] r1 = r8.chars
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.end
            int r4 = r3 + 1
            r8.end = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.pos = r0
            goto L6
        L3e:
            int r0 = r8.end
            int r2 = r0 + 1
            r8.end = r2
            char r2 = r8.getEscaped()
            r1[r0] = r2
            int r0 = r8.pos
            int r0 = r0 + 1
            r8.pos = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.beg
            int r3 = r8.end
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L5c:
            int r2 = r8.end
            r8.cur = r2
            int r0 = r0 + 1
            r8.pos = r0
            int r0 = r2 + 1
            r8.end = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.pos
            int r1 = r8.length
            if (r0 >= r1) goto L83
            char[] r2 = r8.chars
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.end
            int r7 = r1 + 1
            r8.end = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.pos = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.chars
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.chars
            int r2 = r8.beg
            int r3 = r8.cur
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.escapedAV():java.lang.String");
    }

    private int getByte(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        if (i14 >= this.length) {
            throw new IllegalStateException("Malformed DN: " + this.f84224dn);
        }
        char[] cArr = this.chars;
        char c11 = cArr[i11];
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i12 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f84224dn);
            }
            i12 = c11 - '7';
        }
        char c12 = cArr[i14];
        if (c12 >= '0' && c12 <= '9') {
            i13 = c12 - '0';
        } else if (c12 >= 'a' && c12 <= 'f') {
            i13 = c12 - 'W';
        } else {
            if (c12 < 'A' || c12 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f84224dn);
            }
            i13 = c12 - '7';
        }
        return (i12 << 4) + i13;
    }

    private char getEscaped() {
        int i11 = this.pos + 1;
        this.pos = i11;
        if (i11 == this.length) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f84224dn);
        }
        char c11 = this.chars[i11];
        if (c11 == ' ' || c11 == '%' || c11 == '\\' || c11 == '_' || c11 == '\"' || c11 == '#') {
            return c11;
        }
        switch (c11) {
            case '*':
            case '+':
            case ',':
                return c11;
            default:
                switch (c11) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c11;
                    default:
                        return getUTF8();
                }
        }
    }

    private char getUTF8() {
        int i11;
        int i12;
        int i13 = getByte(this.pos);
        this.pos++;
        if (i13 < 128) {
            return (char) i13;
        }
        if (i13 < 192 || i13 > 247) {
            return '?';
        }
        if (i13 <= 223) {
            i11 = i13 & 31;
            i12 = 1;
        } else if (i13 <= 239) {
            i11 = i13 & 15;
            i12 = 2;
        } else {
            i11 = i13 & 7;
            i12 = 3;
        }
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = this.pos + 1;
            this.pos = i15;
            if (i15 == this.length || this.chars[i15] != '\\') {
                return '?';
            }
            int i16 = i15 + 1;
            this.pos = i16;
            int i17 = getByte(i16);
            this.pos++;
            if ((i17 & BR.speedTagValue) != 128) {
                return '?';
            }
            i11 = (i11 << 6) + (i17 & 63);
        }
        return (char) i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.end = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String hexAV() {
        /*
            r6 = this;
            int r0 = r6.pos
            int r1 = r0 + 4
            int r2 = r6.length
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L98
            r6.beg = r0
            int r0 = r0 + 1
            r6.pos = r0
        L10:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 == r1) goto L54
            char[] r1 = r6.chars
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L54
            r4 = 44
            if (r2 == r4) goto L54
            r4 = 59
            if (r2 != r4) goto L27
            goto L54
        L27:
            r4 = 32
            if (r2 != r4) goto L42
            r6.end = r0
            int r0 = r0 + 1
            r6.pos = r0
        L31:
            int r0 = r6.pos
            int r1 = r6.length
            if (r0 >= r1) goto L56
            char[] r1 = r6.chars
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.pos = r0
            goto L31
        L42:
            r4 = 65
            if (r2 < r4) goto L4f
            r4 = 70
            if (r2 > r4) goto L4f
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L4f:
            int r0 = r0 + 1
            r6.pos = r0
            goto L10
        L54:
            r6.end = r0
        L56:
            int r0 = r6.end
            int r1 = r6.beg
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L81
            r2 = r0 & 1
            if (r2 == 0) goto L81
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L69:
            if (r4 >= r2) goto L77
            int r5 = r6.getByte(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.chars
            int r3 = r6.beg
            r1.<init>(r2, r3, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f84224dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L98:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r2 = r6.f84224dn
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.hexAV():java.lang.String");
    }

    private String nextAT() {
        int i11;
        int i12;
        int i13;
        int i14;
        char c11;
        int i15;
        int i16;
        char c12;
        char c13;
        while (true) {
            i11 = this.pos;
            i12 = this.length;
            if (i11 >= i12 || this.chars[i11] != ' ') {
                break;
            }
            this.pos = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.beg = i11;
        this.pos = i11 + 1;
        while (true) {
            i13 = this.pos;
            i14 = this.length;
            if (i13 >= i14 || (c13 = this.chars[i13]) == '=' || c13 == ' ') {
                break;
            }
            this.pos = i13 + 1;
        }
        if (i13 >= i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f84224dn);
        }
        this.end = i13;
        if (this.chars[i13] == ' ') {
            while (true) {
                i15 = this.pos;
                i16 = this.length;
                if (i15 >= i16 || (c12 = this.chars[i15]) == '=' || c12 != ' ') {
                    break;
                }
                this.pos = i15 + 1;
            }
            if (this.chars[i15] != '=' || i15 == i16) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f84224dn);
            }
        }
        this.pos++;
        while (true) {
            int i17 = this.pos;
            if (i17 >= this.length || this.chars[i17] != ' ') {
                break;
            }
            this.pos = i17 + 1;
        }
        int i18 = this.end;
        int i19 = this.beg;
        if (i18 - i19 > 4) {
            char[] cArr = this.chars;
            if (cArr[i19 + 3] == '.' && (((c11 = cArr[i19]) == 'O' || c11 == 'o') && ((cArr[i19 + 1] == 'I' || cArr[i19 + 1] == 'i') && (cArr[i19 + 2] == 'D' || cArr[i19 + 2] == 'd')))) {
                this.beg = i19 + 4;
            }
        }
        char[] cArr2 = this.chars;
        int i21 = this.beg;
        return new String(cArr2, i21, i18 - i21);
    }

    private String quotedAV() {
        int i11 = this.pos + 1;
        this.pos = i11;
        this.beg = i11;
        this.end = i11;
        while (true) {
            int i12 = this.pos;
            if (i12 == this.length) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f84224dn);
            }
            char[] cArr = this.chars;
            char c11 = cArr[i12];
            if (c11 == '\"') {
                this.pos = i12 + 1;
                while (true) {
                    int i13 = this.pos;
                    if (i13 >= this.length || this.chars[i13] != ' ') {
                        break;
                    }
                    this.pos = i13 + 1;
                }
                char[] cArr2 = this.chars;
                int i14 = this.beg;
                return new String(cArr2, i14, this.end - i14);
            }
            if (c11 == '\\') {
                cArr[this.end] = getEscaped();
            } else {
                cArr[this.end] = c11;
            }
            this.pos++;
            this.end++;
        }
    }

    public String findMostSpecific(String str) {
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.f84224dn.toCharArray();
        String strNextAT = nextAT();
        if (strNextAT == null) {
            return null;
        }
        do {
            int i11 = this.pos;
            if (i11 == this.length) {
                return null;
            }
            char c11 = this.chars[i11];
            String strEscapedAV = c11 != '\"' ? c11 != '#' ? (c11 == '+' || c11 == ',' || c11 == ';') ? "" : escapedAV() : hexAV() : quotedAV();
            if (str.equalsIgnoreCase(strNextAT)) {
                return strEscapedAV;
            }
            int i12 = this.pos;
            if (i12 >= this.length) {
                return null;
            }
            char c12 = this.chars[i12];
            if (c12 != ',' && c12 != ';' && c12 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f84224dn);
            }
            this.pos = i12 + 1;
            strNextAT = nextAT();
        } while (strNextAT != null);
        throw new IllegalStateException("Malformed DN: " + this.f84224dn);
    }
}
