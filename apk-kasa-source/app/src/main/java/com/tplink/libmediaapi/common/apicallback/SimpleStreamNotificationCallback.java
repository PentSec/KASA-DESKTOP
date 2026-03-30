package com.tplink.libmediaapi.common.apicallback;

import com.tplink.libtpcommonstream.stream.control.notification.DeviceLockedInfo;
import com.tplink.libtpcommonstream.stream.control.notification.MotorStatus;
import com.tplink.libtpcommonstream.stream.control.notification.StreamStatus;
import com.tplink.libtpcommonstream.stream.control.notification.WhiteLampInfo;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleStreamNotificationCallback implements StreamNotificationCallback {
    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveDeviceLockedInfo(String deviceIdMD5, DeviceLockedInfo deviceLockedInfo) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveLensMaskInfo(String deviceIdMD5, boolean lensMaskStatus) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveMotorStatus(String deviceIdMD5, MotorStatus status) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveStreamFinish(String deviceIdMD5, String reason) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveStreamStatus(String deviceIdMD5, StreamStatus status) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onReceiveWhiteLampInfo(String deviceIdMD5, WhiteLampInfo whiteLampInfo) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onStreamResolutionChange(String deviceIdMD5, String resolution) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void updatePatrolAction(String deviceIdMD5, boolean isPatrolling) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void updatePatrolPoint(String deviceIdMD5, int index) {
    }

    @Override // com.tplink.libmediaapi.common.apicallback.StreamNotificationCallback
    public void onStreamBitrateChange(String deviceIdMD5, int bitrate, int reason) {
    }
}
