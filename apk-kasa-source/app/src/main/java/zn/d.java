package zn;

/* JADX INFO: compiled from: SpannableTextProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f93971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f93972b;

    /* JADX INFO: compiled from: SpannableTextProperties.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f93973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f93974b;

        public d c() {
            return new d(this);
        }

        public b d(Integer num) {
            this.f93973a = num;
            return this;
        }

        public b e(String str) {
            this.f93974b = str;
            return this;
        }
    }

    public Integer a() {
        return this.f93971a;
    }

    public String b() {
        return this.f93972b;
    }

    private d(b bVar) {
        this.f93971a = bVar.f93973a;
        this.f93972b = bVar.f93974b;
    }
}
