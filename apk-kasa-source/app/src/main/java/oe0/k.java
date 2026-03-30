package oe0;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: compiled from: BLERssiDevice.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f84135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BluetoothDevice f84136b;

    public k(int i11, BluetoothDevice bluetoothDevice) {
        this.f84135a = i11;
        this.f84136b = bluetoothDevice;
    }

    public BluetoothDevice a() {
        return this.f84136b;
    }

    public int b() {
        return this.f84135a;
    }
}
