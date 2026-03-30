package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes.dex */
public class PreserveAspectRatio {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PreserveAspectRatio f3231c = new PreserveAspectRatio(null, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PreserveAspectRatio f3232d = new PreserveAspectRatio(Alignment.None, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PreserveAspectRatio f3233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PreserveAspectRatio f3234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PreserveAspectRatio f3235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PreserveAspectRatio f3236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PreserveAspectRatio f3237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PreserveAspectRatio f3238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PreserveAspectRatio f3239k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Alignment f3240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scale f3241b;

    public enum Alignment {
        None,
        XMinYMin,
        XMidYMin,
        XMaxYMin,
        XMinYMid,
        XMidYMid,
        XMaxYMid,
        XMinYMax,
        XMidYMax,
        XMaxYMax
    }

    public enum Scale {
        Meet,
        Slice
    }

    static {
        Alignment alignment = Alignment.XMidYMid;
        Scale scale = Scale.Meet;
        f3233e = new PreserveAspectRatio(alignment, scale);
        Alignment alignment2 = Alignment.XMinYMin;
        f3234f = new PreserveAspectRatio(alignment2, scale);
        f3235g = new PreserveAspectRatio(Alignment.XMaxYMax, scale);
        f3236h = new PreserveAspectRatio(Alignment.XMidYMin, scale);
        f3237i = new PreserveAspectRatio(Alignment.XMidYMax, scale);
        Scale scale2 = Scale.Slice;
        f3238j = new PreserveAspectRatio(alignment, scale2);
        f3239k = new PreserveAspectRatio(alignment2, scale2);
    }

    public PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.f3240a = alignment;
        this.f3241b = scale;
    }

    public Alignment a() {
        return this.f3240a;
    }

    public Scale b() {
        return this.f3241b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        return this.f3240a == preserveAspectRatio.f3240a && this.f3241b == preserveAspectRatio.f3241b;
    }
}
