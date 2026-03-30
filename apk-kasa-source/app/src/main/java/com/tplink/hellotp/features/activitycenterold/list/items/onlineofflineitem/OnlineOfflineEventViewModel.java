package com.tplink.hellotp.features.activitycenterold.list.items.onlineofflineitem;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import fa.b;

/* JADX INFO: loaded from: classes3.dex */
public class OnlineOfflineEventViewModel implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f11946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f11948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ReachabilityStatus f11949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11951g;

    public enum ReachabilityStatus {
        DEVICE_ONLINE,
        DEVICE_OFFLINE
    }

    public OnlineOfflineEventViewModel(String str, String str2, long j11) {
        this.f11945a = str;
        this.f11947c = str2;
        this.f11948d = j11;
    }

    public static ReachabilityStatus i(String str) {
        return EventConstants.Device.ONLINE.name().equalsIgnoreCase(str) ? ReachabilityStatus.DEVICE_ONLINE : ReachabilityStatus.DEVICE_OFFLINE;
    }

    public DeviceContext a() {
        return this.f11946b;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f11950f = z11;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: c */
    public boolean getIsSelected() {
        return this.f11950f;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: d */
    public boolean getIsSelectable() {
        return this.f11951g;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f11951g = z11;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: f */
    public String getEventId() {
        return this.f11947c;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: g */
    public String getId() {
        return this.f11945a;
    }

    @Override // fa.b
    /* JADX INFO: renamed from: getTimestamp */
    public long getViewModelTimeStamp() {
        return this.f11948d;
    }

    public ReachabilityStatus h() {
        return this.f11949e;
    }

    public void j(DeviceContext deviceContext) {
        this.f11946b = deviceContext;
    }

    public void k(ReachabilityStatus reachabilityStatus) {
        this.f11949e = reachabilityStatus;
    }
}
