package com.tplink.libtpcommonstream.stream.control.notification;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleStreamNotificationCallback implements StreamNotificationCallback {
    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveDeviceLockedInfo(String deviceIdMD5, DeviceLockedInfo deviceLockedInfo) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveLensMaskInfo(String deviceIdMD5, boolean lensMaskStatus) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveMotorStatus(String deviceIdMD5, MotorStatus status) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveStreamFinish(String deviceIdMD5, String reason) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveStreamStatus(String deviceIdMD5, StreamStatus status) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onReceiveWhiteLampInfo(String deviceIdMD5, WhiteLampInfo whiteLampInfo) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onStreamResolutionChange(String deviceIdMD5, String resolution) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void updatePatrolAction(String deviceIdMD5, boolean isPatrolling) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void updatePatrolPoint(String deviceIdMD5, int index) {
    }

    @Override // com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback
    public void onStreamBitrateChange(String deviceIdMD5, int bitrate, int reason) {
    }
}
