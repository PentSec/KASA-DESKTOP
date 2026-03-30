package lb0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import com.tplink.libtpstreampreconnect.bean.TalkMode;

/* JADX INFO: compiled from: UsrAudioConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f81773a;

    public a(String deviceIdMD5, String name, String type, DeviceModel deviceModel) {
        super(deviceIdMD5, deviceModel);
        this.name = name;
        this.type = type;
        this.mediaType = 4;
        this.streamType = 1;
        this.talkMode = TalkMode.HALP_DUPLEX;
    }

    @Override // com.tplink.libtpstreampreconnect.bean.BaseConnection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mo112clone() {
        a aVar = new a(this.deviceIdMD5, this.name, this.type, this.deviceModel);
        aVar.f81773a = this.f81773a;
        aVar.audioID = this.audioID;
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
        return this.f81773a;
    }

    public void c(int status) {
        this.f81773a = status;
    }
}
