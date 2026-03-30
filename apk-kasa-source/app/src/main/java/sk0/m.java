package sk0;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f89194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f89195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f89196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f89197d;

    public m(int i11, String str, String str2, String str3) {
        this.f89194a = i11;
        this.f89195b = str;
        this.f89196c = str2;
        this.f89197d = str3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f89194a == mVar.f89194a && this.f89195b.equals(mVar.f89195b) && this.f89196c.equals(mVar.f89196c) && this.f89197d.equals(mVar.f89197d);
    }

    public int hashCode() {
        return this.f89194a + (this.f89195b.hashCode() * this.f89196c.hashCode() * this.f89197d.hashCode());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f89195b);
        stringBuffer.append('.');
        stringBuffer.append(this.f89196c);
        stringBuffer.append(this.f89197d);
        stringBuffer.append(" (");
        stringBuffer.append(this.f89194a);
        stringBuffer.append(')');
        return stringBuffer.toString();
    }
}
