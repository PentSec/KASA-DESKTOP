package com.tplink.libmediaapi.common.apicallback;

import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;

/* JADX INFO: loaded from: classes6.dex */
public interface StreamNotificationCallback {
    void onReceiveDeviceLockedInfo(String deviceIdMD5, DeviceLockedInfo deviceLockedInfo);

    void onReceiveLensMaskInfo(String deviceIdMD5, boolean lensMaskStatus);

    void onReceiveMotorStatus(String deviceIdMD5, MotorStatus status);

    void onReceiveStreamFinish(String deviceIdMD5, String reason);

    void onReceiveStreamStatus(String deviceIdMD5, StreamStatus status);

    void onReceiveWhiteLampInfo(String deviceIdMD5, WhiteLampInfo whiteLampInfo);

    void onStreamBitrateChange(String deviceIdMD5, int bitrate, int reason);

    void onStreamResolutionChange(String deviceIdMD5, String resolution);

    void updatePatrolAction(String deviceIdMD5, boolean isPatrolling);

    void updatePatrolPoint(String deviceIdMD5, int index);
}
