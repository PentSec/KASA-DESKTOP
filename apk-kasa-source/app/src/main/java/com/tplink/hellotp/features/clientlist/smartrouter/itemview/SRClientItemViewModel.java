package com.tplink.hellotp.features.clientlist.smartrouter.itemview;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.router.impl.Client;
import ka.b;

/* JADX INFO: loaded from: classes3.dex */
public class SRClientItemViewModel implements b, Parcelable {
    public static final Parcelable.Creator<SRClientItemViewModel> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NetworkType f12416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12420g;

    class a implements Parcelable.Creator<SRClientItemViewModel> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SRClientItemViewModel createFromParcel(Parcel parcel) {
            return new SRClientItemViewModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SRClientItemViewModel[] newArray(int i11) {
            return new SRClientItemViewModel[i11];
        }
    }

    public SRClientItemViewModel() {
    }

    public static SRClientItemViewModel a(Client client) {
        SRClientItemViewModel sRClientItemViewModel = new SRClientItemViewModel();
        sRClientItemViewModel.j(client.getMacAddress());
        sRClientItemViewModel.l(client.getHostname());
        sRClientItemViewModel.m(client.getIpAddress());
        sRClientItemViewModel.o(client.getNetworkType());
        sRClientItemViewModel.q(client.isPaused());
        sRClientItemViewModel.s(client.getPauseRemainSeconds());
        sRClientItemViewModel.p(client.getNickname());
        return sRClientItemViewModel;
    }

    public String b() {
        return this.f12415b;
    }

    public String c() {
        return this.f12414a;
    }

    public String d() {
        return this.f12419f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NetworkType e() {
        return this.f12416c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.f12415b;
        String str2 = ((SRClientItemViewModel) obj).f12415b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public String f() {
        return this.f12420g;
    }

    public int h() {
        return this.f12417d;
    }

    public int hashCode() {
        String str = this.f12415b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean i() {
        return this.f12418e;
    }

    public void j(String str) {
        this.f12415b = str;
    }

    public void l(String str) {
        this.f12414a = str;
    }

    public void m(String str) {
        this.f12419f = str;
    }

    public void o(NetworkType networkType) {
        this.f12416c = networkType;
    }

    public void p(String str) {
        this.f12420g = str;
    }

    public void q(boolean z11) {
        this.f12418e = z11;
    }

    public void s(int i11) {
        this.f12417d = i11;
    }

    public Client t() {
        Client client = new Client();
        client.setMacAddress(b());
        client.setHostname(c());
        client.setIpAddress(d());
        client.setNetworkType(e());
        client.setIsPaused(i());
        client.setPauseRemainSeconds(h());
        client.setNickname(f());
        return client;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f12414a);
        parcel.writeString(this.f12415b);
        NetworkType networkType = this.f12416c;
        parcel.writeInt(networkType == null ? -1 : networkType.ordinal());
        parcel.writeInt(this.f12417d);
        parcel.writeByte(this.f12418e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12419f);
        parcel.writeString(this.f12420g);
    }

    protected SRClientItemViewModel(Parcel parcel) {
        this.f12414a = parcel.readString();
        this.f12415b = parcel.readString();
        int i11 = parcel.readInt();
        this.f12416c = i11 == -1 ? null : NetworkType.values()[i11];
        this.f12417d = parcel.readInt();
        this.f12418e = parcel.readByte() != 0;
        this.f12419f = parcel.readString();
        this.f12420g = parcel.readString();
    }
}
