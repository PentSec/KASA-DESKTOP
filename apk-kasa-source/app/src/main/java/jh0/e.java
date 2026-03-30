package jh0;

/* JADX INFO: compiled from: JavaUnicodeEscaper.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class e extends i {
    public e(int i11, int i12, boolean z11) {
        super(i11, i12, z11);
    }

    public static e h(int i11, int i12) {
        return new e(i11, i12, false);
    }

    @Override // jh0.i
    protected String g(int i11) {
        char[] chars = Character.toChars(i11);
        return "\\u" + b.a(chars[0]) + "\\u" + b.a(chars[1]);
    }
}
