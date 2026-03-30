package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes8.dex */
public class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f84978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84979b = 0;

    public y1(String str) {
        this.f84978a = str;
    }

    public boolean a() {
        return this.f84979b != -1;
    }

    public String b() {
        int i11 = this.f84979b;
        if (i11 == -1) {
            return null;
        }
        int iIndexOf = this.f84978a.indexOf(46, i11);
        if (iIndexOf == -1) {
            String strSubstring = this.f84978a.substring(this.f84979b);
            this.f84979b = -1;
            return strSubstring;
        }
        String strSubstring2 = this.f84978a.substring(this.f84979b, iIndexOf);
        this.f84979b = iIndexOf + 1;
        return strSubstring2;
    }
}
