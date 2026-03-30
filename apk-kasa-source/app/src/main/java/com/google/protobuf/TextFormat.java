package com.google.protobuf;

import androidx.core.location.LocationRequestCompat;
import com.google.protobuf.Descriptors;
import com.google.protobuf.b1;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class TextFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f8893a = Logger.getLogger(TextFormat.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Parser f8894b = Parser.a().a();

    public static class InvalidEscapeSequenceException extends IOException {
        private static final long serialVersionUID = -8164033650142593304L;

        InvalidEscapeSequenceException(String str) {
            super(str);
        }
    }

    public static class ParseException extends IOException {
        private static final long serialVersionUID = 3196188060225107702L;
        private final int column;
        private final int line;

        public ParseException(String str) {
            this(-1, -1, str);
        }

        public int getColumn() {
            return this.column;
        }

        public int getLine() {
            return this.line;
        }

        public ParseException(int i11, int i12, String str) {
            super(Integer.toString(i11) + SSLClient.COLON + i12 + ": " + str);
            this.line = i11;
            this.column = i12;
        }
    }

    public static class Parser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f8895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SingularOverwritePolicy f8897c;

        public enum SingularOverwritePolicy {
            ALLOW_SINGULAR_OVERWRITES,
            FORBID_SINGULAR_OVERWRITES
        }

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f8898a = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f8899b = false;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private SingularOverwritePolicy f8900c = SingularOverwritePolicy.ALLOW_SINGULAR_OVERWRITES;

            public Parser a() {
                return new Parser(this.f8898a, this.f8899b, this.f8900c, null, null);
            }
        }

        /* synthetic */ Parser(boolean z11, boolean z12, SingularOverwritePolicy singularOverwritePolicy, y0 y0Var, a aVar) {
            this(z11, z12, singularOverwritePolicy, y0Var);
        }

        public static a a() {
            return new a();
        }

        private Parser(boolean z11, boolean z12, SingularOverwritePolicy singularOverwritePolicy, y0 y0Var) {
            this.f8895a = z11;
            this.f8896b = z12;
            this.f8897c = singularOverwritePolicy;
        }
    }

    public static class UnknownFieldParseException extends ParseException {
        private final String unknownField;

        public UnknownFieldParseException(String str) {
            this(-1, -1, "", str);
        }

        public String getUnknownField() {
            return this.unknownField;
        }

        public UnknownFieldParseException(int i11, int i12, String str, String str2) {
            super(i11, i12, str2);
            this.unknownField = str;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8901a;

        static {
            int[] iArr = new int[Descriptors.FieldDescriptor.Type.values().length];
            f8901a = iArr;
            try {
                iArr[Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8901a[Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f8902b = new b(true);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f8903c = new b(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f8904a;

        private b(boolean z11) {
            this.f8904a = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(h0 h0Var, c cVar) throws IOException {
            for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : h0Var.getAllFields().entrySet()) {
                d(entry.getKey(), entry.getValue(), cVar);
            }
            h(h0Var.getUnknownFields(), cVar);
        }

        private void d(Descriptors.FieldDescriptor fieldDescriptor, Object obj, c cVar) throws IOException {
            if (!fieldDescriptor.Q()) {
                f(fieldDescriptor, obj, cVar);
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                f(fieldDescriptor, it.next(), cVar);
            }
        }

        private void e(Descriptors.FieldDescriptor fieldDescriptor, Object obj, c cVar) throws IOException {
            switch (a.f8901a[fieldDescriptor.w().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    cVar.d(((Integer) obj).toString());
                    break;
                case 4:
                case 5:
                case 6:
                    cVar.d(((Long) obj).toString());
                    break;
                case 7:
                    cVar.d(((Boolean) obj).toString());
                    break;
                case 8:
                    cVar.d(((Float) obj).toString());
                    break;
                case 9:
                    cVar.d(((Double) obj).toString());
                    break;
                case 10:
                case 11:
                    cVar.d(TextFormat.t(((Integer) obj).intValue()));
                    break;
                case 12:
                case 13:
                    cVar.d(TextFormat.u(((Long) obj).longValue()));
                    break;
                case 14:
                    cVar.d(SSLClient.DOUBLE_QUOTATION);
                    cVar.d(this.f8904a ? x0.e((String) obj) : TextFormat.e((String) obj).replace("\n", "\\n"));
                    cVar.d(SSLClient.DOUBLE_QUOTATION);
                    break;
                case 15:
                    cVar.d(SSLClient.DOUBLE_QUOTATION);
                    if (obj instanceof ByteString) {
                        cVar.d(TextFormat.c((ByteString) obj));
                    } else {
                        cVar.d(TextFormat.d((byte[]) obj));
                    }
                    cVar.d(SSLClient.DOUBLE_QUOTATION);
                    break;
                case 16:
                    cVar.d(((Descriptors.d) obj).getName());
                    break;
                case 17:
                case 18:
                    c((e0) obj, cVar);
                    break;
            }
        }

        private void f(Descriptors.FieldDescriptor fieldDescriptor, Object obj, c cVar) throws IOException {
            if (fieldDescriptor.x()) {
                cVar.d("[");
                if (fieldDescriptor.l().r().getMessageSetWireFormat() && fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.MESSAGE && fieldDescriptor.B() && fieldDescriptor.q() == fieldDescriptor.u()) {
                    cVar.d(fieldDescriptor.u().b());
                } else {
                    cVar.d(fieldDescriptor.b());
                }
                cVar.d("]");
            } else if (fieldDescriptor.w() == Descriptors.FieldDescriptor.Type.GROUP) {
                cVar.d(fieldDescriptor.u().getName());
            } else {
                cVar.d(fieldDescriptor.getName());
            }
            Descriptors.FieldDescriptor.JavaType javaTypeT = fieldDescriptor.t();
            Descriptors.FieldDescriptor.JavaType javaType = Descriptors.FieldDescriptor.JavaType.MESSAGE;
            if (javaTypeT == javaType) {
                cVar.d(" {");
                cVar.a();
                cVar.b();
            } else {
                cVar.d(": ");
            }
            e(fieldDescriptor, obj, cVar);
            if (fieldDescriptor.t() == javaType) {
                cVar.c();
                cVar.d("}");
            }
            cVar.a();
        }

        private void g(int i11, int i12, List<?> list, c cVar) throws IOException {
            for (Object obj : list) {
                cVar.d(String.valueOf(i11));
                cVar.d(": ");
                TextFormat.r(i12, obj, cVar);
                cVar.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(b1 b1Var, c cVar) throws IOException {
            for (Map.Entry<Integer, b1.c> entry : b1Var.e().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                b1.c value = entry.getValue();
                g(iIntValue, 0, value.r(), cVar);
                g(iIntValue, 5, value.k(), cVar);
                g(iIntValue, 1, value.l(), cVar);
                g(iIntValue, 2, value.o(), cVar);
                for (b1 b1Var2 : value.m()) {
                    cVar.d(entry.getKey().toString());
                    cVar.d(" {");
                    cVar.a();
                    cVar.b();
                    h(b1Var2, cVar);
                    cVar.c();
                    cVar.d("}");
                    cVar.a();
                }
            }
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f8905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final StringBuilder f8906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8908d;

        /* synthetic */ c(Appendable appendable, boolean z11, a aVar) {
            this(appendable, z11);
        }

        public void a() throws IOException {
            if (!this.f8907c) {
                this.f8905a.append("\n");
            }
            this.f8908d = true;
        }

        public void b() {
            this.f8906b.append("  ");
        }

        public void c() {
            int length = this.f8906b.length();
            if (length == 0) {
                throw new IllegalArgumentException(" Outdent() without matching Indent().");
            }
            this.f8906b.setLength(length - 2);
        }

        public void d(CharSequence charSequence) throws IOException {
            if (this.f8908d) {
                this.f8908d = false;
                this.f8905a.append(this.f8907c ? SSLClient.WHITE_SPACE : this.f8906b);
            }
            this.f8905a.append(charSequence);
        }

        private c(Appendable appendable, boolean z11) {
            this.f8906b = new StringBuilder();
            this.f8908d = false;
            this.f8905a = appendable;
            this.f8907c = z11;
        }
    }

    private TextFormat() {
    }

    private static int b(byte b11) {
        if (48 > b11 || b11 > 57) {
            return ((97 > b11 || b11 > 122) ? b11 - 65 : b11 - 97) + 10;
        }
        return b11 - 48;
    }

    public static String c(ByteString byteString) {
        return x0.a(byteString);
    }

    public static String d(byte[] bArr) {
        return x0.c(bArr);
    }

    public static String e(String str) {
        return x0.d(str);
    }

    private static boolean f(byte b11) {
        return (48 <= b11 && b11 <= 57) || (97 <= b11 && b11 <= 102) || (65 <= b11 && b11 <= 70);
    }

    private static boolean g(byte b11) {
        return 48 <= b11 && b11 <= 55;
    }

    private static c h(Appendable appendable) {
        return new c(appendable, false, null);
    }

    static int i(String str) throws NumberFormatException {
        return (int) k(str, true, false);
    }

    static long j(String str) throws NumberFormatException {
        return k(str, true, true);
    }

    private static long k(String str, boolean z11, boolean z12) throws NumberFormatException {
        int i11;
        int i12 = 0;
        if (str.startsWith("-", 0)) {
            if (!z11) {
                throw new NumberFormatException("Number must be positive: " + str);
            }
            i12 = 1;
        }
        int i13 = i12;
        if (str.startsWith("0x", i12)) {
            i12 += 2;
            i11 = 16;
        } else {
            i11 = str.startsWith("0", i12) ? 8 : 10;
        }
        String strSubstring = str.substring(i12);
        if (strSubstring.length() < 16) {
            long j11 = Long.parseLong(strSubstring, i11);
            if (i13 != 0) {
                j11 = -j11;
            }
            if (z12) {
                return j11;
            }
            if (z11) {
                if (j11 <= 2147483647L && j11 >= -2147483648L) {
                    return j11;
                }
                throw new NumberFormatException("Number out of range for 32-bit signed integer: " + str);
            }
            if (j11 < 4294967296L && j11 >= 0) {
                return j11;
            }
            throw new NumberFormatException("Number out of range for 32-bit unsigned integer: " + str);
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i11);
        if (i13 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (z12) {
            if (z11) {
                if (bigInteger.bitLength() > 63) {
                    throw new NumberFormatException("Number out of range for 64-bit signed integer: " + str);
                }
            } else if (bigInteger.bitLength() > 64) {
                throw new NumberFormatException("Number out of range for 64-bit unsigned integer: " + str);
            }
        } else if (z11) {
            if (bigInteger.bitLength() > 31) {
                throw new NumberFormatException("Number out of range for 32-bit signed integer: " + str);
            }
        } else if (bigInteger.bitLength() > 32) {
            throw new NumberFormatException("Number out of range for 32-bit unsigned integer: " + str);
        }
        return bigInteger.longValue();
    }

    static int l(String str) throws NumberFormatException {
        return (int) k(str, false, false);
    }

    static long m(String str) throws NumberFormatException {
        return k(str, false, true);
    }

    public static void n(h0 h0Var, Appendable appendable) throws IOException {
        b.f8902b.c(h0Var, h(appendable));
    }

    public static void o(b1 b1Var, Appendable appendable) throws IOException {
        b.f8902b.h(b1Var, h(appendable));
    }

    public static String p(h0 h0Var) {
        try {
            StringBuilder sb2 = new StringBuilder();
            n(h0Var, sb2);
            return sb2.toString();
        } catch (IOException e11) {
            throw new IllegalStateException(e11);
        }
    }

    public static String q(b1 b1Var) {
        try {
            StringBuilder sb2 = new StringBuilder();
            o(b1Var, sb2);
            return sb2.toString();
        } catch (IOException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(int i11, Object obj, c cVar) throws IOException {
        int iB = WireFormat.b(i11);
        if (iB == 0) {
            cVar.d(u(((Long) obj).longValue()));
            return;
        }
        if (iB == 1) {
            cVar.d(String.format(null, "0x%016x", (Long) obj));
            return;
        }
        if (iB != 2) {
            if (iB == 3) {
                b.f8902b.h((b1) obj, cVar);
                return;
            } else {
                if (iB == 5) {
                    cVar.d(String.format(null, "0x%08x", (Integer) obj));
                    return;
                }
                throw new IllegalArgumentException("Bad tag: " + i11);
            }
        }
        try {
            b1 b1VarN = b1.n((ByteString) obj);
            cVar.d("{");
            cVar.a();
            cVar.b();
            b.f8902b.h(b1VarN, cVar);
            cVar.c();
            cVar.d("}");
        } catch (InvalidProtocolBufferException unused) {
            cVar.d(SSLClient.DOUBLE_QUOTATION);
            cVar.d(c((ByteString) obj));
            cVar.d(SSLClient.DOUBLE_QUOTATION);
        }
    }

    public static ByteString s(CharSequence charSequence) throws InvalidEscapeSequenceException {
        int i11;
        int i12;
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(charSequence.toString());
        int size = byteStringCopyFromUtf8.size();
        byte[] bArr = new byte[size];
        int i13 = 0;
        int i14 = 0;
        while (i13 < byteStringCopyFromUtf8.size()) {
            byte bByteAt = byteStringCopyFromUtf8.byteAt(i13);
            if (bByteAt == 92) {
                i13++;
                if (i13 >= byteStringCopyFromUtf8.size()) {
                    throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\' at end of string.");
                }
                byte bByteAt2 = byteStringCopyFromUtf8.byteAt(i13);
                if (g(bByteAt2)) {
                    int iB = b(bByteAt2);
                    int i15 = i13 + 1;
                    if (i15 < byteStringCopyFromUtf8.size() && g(byteStringCopyFromUtf8.byteAt(i15))) {
                        iB = (iB * 8) + b(byteStringCopyFromUtf8.byteAt(i15));
                        i13 = i15;
                    }
                    int i16 = i13 + 1;
                    if (i16 < byteStringCopyFromUtf8.size() && g(byteStringCopyFromUtf8.byteAt(i16))) {
                        iB = (iB * 8) + b(byteStringCopyFromUtf8.byteAt(i16));
                        i13 = i16;
                    }
                    i11 = i14 + 1;
                    bArr[i14] = (byte) iB;
                } else {
                    if (bByteAt2 == 34) {
                        i12 = i14 + 1;
                        bArr[i14] = 34;
                    } else if (bByteAt2 == 39) {
                        i12 = i14 + 1;
                        bArr[i14] = 39;
                    } else if (bByteAt2 == 92) {
                        i12 = i14 + 1;
                        bArr[i14] = 92;
                    } else if (bByteAt2 == 102) {
                        i12 = i14 + 1;
                        bArr[i14] = 12;
                    } else if (bByteAt2 == 110) {
                        i12 = i14 + 1;
                        bArr[i14] = 10;
                    } else if (bByteAt2 == 114) {
                        i12 = i14 + 1;
                        bArr[i14] = 13;
                    } else if (bByteAt2 == 116) {
                        i12 = i14 + 1;
                        bArr[i14] = 9;
                    } else if (bByteAt2 == 118) {
                        i12 = i14 + 1;
                        bArr[i14] = 11;
                    } else if (bByteAt2 == 120) {
                        i13++;
                        if (i13 >= byteStringCopyFromUtf8.size() || !f(byteStringCopyFromUtf8.byteAt(i13))) {
                            throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\x' with no digits");
                        }
                        int iB2 = b(byteStringCopyFromUtf8.byteAt(i13));
                        int i17 = i13 + 1;
                        if (i17 < byteStringCopyFromUtf8.size() && f(byteStringCopyFromUtf8.byteAt(i17))) {
                            iB2 = (iB2 * 16) + b(byteStringCopyFromUtf8.byteAt(i17));
                            i13 = i17;
                        }
                        i11 = i14 + 1;
                        bArr[i14] = (byte) iB2;
                    } else if (bByteAt2 == 97) {
                        i12 = i14 + 1;
                        bArr[i14] = 7;
                    } else {
                        if (bByteAt2 != 98) {
                            throw new InvalidEscapeSequenceException("Invalid escape sequence: '\\" + ((char) bByteAt2) + '\'');
                        }
                        i12 = i14 + 1;
                        bArr[i14] = 8;
                    }
                    i14 = i12;
                    i13++;
                }
            } else {
                i11 = i14 + 1;
                bArr[i14] = bByteAt;
            }
            i14 = i11;
            i13++;
        }
        return size == i14 ? ByteString.wrap(bArr) : ByteString.copyFrom(bArr, 0, i14);
    }

    public static String t(int i11) {
        return i11 >= 0 ? Integer.toString(i11) : Long.toString(((long) i11) & 4294967295L);
    }

    public static String u(long j11) {
        return j11 >= 0 ? Long.toString(j11) : BigInteger.valueOf(j11 & LocationRequestCompat.PASSIVE_INTERVAL).setBit(63).toString();
    }
}
