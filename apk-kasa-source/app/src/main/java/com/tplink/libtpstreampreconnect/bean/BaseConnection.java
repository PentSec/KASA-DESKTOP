package com.tplink.libtpstreampreconnect.bean;

import aa0.b;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpp2prelay.bean.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseConnection {
    protected String audioID;
    protected BitStreamType bitStreamType;
    protected int connectionType;
    protected String deviceIdMD5;
    protected DeviceModel deviceModel;
    protected String encryptType;
    protected long endTime;
    protected int[] eventType;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    protected String f71363ip;
    protected boolean isKasaDeviceConnection;
    protected boolean isLocal;
    protected KasaIotConfig kasaIotConfig;
    protected int mediaType;
    protected String name;
    protected b p2pStatistics;
    protected int port;
    protected int portId;
    protected c relayStatistics;
    protected long startTime;
    protected int streamType;
    protected boolean supprotFilter;
    protected String talkMode;
    protected String type;
    protected String url;
    protected int relayTime = 300;
    protected long createTime = 0;
    protected boolean isRelayPreConnection = false;
    protected boolean isP2PPreConnection = false;
    protected List<NatStatistics> statistics = new ArrayList();

    public BaseConnection(String deviceIdMD5, DeviceModel deviceModel) {
        this.deviceIdMD5 = deviceIdMD5;
        this.deviceModel = deviceModel;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract BaseConnection mo112clone();

    public String getAudioID() {
        return this.audioID;
    }

    public BitStreamType getBitStreamType() {
        return this.bitStreamType;
    }

    public int getConnectionType() {
        return this.connectionType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public DeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    public String getEncryptType() {
        return this.encryptType;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int[] getEventType() {
        return this.eventType;
    }

    public String getIp() {
        return this.f71363ip;
    }

    public KasaIotConfig getKasaIotConfig() {
        return this.kasaIotConfig;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public String getName() {
        return this.name;
    }

    public b getP2pStatistics() {
        return this.p2pStatistics;
    }

    public int getPort() {
        return this.port;
    }

    public int getPortId() {
        return this.portId;
    }

    public c getRelayStatistics() {
        return this.relayStatistics;
    }

    public int getRelayTime() {
        return this.relayTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public List<NatStatistics> getStatistics() {
        return this.statistics;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public String getTalkMode() {
        return this.talkMode;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isKasaDeviceConnection() {
        return this.isKasaDeviceConnection;
    }

    public boolean isLocal() {
        return this.isLocal;
    }

    public boolean isP2PPreConnection() {
        return this.isP2PPreConnection;
    }

    public boolean isRelayPreConnection() {
        return this.isRelayPreConnection;
    }

    public boolean isSupprotFilter() {
        return this.supprotFilter;
    }

    public void setAudioID(String audioID) {
        this.audioID = audioID;
    }

    public void setBitStreamType(BitStreamType bitStreamType) {
        this.bitStreamType = bitStreamType;
    }

    public void setConnectionType(int connectionType) {
        this.connectionType = connectionType;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDeviceIdMD5(String deviceIdMD5) {
        this.deviceIdMD5 = deviceIdMD5;
    }

    public void setDeviceModel(DeviceModel deviceModel) {
        this.deviceModel = deviceModel;
    }

    public void setEncryptType(String encryptType) {
        this.encryptType = encryptType;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setEventType(int[] eventType) {
        this.eventType = eventType;
    }

    public void setIp(String ip2) {
        this.f71363ip = ip2;
    }

    public void setKasaDeviceConnection(boolean kasaDeviceConnection) {
        this.isKasaDeviceConnection = kasaDeviceConnection;
    }

    public void setKasaIotConfig(KasaIotConfig kasaIotConfig) {
        this.kasaIotConfig = kasaIotConfig;
    }

    public void setLocal(boolean local) {
        this.isLocal = local;
    }

    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setP2PPreConnection(boolean p2PPreConnection) {
        this.isP2PPreConnection = p2PPreConnection;
    }

    public void setP2pStatistics(b p2pStatistics) {
        this.p2pStatistics = p2pStatistics;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setPortId(int portId) {
        this.portId = portId;
    }

    public void setRelayPreConnection(boolean relayPreConnection) {
        this.isRelayPreConnection = relayPreConnection;
    }

    public void setRelayStatistics(c relayStatistics) {
        this.relayStatistics = relayStatistics;
    }

    public void setRelayTime(int relayTime) {
        this.relayTime = relayTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setStatistics(List<NatStatistics> statistics) {
        this.statistics = statistics;
    }

    public void setStreamType(int streamType) {
        this.streamType = streamType;
    }

    public void setSupprotFilter(boolean supprotFilter) {
        this.supprotFilter = supprotFilter;
    }

    public void setTalkMode(String talkMode) {
        this.talkMode = talkMode;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
