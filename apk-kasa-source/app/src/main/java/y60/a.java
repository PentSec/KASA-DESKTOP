package y60;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;

/* JADX INFO: compiled from: ImageConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseConnection {
    public a(String deviceIdMD5, DeviceModel deviceModel) {
        super(deviceIdMD5, deviceModel);
        this.mediaType = 3;
        this.streamType = 1;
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

    @Override // com.tplink.libtpstreampreconnect.bean.BaseConnection
    /* JADX INFO: renamed from: clone */
    public BaseConnection mo112clone() {
        a aVar = new a(this.deviceIdMD5, this.deviceModel);
        aVar.isLocal = this.isLocal;
        aVar.portId = this.portId;
        aVar.statistics = this.statistics;
        aVar.p2pStatistics = this.p2pStatistics;
        aVar.relayStatistics = this.relayStatistics;
        aVar.url = this.url;
        aVar.connectionType = this.connectionType;
        aVar.createTime = this.createTime;
        aVar.encryptType = this.encryptType;
        aVar.relayTime = this.relayTime;
        aVar.bitStreamType = this.bitStreamType;
        return aVar;
    }
}
