package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapocameranetwork.model.LedStatus;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplinkra.db.android.model.Location;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubSettingsData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "", "()V", "deviceLoadInfo", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "getDeviceLoadInfo", "()Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "setDeviceLoadInfo", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;)V", "ledStatus", "Lcom/tplink/libtapocameranetwork/model/LedStatus;", "getLedStatus", "()Lcom/tplink/libtapocameranetwork/model/LedStatus;", "setLedStatus", "(Lcom/tplink/libtapocameranetwork/model/LedStatus;)V", "networkConnectInfo", "Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;", "getNetworkConnectInfo", "()Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;", "setNetworkConnectInfo", "(Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;)V", "rebootInfo", "Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "getRebootInfo", "()Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "setRebootInfo", "(Lcom/tplink/libtapocameranetwork/model/RebootInfo;)V", "sdCardInfoCache", "Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;", "getSdCardInfoCache", "()Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;", "setSdCardInfoCache", "(Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;)V", Location.TIMEZONE, "Lcom/tplink/libtapocameranetwork/model/Timezone;", "getTimezone", "()Lcom/tplink/libtapocameranetwork/model/Timezone;", "setTimezone", "(Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CameraHubSettingsData {
    private DeviceLoadInfo deviceLoadInfo;
    private LedStatus ledStatus;
    private NetworkConnectInfo networkConnectInfo;
    private RebootInfo rebootInfo;
    private SdCardInfoCache sdCardInfoCache;
    private Timezone timezone;

    public final DeviceLoadInfo getDeviceLoadInfo() {
        return this.deviceLoadInfo;
    }

    public final LedStatus getLedStatus() {
        return this.ledStatus;
    }

    public final NetworkConnectInfo getNetworkConnectInfo() {
        return this.networkConnectInfo;
    }

    public final RebootInfo getRebootInfo() {
        return this.rebootInfo;
    }

    public final SdCardInfoCache getSdCardInfoCache() {
        return this.sdCardInfoCache;
    }

    public final Timezone getTimezone() {
        return this.timezone;
    }

    public final void setDeviceLoadInfo(DeviceLoadInfo deviceLoadInfo) {
        this.deviceLoadInfo = deviceLoadInfo;
    }

    public final void setLedStatus(LedStatus ledStatus) {
        this.ledStatus = ledStatus;
    }

    public final void setNetworkConnectInfo(NetworkConnectInfo networkConnectInfo) {
        this.networkConnectInfo = networkConnectInfo;
    }

    public final void setRebootInfo(RebootInfo rebootInfo) {
        this.rebootInfo = rebootInfo;
    }

    public final void setSdCardInfoCache(SdCardInfoCache sdCardInfoCache) {
        this.sdCardInfoCache = sdCardInfoCache;
    }

    public final void setTimezone(Timezone timezone) {
        this.timezone = timezone;
    }
}
