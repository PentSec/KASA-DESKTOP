package com.tplink.libmediaapi.init.apicallback;

import android.util.Pair;
import com.tplink.libmediaapi.live.apienum.EnumBitStreamType;
import com.tplink.libtpappcommonmedia.bean.MediaConnectionParam;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaCallBack {
    boolean forbidP2P();

    boolean forbidRelay();

    void forceUpdateP2PSharePassword(String deviceIdMD5);

    String getAccessKey();

    q<Pair<byte[], byte[]>> getAesEncryptKey(String deviceIdMD5);

    EnumBitStreamType getBitStreamType(String deviceIdMD5);

    String getCipcServerUrl();

    String getEnvironment();

    String getLoginCloudUserName();

    String getLoginToken();

    String getMediaLoginPassword();

    String getPskId(String deviceIdMD5);

    String getPskPwd(String deviceIdMD5);

    String getSecret();

    String getServerUrl();

    String getUpnpIp(String deviceIdMD5);

    int getUpnpPort(String deviceIdMD5);

    String getUpnpStatus(String deviceIdMD5);

    int getUpnpTimestamp(String deviceIdMD5);

    String getUuid();

    boolean isAutoStream(String deviceIdMD5);

    boolean isCipcEnable();

    boolean isFFmpegCanary();

    boolean isForceSoftDecode();

    boolean isMqttEnable();

    boolean isOldProcessEnable();

    boolean isRelayRefactorCanaryUser();

    boolean isSoftwareDecode(String deviceIdMD5);

    boolean isUpnpEnabled(String deviceIdMD5);

    q<Boolean> mqttGetUrl(String deviceId, MediaConnectionParam param, int preConnection);

    boolean playerUseHs(String deviceIdMD5);

    boolean playerUseNs(String deviceIdMD5);

    q renewUpnpPsk(String deviceIdMD5);

    q<Boolean> resetConnection(String deviceIdMD5, String playerId, String type);

    boolean speakerMIC(String deviceIdMD5);

    boolean speakerUseAec(String deviceIdMD5);

    boolean speakerUseHs(String deviceIdMD5);

    boolean speakerUseNs(String deviceIdMD5);

    void storeAutoStream(String deviceIdMD5, boolean autoStream);

    void storeBitStreamType(String deviceIdMD5, EnumBitStreamType bitStreamType);

    void storeFileMemory(String deviceIdMD5, String timestamp, final String filePath, int duration);

    void storePreImageUrl(String deviceIdMD5, String uri);

    boolean supportEndTag(String deviceIdMD5);

    void syncDeviceAccount(String deviceIdMD5);

    void updateUpnpCommStatus(String deviceIdMD5, String status);
}
