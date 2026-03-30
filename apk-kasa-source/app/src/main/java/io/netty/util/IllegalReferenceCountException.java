package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
public class IllegalReferenceCountException extends IllegalStateException {
    private static final long serialVersionUID = -2507492394288153468L;

    public IllegalReferenceCountException() {
    }

    public IllegalReferenceCountException(int i11) {
        this("refCnt: " + i11);
    }

    public IllegalReferenceCountException(int i11, int i12) {
        StringBuilder sb2;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("refCnt: ");
        sb3.append(i11);
        sb3.append(", ");
        if (i12 > 0) {
            sb2 = new StringBuilder();
            sb2.append("increment: ");
        } else {
            sb2 = new StringBuilder();
            sb2.append("decrement: ");
            i12 = -i12;
        }
        sb2.append(i12);
        sb3.append(sb2.toString());
        this(sb3.toString());
    }

    public IllegalReferenceCountException(String str) {
        super(str);
    }

    public IllegalReferenceCountException(String str, Throwable th2) {
        super(str, th2);
    }

    public IllegalReferenceCountException(Throwable th2) {
        super(th2);
    }
}
