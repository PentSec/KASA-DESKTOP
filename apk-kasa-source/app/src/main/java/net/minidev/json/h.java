package net.minidev.json;

import java.io.IOException;

/* JADX INFO: compiled from: JStylerObj.java */
/* JADX INFO: loaded from: classes8.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f83447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f83448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f83449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f83450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f83451e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class b implements InterfaceC0622h {
        private b() {
        }

        @Override // net.minidev.json.h.InterfaceC0622h
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt == '/') {
                        appendable.append("\\/");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 0) & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class c implements InterfaceC0622h {
        private c() {
        }

        @Override // net.minidev.json.h.InterfaceC0622h
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 0) & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exeption");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class d implements g {
        private d() {
        }

        @Override // net.minidev.json.h.g
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if (h.c(cCharAt) || h.f(cCharAt)) {
                return true;
            }
            for (int i11 = 1; i11 < length; i11++) {
                char cCharAt2 = str.charAt(i11);
                if (h.e(cCharAt2) || h.f(cCharAt2)) {
                    return true;
                }
            }
            if (h.a(str)) {
                return true;
            }
            char cCharAt3 = str.charAt(0);
            if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
                int i12 = 1;
                while (i12 < length) {
                    cCharAt3 = str.charAt(i12);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i12++;
                }
                if (i12 == length) {
                    return true;
                }
                if (cCharAt3 == '.') {
                    i12++;
                }
                while (i12 < length) {
                    cCharAt3 = str.charAt(i12);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i12++;
                }
                if (i12 == length) {
                    return true;
                }
                if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                    i12++;
                    if (i12 == length) {
                        return false;
                    }
                    char cCharAt4 = str.charAt(i12);
                    if (cCharAt4 == '+' || cCharAt4 == '-') {
                        i12++;
                        str.charAt(i12);
                    }
                }
                if (i12 == length) {
                    return false;
                }
                while (i12 < length) {
                    char cCharAt5 = str.charAt(i12);
                    if (cCharAt5 < '0' || cCharAt5 > '9') {
                        break;
                    }
                    i12++;
                }
                if (i12 == length) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class e implements g {
        private e() {
        }

        @Override // net.minidev.json.h.g
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
                return true;
            }
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt2 = str.charAt(i11);
                if (h.b(cCharAt2) || h.c(cCharAt2) || h.d(cCharAt2) || h.f(cCharAt2)) {
                    return true;
                }
            }
            return h.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class f implements g {
        private f() {
        }

        @Override // net.minidev.json.h.g
        public boolean a(String str) {
            return true;
        }
    }

    /* JADX INFO: compiled from: JStylerObj.java */
    public interface g {
        boolean a(String str);
    }

    /* JADX INFO: renamed from: net.minidev.json.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JStylerObj.java */
    public interface InterfaceC0622h {
        void a(String str, Appendable appendable);
    }

    static {
        f83447a = new e();
        f83448b = new f();
        f83449c = new d();
        f83450d = new c();
        f83451e = new b();
    }

    public static boolean a(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'n') {
            return str.equals("null");
        }
        if (cCharAt == 't') {
            return str.equals("true");
        }
        if (cCharAt == 'f') {
            return str.equals("false");
        }
        if (cCharAt == 'N') {
            return str.equals("NaN");
        }
        return false;
    }

    public static boolean b(char c11) {
        return c11 == '\r' || c11 == '\n' || c11 == '\t' || c11 == ' ';
    }

    public static boolean c(char c11) {
        return c11 == '{' || c11 == '[' || c11 == ',' || c11 == '}' || c11 == ']' || c11 == ':' || c11 == '\'' || c11 == '\"';
    }

    public static boolean d(char c11) {
        return c11 == '\b' || c11 == '\f' || c11 == '\n';
    }

    public static boolean e(char c11) {
        return c11 == '}' || c11 == ']' || c11 == ',' || c11 == ':';
    }

    public static boolean f(char c11) {
        return (c11 >= 0 && c11 <= 31) || (c11 >= 127 && c11 <= 159) || (c11 >= 8192 && c11 <= 8447);
    }
}
