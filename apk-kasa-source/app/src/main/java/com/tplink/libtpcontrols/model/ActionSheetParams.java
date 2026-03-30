package com.tplink.libtpcontrols.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class ActionSheetParams implements Parcelable {
    public static final Parcelable.Creator<ActionSheetParams> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f69096a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f69097b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f69098c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f69099d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f69100e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f69101f = false;

    static class a implements Parcelable.Creator<ActionSheetParams> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActionSheetParams createFromParcel(Parcel parcel) {
            ActionSheetParams actionSheetParams = new ActionSheetParams();
            actionSheetParams.j(parcel.readString());
            actionSheetParams.m(parcel.readInt());
            actionSheetParams.l(parcel.readInt());
            actionSheetParams.h(parcel.readInt());
            actionSheetParams.i(parcel.readInt() > 0);
            return actionSheetParams;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActionSheetParams[] newArray(int i11) {
            return new ActionSheetParams[0];
        }
    }

    public int a() {
        return this.f69099d;
    }

    public CharSequence b() {
        return this.f69096a;
    }

    public int c() {
        return this.f69098c;
    }

    public int d() {
        return this.f69097b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return this.f69100e;
    }

    public boolean f() {
        return this.f69101f;
    }

    public void h(int i11) {
        this.f69099d = i11;
    }

    public void i(boolean z11) {
        this.f69100e = z11;
    }

    public void j(CharSequence charSequence) {
        this.f69096a = charSequence;
    }

    public void l(int i11) {
        this.f69098c = i11;
    }

    public void m(int i11) {
        this.f69097b = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        CharSequence charSequence = this.f69096a;
        if (charSequence != null) {
            parcel.writeString(charSequence.toString());
        } else {
            parcel.writeString("");
        }
        parcel.writeInt(this.f69097b);
        parcel.writeInt(this.f69098c);
        parcel.writeInt(this.f69099d);
        if (this.f69100e) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
    }
}
