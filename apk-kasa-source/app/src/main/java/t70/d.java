package t70;

import androidx.work.PeriodicWorkRequest;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: LiveConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends BaseConnection {
    public d(String deviceIdMD5, int connectionType, int streamType, DeviceModel deviceModel) {
        super(deviceIdMD5, deviceModel);
        this.mediaType = 0;
        this.connectionType = connectionType;
        this.streamType = streamType;
    }

    @Override // com.tplink.libtpstreampreconnect.bean.BaseConnection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d mo112clone() {
        d dVar = new d(this.deviceIdMD5, this.connectionType, this.streamType, this.deviceModel);
        dVar.isLocal = this.isLocal;
        dVar.portId = this.portId;
        dVar.port = this.port;
        dVar.f71363ip = this.f71363ip;
        dVar.statistics = this.statistics;
        dVar.p2pStatistics = this.p2pStatistics;
        dVar.relayStatistics = this.relayStatistics;
        dVar.url = this.url;
        dVar.streamType = this.streamType;
        dVar.connectionType = this.connectionType;
        dVar.createTime = this.createTime;
        dVar.encryptType = this.encryptType;
        dVar.relayTime = this.relayTime;
        dVar.bitStreamType = this.bitStreamType;
        return dVar;
    }

    public boolean b() {
        return System.currentTimeMillis() - this.createTime < PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
    }

    public boolean c() {
        return this.createTime > 0 && this.portId >= 0 && this.port > 0;
    }

    public String toString() {
        int i11 = this.streamType;
        String str = 1 == i11 ? "MIXED" : 3 == i11 ? "DUAL VIDEO" : "DUAL AUDIO";
        int i12 = this.connectionType;
        String strConcat = 256 == i12 ? "Local" : 16 == i12 ? "P2P" : "Relay";
        if (this.statistics != null) {
            strConcat = strConcat.concat("\nstatistics : ").concat(this.statistics.toString());
        }
        return "\n".concat(String.valueOf(this.deviceIdMD5)).concat("\nisLocal : ").concat(String.valueOf(this.isLocal)).concat("\nurl : ").concat(String.valueOf(this.url)).concat("\nstreamType : ").concat(str).concat("\nconnectionType : ").concat(strConcat).concat("\ncreateTime : ").concat("" + this.createTime).concat("\nencryptType : ").concat(String.valueOf(this.encryptType)).concat("\nrelayTime : ").concat(String.valueOf(this.relayTime)).concat("\nresolution : ").concat("\nport : ").concat(String.valueOf(this.port)).concat("\nportId : ").concat(String.valueOf(this.portId)).concat("\nmodel : ").concat(this.deviceModel.value());
    }
}
