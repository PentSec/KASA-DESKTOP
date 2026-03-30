package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes7.dex */
public final class NetUtil {
    private static final int IPV4_MAX_CHAR_BETWEEN_SEPARATOR = 3;
    private static final boolean IPV4_PREFERRED;
    private static final int IPV4_SEPARATORS = 3;
    private static final boolean IPV6_ADDRESSES_PREFERRED;
    private static final int IPV6_BYTE_COUNT = 16;
    private static final int IPV6_MAX_CHAR_BETWEEN_SEPARATOR = 4;
    private static final int IPV6_MAX_CHAR_COUNT = 39;
    private static final int IPV6_MAX_SEPARATORS = 8;
    private static final int IPV6_MIN_SEPARATORS = 2;
    private static final int IPV6_WORD_COUNT = 8;
    public static final InetAddress LOCALHOST;
    public static final Inet4Address LOCALHOST4;
    public static final Inet6Address LOCALHOST6;
    public static final NetworkInterface LOOPBACK_IF;
    public static final int SOMAXCONN;
    private static final InternalLogger logger;

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d9, code lost:
    
        r10 = r8.nextElement();
        r6 = r7;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.<clinit>():void");
    }

    private NetUtil() {
    }

    public static String bytesToIpAddress(byte[] bArr) {
        return bytesToIpAddress(bArr, 0, bArr.length);
    }

    public static byte[] createByteArrayFromIpAddressString(String str) {
        if (isValidIpV4Address(str)) {
            return validIpV4ToBytes(str);
        }
        if (!isValidIpV6Address(str)) {
            return null;
        }
        if (str.charAt(0) == '[') {
            str = str.substring(1, str.length() - 1);
        }
        int iIndexOf = str.indexOf(37);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return getIPv6ByName(str, true);
    }

    private static int decimalDigit(String str, int i11) {
        return str.charAt(i11) - '0';
    }

    public static Inet6Address getByName(CharSequence charSequence) {
        return getByName(charSequence, true);
    }

    public static String getHostname(InetSocketAddress inetSocketAddress) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0186, code lost:
    
        if (r19.charAt(0) == ':') goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0199, code lost:
    
        if (r7 <= 2) goto L127;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] getIPv6ByName(java.lang.CharSequence r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.getIPv6ByName(java.lang.CharSequence, boolean):byte[]");
    }

    private static boolean inRangeEndExclusive(int i11, int i12, int i13) {
        return i11 >= i12 && i11 < i13;
    }

    public static String intToIpAddress(int i11) {
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append((i11 >> 24) & 255);
        sb2.append('.');
        sb2.append((i11 >> 16) & 255);
        sb2.append('.');
        sb2.append((i11 >> 8) & 255);
        sb2.append('.');
        sb2.append(i11 & 255);
        return sb2.toString();
    }

    private static byte ipv4WordToByte(String str, int i11, int i12) {
        int iDecimalDigit = decimalDigit(str, i11);
        int i13 = i11 + 1;
        if (i13 == i12) {
            return (byte) iDecimalDigit;
        }
        int iDecimalDigit2 = (iDecimalDigit * 10) + decimalDigit(str, i13);
        int i14 = i13 + 1;
        return i14 == i12 ? (byte) iDecimalDigit2 : (byte) ((iDecimalDigit2 * 10) + decimalDigit(str, i14));
    }

    public static boolean isIpV4StackPreferred() {
        return IPV4_PREFERRED;
    }

    public static boolean isIpV6AddressesPreferred() {
        return IPV6_ADDRESSES_PREFERRED;
    }

    private static boolean isValidHexChar(char c11) {
        return (c11 >= '0' && c11 <= '9') || (c11 >= 'A' && c11 <= 'F') || (c11 >= 'a' && c11 <= 'f');
    }

    private static boolean isValidIPv4Mapped(byte[] bArr, int i11, int i12, int i13) {
        boolean z11 = i13 + i12 >= 14;
        return i11 <= 12 && i11 >= 2 && (!z11 || i12 < 12) && isValidIPv4MappedSeparators(bArr[i11 + (-1)], bArr[i11 + (-2)], z11) && PlatformDependent.isZero(bArr, 0, i11 + (-3));
    }

    private static boolean isValidIPv4MappedChar(char c11) {
        return c11 == 'f' || c11 == 'F';
    }

    private static boolean isValidIPv4MappedSeparators(byte b11, byte b12, boolean z11) {
        return b11 == b12 && (b11 == 0 || (!z11 && b12 == -1));
    }

    public static boolean isValidIpV4Address(CharSequence charSequence) {
        return isValidIpV4Address(charSequence, 0, charSequence.length());
    }

    private static boolean isValidIpV4Address0(CharSequence charSequence, int i11, int i12) {
        int iIndexOf;
        int i13;
        int iIndexOf2;
        int i14;
        int iIndexOf3;
        int i15 = i12 - i11;
        return i15 <= 15 && i15 >= 7 && (iIndexOf = AsciiString.indexOf(charSequence, '.', i11 + 1)) > 0 && isValidIpV4Word(charSequence, i11, iIndexOf) && (iIndexOf2 = AsciiString.indexOf(charSequence, '.', (i13 = iIndexOf + 2))) > 0 && isValidIpV4Word(charSequence, i13 - 1, iIndexOf2) && (iIndexOf3 = AsciiString.indexOf(charSequence, '.', (i14 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(charSequence, i14 - 1, iIndexOf3) && isValidIpV4Word(charSequence, iIndexOf3 + 1, i12);
    }

    private static boolean isValidIpV4Word(CharSequence charSequence, int i11, int i12) {
        char cCharAt;
        char cCharAt2;
        int i13 = i12 - i11;
        if (i13 < 1 || i13 > 3 || (cCharAt = charSequence.charAt(i11)) < '0') {
            return false;
        }
        if (i13 != 3) {
            if (cCharAt <= '9') {
                return i13 == 1 || isValidNumericChar(charSequence.charAt(i11 + 1));
            }
            return false;
        }
        char cCharAt3 = charSequence.charAt(i11 + 1);
        if (cCharAt3 < '0' || (cCharAt2 = charSequence.charAt(i11 + 2)) < '0') {
            return false;
        }
        if (cCharAt > '1' || cCharAt3 > '9' || cCharAt2 > '9') {
            if (cCharAt != '2' || cCharAt3 > '5') {
                return false;
            }
            if (cCharAt2 > '5' && (cCharAt3 >= '5' || cCharAt2 > '9')) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidIpV6Address(String str) {
        return isValidIpV6Address((CharSequence) str);
    }

    private static boolean isValidNumericChar(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    private static StringBuilder newSocketAddressStringBuilder(String str, String str2, boolean z11) {
        int length = str.length();
        if (z11) {
            StringBuilder sb2 = new StringBuilder(length + 1 + str2.length());
            sb2.append(str);
            return sb2;
        }
        StringBuilder sb3 = new StringBuilder(length + 3 + str2.length());
        if (length > 1 && str.charAt(0) == '[' && str.charAt(length - 1) == ']') {
            sb3.append(str);
            return sb3;
        }
        sb3.append('[');
        sb3.append(str);
        sb3.append(']');
        return sb3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Integer sysctlGetInt(String str) throws IOException {
        Process processStart = new ProcessBuilder("sysctl", str).start();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()));
            try {
                String line = bufferedReader.readLine();
                if (line != null && line.startsWith(str)) {
                    for (int length = line.length() - 1; length > str.length(); length--) {
                        if (!Character.isDigit(line.charAt(length))) {
                            Integer numValueOf = Integer.valueOf(line.substring(length + 1));
                            processStart.destroy();
                            return numValueOf;
                        }
                    }
                }
                processStart.destroy();
                return null;
            } finally {
                bufferedReader.close();
            }
        } catch (Throwable th2) {
            if (processStart != null) {
                processStart.destroy();
            }
            throw th2;
        }
    }

    public static String toAddressString(InetAddress inetAddress) {
        return toAddressString(inetAddress, false);
    }

    public static String toSocketAddressString(InetSocketAddress inetSocketAddress) {
        StringBuilder sbNewSocketAddressStringBuilder;
        String strValueOf = String.valueOf(inetSocketAddress.getPort());
        if (inetSocketAddress.isUnresolved()) {
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(getHostname(inetSocketAddress), strValueOf, !isValidIpV6Address(r2));
        } else {
            InetAddress address = inetSocketAddress.getAddress();
            sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(toAddressString(address), strValueOf, address instanceof Inet4Address);
        }
        sbNewSocketAddressStringBuilder.append(':');
        sbNewSocketAddressStringBuilder.append(strValueOf);
        return sbNewSocketAddressStringBuilder.toString();
    }

    static byte[] validIpV4ToBytes(String str) {
        int iIndexOf = str.indexOf(46, 1);
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(46, iIndexOf + 2);
        int iIndexOf3 = str.indexOf(46, iIndexOf2 + 2);
        return new byte[]{ipv4WordToByte(str, 0, iIndexOf), ipv4WordToByte(str, i11, iIndexOf2), ipv4WordToByte(str, iIndexOf2 + 1, iIndexOf3), ipv4WordToByte(str, iIndexOf3 + 1, str.length())};
    }

    public static String bytesToIpAddress(byte[] bArr, int i11, int i12) {
        if (i12 != 4) {
            if (i12 == 16) {
                return toAddressString(bArr, i11, false);
            }
            throw new IllegalArgumentException("length: " + i12 + " (expected: 4 or 16)");
        }
        StringBuilder sb2 = new StringBuilder(15);
        sb2.append(bArr[i11] & 255);
        sb2.append('.');
        sb2.append(bArr[i11 + 1] & 255);
        sb2.append('.');
        sb2.append(bArr[i11 + 2] & 255);
        sb2.append('.');
        sb2.append(bArr[i11 + 3] & 255);
        return sb2.toString();
    }

    public static Inet6Address getByName(CharSequence charSequence, boolean z11) {
        byte[] iPv6ByName = getIPv6ByName(charSequence, z11);
        if (iPv6ByName == null) {
            return null;
        }
        try {
            return Inet6Address.getByAddress((String) null, iPv6ByName, -1);
        } catch (UnknownHostException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static boolean isValidIpV4Address(String str) {
        return isValidIpV4Address(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00d3, code lost:
    
        if (r3 >= 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d5, code lost:
    
        if (r2 != 7) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00d7, code lost:
    
        if (r8 <= 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00da, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00dd, code lost:
    
        if ((r3 + 2) == r0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00df, code lost:
    
        if (r8 <= 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00e3, code lost:
    
        if (r2 < 8) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e5, code lost:
    
        if (r3 > r4) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00e8, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isValidIpV6Address(java.lang.CharSequence r14) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.NetUtil.isValidIpV6Address(java.lang.CharSequence):boolean");
    }

    public static String toAddressString(InetAddress inetAddress, boolean z11) {
        if (inetAddress instanceof Inet4Address) {
            return inetAddress.getHostAddress();
        }
        if (inetAddress instanceof Inet6Address) {
            return toAddressString(inetAddress.getAddress(), 0, z11);
        }
        throw new IllegalArgumentException("Unhandled type: " + inetAddress);
    }

    private static boolean isValidIpV4Address(CharSequence charSequence, int i11, int i12) {
        if (charSequence instanceof String) {
            return isValidIpV4Address((String) charSequence, i11, i12);
        }
        if (charSequence instanceof AsciiString) {
            return isValidIpV4Address((AsciiString) charSequence, i11, i12);
        }
        return isValidIpV4Address0(charSequence, i11, i12);
    }

    private static boolean isValidIpV4Address(String str, int i11, int i12) {
        int iIndexOf;
        int i13;
        int iIndexOf2;
        int i14;
        int iIndexOf3;
        int i15 = i12 - i11;
        return i15 <= 15 && i15 >= 7 && (iIndexOf = str.indexOf(46, i11 + 1)) > 0 && isValidIpV4Word(str, i11, iIndexOf) && (iIndexOf2 = str.indexOf(46, (i13 = iIndexOf + 2))) > 0 && isValidIpV4Word(str, i13 - 1, iIndexOf2) && (iIndexOf3 = str.indexOf(46, (i14 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(str, i14 - 1, iIndexOf3) && isValidIpV4Word(str, iIndexOf3 + 1, i12);
    }

    private static String toAddressString(byte[] bArr, int i11, boolean z11) {
        int i12;
        int i13;
        int[] iArr = new int[8];
        int i14 = i11 + 8;
        while (true) {
            i12 = 1;
            if (i11 >= i14) {
                break;
            }
            int i15 = i11 << 1;
            iArr[i11] = (bArr[i15 + 1] & 255) | ((bArr[i15] & 255) << 8);
            i11++;
        }
        int i16 = -1;
        boolean z12 = false;
        int i17 = -1;
        int i18 = -1;
        int i19 = 0;
        int i21 = 0;
        while (i19 < 8) {
            if (iArr[i19] == 0) {
                if (i17 < 0) {
                    i17 = i19;
                }
            } else if (i17 >= 0) {
                int i22 = i19 - i17;
                if (i22 > i21) {
                    i21 = i22;
                } else {
                    i17 = i18;
                }
                i18 = i17;
                i17 = -1;
            }
            i19++;
        }
        if (i17 < 0 || (i13 = i19 - i17) <= i21) {
            i17 = i18;
        } else {
            i21 = i13;
        }
        if (i21 == 1) {
            i21 = 0;
        } else {
            i16 = i17;
        }
        int i23 = i21 + i16;
        StringBuilder sb2 = new StringBuilder(39);
        if (i23 < 0) {
            sb2.append(Integer.toHexString(iArr[0]));
            while (i12 < 8) {
                sb2.append(':');
                sb2.append(Integer.toHexString(iArr[i12]));
                i12++;
            }
        } else {
            if (inRangeEndExclusive(0, i16, i23)) {
                sb2.append("::");
                if (z11 && i23 == 5 && iArr[5] == 65535) {
                    z12 = true;
                }
            } else {
                sb2.append(Integer.toHexString(iArr[0]));
            }
            while (i12 < 8) {
                if (!inRangeEndExclusive(i12, i16, i23)) {
                    if (!inRangeEndExclusive(i12 - 1, i16, i23)) {
                        if (z12 && i12 != 6) {
                            sb2.append('.');
                        } else {
                            sb2.append(':');
                        }
                    }
                    if (z12 && i12 > 5) {
                        sb2.append(iArr[i12] >> 8);
                        sb2.append('.');
                        sb2.append(iArr[i12] & 255);
                    } else {
                        sb2.append(Integer.toHexString(iArr[i12]));
                    }
                } else if (!inRangeEndExclusive(i12 - 1, i16, i23)) {
                    sb2.append("::");
                }
                i12++;
            }
        }
        return sb2.toString();
    }

    public static String toSocketAddressString(String str, int i11) {
        String strValueOf = String.valueOf(i11);
        StringBuilder sbNewSocketAddressStringBuilder = newSocketAddressStringBuilder(str, strValueOf, !isValidIpV6Address(str));
        sbNewSocketAddressStringBuilder.append(':');
        sbNewSocketAddressStringBuilder.append(strValueOf);
        return sbNewSocketAddressStringBuilder.toString();
    }

    private static boolean isValidIpV4Address(AsciiString asciiString, int i11, int i12) {
        int iIndexOf;
        int i13;
        int iIndexOf2;
        int i14;
        int iIndexOf3;
        int i15 = i12 - i11;
        return i15 <= 15 && i15 >= 7 && (iIndexOf = asciiString.indexOf('.', i11 + 1)) > 0 && isValidIpV4Word(asciiString, i11, iIndexOf) && (iIndexOf2 = asciiString.indexOf('.', (i13 = iIndexOf + 2))) > 0 && isValidIpV4Word(asciiString, i13 - 1, iIndexOf2) && (iIndexOf3 = asciiString.indexOf('.', (i14 = iIndexOf2 + 2))) > 0 && isValidIpV4Word(asciiString, i14 - 1, iIndexOf3) && isValidIpV4Word(asciiString, iIndexOf3 + 1, i12);
    }
}
