package ph;

/* JADX INFO: compiled from: KasaWebURLImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f86540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f86542c;

    /* JADX INFO: compiled from: KasaWebURLImpl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f86543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f86544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f86545c;

        public b d(String str) {
            this.f86543a = str;
            return this;
        }

        public f e() {
            return new f(this);
        }

        public b f(String str) {
            this.f86544b = str;
            return this;
        }

        public b g(String str) {
            this.f86545c = str;
            return this;
        }
    }

    @Override // ph.d
    public String a() {
        return this.f86542c;
    }

    @Override // ph.d
    public String b() {
        return this.f86540a;
    }

    @Override // ph.d
    public String getEndPoint() {
        return this.f86541b;
    }

    private f(b bVar) {
        this.f86540a = bVar.f86543a;
        this.f86541b = bVar.f86544b;
        this.f86542c = bVar.f86545c;
    }
}
