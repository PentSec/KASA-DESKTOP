package uc0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: VodConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends BaseConnection {
    public d(String deviceIdMD5, DeviceModel deviceModel) {
        super(deviceIdMD5, deviceModel);
        this.mediaType = 1;
        this.streamType = 1;
    }

    @Override // com.tplink.libtpstreampreconnect.bean.BaseConnection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d mo112clone() {
        d dVar = new d(this.deviceIdMD5, this.deviceModel);
        dVar.isLocal = this.isLocal;
        dVar.portId = this.portId;
        dVar.statistics = this.statistics;
        dVar.p2pStatistics = this.p2pStatistics;
        dVar.relayStatistics = this.relayStatistics;
        dVar.url = this.url;
        dVar.connectionType = this.connectionType;
        dVar.createTime = this.createTime;
        dVar.encryptType = this.encryptType;
        dVar.relayTime = this.relayTime;
        dVar.bitStreamType = this.bitStreamType;
        dVar.startTime = this.startTime;
        dVar.endTime = this.endTime;
        dVar.eventType = this.eventType;
        return dVar;
    }

    public String toString() {
        int i11 = this.streamType;
        String str = 1 == i11 ? "MIXED" : 3 == i11 ? "DUAL VIDEO" : "DUAL AUDIO";
        int i12 = this.connectionType;
        String strConcat = 256 == i12 ? "Local" : 16 == i12 ? "P2P" : "Relay";
        if (this.statistics != null) {
            strConcat = strConcat.concat("\nstatistics : ").concat(this.statistics.toString());
        }
        String strConcat2 = "\n".concat(this.deviceIdMD5).concat("\nisLocal : ").concat(String.valueOf(this.isLocal)).concat("\nurl : ");
        String str2 = this.url;
        if (str2 == null) {
            str2 = "";
        }
        String strConcat3 = strConcat2.concat(str2).concat("\nstreamType : ").concat(str).concat("\nconnectionType : ").concat(strConcat).concat("\ncreateTime : ").concat("" + this.createTime).concat("\nencryptType : ");
        String str3 = this.encryptType;
        return strConcat3.concat(String.valueOf(str3 != null ? str3 : "")).concat("\nrelayTime : ").concat(String.valueOf(this.relayTime)).concat("\nresolution : ");
    }
}
