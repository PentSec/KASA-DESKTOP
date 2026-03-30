package org.json;

/* JADX INFO: loaded from: classes8.dex */
public class JSONException extends Exception {
    private static final long serialVersionUID = 0;
    private Throwable cause;

    public JSONException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public JSONException(Throwable th2) {
        super(th2.getMessage());
        this.cause = th2;
    }
}
