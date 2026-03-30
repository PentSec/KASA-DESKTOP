package com.wdullaer.materialdatetimepicker.time;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
class DefaultTimepointLimiter implements TimepointLimiter {
    public static final Parcelable.Creator<DefaultTimepointLimiter> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TreeSet<Timepoint> f73917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TreeSet<Timepoint> f73918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TreeSet<Timepoint> f73919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Timepoint f73920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Timepoint f73921e;

    static class a implements Parcelable.Creator<DefaultTimepointLimiter> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultTimepointLimiter createFromParcel(Parcel parcel) {
            return new DefaultTimepointLimiter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultTimepointLimiter[] newArray(int i11) {
            return new DefaultTimepointLimiter[i11];
        }
    }

    DefaultTimepointLimiter() {
        this.f73917a = new TreeSet<>();
        this.f73918b = new TreeSet<>();
        this.f73919c = new TreeSet<>();
    }

    private TreeSet<Timepoint> a(TreeSet<Timepoint> treeSet, TreeSet<Timepoint> treeSet2) {
        TreeSet<Timepoint> treeSet3 = new TreeSet<>((SortedSet<Timepoint>) treeSet);
        treeSet3.removeAll(treeSet2);
        return treeSet3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f73920d, i11);
        parcel.writeParcelable(this.f73921e, i11);
        TreeSet<Timepoint> treeSet = this.f73917a;
        parcel.writeTypedArray((Parcelable[]) treeSet.toArray(new Timepoint[treeSet.size()]), i11);
        TreeSet<Timepoint> treeSet2 = this.f73918b;
        parcel.writeTypedArray((Parcelable[]) treeSet2.toArray(new Timepoint[treeSet2.size()]), i11);
    }

    public DefaultTimepointLimiter(Parcel parcel) {
        this.f73917a = new TreeSet<>();
        this.f73918b = new TreeSet<>();
        this.f73919c = new TreeSet<>();
        this.f73920d = (Timepoint) parcel.readParcelable(Timepoint.class.getClassLoader());
        this.f73921e = (Timepoint) parcel.readParcelable(Timepoint.class.getClassLoader());
        TreeSet<Timepoint> treeSet = this.f73917a;
        Parcelable.Creator<Timepoint> creator = Timepoint.CREATOR;
        treeSet.addAll(Arrays.asList(parcel.createTypedArray(creator)));
        this.f73918b.addAll(Arrays.asList(parcel.createTypedArray(creator)));
        this.f73919c = a(this.f73917a, this.f73918b);
    }
}
