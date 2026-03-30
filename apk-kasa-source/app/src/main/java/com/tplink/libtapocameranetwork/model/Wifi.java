package com.tplink.libtapocameranetwork.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011B;\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b.\u00100J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\fJ\t\u0010\u0010\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0002HÆ\u0003JP\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u001e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b+\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b-\u0010%¨\u00062"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Wifi;", "Landroid/os/Parcelable;", "", "password", "connectWithPassword", "Landroid/os/Parcel;", "parcel", "", "flags", "Lpf0/j;", "writeToParcel", "describeContents", "", "isWEP", "isWPA3", "isCommon", "component1", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "ssid", "bssid", "auth", "encryption", "rssi", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;)Lcom/tplink/libtapocameranetwork/model/Wifi;", "toString", "hashCode", "", "other", "equals", "Ljava/lang/String;", "getSsid", "()Ljava/lang/String;", "getBssid", "I", "getAuth", "()I", "Ljava/lang/Integer;", "getEncryption", "getRssi", "getPassword", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;ILjava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class Wifi implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int auth;
    private final String bssid;
    private final Integer encryption;
    private final String password;
    private final int rssi;
    private final String ssid;

    /* JADX INFO: renamed from: com.tplink.libtapocameranetwork.model.Wifi$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Wifi$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/libtapocameranetwork/model/Wifi;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tplink/libtapocameranetwork/model/Wifi;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Wifi> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Wifi createFromParcel(Parcel parcel) {
            j.h(parcel, "parcel");
            return new Wifi(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Wifi[] newArray(int size) {
            return new Wifi[size];
        }
    }

    public Wifi(String ssid, String str, int i11, Integer num, int i12, String password) {
        j.h(ssid, "ssid");
        j.h(password, "password");
        this.ssid = ssid;
        this.bssid = str;
        this.auth = i11;
        this.encryption = num;
        this.rssi = i12;
        this.password = password;
    }

    public static /* synthetic */ Wifi copy$default(Wifi wifi, String str, String str2, int i11, Integer num, int i12, String str3, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = wifi.ssid;
        }
        if ((i13 & 2) != 0) {
            str2 = wifi.bssid;
        }
        String str4 = str2;
        if ((i13 & 4) != 0) {
            i11 = wifi.auth;
        }
        int i14 = i11;
        if ((i13 & 8) != 0) {
            num = wifi.encryption;
        }
        Integer num2 = num;
        if ((i13 & 16) != 0) {
            i12 = wifi.rssi;
        }
        int i15 = i12;
        if ((i13 & 32) != 0) {
            str3 = wifi.password;
        }
        return wifi.copy(str, str4, i14, num2, i15, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBssid() {
        return this.bssid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAuth() {
        return this.auth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getEncryption() {
        return this.encryption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public final Wifi connectWithPassword(String password) {
        j.h(password, "password");
        return copy$default(this, null, null, 0, null, 0, password, 31, null);
    }

    public final Wifi copy(String ssid, String bssid, int auth, Integer encryption, int rssi, String password) {
        j.h(ssid, "ssid");
        j.h(password, "password");
        return new Wifi(ssid, bssid, auth, encryption, rssi, password);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Wifi)) {
            return false;
        }
        Wifi wifi = (Wifi) other;
        return j.c(this.ssid, wifi.ssid) && j.c(this.bssid, wifi.bssid) && this.auth == wifi.auth && j.c(this.encryption, wifi.encryption) && this.rssi == wifi.rssi && j.c(this.password, wifi.password);
    }

    public final int getAuth() {
        return this.auth;
    }

    public final String getBssid() {
        return this.bssid;
    }

    public final Integer getEncryption() {
        return this.encryption;
    }

    public final String getPassword() {
        return this.password;
    }

    public final int getRssi() {
        return this.rssi;
    }

    public final String getSsid() {
        return this.ssid;
    }

    public int hashCode() {
        int iHashCode = this.ssid.hashCode() * 31;
        String str = this.bssid;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.auth)) * 31;
        Integer num = this.encryption;
        return ((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.rssi)) * 31) + this.password.hashCode();
    }

    public final boolean isCommon() {
        return (isWEP() || isWPA3()) ? false : true;
    }

    public final boolean isWEP() {
        return this.auth == 1;
    }

    public final boolean isWPA3() {
        return this.auth == 5;
    }

    public String toString() {
        return "Wifi(ssid=" + this.ssid + ", bssid=" + this.bssid + ", auth=" + this.auth + ", encryption=" + this.encryption + ", rssi=" + this.rssi + ", password=" + this.password + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        j.h(parcel, "parcel");
        parcel.writeString(this.ssid);
        parcel.writeString(this.bssid);
        parcel.writeInt(this.auth);
        Integer num = this.encryption;
        parcel.writeInt(num != null ? num.intValue() : 3);
        parcel.writeInt(this.rssi);
        parcel.writeString(this.password);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Wifi(Parcel parcel) {
        j.h(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        int i11 = parcel.readInt();
        Integer numValueOf = Integer.valueOf(parcel.readInt());
        int i12 = parcel.readInt();
        String string3 = parcel.readString();
        this(str, str2, i11, numValueOf, i12, string3 == null ? "" : string3);
    }
}
