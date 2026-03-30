package com.tplink.hellotp.discovery;

import android.annotation.TargetApi;
import com.google.android.gms.common.ConnectionResult;
import com.tplink.hellotp.model.BaseDevice;
import com.tplink.hellotp.shared.NetworkStatusType;
import com.tplink.hellotp.util.r;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BroadcastDiscovery.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected be0.a f11228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected zd0.c f11229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f11230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f11231d = 9999;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f11232e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f11233f = getClass().getSimpleName();

    public a(zd0.c cVar, int i11, g gVar, h hVar) {
        this.f11229b = cVar;
        this.f11230c = i11;
    }

    public List a() {
        byte[] bArrF;
        BaseDevice baseDeviceC;
        r.a(this.f11233f, "discover once");
        be0.a aVar = new be0.a();
        try {
            try {
                try {
                    aVar.e();
                    aVar.a(b(), this.f11231d);
                    ArrayList arrayList = new ArrayList();
                    r.a(this.f11233f, "start to receive...");
                    do {
                        bArrF = aVar.f(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
                        if (bArrF != null && bArrF.length > 0 && (baseDeviceC = c(bArrF, aVar.c())) != null) {
                            arrayList.add(baseDeviceC);
                        }
                    } while (bArrF != null);
                    r.a(this.f11233f, "receive device over ...");
                    return arrayList;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    aVar.b();
                    return null;
                }
            } catch (SocketException e12) {
                e12.printStackTrace();
                aVar.b();
                return null;
            }
        } finally {
            aVar.b();
        }
    }

    abstract byte[] b();

    abstract BaseDevice c(byte[] bArr, String str);

    @TargetApi(22)
    public void onEventMainThread(cn.m mVar) {
        DatagramSocket datagramSocketD;
        r.e(this.f11233f, "NetworkEvent: " + mVar.f2154a);
        if (mVar.f2154a != NetworkStatusType.AVAILABLE || (datagramSocketD = this.f11228a.d()) == null) {
            return;
        }
        try {
            mVar.f2155b.bindSocket(datagramSocketD);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
