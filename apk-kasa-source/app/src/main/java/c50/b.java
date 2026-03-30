package c50;

import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: AudioProcessConfig.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1655a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f1661g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1656b = BR.onBoardingViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1657c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1658d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1659e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1660f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1662h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f1663i = new boolean[8];

    /* JADX INFO: compiled from: AudioProcessConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1667d = -1;

        public a(boolean enable, int targetLevel, int compressionGain) {
            this.f1664a = enable;
            this.f1665b = targetLevel;
            this.f1666c = compressionGain;
        }
    }

    public boolean a(int processor) {
        return this.f1663i[processor];
    }

    public void b(int processor, boolean enabled) {
        this.f1663i[processor] = enabled;
    }
}
