package com.google.protobuf;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: classes2.dex */
final class x0 {

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteString f9185a;

        a(ByteString byteString) {
            this.f9185a = byteString;
        }

        @Override // com.google.protobuf.x0.c
        public byte a(int i11) {
            return this.f9185a.byteAt(i11);
        }

        @Override // com.google.protobuf.x0.c
        public int size() {
            return this.f9185a.size();
        }
    }

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f9186a;

        b(byte[] bArr) {
            this.f9186a = bArr;
        }

        @Override // com.google.protobuf.x0.c
        public byte a(int i11) {
            return this.f9186a[i11];
        }

        @Override // com.google.protobuf.x0.c
        public int size() {
            return this.f9186a.length;
        }
    }

    /* JADX INFO: compiled from: TextFormatEscaper.java */
    private interface c {
        byte a(int i11);

        int size();
    }

    static String a(ByteString byteString) {
        return b(new a(byteString));
    }

    static String b(c cVar) {
        StringBuilder sb2 = new StringBuilder(cVar.size());
        for (int i11 = 0; i11 < cVar.size(); i11++) {
            byte bA = cVar.a(i11);
            if (bA == 34) {
                sb2.append("\\\"");
            } else if (bA == 39) {
                sb2.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bA >>> 6) & 3) + 48));
                            sb2.append((char) (((bA >>> 3) & 7) + 48));
                            sb2.append((char) ((bA & 7) + 48));
                        } else {
                            sb2.append((char) bA);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    static String c(byte[] bArr) {
        return b(new b(bArr));
    }

    static String d(String str) {
        return str.replace(SSLClient.ESCAPE, "\\\\").replace(SSLClient.DOUBLE_QUOTATION, "\\\"");
    }

    static String e(String str) {
        return a(ByteString.copyFromUtf8(str));
    }
}
