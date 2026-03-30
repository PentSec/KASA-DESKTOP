package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.trackselection.b;
import com.google.android.exoplayer2.trackselection.c;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.collect.o;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class DefaultTrackSelector extends com.google.android.exoplayer2.trackselection.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f5844f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Ordering<Integer> f5845g = Ordering.from(new Comparator() { // from class: r3.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.z((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Ordering<Integer> f5846h = Ordering.from(new Comparator() { // from class: r3.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.A((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.InterfaceC0084b f5847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference<Parameters> f5848e;

    public static final class Parameters extends TrackSelectionParameters {
        public static final Parcelable.Creator<Parameters> CREATOR;

        @Deprecated
        public static final Parameters M1;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        public static final Parameters f5849y1;
        public final int M;
        public final boolean P;
        public final boolean Q;
        public final boolean W;
        public final boolean X;
        public final boolean Y;
        public final boolean Z;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        public final boolean f5850b1;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        public final boolean f5851i1;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f5852p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        public final boolean f5853p1;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> f5854v1;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        private final SparseBooleanArray f5855x1;

        class a implements Parcelable.Creator<Parameters> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Parameters createFromParcel(Parcel in2) {
                return new Parameters(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Parameters[] newArray(int size) {
                return new Parameters[size];
            }
        }

        static {
            Parameters parametersW = new d().w();
            f5849y1 = parametersW;
            M1 = parametersW;
            CREATOR = new a();
        }

        private static boolean c(SparseBooleanArray first, SparseBooleanArray second) {
            int size = first.size();
            if (second.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (second.indexOfKey(first.keyAt(i11)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean d(SparseArray<Map<TrackGroupArray, SelectionOverride>> first, SparseArray<Map<TrackGroupArray, SelectionOverride>> second) {
            int size = first.size();
            if (second.size() != size) {
                return false;
            }
            for (int i11 = 0; i11 < size; i11++) {
                int iIndexOfKey = second.indexOfKey(first.keyAt(i11));
                if (iIndexOfKey < 0 || !e(first.valueAt(i11), second.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean e(Map<TrackGroupArray, SelectionOverride> first, Map<TrackGroupArray, SelectionOverride> second) {
            if (second.size() != first.size()) {
                return false;
            }
            for (Map.Entry<TrackGroupArray, SelectionOverride> entry : first.entrySet()) {
                TrackGroupArray key = entry.getKey();
                if (!second.containsKey(key) || !s0.c(entry.getValue(), second.get(key))) {
                    return false;
                }
            }
            return true;
        }

        public static Parameters h(Context context) {
            return new d(context).w();
        }

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> m(Parcel in2) {
            int i11 = in2.readInt();
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = in2.readInt();
                int i14 = in2.readInt();
                HashMap map = new HashMap(i14);
                for (int i15 = 0; i15 < i14; i15++) {
                    map.put((TrackGroupArray) com.google.android.exoplayer2.util.a.e((TrackGroupArray) in2.readParcelable(TrackGroupArray.class.getClassLoader())), (SelectionOverride) in2.readParcelable(SelectionOverride.class.getClassLoader()));
                }
                sparseArray.put(i13, map);
            }
            return sparseArray;
        }

        private static void o(Parcel dest, SparseArray<Map<TrackGroupArray, SelectionOverride>> selectionOverrides) {
            int size = selectionOverrides.size();
            dest.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = selectionOverrides.keyAt(i11);
                Map<TrackGroupArray, SelectionOverride> mapValueAt = selectionOverrides.valueAt(i11);
                int size2 = mapValueAt.size();
                dest.writeInt(iKeyAt);
                dest.writeInt(size2);
                for (Map.Entry<TrackGroupArray, SelectionOverride> entry : mapValueAt.entrySet()) {
                    dest.writeParcelable(entry.getKey(), 0);
                    dest.writeParcelable(entry.getValue(), 0);
                }
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            return super.equals(parameters) && this.P == parameters.P && this.Q == parameters.Q && this.W == parameters.W && this.X == parameters.X && this.Y == parameters.Y && this.Z == parameters.Z && this.f5852p0 == parameters.f5852p0 && this.M == parameters.M && this.f5850b1 == parameters.f5850b1 && this.f5851i1 == parameters.f5851i1 && this.f5853p1 == parameters.f5853p1 && c(this.f5855x1, parameters.f5855x1) && d(this.f5854v1, parameters.f5854v1);
        }

        public d f() {
            return new d(this);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters
        public int hashCode() {
            return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.P ? 1 : 0)) * 31) + (this.Q ? 1 : 0)) * 31) + (this.W ? 1 : 0)) * 31) + (this.X ? 1 : 0)) * 31) + (this.Y ? 1 : 0)) * 31) + (this.Z ? 1 : 0)) * 31) + (this.f5852p0 ? 1 : 0)) * 31) + this.M) * 31) + (this.f5850b1 ? 1 : 0)) * 31) + (this.f5851i1 ? 1 : 0)) * 31) + (this.f5853p1 ? 1 : 0);
        }

        public final boolean i(int rendererIndex) {
            return this.f5855x1.get(rendererIndex);
        }

        @Nullable
        public final SelectionOverride j(int rendererIndex, TrackGroupArray groups) {
            Map<TrackGroupArray, SelectionOverride> map = this.f5854v1.get(rendererIndex);
            if (map != null) {
                return map.get(groups);
            }
            return null;
        }

        public final boolean l(int rendererIndex, TrackGroupArray groups) {
            Map<TrackGroupArray, SelectionOverride> map = this.f5854v1.get(rendererIndex);
            return map != null && map.containsKey(groups);
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            s0.T0(dest, this.P);
            s0.T0(dest, this.Q);
            s0.T0(dest, this.W);
            s0.T0(dest, this.X);
            s0.T0(dest, this.Y);
            s0.T0(dest, this.Z);
            s0.T0(dest, this.f5852p0);
            dest.writeInt(this.M);
            s0.T0(dest, this.f5850b1);
            s0.T0(dest, this.f5851i1);
            s0.T0(dest, this.f5853p1);
            o(dest, this.f5854v1);
            dest.writeSparseBooleanArray(this.f5855x1);
        }

        private Parameters(d builder) {
            super(builder);
            this.P = builder.f5876w;
            this.Q = builder.f5877x;
            this.W = builder.f5878y;
            this.X = builder.f5879z;
            this.Y = builder.A;
            this.Z = builder.B;
            this.f5852p0 = builder.C;
            this.M = builder.D;
            this.f5850b1 = builder.E;
            this.f5851i1 = builder.F;
            this.f5853p1 = builder.G;
            this.f5854v1 = builder.H;
            this.f5855x1 = builder.I;
        }

        Parameters(Parcel in2) {
            super(in2);
            this.P = s0.C0(in2);
            this.Q = s0.C0(in2);
            this.W = s0.C0(in2);
            this.X = s0.C0(in2);
            this.Y = s0.C0(in2);
            this.Z = s0.C0(in2);
            this.f5852p0 = s0.C0(in2);
            this.M = in2.readInt();
            this.f5850b1 = s0.C0(in2);
            this.f5851i1 = s0.C0(in2);
            this.f5853p1 = s0.C0(in2);
            this.f5854v1 = m(in2);
            this.f5855x1 = (SparseBooleanArray) s0.j(in2.readSparseBooleanArray());
        }
    }

    public static final class SelectionOverride implements Parcelable {
        public static final Parcelable.Creator<SelectionOverride> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f5857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5859d;

        class a implements Parcelable.Creator<SelectionOverride> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SelectionOverride createFromParcel(Parcel in2) {
                return new SelectionOverride(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SelectionOverride[] newArray(int size) {
                return new SelectionOverride[size];
            }
        }

        public SelectionOverride(int groupIndex, int... tracks) {
            this(groupIndex, tracks, 0);
        }

        public boolean a(int track) {
            for (int i11 : this.f5857b) {
                if (i11 == track) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SelectionOverride.class != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.f5856a == selectionOverride.f5856a && Arrays.equals(this.f5857b, selectionOverride.f5857b) && this.f5859d == selectionOverride.f5859d;
        }

        public int hashCode() {
            return (((this.f5856a * 31) + Arrays.hashCode(this.f5857b)) * 31) + this.f5859d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.f5856a);
            dest.writeInt(this.f5857b.length);
            dest.writeIntArray(this.f5857b);
            dest.writeInt(this.f5859d);
        }

        public SelectionOverride(int groupIndex, int[] tracks, int type) {
            this.f5856a = groupIndex;
            int[] iArrCopyOf = Arrays.copyOf(tracks, tracks.length);
            this.f5857b = iArrCopyOf;
            this.f5858c = tracks.length;
            this.f5859d = type;
            Arrays.sort(iArrCopyOf);
        }

        SelectionOverride(Parcel in2) {
            this.f5856a = in2.readInt();
            int i11 = in2.readByte();
            this.f5858c = i11;
            int[] iArr = new int[i11];
            this.f5857b = iArr;
            in2.readIntArray(iArr);
            this.f5859d = in2.readInt();
        }
    }

    protected static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f5861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Parameters f5862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5863d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5864e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5865f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f5866g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f5867i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5868k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f5869o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f5870p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f5871q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f5872r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f5873s;

        public b(Format format, Parameters parameters, int formatSupport) {
            int i11;
            int iS;
            int iS2;
            this.f5862c = parameters;
            this.f5861b = DefaultTrackSelector.C(format.f4028c);
            int i12 = 0;
            this.f5863d = DefaultTrackSelector.w(formatSupport, false);
            int i13 = 0;
            while (true) {
                i11 = Integer.MAX_VALUE;
                if (i13 >= parameters.f5908r.size()) {
                    iS = 0;
                    i13 = Integer.MAX_VALUE;
                    break;
                } else {
                    iS = DefaultTrackSelector.s(format, parameters.f5908r.get(i13), false);
                    if (iS > 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f5865f = i13;
            this.f5864e = iS;
            this.f5866g = Integer.bitCount(format.f4030e & parameters.f5909s);
            boolean z11 = true;
            this.f5869o = (format.f4029d & 1) != 0;
            int i14 = format.M;
            this.f5870p = i14;
            this.f5871q = format.P;
            int i15 = format.f4033i;
            this.f5872r = i15;
            if ((i15 != -1 && i15 > parameters.f5911w) || (i14 != -1 && i14 > parameters.f5910v)) {
                z11 = false;
            }
            this.f5860a = z11;
            String[] strArrB0 = s0.b0();
            int i16 = 0;
            while (true) {
                if (i16 >= strArrB0.length) {
                    iS2 = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    iS2 = DefaultTrackSelector.s(format, strArrB0[i16], false);
                    if (iS2 > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f5867i = i16;
            this.f5868k = iS2;
            while (true) {
                if (i12 < parameters.f5912x.size()) {
                    String str = format.f4038q;
                    if (str != null && str.equals(parameters.f5912x.get(i12))) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
            this.f5873s = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            Ordering orderingReverse = (this.f5860a && this.f5863d) ? DefaultTrackSelector.f5845g : DefaultTrackSelector.f5845g.reverse();
            o oVarG = o.k().h(this.f5863d, other.f5863d).g(Integer.valueOf(this.f5865f), Integer.valueOf(other.f5865f), Ordering.natural().reverse()).d(this.f5864e, other.f5864e).d(this.f5866g, other.f5866g).h(this.f5860a, other.f5860a).g(Integer.valueOf(this.f5873s), Integer.valueOf(other.f5873s), Ordering.natural().reverse()).g(Integer.valueOf(this.f5872r), Integer.valueOf(other.f5872r), this.f5862c.B ? DefaultTrackSelector.f5845g.reverse() : DefaultTrackSelector.f5846h).h(this.f5869o, other.f5869o).g(Integer.valueOf(this.f5867i), Integer.valueOf(other.f5867i), Ordering.natural().reverse()).d(this.f5868k, other.f5868k).g(Integer.valueOf(this.f5870p), Integer.valueOf(other.f5870p), orderingReverse).g(Integer.valueOf(this.f5871q), Integer.valueOf(other.f5871q), orderingReverse);
            Integer numValueOf = Integer.valueOf(this.f5872r);
            Integer numValueOf2 = Integer.valueOf(other.f5872r);
            if (!s0.c(this.f5861b, other.f5861b)) {
                orderingReverse = DefaultTrackSelector.f5846h;
            }
            return oVarG.g(numValueOf, numValueOf2, orderingReverse).j();
        }
    }

    protected static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f5874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5875b;

        public c(Format format, int trackFormatSupport) {
            this.f5874a = (format.f4029d & 1) != 0;
            this.f5875b = DefaultTrackSelector.w(trackFormatSupport, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c other) {
            return o.k().h(this.f5875b, other.f5875b).h(this.f5874a, other.f5874a).j();
        }
    }

    public static final class d extends TrackSelectionParameters.b {
        private boolean A;
        private boolean B;
        private boolean C;
        private int D;
        private boolean E;
        private boolean F;
        private boolean G;
        private final SparseArray<Map<TrackGroupArray, SelectionOverride>> H;
        private final SparseBooleanArray I;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f5876w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f5877x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f5878y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private boolean f5879z;

        private static SparseArray<Map<TrackGroupArray, SelectionOverride>> Q(SparseArray<Map<TrackGroupArray, SelectionOverride>> selectionOverrides) {
            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = new SparseArray<>();
            for (int i11 = 0; i11 < selectionOverrides.size(); i11++) {
                sparseArray.put(selectionOverrides.keyAt(i11), new HashMap(selectionOverrides.valueAt(i11)));
            }
            return sparseArray;
        }

        private void R() {
            this.f5876w = true;
            this.f5877x = false;
            this.f5878y = true;
            this.f5879z = true;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = 0;
            this.E = true;
            this.F = false;
            this.G = true;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Parameters w() {
            return new Parameters(this);
        }

        public final d P(int rendererIndex) {
            Map<TrackGroupArray, SelectionOverride> map = this.H.get(rendererIndex);
            if (map != null && !map.isEmpty()) {
                this.H.remove(rendererIndex);
            }
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public d x(Context context) {
            super.x(context);
            return this;
        }

        public final d T(int rendererIndex, boolean disabled) {
            if (this.I.get(rendererIndex) == disabled) {
                return this;
            }
            if (disabled) {
                this.I.put(rendererIndex, true);
            } else {
                this.I.delete(rendererIndex);
            }
            return this;
        }

        public final d U(int rendererIndex, TrackGroupArray groups, @Nullable SelectionOverride override) {
            Map<TrackGroupArray, SelectionOverride> map = this.H.get(rendererIndex);
            if (map == null) {
                map = new HashMap<>();
                this.H.put(rendererIndex, map);
            }
            if (map.containsKey(groups) && s0.c(map.get(groups), override)) {
                return this;
            }
            map.put(groups, override);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public d z(int viewportWidth, int viewportHeight, boolean viewportOrientationMayChange) {
            super.z(viewportWidth, viewportHeight, viewportOrientationMayChange);
            return this;
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelectionParameters.b
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public d A(Context context, boolean viewportOrientationMayChange) {
            super.A(context, viewportOrientationMayChange);
            return this;
        }

        @Deprecated
        public d() {
            this.H = new SparseArray<>();
            this.I = new SparseBooleanArray();
            R();
        }

        public d(Context context) {
            super(context);
            this.H = new SparseArray<>();
            this.I = new SparseBooleanArray();
            R();
        }

        private d(Parameters initialValues) {
            super(initialValues);
            this.D = initialValues.M;
            this.f5876w = initialValues.P;
            this.f5877x = initialValues.Q;
            this.f5878y = initialValues.W;
            this.f5879z = initialValues.X;
            this.A = initialValues.Y;
            this.B = initialValues.Z;
            this.C = initialValues.f5852p0;
            this.E = initialValues.f5850b1;
            this.F = initialValues.f5851i1;
            this.G = initialValues.f5853p1;
            this.H = Q(initialValues.f5854v1);
            this.I = initialValues.f5855x1.clone();
        }
    }

    protected static final class e implements Comparable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f5886g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f5887i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final boolean f5888k;

        public e(Format format, Parameters parameters, int trackFormatSupport, @Nullable String selectedAudioLanguage) {
            int iS;
            boolean z11 = false;
            this.f5881b = DefaultTrackSelector.w(trackFormatSupport, false);
            int i11 = format.f4029d & (~parameters.M);
            this.f5882c = (i11 & 1) != 0;
            this.f5883d = (i11 & 2) != 0;
            ImmutableList<String> immutableListOf = parameters.f5913y.isEmpty() ? ImmutableList.of("") : parameters.f5913y;
            int i12 = 0;
            while (true) {
                if (i12 >= immutableListOf.size()) {
                    i12 = Integer.MAX_VALUE;
                    iS = 0;
                    break;
                } else {
                    iS = DefaultTrackSelector.s(format, immutableListOf.get(i12), parameters.A);
                    if (iS > 0) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f5884e = i12;
            this.f5885f = iS;
            int iBitCount = Integer.bitCount(format.f4030e & parameters.f5914z);
            this.f5886g = iBitCount;
            this.f5888k = (format.f4030e & 1088) != 0;
            int iS2 = DefaultTrackSelector.s(format, selectedAudioLanguage, DefaultTrackSelector.C(selectedAudioLanguage) == null);
            this.f5887i = iS2;
            if (iS > 0 || ((parameters.f5913y.isEmpty() && iBitCount > 0) || this.f5882c || (this.f5883d && iS2 > 0))) {
                z11 = true;
            }
            this.f5880a = z11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e other) {
            o oVarD = o.k().h(this.f5881b, other.f5881b).g(Integer.valueOf(this.f5884e), Integer.valueOf(other.f5884e), Ordering.natural().reverse()).d(this.f5885f, other.f5885f).d(this.f5886g, other.f5886g).h(this.f5882c, other.f5882c).g(Boolean.valueOf(this.f5883d), Boolean.valueOf(other.f5883d), this.f5885f == 0 ? Ordering.natural() : Ordering.natural().reverse()).d(this.f5887i, other.f5887i);
            if (this.f5886g == 0) {
                oVarD = oVarD.i(this.f5888k, other.f5888k);
            }
            return oVarD.j();
        }
    }

    protected static final class f implements Comparable<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Parameters f5890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f5895g;

        /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public f(com.google.android.exoplayer2.Format r7, com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters r8, int r9, boolean r10) {
            /*
                r6 = this;
                r6.<init>()
                r6.f5890b = r8
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r1 = 1
                r2 = 0
                r3 = -1
                if (r10 == 0) goto L33
                int r4 = r7.f4043x
                if (r4 == r3) goto L14
                int r5 = r8.f5896a
                if (r4 > r5) goto L33
            L14:
                int r4 = r7.f4044y
                if (r4 == r3) goto L1c
                int r5 = r8.f5897b
                if (r4 > r5) goto L33
            L1c:
                float r4 = r7.f4045z
                int r5 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r5 == 0) goto L29
                int r5 = r8.f5898c
                float r5 = (float) r5
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 > 0) goto L33
            L29:
                int r4 = r7.f4033i
                if (r4 == r3) goto L31
                int r5 = r8.f5899d
                if (r4 > r5) goto L33
            L31:
                r4 = r1
                goto L34
            L33:
                r4 = r2
            L34:
                r6.f5889a = r4
                if (r10 == 0) goto L5e
                int r10 = r7.f4043x
                if (r10 == r3) goto L40
                int r4 = r8.f5900e
                if (r10 < r4) goto L5e
            L40:
                int r10 = r7.f4044y
                if (r10 == r3) goto L48
                int r4 = r8.f5901f
                if (r10 < r4) goto L5e
            L48:
                float r10 = r7.f4045z
                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r0 == 0) goto L55
                int r0 = r8.f5902g
                float r0 = (float) r0
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 < 0) goto L5e
            L55:
                int r10 = r7.f4033i
                if (r10 == r3) goto L5f
                int r0 = r8.f5903i
                if (r10 < r0) goto L5e
                goto L5f
            L5e:
                r1 = r2
            L5f:
                r6.f5891c = r1
                boolean r9 = com.google.android.exoplayer2.trackselection.DefaultTrackSelector.w(r9, r2)
                r6.f5892d = r9
                int r9 = r7.f4033i
                r6.f5893e = r9
                int r9 = r7.c()
                r6.f5894f = r9
            L71:
                com.google.common.collect.ImmutableList<java.lang.String> r9 = r8.f5907q
                int r9 = r9.size()
                if (r2 >= r9) goto L8d
                java.lang.String r9 = r7.f4038q
                if (r9 == 0) goto L8a
                com.google.common.collect.ImmutableList<java.lang.String> r10 = r8.f5907q
                java.lang.Object r10 = r10.get(r2)
                boolean r9 = r9.equals(r10)
                if (r9 == 0) goto L8a
                goto L90
            L8a:
                int r2 = r2 + 1
                goto L71
            L8d:
                r2 = 2147483647(0x7fffffff, float:NaN)
            L90:
                r6.f5895g = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.f.<init>(com.google.android.exoplayer2.Format, com.google.android.exoplayer2.trackselection.DefaultTrackSelector$Parameters, int, boolean):void");
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f other) {
            Ordering orderingReverse = (this.f5889a && this.f5892d) ? DefaultTrackSelector.f5845g : DefaultTrackSelector.f5845g.reverse();
            return o.k().h(this.f5892d, other.f5892d).h(this.f5889a, other.f5889a).h(this.f5891c, other.f5891c).g(Integer.valueOf(this.f5895g), Integer.valueOf(other.f5895g), Ordering.natural().reverse()).g(Integer.valueOf(this.f5893e), Integer.valueOf(other.f5893e), this.f5890b.B ? DefaultTrackSelector.f5845g.reverse() : DefaultTrackSelector.f5846h).g(Integer.valueOf(this.f5894f), Integer.valueOf(other.f5894f), orderingReverse).g(Integer.valueOf(this.f5893e), Integer.valueOf(other.f5893e), orderingReverse).j();
        }
    }

    @Deprecated
    public DefaultTrackSelector() {
        this(Parameters.f5849y1, new a.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int A(Integer num, Integer num2) {
        return 0;
    }

    private static void B(c.a mappedTrackInfo, int[][][] renderererFormatSupports, o1[] rendererConfigurations, com.google.android.exoplayer2.trackselection.b[] trackSelections) {
        boolean z11;
        boolean z12 = false;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < mappedTrackInfo.c(); i13++) {
            int iE = mappedTrackInfo.e(i13);
            com.google.android.exoplayer2.trackselection.b bVar = trackSelections[i13];
            if ((iE == 1 || iE == 2) && bVar != null && D(renderererFormatSupports[i13], mappedTrackInfo.f(i13), bVar)) {
                if (iE == 1) {
                    if (i12 != -1) {
                        z11 = false;
                        break;
                    }
                    i12 = i13;
                } else {
                    if (i11 != -1) {
                        z11 = false;
                        break;
                    }
                    i11 = i13;
                }
            }
        }
        z11 = true;
        if (i12 != -1 && i11 != -1) {
            z12 = true;
        }
        if (z11 && z12) {
            o1 o1Var = new o1(true);
            rendererConfigurations[i12] = o1Var;
            rendererConfigurations[i11] = o1Var;
        }
    }

    @Nullable
    protected static String C(@Nullable String language) {
        if (TextUtils.isEmpty(language) || TextUtils.equals(language, "und")) {
            return null;
        }
        return language;
    }

    private static boolean D(int[][] formatSupport, TrackGroupArray trackGroups, com.google.android.exoplayer2.trackselection.b selection) {
        if (selection == null) {
            return false;
        }
        int iB = trackGroups.b(selection.h());
        for (int i11 = 0; i11 < selection.length(); i11++) {
            if (n1.t(formatSupport[iB][selection.a(i11)]) != 32) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    private static b.a E(TrackGroupArray groups, int[][] formatSupport, int mixedMimeTypeAdaptationSupports, Parameters params) {
        TrackGroupArray trackGroupArray = groups;
        Parameters parameters = params;
        int i11 = parameters.W ? 24 : 16;
        boolean z11 = parameters.Q && (mixedMimeTypeAdaptationSupports & i11) != 0;
        int i12 = 0;
        while (i12 < trackGroupArray.f5269a) {
            TrackGroup trackGroupA = trackGroupArray.a(i12);
            int i13 = i12;
            int[] iArrR = r(trackGroupA, formatSupport[i12], z11, i11, parameters.f5896a, parameters.f5897b, parameters.f5898c, parameters.f5899d, parameters.f5900e, parameters.f5901f, parameters.f5902g, parameters.f5903i, parameters.f5904k, parameters.f5905o, parameters.f5906p);
            if (iArrR.length > 0) {
                return new b.a(trackGroupA, iArrR);
            }
            i12 = i13 + 1;
            trackGroupArray = groups;
            parameters = params;
        }
        return null;
    }

    @Nullable
    private static b.a H(TrackGroupArray groups, int[][] formatSupport, Parameters params) {
        int i11 = -1;
        TrackGroup trackGroup = null;
        f fVar = null;
        for (int i12 = 0; i12 < groups.f5269a; i12++) {
            TrackGroup trackGroupA = groups.a(i12);
            List<Integer> listV = v(trackGroupA, params.f5904k, params.f5905o, params.f5906p);
            int[] iArr = formatSupport[i12];
            for (int i13 = 0; i13 < trackGroupA.f5265a; i13++) {
                Format formatA = trackGroupA.a(i13);
                if ((formatA.f4030e & 16384) == 0 && w(iArr[i13], params.f5850b1)) {
                    f fVar2 = new f(formatA, params, iArr[i13], listV.contains(Integer.valueOf(i13)));
                    if ((fVar2.f5889a || params.P) && (fVar == null || fVar2.compareTo(fVar) > 0)) {
                        trackGroup = trackGroupA;
                        i11 = i13;
                        fVar = fVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new b.a(trackGroup, i11);
    }

    private static void o(TrackGroup group, int[] formatSupport, int requiredAdaptiveSupport, @Nullable String mimeType, int maxVideoWidth, int maxVideoHeight, int maxVideoFrameRate, int maxVideoBitrate, int minVideoWidth, int minVideoHeight, int minVideoFrameRate, int minVideoBitrate, List<Integer> selectedTrackIndices) {
        for (int size = selectedTrackIndices.size() - 1; size >= 0; size--) {
            int iIntValue = selectedTrackIndices.get(size).intValue();
            if (!y(group.a(iIntValue), mimeType, formatSupport[iIntValue], requiredAdaptiveSupport, maxVideoWidth, maxVideoHeight, maxVideoFrameRate, maxVideoBitrate, minVideoWidth, minVideoHeight, minVideoFrameRate, minVideoBitrate)) {
                selectedTrackIndices.remove(size);
            }
        }
    }

    private static int[] p(TrackGroup group, int[] formatSupport, int primaryTrackIndex, int maxAudioBitrate, boolean allowMixedMimeTypeAdaptiveness, boolean allowMixedSampleRateAdaptiveness, boolean allowAudioMixedChannelCountAdaptiveness) {
        Format formatA = group.a(primaryTrackIndex);
        int[] iArr = new int[group.f5265a];
        int i11 = 0;
        for (int i12 = 0; i12 < group.f5265a; i12++) {
            if (i12 == primaryTrackIndex || x(group.a(i12), formatSupport[i12], formatA, maxAudioBitrate, allowMixedMimeTypeAdaptiveness, allowMixedSampleRateAdaptiveness, allowAudioMixedChannelCountAdaptiveness)) {
                iArr[i11] = i12;
                i11++;
            }
        }
        return Arrays.copyOf(iArr, i11);
    }

    private static int q(TrackGroup group, int[] formatSupport, int requiredAdaptiveSupport, @Nullable String mimeType, int maxVideoWidth, int maxVideoHeight, int maxVideoFrameRate, int maxVideoBitrate, int minVideoWidth, int minVideoHeight, int minVideoFrameRate, int minVideoBitrate, List<Integer> selectedTrackIndices) {
        int i11 = 0;
        for (int i12 = 0; i12 < selectedTrackIndices.size(); i12++) {
            int iIntValue = selectedTrackIndices.get(i12).intValue();
            if (y(group.a(iIntValue), mimeType, formatSupport[iIntValue], requiredAdaptiveSupport, maxVideoWidth, maxVideoHeight, maxVideoFrameRate, maxVideoBitrate, minVideoWidth, minVideoHeight, minVideoFrameRate, minVideoBitrate)) {
                i11++;
            }
        }
        return i11;
    }

    private static int[] r(TrackGroup group, int[] formatSupport, boolean allowMixedMimeTypes, int requiredAdaptiveSupport, int maxVideoWidth, int maxVideoHeight, int maxVideoFrameRate, int maxVideoBitrate, int minVideoWidth, int minVideoHeight, int minVideoFrameRate, int minVideoBitrate, int viewportWidth, int viewportHeight, boolean viewportOrientationMayChange) {
        String str;
        int i11;
        int i12;
        HashSet hashSet;
        if (group.f5265a < 2) {
            return f5844f;
        }
        List<Integer> listV = v(group, viewportWidth, viewportHeight, viewportOrientationMayChange);
        if (listV.size() < 2) {
            return f5844f;
        }
        if (allowMixedMimeTypes) {
            str = null;
        } else {
            HashSet hashSet2 = new HashSet();
            String str2 = null;
            int i13 = 0;
            int i14 = 0;
            while (i14 < listV.size()) {
                String str3 = group.a(listV.get(i14).intValue()).f4038q;
                if (hashSet2.add(str3)) {
                    i11 = i13;
                    i12 = i14;
                    hashSet = hashSet2;
                    int iQ = q(group, formatSupport, requiredAdaptiveSupport, str3, maxVideoWidth, maxVideoHeight, maxVideoFrameRate, maxVideoBitrate, minVideoWidth, minVideoHeight, minVideoFrameRate, minVideoBitrate, listV);
                    if (iQ > i11) {
                        i13 = iQ;
                        str2 = str3;
                    }
                    i14 = i12 + 1;
                    hashSet2 = hashSet;
                } else {
                    i11 = i13;
                    i12 = i14;
                    hashSet = hashSet2;
                }
                i13 = i11;
                i14 = i12 + 1;
                hashSet2 = hashSet;
            }
            str = str2;
        }
        o(group, formatSupport, requiredAdaptiveSupport, str, maxVideoWidth, maxVideoHeight, maxVideoFrameRate, maxVideoBitrate, minVideoWidth, minVideoHeight, minVideoFrameRate, minVideoBitrate, listV);
        return listV.size() < 2 ? f5844f : Ints.l(listV);
    }

    protected static int s(Format format, @Nullable String language, boolean allowUndeterminedFormatLanguage) {
        if (!TextUtils.isEmpty(language) && language.equals(format.f4028c)) {
            return 4;
        }
        String strC = C(language);
        String strC2 = C(format.f4028c);
        if (strC2 == null || strC == null) {
            return (allowUndeterminedFormatLanguage && strC2 == null) ? 1 : 0;
        }
        if (strC2.startsWith(strC) || strC.startsWith(strC2)) {
            return 3;
        }
        return s0.J0(strC2, "-")[0].equals(s0.J0(strC, "-")[0]) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point t(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto L10
            r3 = 1
            r0 = 0
            if (r6 <= r7) goto L8
            r1 = r3
            goto L9
        L8:
            r1 = r0
        L9:
            if (r4 <= r5) goto Lc
            goto Ld
        Lc:
            r3 = r0
        Ld:
            if (r1 == r3) goto L10
            goto L13
        L10:
            r2 = r5
            r5 = r4
            r4 = r2
        L13:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L23
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.google.android.exoplayer2.util.s0.l(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L23:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.google.android.exoplayer2.util.s0.l(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.DefaultTrackSelector.t(boolean, int, int, int, int):android.graphics.Point");
    }

    private static List<Integer> v(TrackGroup group, int viewportWidth, int viewportHeight, boolean orientationMayChange) {
        int i11;
        ArrayList arrayList = new ArrayList(group.f5265a);
        for (int i12 = 0; i12 < group.f5265a; i12++) {
            arrayList.add(Integer.valueOf(i12));
        }
        if (viewportWidth != Integer.MAX_VALUE && viewportHeight != Integer.MAX_VALUE) {
            int i13 = Integer.MAX_VALUE;
            for (int i14 = 0; i14 < group.f5265a; i14++) {
                Format formatA = group.a(i14);
                int i15 = formatA.f4043x;
                if (i15 > 0 && (i11 = formatA.f4044y) > 0) {
                    Point pointT = t(orientationMayChange, viewportWidth, viewportHeight, i15, i11);
                    int i16 = formatA.f4043x;
                    int i17 = formatA.f4044y;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointT.x * 0.98f)) && i17 >= ((int) (pointT.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
            if (i13 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iC = group.a(((Integer) arrayList.get(size)).intValue()).c();
                    if (iC == -1 || iC > i13) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    protected static boolean w(int formatSupport, boolean allowExceedsCapabilities) {
        int iQ = n1.q(formatSupport);
        return iQ == 4 || (allowExceedsCapabilities && iQ == 3);
    }

    private static boolean x(Format format, int formatSupport, Format primaryFormat, int maxAudioBitrate, boolean allowMixedMimeTypeAdaptiveness, boolean allowMixedSampleRateAdaptiveness, boolean allowAudioMixedChannelCountAdaptiveness) {
        int i11;
        int i12;
        String str;
        int i13;
        if (!w(formatSupport, false) || (i11 = format.f4033i) == -1 || i11 > maxAudioBitrate) {
            return false;
        }
        if (!allowAudioMixedChannelCountAdaptiveness && ((i13 = format.M) == -1 || i13 != primaryFormat.M)) {
            return false;
        }
        if (allowMixedMimeTypeAdaptiveness || ((str = format.f4038q) != null && TextUtils.equals(str, primaryFormat.f4038q))) {
            return allowMixedSampleRateAdaptiveness || ((i12 = format.P) != -1 && i12 == primaryFormat.P);
        }
        return false;
    }

    private static boolean y(Format format, @Nullable String mimeType, int formatSupport, int requiredAdaptiveSupport, int maxVideoWidth, int maxVideoHeight, int maxVideoFrameRate, int maxVideoBitrate, int minVideoWidth, int minVideoHeight, int minVideoFrameRate, int minVideoBitrate) {
        int i11;
        if ((format.f4030e & 16384) != 0 || !w(formatSupport, false) || (formatSupport & requiredAdaptiveSupport) == 0) {
            return false;
        }
        if (mimeType != null && !s0.c(format.f4038q, mimeType)) {
            return false;
        }
        int i12 = format.f4043x;
        if (i12 != -1 && (minVideoWidth > i12 || i12 > maxVideoWidth)) {
            return false;
        }
        int i13 = format.f4044y;
        if (i13 != -1 && (minVideoHeight > i13 || i13 > maxVideoHeight)) {
            return false;
        }
        float f11 = format.f4045z;
        return (f11 == -1.0f || (((float) minVideoFrameRate) <= f11 && f11 <= ((float) maxVideoFrameRate))) && (i11 = format.f4033i) != -1 && minVideoBitrate <= i11 && i11 <= maxVideoBitrate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int z(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    protected b.a[] F(c.a mappedTrackInfo, int[][][] rendererFormatSupports, int[] rendererMixedMimeTypeAdaptationSupports, Parameters params) throws ExoPlaybackException {
        boolean z11;
        String str;
        int i11;
        b bVar;
        String str2;
        int i12;
        int iC = mappedTrackInfo.c();
        b.a[] aVarArr = new b.a[iC];
        int i13 = 0;
        boolean z12 = false;
        int i14 = 0;
        boolean z13 = false;
        while (true) {
            if (i14 >= iC) {
                break;
            }
            if (2 == mappedTrackInfo.e(i14)) {
                if (!z12) {
                    b.a aVarK = K(mappedTrackInfo.f(i14), rendererFormatSupports[i14], rendererMixedMimeTypeAdaptationSupports[i14], params, true);
                    aVarArr[i14] = aVarK;
                    z12 = aVarK != null;
                }
                z13 |= mappedTrackInfo.f(i14).f5269a > 0;
            }
            i14++;
        }
        int i15 = 0;
        int i16 = -1;
        b bVar2 = null;
        String str3 = null;
        while (i15 < iC) {
            if (z11 == mappedTrackInfo.e(i15)) {
                boolean z14 = (params.f5853p1 || !z13) ? z11 : false;
                i11 = i16;
                bVar = bVar2;
                str2 = str3;
                i12 = i15;
                Pair<b.a, b> pairG = G(mappedTrackInfo.f(i15), rendererFormatSupports[i15], rendererMixedMimeTypeAdaptationSupports[i15], params, z14);
                if (pairG != null && (bVar == null || ((b) pairG.second).compareTo(bVar) > 0)) {
                    if (i11 != -1) {
                        aVarArr[i11] = null;
                    }
                    b.a aVar = (b.a) pairG.first;
                    aVarArr[i12] = aVar;
                    str3 = aVar.f5958a.a(aVar.f5959b[0]).f4028c;
                    bVar2 = (b) pairG.second;
                    i16 = i12;
                }
                i15 = i12 + 1;
                z11 = true;
            } else {
                i11 = i16;
                bVar = bVar2;
                str2 = str3;
                i12 = i15;
            }
            i16 = i11;
            bVar2 = bVar;
            str3 = str2;
            i15 = i12 + 1;
            z11 = true;
        }
        String str4 = str3;
        int i17 = -1;
        e eVar = null;
        while (i13 < iC) {
            int iE = mappedTrackInfo.e(i13);
            if (iE == 1) {
                str = str4;
            } else if (iE == 2) {
                str = str4;
            } else if (iE != 3) {
                aVarArr[i13] = I(iE, mappedTrackInfo.f(i13), rendererFormatSupports[i13], params);
                str = str4;
            } else {
                str = str4;
                Pair<b.a, e> pairJ = J(mappedTrackInfo.f(i13), rendererFormatSupports[i13], params, str);
                if (pairJ != null && (eVar == null || ((e) pairJ.second).compareTo(eVar) > 0)) {
                    if (i17 != -1) {
                        aVarArr[i17] = null;
                    }
                    aVarArr[i13] = (b.a) pairJ.first;
                    eVar = (e) pairJ.second;
                    i17 = i13;
                }
            }
            i13++;
            str4 = str;
        }
        return aVarArr;
    }

    @Nullable
    protected Pair<b.a, b> G(TrackGroupArray groups, int[][] formatSupport, int mixedMimeTypeAdaptationSupports, Parameters params, boolean enableAdaptiveTrackSelection) throws ExoPlaybackException {
        b.a aVar = null;
        int i11 = -1;
        int i12 = -1;
        b bVar = null;
        for (int i13 = 0; i13 < groups.f5269a; i13++) {
            TrackGroup trackGroupA = groups.a(i13);
            int[] iArr = formatSupport[i13];
            for (int i14 = 0; i14 < trackGroupA.f5265a; i14++) {
                if (w(iArr[i14], params.f5850b1)) {
                    b bVar2 = new b(trackGroupA.a(i14), params, iArr[i14]);
                    if ((bVar2.f5860a || params.X) && (bVar == null || bVar2.compareTo(bVar) > 0)) {
                        i11 = i13;
                        i12 = i14;
                        bVar = bVar2;
                    }
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        TrackGroup trackGroupA2 = groups.a(i11);
        if (!params.H && !params.B && enableAdaptiveTrackSelection) {
            int[] iArrP = p(trackGroupA2, formatSupport[i11], i12, params.f5911w, params.Y, params.Z, params.f5852p0);
            if (iArrP.length > 1) {
                aVar = new b.a(trackGroupA2, iArrP);
            }
        }
        if (aVar == null) {
            aVar = new b.a(trackGroupA2, i12);
        }
        return Pair.create(aVar, (b) com.google.android.exoplayer2.util.a.e(bVar));
    }

    @Nullable
    protected b.a I(int trackType, TrackGroupArray groups, int[][] formatSupport, Parameters params) throws ExoPlaybackException {
        TrackGroup trackGroup = null;
        c cVar = null;
        int i11 = 0;
        for (int i12 = 0; i12 < groups.f5269a; i12++) {
            TrackGroup trackGroupA = groups.a(i12);
            int[] iArr = formatSupport[i12];
            for (int i13 = 0; i13 < trackGroupA.f5265a; i13++) {
                if (w(iArr[i13], params.f5850b1)) {
                    c cVar2 = new c(trackGroupA.a(i13), iArr[i13]);
                    if (cVar == null || cVar2.compareTo(cVar) > 0) {
                        trackGroup = trackGroupA;
                        i11 = i13;
                        cVar = cVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return new b.a(trackGroup, i11);
    }

    @Nullable
    protected Pair<b.a, e> J(TrackGroupArray groups, int[][] formatSupport, Parameters params, @Nullable String selectedAudioLanguage) throws ExoPlaybackException {
        int i11 = -1;
        TrackGroup trackGroup = null;
        e eVar = null;
        for (int i12 = 0; i12 < groups.f5269a; i12++) {
            TrackGroup trackGroupA = groups.a(i12);
            int[] iArr = formatSupport[i12];
            for (int i13 = 0; i13 < trackGroupA.f5265a; i13++) {
                if (w(iArr[i13], params.f5850b1)) {
                    e eVar2 = new e(trackGroupA.a(i13), params, iArr[i13], selectedAudioLanguage);
                    if (eVar2.f5880a && (eVar == null || eVar2.compareTo(eVar) > 0)) {
                        trackGroup = trackGroupA;
                        i11 = i13;
                        eVar = eVar2;
                    }
                }
            }
        }
        if (trackGroup == null) {
            return null;
        }
        return Pair.create(new b.a(trackGroup, i11), (e) com.google.android.exoplayer2.util.a.e(eVar));
    }

    @Nullable
    protected b.a K(TrackGroupArray groups, int[][] formatSupport, int mixedMimeTypeAdaptationSupports, Parameters params, boolean enableAdaptiveTrackSelection) throws ExoPlaybackException {
        b.a aVarE = (params.H || params.B || !enableAdaptiveTrackSelection) ? null : E(groups, formatSupport, mixedMimeTypeAdaptationSupports, params);
        return aVarE == null ? H(groups, formatSupport, params) : aVarE;
    }

    public void L(Parameters parameters) {
        com.google.android.exoplayer2.util.a.e(parameters);
        if (this.f5848e.getAndSet(parameters).equals(parameters)) {
            return;
        }
        c();
    }

    public void M(d parametersBuilder) {
        L(parametersBuilder.w());
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    protected final Pair<o1[], com.google.android.exoplayer2.trackselection.b[]> j(c.a mappedTrackInfo, int[][][] rendererFormatSupports, int[] rendererMixedMimeTypeAdaptationSupports, k.a mediaPeriodId, u1 timeline) throws ExoPlaybackException {
        Parameters parameters = this.f5848e.get();
        int iC = mappedTrackInfo.c();
        b.a[] aVarArrF = F(mappedTrackInfo, rendererFormatSupports, rendererMixedMimeTypeAdaptationSupports, parameters);
        int i11 = 0;
        while (true) {
            if (i11 >= iC) {
                break;
            }
            if (parameters.i(i11)) {
                aVarArrF[i11] = null;
            } else {
                TrackGroupArray trackGroupArrayF = mappedTrackInfo.f(i11);
                if (parameters.l(i11, trackGroupArrayF)) {
                    SelectionOverride selectionOverrideJ = parameters.j(i11, trackGroupArrayF);
                    aVarArrF[i11] = selectionOverrideJ != null ? new b.a(trackGroupArrayF.a(selectionOverrideJ.f5856a), selectionOverrideJ.f5857b, selectionOverrideJ.f5859d) : null;
                }
            }
            i11++;
        }
        com.google.android.exoplayer2.trackselection.b[] bVarArrA = this.f5847d.a(aVarArrF, a(), mediaPeriodId, timeline);
        o1[] o1VarArr = new o1[iC];
        for (int i12 = 0; i12 < iC; i12++) {
            o1VarArr[i12] = !parameters.i(i12) && (mappedTrackInfo.e(i12) == 7 || bVarArrA[i12] != null) ? o1.f5034b : null;
        }
        if (parameters.f5851i1) {
            B(mappedTrackInfo, rendererFormatSupports, o1VarArr, bVarArrA);
        }
        return Pair.create(o1VarArr, bVarArrA);
    }

    public Parameters u() {
        return this.f5848e.get();
    }

    public DefaultTrackSelector(Context context) {
        this(context, new a.b());
    }

    public DefaultTrackSelector(Context context, b.InterfaceC0084b trackSelectionFactory) {
        this(Parameters.h(context), trackSelectionFactory);
    }

    public DefaultTrackSelector(Parameters parameters, b.InterfaceC0084b trackSelectionFactory) {
        this.f5847d = trackSelectionFactory;
        this.f5848e = new AtomicReference<>(parameters);
    }
}
