package com.tplink.libmediaapi.init;

import ab0.y;
import android.app.Application;
import android.util.Pair;
import com.tplink.libmediaapi.init.apicallback.MediaCallBack;
import com.tplink.libmediaapi.live.apienum.EnumBitStreamType;
import com.tplink.libtpappcommonmedia.bean.MediaConnectionParam;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpappcommonmedia.utils.FdSanitizer;
import df0.l;
import l40.a;
import t40.b;
import v70.d;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class TPMediaKit {
    public static void initSDK(Application application, final MediaCallBack callBack) {
        d.h(false);
        a.c();
        FdSanitizer.b(0);
        b.a(application, new t40.a() { // from class: com.tplink.libmediaapi.init.TPMediaKit.1
            @Override // t40.a
            public boolean forbidP2P() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.forbidP2P();
                }
                return false;
            }

            @Override // t40.a
            public boolean forbidRelay() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.forbidRelay();
                }
                return false;
            }

            @Override // t40.a
            public void forceUpdateP2PSharePassword(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.forceUpdateP2PSharePassword(deviceIdMD5);
                }
            }

            @Override // t40.a
            public String getAccessKey() {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getAccessKey() : "";
            }

            @Override // t40.a
            public q<v70.a> getAesEncryptKey(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getAesEncryptKey(deviceIdMD5).P(new l<Pair<byte[], byte[]>, t<v70.a>>() { // from class: com.tplink.libmediaapi.init.TPMediaKit.1.1
                    @Override // df0.l
                    public t<v70.a> apply(Pair<byte[], byte[]> pair) throws Exception {
                        return pair != null ? q.h0(new v70.a((byte[]) pair.first, (byte[]) pair.second)) : q.h0(new v70.a());
                    }
                }) : q.h0(new v70.a());
            }

            @Override // t40.a
            public BitStreamType getBitStreamType(String deviceIdMD5) {
                EnumBitStreamType bitStreamType;
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack == null || (bitStreamType = mediaCallBack.getBitStreamType(deviceIdMD5)) == null) {
                    return null;
                }
                return BitStreamType.fromString(bitStreamType.getValue());
            }

            @Override // t40.a
            public String getCipcServerUrl() {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getCipcServerUrl() : "";
            }

            @Override // t40.a
            public String getEnvironment() {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getEnvironment() : "";
            }

            @Override // t40.a
            public String getLoginCloudUserName() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getLoginCloudUserName();
                }
                return null;
            }

            @Override // t40.a
            public String getLoginToken() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getLoginToken();
                }
                return null;
            }

            @Override // t40.a
            public String getMediaLoginPassword() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getMediaLoginPassword();
                }
                return null;
            }

            @Override // t40.a
            public String getPskId(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getPskId(deviceIdMD5);
                }
                return null;
            }

            @Override // t40.a
            public String getPskPwd(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getPskPwd(deviceIdMD5);
                }
                return null;
            }

            @Override // t40.a
            public String getSecret() {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getSecret() : "";
            }

            @Override // t40.a
            public String getServerUrl() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getServerUrl();
                }
                return null;
            }

            @Override // t40.a
            public String getUpnpIp(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getUpnpIp(deviceIdMD5);
                }
                return null;
            }

            @Override // t40.a
            public int getUpnpPort(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getUpnpPort(deviceIdMD5);
                }
                return 0;
            }

            @Override // t40.a
            public String getUpnpStatus(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getUpnpStatus(deviceIdMD5);
                }
                return null;
            }

            @Override // t40.a
            public int getUpnpTimestamp(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.getUpnpTimestamp(deviceIdMD5);
                }
                return 0;
            }

            @Override // t40.a
            public String getUuid() {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.getUuid() : "";
            }

            @Override // t40.a
            public boolean isAutoStream(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isAutoStream(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public boolean isCipcEnable() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isCipcEnable();
                }
                return true;
            }

            @Override // t40.a
            public boolean isFFmpegCanary() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isFFmpegCanary();
                }
                return false;
            }

            @Override // t40.a
            public boolean isForceSoftDecode() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isForceSoftDecode();
                }
                return false;
            }

            @Override // t40.a
            public boolean isMqttEnable() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isMqttEnable();
                }
                return true;
            }

            @Override // t40.a
            public boolean isOldProcessEnable() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isOldProcessEnable();
                }
                return true;
            }

            @Override // t40.a
            public boolean isRelayRefactorCanaryUser() {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isRelayRefactorCanaryUser();
                }
                return false;
            }

            @Override // t40.a
            public boolean isSoftwareDecode(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isSoftwareDecode(deviceIdMD5);
                }
                return false;
            }

            @Override // t40.a
            public boolean isUpnpEnabled(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.isUpnpEnabled(deviceIdMD5);
                }
                return false;
            }

            @Override // t40.a
            public q<Boolean> mqttGetUrl(String deviceId, MediaConnectionParam param, int preConnection) {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.mqttGetUrl(deviceId, param, preConnection) : q.h0(Boolean.FALSE);
            }

            @Override // t40.a
            public boolean playerUseHs(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.playerUseHs(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public boolean playerUseNs(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.playerUseNs(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public q renewUpnpPsk(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.renewUpnpPsk(deviceIdMD5) : q.h0(0);
            }

            @Override // t40.a
            public q<Boolean> resetConnection(String deviceIdMD5, String playerId, String type) {
                MediaCallBack mediaCallBack = callBack;
                return mediaCallBack != null ? mediaCallBack.resetConnection(deviceIdMD5, playerId, type) : q.h0(Boolean.FALSE);
            }

            @Override // t40.a
            public boolean speakerMIC(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.speakerMIC(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public boolean speakerUseAec(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.speakerUseAec(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public boolean speakerUseHs(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.speakerUseHs(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public boolean speakerUseNs(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.speakerUseNs(deviceIdMD5);
                }
                return true;
            }

            @Override // t40.a
            public void storeAutoStream(String deviceIdMD5, boolean autoStream) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.storeAutoStream(deviceIdMD5, autoStream);
                }
            }

            @Override // t40.a
            public void storeBitStreamType(String deviceIdMD5, BitStreamType bitStreamType) {
                if (callBack != null) {
                    callBack.storeBitStreamType(deviceIdMD5, EnumBitStreamType.fromString(bitStreamType.getValue()));
                }
            }

            @Override // t40.a
            public void storeFileMemory(String deviceIdMD5, String timestamp, String filePath, int duration) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.storeFileMemory(deviceIdMD5, timestamp, filePath, duration);
                }
            }

            @Override // t40.a
            public void storePreImageUrl(String deviceIdMD5, String uri) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.storePreImageUrl(deviceIdMD5, uri);
                }
            }

            @Override // t40.a
            public boolean supportEndTag(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    return mediaCallBack.supportEndTag(deviceIdMD5);
                }
                return false;
            }

            @Override // t40.a
            public void syncDeviceAccount(String deviceIdMD5) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.syncDeviceAccount(deviceIdMD5);
                }
            }

            @Override // t40.a
            public void updateUpnpCommStatus(String deviceIdMD5, String status) {
                MediaCallBack mediaCallBack = callBack;
                if (mediaCallBack != null) {
                    mediaCallBack.updateUpnpCommStatus(deviceIdMD5, status);
                }
            }
        });
        o40.a.m(b.f89911b.getServerUrl());
        y.a();
    }
}
