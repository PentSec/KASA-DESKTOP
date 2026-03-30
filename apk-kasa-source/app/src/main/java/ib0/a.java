package ib0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: DoubleTalkConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f78092b;

    public a(String deviceIdMD5, DeviceModel deviceModel) {
        super(deviceIdMD5, deviceModel);
        this.mediaType = 2;
    }

    @Override // com.tplink.libtpstreampreconnect.bean.BaseConnection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mo112clone() {
        a aVar = new a(this.deviceIdMD5, this.deviceModel);
        aVar.port = this.port;
        aVar.f71363ip = this.f71363ip;
        aVar.isLocal = this.isLocal;
        aVar.portId = this.portId;
        aVar.statistics = this.statistics;
        aVar.p2pStatistics = this.p2pStatistics;
        aVar.relayStatistics = this.relayStatistics;
        aVar.url = this.url;
        aVar.streamType = this.streamType;
        aVar.connectionType = this.connectionType;
        aVar.createTime = this.createTime;
        aVar.encryptType = this.encryptType;
        aVar.relayTime = this.relayTime;
        aVar.talkMode = this.talkMode;
        aVar.bitStreamType = this.bitStreamType;
        return aVar;
    }

    public int b() {
        return this.f78092b;
    }

    public void c(int status) {
        this.f78092b = status;
    }

    public void d(boolean supportGetConnectionStatus) {
        this.f78091a = supportGetConnectionStatus;
    }

    public String toString() {
        int i11 = this.connectionType;
        String strConcat = 256 == i11 ? "Local" : 16 == i11 ? "P2P" : "Relay";
        if (this.statistics != null) {
            strConcat = strConcat.concat("\nstatistics : ").concat(this.statistics.toString());
        }
        return "\n".concat(this.deviceIdMD5).concat("\nport : ").concat(String.valueOf(this.port)).concat("\nisLocal : ").concat(String.valueOf(this.isLocal)).concat("\nconnectionType : ").concat(strConcat).concat("\ncreateTime : ").concat("" + this.createTime).concat("\nrelayTime : ").concat(String.valueOf(this.relayTime)).concat("\nresolution : ").concat("\ntalkMode : ").concat(this.talkMode);
    }
}
