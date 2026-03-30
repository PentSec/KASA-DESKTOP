package ym;

/* JADX INFO: compiled from: WhoCalledStackTrace.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public Class<?> a() {
        try {
            return Class.forName(new Throwable().getStackTrace()[3].getClassName());
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
