package re0;

/* JADX INFO: compiled from: FrameMetadata.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f88044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f88046c;

    /* JADX INFO: compiled from: FrameMetadata.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f88047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f88048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88049c;

        public e a() {
            return new e(this.f88047a, this.f88048b, this.f88049c);
        }

        public b b(int i11) {
            this.f88048b = i11;
            return this;
        }

        public b c(int i11) {
            this.f88049c = i11;
            return this;
        }

        public b d(int i11) {
            this.f88047a = i11;
            return this;
        }
    }

    public int a() {
        return this.f88045b;
    }

    public int b() {
        return this.f88046c;
    }

    public int c() {
        return this.f88044a;
    }

    private e(int i11, int i12, int i13) {
        this.f88044a = i11;
        this.f88045b = i12;
        this.f88046c = i13;
    }
}
