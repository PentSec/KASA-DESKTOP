package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionParameters implements Parcelable {
    public static final Parcelable.Creator<TrackSelectionParameters> CREATOR;
    public static final TrackSelectionParameters I;

    @Deprecated
    public static final TrackSelectionParameters L;
    public final boolean A;
    public final boolean B;
    public final boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5902g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5903i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5904k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ImmutableList<String> f5907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImmutableList<String> f5908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5909s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5910v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5911w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImmutableList<String> f5912x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImmutableList<String> f5913y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5914z;

    class a implements Parcelable.Creator<TrackSelectionParameters> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TrackSelectionParameters createFromParcel(Parcel in2) {
            return new TrackSelectionParameters(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TrackSelectionParameters[] newArray(int size) {
            return new TrackSelectionParameters[size];
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersW = new b().w();
        I = trackSelectionParametersW;
        L = trackSelectionParametersW;
        CREATOR = new a();
    }

    protected TrackSelectionParameters(b builder) {
        this.f5896a = builder.f5915a;
        this.f5897b = builder.f5916b;
        this.f5898c = builder.f5917c;
        this.f5899d = builder.f5918d;
        this.f5900e = builder.f5919e;
        this.f5901f = builder.f5920f;
        this.f5902g = builder.f5921g;
        this.f5903i = builder.f5922h;
        this.f5904k = builder.f5923i;
        this.f5905o = builder.f5924j;
        this.f5906p = builder.f5925k;
        this.f5907q = builder.f5926l;
        this.f5908r = builder.f5927m;
        this.f5909s = builder.f5928n;
        this.f5910v = builder.f5929o;
        this.f5911w = builder.f5930p;
        this.f5912x = builder.f5931q;
        this.f5913y = builder.f5932r;
        this.f5914z = builder.f5933s;
        this.A = builder.f5934t;
        this.B = builder.f5935u;
        this.H = builder.f5936v;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f5896a == trackSelectionParameters.f5896a && this.f5897b == trackSelectionParameters.f5897b && this.f5898c == trackSelectionParameters.f5898c && this.f5899d == trackSelectionParameters.f5899d && this.f5900e == trackSelectionParameters.f5900e && this.f5901f == trackSelectionParameters.f5901f && this.f5902g == trackSelectionParameters.f5902g && this.f5903i == trackSelectionParameters.f5903i && this.f5906p == trackSelectionParameters.f5906p && this.f5904k == trackSelectionParameters.f5904k && this.f5905o == trackSelectionParameters.f5905o && this.f5907q.equals(trackSelectionParameters.f5907q) && this.f5908r.equals(trackSelectionParameters.f5908r) && this.f5909s == trackSelectionParameters.f5909s && this.f5910v == trackSelectionParameters.f5910v && this.f5911w == trackSelectionParameters.f5911w && this.f5912x.equals(trackSelectionParameters.f5912x) && this.f5913y.equals(trackSelectionParameters.f5913y) && this.f5914z == trackSelectionParameters.f5914z && this.A == trackSelectionParameters.A && this.B == trackSelectionParameters.B && this.H == trackSelectionParameters.H;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((this.f5896a + 31) * 31) + this.f5897b) * 31) + this.f5898c) * 31) + this.f5899d) * 31) + this.f5900e) * 31) + this.f5901f) * 31) + this.f5902g) * 31) + this.f5903i) * 31) + (this.f5906p ? 1 : 0)) * 31) + this.f5904k) * 31) + this.f5905o) * 31) + this.f5907q.hashCode()) * 31) + this.f5908r.hashCode()) * 31) + this.f5909s) * 31) + this.f5910v) * 31) + this.f5911w) * 31) + this.f5912x.hashCode()) * 31) + this.f5913y.hashCode()) * 31) + this.f5914z) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.H ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeList(this.f5908r);
        dest.writeInt(this.f5909s);
        dest.writeList(this.f5913y);
        dest.writeInt(this.f5914z);
        s0.T0(dest, this.A);
        dest.writeInt(this.f5896a);
        dest.writeInt(this.f5897b);
        dest.writeInt(this.f5898c);
        dest.writeInt(this.f5899d);
        dest.writeInt(this.f5900e);
        dest.writeInt(this.f5901f);
        dest.writeInt(this.f5902g);
        dest.writeInt(this.f5903i);
        dest.writeInt(this.f5904k);
        dest.writeInt(this.f5905o);
        s0.T0(dest, this.f5906p);
        dest.writeList(this.f5907q);
        dest.writeInt(this.f5910v);
        dest.writeInt(this.f5911w);
        dest.writeList(this.f5912x);
        s0.T0(dest, this.B);
        s0.T0(dest, this.H);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f5917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5918d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f5921g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f5923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f5924j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f5925k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private ImmutableList<String> f5926l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private ImmutableList<String> f5927m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f5928n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f5929o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f5930p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ImmutableList<String> f5931q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private ImmutableList<String> f5932r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f5933s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f5934t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f5935u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f5936v;

        @Deprecated
        public b() {
            this.f5915a = Integer.MAX_VALUE;
            this.f5916b = Integer.MAX_VALUE;
            this.f5917c = Integer.MAX_VALUE;
            this.f5918d = Integer.MAX_VALUE;
            this.f5923i = Integer.MAX_VALUE;
            this.f5924j = Integer.MAX_VALUE;
            this.f5925k = true;
            this.f5926l = ImmutableList.of();
            this.f5927m = ImmutableList.of();
            this.f5928n = 0;
            this.f5929o = Integer.MAX_VALUE;
            this.f5930p = Integer.MAX_VALUE;
            this.f5931q = ImmutableList.of();
            this.f5932r = ImmutableList.of();
            this.f5933s = 0;
            this.f5934t = false;
            this.f5935u = false;
            this.f5936v = false;
        }

        @RequiresApi(19)
        private void y(Context context) {
            CaptioningManager captioningManager;
            if ((s0.f6669a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f5933s = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f5932r = ImmutableList.of(s0.R(locale));
                }
            }
        }

        public b A(Context context, boolean viewportOrientationMayChange) {
            Point pointK = s0.K(context);
            return z(pointK.x, pointK.y, viewportOrientationMayChange);
        }

        public TrackSelectionParameters w() {
            return new TrackSelectionParameters(this);
        }

        public b x(Context context) {
            if (s0.f6669a >= 19) {
                y(context);
            }
            return this;
        }

        public b z(int viewportWidth, int viewportHeight, boolean viewportOrientationMayChange) {
            this.f5923i = viewportWidth;
            this.f5924j = viewportHeight;
            this.f5925k = viewportOrientationMayChange;
            return this;
        }

        public b(Context context) {
            this();
            x(context);
            A(context, true);
        }

        protected b(TrackSelectionParameters initialValues) {
            this.f5915a = initialValues.f5896a;
            this.f5916b = initialValues.f5897b;
            this.f5917c = initialValues.f5898c;
            this.f5918d = initialValues.f5899d;
            this.f5919e = initialValues.f5900e;
            this.f5920f = initialValues.f5901f;
            this.f5921g = initialValues.f5902g;
            this.f5922h = initialValues.f5903i;
            this.f5923i = initialValues.f5904k;
            this.f5924j = initialValues.f5905o;
            this.f5925k = initialValues.f5906p;
            this.f5926l = initialValues.f5907q;
            this.f5927m = initialValues.f5908r;
            this.f5928n = initialValues.f5909s;
            this.f5929o = initialValues.f5910v;
            this.f5930p = initialValues.f5911w;
            this.f5931q = initialValues.f5912x;
            this.f5932r = initialValues.f5913y;
            this.f5933s = initialValues.f5914z;
            this.f5934t = initialValues.A;
            this.f5935u = initialValues.B;
            this.f5936v = initialValues.H;
        }
    }

    TrackSelectionParameters(Parcel in2) {
        ArrayList arrayList = new ArrayList();
        in2.readList(arrayList, null);
        this.f5908r = ImmutableList.copyOf((Collection) arrayList);
        this.f5909s = in2.readInt();
        ArrayList arrayList2 = new ArrayList();
        in2.readList(arrayList2, null);
        this.f5913y = ImmutableList.copyOf((Collection) arrayList2);
        this.f5914z = in2.readInt();
        this.A = s0.C0(in2);
        this.f5896a = in2.readInt();
        this.f5897b = in2.readInt();
        this.f5898c = in2.readInt();
        this.f5899d = in2.readInt();
        this.f5900e = in2.readInt();
        this.f5901f = in2.readInt();
        this.f5902g = in2.readInt();
        this.f5903i = in2.readInt();
        this.f5904k = in2.readInt();
        this.f5905o = in2.readInt();
        this.f5906p = s0.C0(in2);
        ArrayList arrayList3 = new ArrayList();
        in2.readList(arrayList3, null);
        this.f5907q = ImmutableList.copyOf((Collection) arrayList3);
        this.f5910v = in2.readInt();
        this.f5911w = in2.readInt();
        ArrayList arrayList4 = new ArrayList();
        in2.readList(arrayList4, null);
        this.f5912x = ImmutableList.copyOf((Collection) arrayList4);
        this.B = s0.C0(in2);
        this.H = s0.C0(in2);
    }
}
