package x20;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import u20.a8;

/* JADX INFO: compiled from: IoTRemoteTransportParams.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends a8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f92449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPCameraDeviceContext f92450b;

    public d(String str, TPCameraDeviceContext tPCameraDeviceContext) {
        this.f92449a = str;
        this.f92450b = tPCameraDeviceContext;
    }

    public TPCameraDeviceContext a() {
        return this.f92450b;
    }

    public String b() {
        return this.f92449a;
    }
}
