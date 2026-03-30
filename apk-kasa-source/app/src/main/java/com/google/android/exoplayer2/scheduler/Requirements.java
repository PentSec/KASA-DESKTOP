package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5234a;

    class a implements Parcelable.Creator<Requirements> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel in2) {
            return new Requirements(in2.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Requirements[] newArray(int size) {
            return new Requirements[size];
        }
    }

    public Requirements(int requirements) {
        this.f5234a = (requirements & 2) != 0 ? requirements | 1 : requirements;
    }

    private int a(Context context) {
        if (!i()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) com.google.android.exoplayer2.util.a.e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && h(connectivityManager)) ? (m() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f5234a & 3;
    }

    private boolean d(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    private boolean e(Context context) {
        PowerManager powerManager = (PowerManager) com.google.android.exoplayer2.util.a.e(context.getSystemService("power"));
        int i11 = s0.f6669a;
        return i11 >= 23 ? powerManager.isDeviceIdleMode() : i11 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive();
    }

    private static boolean h(ConnectivityManager connectivityManager) {
        if (s0.f6669a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        return networkCapabilities != null && networkCapabilities.hasCapability(16);
    }

    private boolean j(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public int b(Context context) {
        int iA = a(context);
        if (c() && !d(context)) {
            iA |= 8;
        }
        if (f() && !e(context)) {
            iA |= 4;
        }
        return (!l() || j(context)) ? iA : iA | 16;
    }

    public boolean c() {
        return (this.f5234a & 8) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        return o11 != null && Requirements.class == o11.getClass() && this.f5234a == ((Requirements) o11).f5234a;
    }

    public boolean f() {
        return (this.f5234a & 4) != 0;
    }

    public int hashCode() {
        return this.f5234a;
    }

    public boolean i() {
        return (this.f5234a & 1) != 0;
    }

    public boolean l() {
        return (this.f5234a & 16) != 0;
    }

    public boolean m() {
        return (this.f5234a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f5234a);
    }
}
