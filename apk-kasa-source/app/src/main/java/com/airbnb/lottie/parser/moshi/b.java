package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends JsonReader {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ByteString f2546s = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ByteString f2547v = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ByteString f2548w = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ByteString f2549x = ByteString.encodeUtf8("\n\r");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ByteString f2550y = ByteString.encodeUtf8("*/");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final BufferedSource f2551i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Buffer f2552k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2553o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f2554p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2555q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private String f2556r;

    b(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f2551i = bufferedSource;
        this.f2552k = bufferedSource.getBuffer();
        p(6);
    }

    private int A(String str, JsonReader.a aVar) {
        int length = aVar.f2544a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(aVar.f2544a[i11])) {
                this.f2553o = 0;
                this.f2540c[this.f2538a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    private boolean C(int i11) throws IOException {
        if (i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32) {
            return false;
        }
        if (i11 != 35) {
            if (i11 == 44) {
                return false;
            }
            if (i11 != 47 && i11 != 61) {
                if (i11 == 123 || i11 == 125 || i11 == 58) {
                    return false;
                }
                if (i11 != 59) {
                    switch (i11) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        y();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f2552k.skip(r3 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r1 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r6.f2551i.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        y();
        r3 = r6.f2552k.getByte(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        r6.f2552k.readByte();
        r6.f2552k.readByte();
        M();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r6.f2552k.readByte();
        r6.f2552k.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (L() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        throw w("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if (r1 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        y();
        M();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int D(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            okio.BufferedSource r2 = r6.f2551i
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L82
            okio.Buffer r2 = r6.f2552k
            long r4 = (long) r1
            byte r1 = r2.getByte(r4)
            r2 = 10
            if (r1 == r2) goto L80
            r2 = 32
            if (r1 == r2) goto L80
            r2 = 13
            if (r1 == r2) goto L80
            r2 = 9
            if (r1 != r2) goto L25
            goto L80
        L25:
            okio.Buffer r2 = r6.f2552k
            int r3 = r3 + (-1)
            long r3 = (long) r3
            r2.skip(r3)
            r2 = 47
            if (r1 != r2) goto L74
            okio.BufferedSource r3 = r6.f2551i
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3c
            return r1
        L3c:
            r6.y()
            okio.Buffer r3 = r6.f2552k
            r4 = 1
            byte r3 = r3.getByte(r4)
            r4 = 42
            if (r3 == r4) goto L5c
            if (r3 == r2) goto L4e
            return r1
        L4e:
            okio.Buffer r1 = r6.f2552k
            r1.readByte()
            okio.Buffer r1 = r6.f2552k
            r1.readByte()
            r6.M()
            goto L1
        L5c:
            okio.Buffer r1 = r6.f2552k
            r1.readByte()
            okio.Buffer r1 = r6.f2552k
            r1.readByte()
            boolean r1 = r6.L()
            if (r1 == 0) goto L6d
            goto L1
        L6d:
            java.lang.String r7 = "Unterminated comment"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.w(r7)
            throw r7
        L74:
            r2 = 35
            if (r1 != r2) goto L7f
            r6.y()
            r6.M()
            goto L1
        L7f:
            return r1
        L80:
            r1 = r3
            goto L2
        L82:
            if (r7 != 0) goto L86
            r7 = -1
            return r7
        L86:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.D(boolean):int");
    }

    private String E(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f2551i.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw w("Unterminated string");
            }
            if (this.f2552k.getByte(jIndexOfElement) != 92) {
                if (sb2 == null) {
                    String utf8 = this.f2552k.readUtf8(jIndexOfElement);
                    this.f2552k.readByte();
                    return utf8;
                }
                sb2.append(this.f2552k.readUtf8(jIndexOfElement));
                this.f2552k.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f2552k.readUtf8(jIndexOfElement));
            this.f2552k.readByte();
            sb2.append(J());
        }
    }

    private String G() throws IOException {
        long jIndexOfElement = this.f2551i.indexOfElement(f2548w);
        return jIndexOfElement != -1 ? this.f2552k.readUtf8(jIndexOfElement) : this.f2552k.readUtf8();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int H() throws IOException {
        String str;
        String str2;
        int i11;
        byte b11 = this.f2552k.getByte(0L);
        if (b11 == 116 || b11 == 84) {
            str = "true";
            str2 = "TRUE";
            i11 = 5;
        } else if (b11 == 102 || b11 == 70) {
            str = "false";
            str2 = "FALSE";
            i11 = 6;
        } else {
            if (b11 != 110 && b11 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i11 = 7;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length) {
            int i13 = i12 + 1;
            if (!this.f2551i.request(i13)) {
                return 0;
            }
            byte b12 = this.f2552k.getByte(i12);
            if (b12 != str.charAt(i12) && b12 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f2551i.request(length + 1) && C(this.f2552k.getByte(length))) {
            return 0;
        }
        this.f2552k.skip(length);
        this.f2553o = i11;
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (C(r11) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
    
        if (r6 != 2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0085, code lost:
    
        if (r7 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008d, code lost:
    
        if (r10 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0091, code lost:
    
        if (r8 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        if (r10 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0095, code lost:
    
        if (r10 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0099, code lost:
    
        r16.f2554p = r8;
        r16.f2552k.skip(r5);
        r16.f2553o = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a5, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a6, code lost:
    
        if (r6 == 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        if (r6 == 4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ac, code lost:
    
        if (r6 != 7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00af, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b0, code lost:
    
        r16.f2555q = r5;
        r16.f2553o = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b6, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b7, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int I() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.b.I():int");
    }

    private char J() throws IOException {
        int i11;
        int i12;
        if (!this.f2551i.request(1L)) {
            throw w("Unterminated escape sequence");
        }
        byte b11 = this.f2552k.readByte();
        if (b11 == 10 || b11 == 34 || b11 == 39 || b11 == 47 || b11 == 92) {
            return (char) b11;
        }
        if (b11 == 98) {
            return '\b';
        }
        if (b11 == 102) {
            return '\f';
        }
        if (b11 == 110) {
            return '\n';
        }
        if (b11 == 114) {
            return StringUtil.CARRIAGE_RETURN;
        }
        if (b11 == 116) {
            return '\t';
        }
        if (b11 != 117) {
            if (this.f2542e) {
                return (char) b11;
            }
            throw w("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f2551i.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            byte b12 = this.f2552k.getByte(i13);
            char c12 = (char) (c11 << 4);
            if (b12 < 48 || b12 > 57) {
                if (b12 >= 97 && b12 <= 102) {
                    i11 = b12 - 97;
                } else {
                    if (b12 < 65 || b12 > 70) {
                        throw w("\\u" + this.f2552k.readUtf8(4L));
                    }
                    i11 = b12 - 65;
                }
                i12 = i11 + 10;
            } else {
                i12 = b12 - 48;
            }
            c11 = (char) (c12 + i12);
        }
        this.f2552k.skip(4L);
        return c11;
    }

    private void K(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f2551i.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw w("Unterminated string");
            }
            if (this.f2552k.getByte(jIndexOfElement) != 92) {
                this.f2552k.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f2552k.skip(jIndexOfElement + 1);
                J();
            }
        }
    }

    private boolean L() throws IOException {
        BufferedSource bufferedSource = this.f2551i;
        ByteString byteString = f2550y;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z11 = jIndexOf != -1;
        Buffer buffer = this.f2552k;
        buffer.skip(z11 ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z11;
    }

    private void M() throws IOException {
        long jIndexOfElement = this.f2551i.indexOfElement(f2549x);
        Buffer buffer = this.f2552k;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    private void N() throws IOException {
        long jIndexOfElement = this.f2551i.indexOfElement(f2548w);
        Buffer buffer = this.f2552k;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    private void y() throws IOException {
        if (!this.f2542e) {
            throw w("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int z() throws IOException {
        int[] iArr = this.f2539b;
        int i11 = this.f2538a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iD = D(true);
            this.f2552k.readByte();
            if (iD != 44) {
                if (iD != 59) {
                    if (iD != 93) {
                        throw w("Unterminated array");
                    }
                    this.f2553o = 4;
                    return 4;
                }
                y();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iD2 = D(true);
                    this.f2552k.readByte();
                    if (iD2 != 44) {
                        if (iD2 != 59) {
                            if (iD2 != 125) {
                                throw w("Unterminated object");
                            }
                            this.f2553o = 2;
                            return 2;
                        }
                        y();
                    }
                }
                int iD3 = D(true);
                if (iD3 == 34) {
                    this.f2552k.readByte();
                    this.f2553o = 13;
                    return 13;
                }
                if (iD3 == 39) {
                    this.f2552k.readByte();
                    y();
                    this.f2553o = 12;
                    return 12;
                }
                if (iD3 != 125) {
                    y();
                    if (!C((char) iD3)) {
                        throw w("Expected name");
                    }
                    this.f2553o = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw w("Expected name");
                }
                this.f2552k.readByte();
                this.f2553o = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iD4 = D(true);
                this.f2552k.readByte();
                if (iD4 != 58) {
                    if (iD4 != 61) {
                        throw w("Expected ':'");
                    }
                    y();
                    if (this.f2551i.request(1L) && this.f2552k.getByte(0L) == 62) {
                        this.f2552k.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (D(false) == -1) {
                    this.f2553o = 18;
                    return 18;
                }
                y();
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iD5 = D(true);
        if (iD5 == 34) {
            this.f2552k.readByte();
            this.f2553o = 9;
            return 9;
        }
        if (iD5 == 39) {
            y();
            this.f2552k.readByte();
            this.f2553o = 8;
            return 8;
        }
        if (iD5 != 44 && iD5 != 59) {
            if (iD5 == 91) {
                this.f2552k.readByte();
                this.f2553o = 3;
                return 3;
            }
            if (iD5 != 93) {
                if (iD5 == 123) {
                    this.f2552k.readByte();
                    this.f2553o = 1;
                    return 1;
                }
                int iH = H();
                if (iH != 0) {
                    return iH;
                }
                int I = I();
                if (I != 0) {
                    return I;
                }
                if (!C(this.f2552k.getByte(0L))) {
                    throw w("Expected value");
                }
                y();
                this.f2553o = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f2552k.readByte();
                this.f2553o = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw w("Unexpected value");
        }
        y();
        this.f2553o = 7;
        return 7;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void b() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 3) {
            p(1);
            this.f2541d[this.f2538a - 1] = 0;
            this.f2553o = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + o() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void c() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 1) {
            p(3);
            this.f2553o = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + o() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2553o = 0;
        this.f2539b[0] = 8;
        this.f2538a = 1;
        this.f2552k.clear();
        this.f2551i.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void d() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + o() + " at path " + getPath());
        }
        int i11 = this.f2538a - 1;
        this.f2538a = i11;
        int[] iArr = this.f2541d;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f2553o = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void e() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + o() + " at path " + getPath());
        }
        int i11 = this.f2538a - 1;
        this.f2538a = i11;
        this.f2540c[i11] = null;
        int[] iArr = this.f2541d;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f2553o = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean g() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        return (iZ == 2 || iZ == 4 || iZ == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean i() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 5) {
            this.f2553o = 0;
            int[] iArr = this.f2541d;
            int i11 = this.f2538a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iZ == 6) {
            this.f2553o = 0;
            int[] iArr2 = this.f2541d;
            int i12 = this.f2538a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + o() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double j() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 16) {
            this.f2553o = 0;
            int[] iArr = this.f2541d;
            int i11 = this.f2538a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f2554p;
        }
        if (iZ == 17) {
            this.f2556r = this.f2552k.readUtf8(this.f2555q);
        } else if (iZ == 9) {
            this.f2556r = E(f2547v);
        } else if (iZ == 8) {
            this.f2556r = E(f2546s);
        } else if (iZ == 10) {
            this.f2556r = G();
        } else if (iZ != 11) {
            throw new JsonDataException("Expected a double but was " + o() + " at path " + getPath());
        }
        this.f2553o = 11;
        try {
            double d11 = Double.parseDouble(this.f2556r);
            if (this.f2542e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f2556r = null;
                this.f2553o = 0;
                int[] iArr2 = this.f2541d;
                int i12 = this.f2538a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f2556r + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int k() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 16) {
            long j11 = this.f2554p;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f2553o = 0;
                int[] iArr = this.f2541d;
                int i12 = this.f2538a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f2554p + " at path " + getPath());
        }
        if (iZ == 17) {
            this.f2556r = this.f2552k.readUtf8(this.f2555q);
        } else if (iZ == 9 || iZ == 8) {
            String strE = iZ == 9 ? E(f2547v) : E(f2546s);
            this.f2556r = strE;
            try {
                int i13 = Integer.parseInt(strE);
                this.f2553o = 0;
                int[] iArr2 = this.f2541d;
                int i14 = this.f2538a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iZ != 11) {
            throw new JsonDataException("Expected an int but was " + o() + " at path " + getPath());
        }
        this.f2553o = 11;
        try {
            double d11 = Double.parseDouble(this.f2556r);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f2556r = null;
                this.f2553o = 0;
                int[] iArr3 = this.f2541d;
                int i16 = this.f2538a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new JsonDataException("Expected an int but was " + this.f2556r + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f2556r + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String l() throws IOException {
        String strE;
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 14) {
            strE = G();
        } else if (iZ == 13) {
            strE = E(f2547v);
        } else if (iZ == 12) {
            strE = E(f2546s);
        } else {
            if (iZ != 15) {
                throw new JsonDataException("Expected a name but was " + o() + " at path " + getPath());
            }
            strE = this.f2556r;
        }
        this.f2553o = 0;
        this.f2540c[this.f2538a - 1] = strE;
        return strE;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String m() throws IOException {
        String utf8;
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 10) {
            utf8 = G();
        } else if (iZ == 9) {
            utf8 = E(f2547v);
        } else if (iZ == 8) {
            utf8 = E(f2546s);
        } else if (iZ == 11) {
            utf8 = this.f2556r;
            this.f2556r = null;
        } else if (iZ == 16) {
            utf8 = Long.toString(this.f2554p);
        } else {
            if (iZ != 17) {
                throw new JsonDataException("Expected a string but was " + o() + " at path " + getPath());
            }
            utf8 = this.f2552k.readUtf8(this.f2555q);
        }
        this.f2553o = 0;
        int[] iArr = this.f2541d;
        int i11 = this.f2538a - 1;
        iArr[i11] = iArr[i11] + 1;
        return utf8;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token o() throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        switch (iZ) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int q(JsonReader.a aVar) throws IOException {
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ < 12 || iZ > 15) {
            return -1;
        }
        if (iZ == 15) {
            return A(this.f2556r, aVar);
        }
        int iSelect = this.f2551i.select(aVar.f2545b);
        if (iSelect != -1) {
            this.f2553o = 0;
            this.f2540c[this.f2538a - 1] = aVar.f2544a[iSelect];
            return iSelect;
        }
        String str = this.f2540c[this.f2538a - 1];
        String strL = l();
        int iA = A(strL, aVar);
        if (iA == -1) {
            this.f2553o = 15;
            this.f2556r = strL;
            this.f2540c[this.f2538a - 1] = str;
        }
        return iA;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void r() throws IOException {
        if (this.f2543f) {
            throw new JsonDataException("Cannot skip unexpected " + o() + " at " + getPath());
        }
        int iZ = this.f2553o;
        if (iZ == 0) {
            iZ = z();
        }
        if (iZ == 14) {
            N();
        } else if (iZ == 13) {
            K(f2547v);
        } else if (iZ == 12) {
            K(f2546s);
        } else if (iZ != 15) {
            throw new JsonDataException("Expected a name but was " + o() + " at path " + getPath());
        }
        this.f2553o = 0;
        this.f2540c[this.f2538a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void s() throws IOException {
        if (this.f2543f) {
            throw new JsonDataException("Cannot skip unexpected " + o() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iZ = this.f2553o;
            if (iZ == 0) {
                iZ = z();
            }
            if (iZ == 3) {
                p(1);
            } else if (iZ == 1) {
                p(3);
            } else {
                if (iZ == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + o() + " at path " + getPath());
                    }
                    this.f2538a--;
                } else if (iZ == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + o() + " at path " + getPath());
                    }
                    this.f2538a--;
                } else if (iZ == 14 || iZ == 10) {
                    N();
                } else if (iZ == 9 || iZ == 13) {
                    K(f2547v);
                } else if (iZ == 8 || iZ == 12) {
                    K(f2546s);
                } else if (iZ == 17) {
                    this.f2552k.skip(this.f2555q);
                } else if (iZ == 18) {
                    throw new JsonDataException("Expected a value but was " + o() + " at path " + getPath());
                }
                this.f2553o = 0;
            }
            i11++;
            this.f2553o = 0;
        } while (i11 != 0);
        int[] iArr = this.f2541d;
        int i12 = this.f2538a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f2540c[i12 - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.f2551i + ")";
    }
}
