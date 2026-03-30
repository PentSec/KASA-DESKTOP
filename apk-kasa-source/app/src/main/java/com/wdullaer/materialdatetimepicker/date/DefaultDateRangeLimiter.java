package com.wdullaer.materialdatetimepicker.date;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
class DefaultDateRangeLimiter implements DateRangeLimiter {
    public static final Parcelable.Creator<DefaultDateRangeLimiter> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Calendar f73847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Calendar f73848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TreeSet<Calendar> f73849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashSet<Calendar> f73850f;

    static class a implements Parcelable.Creator<DefaultDateRangeLimiter> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultDateRangeLimiter createFromParcel(Parcel parcel) {
            return new DefaultDateRangeLimiter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultDateRangeLimiter[] newArray(int i11) {
            return new DefaultDateRangeLimiter[i11];
        }
    }

    DefaultDateRangeLimiter() {
        this.f73845a = 1900;
        this.f73846b = 2100;
        this.f73849e = new TreeSet<>();
        this.f73850f = new HashSet<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f73845a);
        parcel.writeInt(this.f73846b);
        parcel.writeSerializable(this.f73847c);
        parcel.writeSerializable(this.f73848d);
        parcel.writeSerializable(this.f73849e);
        parcel.writeSerializable(this.f73850f);
    }

    public DefaultDateRangeLimiter(Parcel parcel) {
        this.f73845a = 1900;
        this.f73846b = 2100;
        this.f73849e = new TreeSet<>();
        this.f73850f = new HashSet<>();
        this.f73845a = parcel.readInt();
        this.f73846b = parcel.readInt();
        this.f73847c = (Calendar) parcel.readSerializable();
        this.f73848d = (Calendar) parcel.readSerializable();
        this.f73849e = (TreeSet) parcel.readSerializable();
        this.f73850f = (HashSet) parcel.readSerializable();
    }
}
