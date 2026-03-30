package z9;

import com.tplink.hellotp.dependencyinjection.n1;

/* JADX INFO: compiled from: SearchContextProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements n1<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f93690a;

    @Override // com.tplink.hellotp.dependencyinjection.n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a() {
        if (this.f93690a == null) {
            this.f93690a = new d();
        }
        return this.f93690a;
    }
}
