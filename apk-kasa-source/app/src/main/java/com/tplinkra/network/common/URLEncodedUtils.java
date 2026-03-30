package com.tplinkra.network.common;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.common.helpers.KeyValue;
import com.tplinkra.common.utils.Args;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class URLEncodedUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BitSet f73346a = new BitSet(256);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BitSet f73347b = new BitSet(256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BitSet f73348c = new BitSet(256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BitSet f73349d = new BitSet(256);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BitSet f73350e = new BitSet(256);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BitSet f73351f = new BitSet(256);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BitSet f73352g = new BitSet(256);

    static {
        for (int i11 = 97; i11 <= 122; i11++) {
            f73346a.set(i11);
        }
        for (int i12 = 65; i12 <= 90; i12++) {
            f73346a.set(i12);
        }
        for (int i13 = 48; i13 <= 57; i13++) {
            f73346a.set(i13);
        }
        BitSet bitSet = f73346a;
        bitSet.set(95);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(42);
        f73352g.or(bitSet);
        bitSet.set(33);
        bitSet.set(BR.liveTagLiveData);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        BitSet bitSet2 = f73347b;
        bitSet2.set(44);
        bitSet2.set(59);
        bitSet2.set(58);
        bitSet2.set(36);
        bitSet2.set(38);
        bitSet2.set(43);
        bitSet2.set(61);
        BitSet bitSet3 = f73348c;
        bitSet3.or(bitSet);
        bitSet3.or(bitSet2);
        BitSet bitSet4 = f73349d;
        bitSet4.or(bitSet);
        bitSet4.set(47);
        bitSet4.set(59);
        bitSet4.set(58);
        bitSet4.set(64);
        bitSet4.set(38);
        bitSet4.set(61);
        bitSet4.set(43);
        bitSet4.set(36);
        bitSet4.set(44);
        BitSet bitSet5 = f73351f;
        bitSet5.set(59);
        bitSet5.set(47);
        bitSet5.set(63);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        bitSet5.set(91);
        bitSet5.set(93);
        BitSet bitSet6 = f73350e;
        bitSet6.or(bitSet5);
        bitSet6.or(bitSet);
    }

    private static String a(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return j(str, charset, true);
    }

    static String b(String str, Charset charset) {
        return k(str, charset, f73349d, false);
    }

    static String c(String str, Charset charset) {
        return k(str, charset, f73350e, false);
    }

    static String d(String str, Charset charset) {
        return k(str, charset, f73348c, false);
    }

    private static String e(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return k(str, charset, f73352g, true);
    }

    public static String f(Iterable<? extends KeyValue> iterable, char c11, Charset charset) {
        Args.a(iterable, "Parameters");
        StringBuilder sb2 = new StringBuilder();
        for (KeyValue keyValue : iterable) {
            String strE = e(keyValue.getKey(), charset);
            String strE2 = e((String) keyValue.getValue(), charset);
            if (sb2.length() > 0) {
                sb2.append(c11);
            }
            sb2.append(strE);
            if (strE2 != null) {
                sb2.append("=");
                sb2.append(strE2);
            }
        }
        return sb2.toString();
    }

    public static String g(Iterable<? extends KeyValue> iterable, Charset charset) {
        return f(iterable, '&', charset);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.tplinkra.common.helpers.KeyValue> h(com.tplinkra.network.common.CharArrayBuffer r7, java.nio.charset.Charset r8, char... r9) {
        /*
            java.lang.String r0 = "Char array buffer"
            com.tplinkra.common.utils.Args.a(r7, r0)
            com.tplinkra.network.common.TokenParser r0 = com.tplinkra.network.common.TokenParser.f73330a
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>()
            int r2 = r9.length
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r2) goto L19
            char r5 = r9[r4]
            r1.set(r5)
            int r4 = r4 + 1
            goto Lf
        L19:
            com.tplinkra.network.common.ParserCursor r9 = new com.tplinkra.network.common.ParserCursor
            int r2 = r7.length()
            r9.<init>(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L27:
            boolean r3 = r9.a()
            if (r3 != 0) goto L7e
            r3 = 61
            r1.set(r3)
            java.lang.String r4 = r0.e(r7, r9, r1)
            boolean r5 = r9.a()
            if (r5 != 0) goto L66
            int r5 = r9.getPos()
            char r5 = r7.charAt(r5)
            int r6 = r9.getPos()
            int r6 = r6 + 1
            r9.b(r6)
            if (r5 != r3) goto L66
            r1.clear(r3)
            java.lang.String r3 = r0.f(r7, r9, r1)
            boolean r5 = r9.a()
            if (r5 != 0) goto L67
            int r5 = r9.getPos()
            int r5 = r5 + 1
            r9.b(r5)
            goto L67
        L66:
            r3 = 0
        L67:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L27
            com.tplinkra.common.helpers.KeyValue r5 = new com.tplinkra.common.helpers.KeyValue
            java.lang.String r4 = a(r4, r8)
            java.lang.String r3 = a(r3, r8)
            r5.<init>(r4, r3)
            r2.add(r5)
            goto L27
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.network.common.URLEncodedUtils.h(com.tplinkra.network.common.CharArrayBuffer, java.nio.charset.Charset, char[]):java.util.List");
    }

    public static List<KeyValue> i(String str, Charset charset) {
        if (str == null) {
            return Collections.emptyList();
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        return h(charArrayBuffer, charset, '&', ';');
    }

    private static String j(String str, Charset charset, boolean z11) {
        if (str == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        while (charBufferWrap.hasRemaining()) {
            char c11 = charBufferWrap.get();
            if (c11 == '%' && charBufferWrap.remaining() >= 2) {
                char c12 = charBufferWrap.get();
                char c13 = charBufferWrap.get();
                int iDigit = Character.digit(c12, 16);
                int iDigit2 = Character.digit(c13, 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    byteBufferAllocate.put((byte) 37);
                    byteBufferAllocate.put((byte) c12);
                    byteBufferAllocate.put((byte) c13);
                } else {
                    byteBufferAllocate.put((byte) ((iDigit << 4) + iDigit2));
                }
            } else if (z11 && c11 == '+') {
                byteBufferAllocate.put((byte) 32);
            } else {
                byteBufferAllocate.put((byte) c11);
            }
        }
        byteBufferAllocate.flip();
        return charset.decode(byteBufferAllocate).toString();
    }

    private static String k(String str, Charset charset, BitSet bitSet, boolean z11) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ByteBuffer byteBufferEncode = charset.encode(str);
        while (byteBufferEncode.hasRemaining()) {
            int i11 = byteBufferEncode.get() & 255;
            if (bitSet.get(i11)) {
                sb2.append((char) i11);
            } else if (z11 && i11 == 32) {
                sb2.append('+');
            } else {
                sb2.append("%");
                char upperCase = Character.toUpperCase(Character.forDigit((i11 >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(i11 & 15, 16));
                sb2.append(upperCase);
                sb2.append(upperCase2);
            }
        }
        return sb2.toString();
    }
}
