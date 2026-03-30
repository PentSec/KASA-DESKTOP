package com.tplink.libmediaapi.device.apibean;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class MediaDevice {

    @c("P2P_Available")
    private boolean P2PAvailable;

    @c("app_server_url")
    protected String appServerUrl;

    @c("device_id")
    protected String deviceId;

    @c("device_local")
    private boolean deviceLocal;

    @c("mac")
    protected String deviceMac;

    @c("device_remote_online")
    private boolean deviceRemoteOnline;

    @c("force_main_stream")
    private boolean forceMainStream;

    @c("http_port")
    protected int httpPort;

    @c("iot_thing_url")
    protected String iotThingUrl;
    private boolean isParentHubDeviceOnline;
    private boolean isSubDevice;

    @c("is_support_iot_cloud")
    protected boolean isSupportIoTCloud;

    @c("localIp")
    protected String localIp;

    @c("model")
    protected String model;
    private String parentDeviceId;

    @c("fw_ver")
    protected String softwareVer;

    @c("support_minor_stream")
    private boolean supportMinorStream;

    @c("user_role_type_device")
    private boolean userRoleTypeDevice;

    @c("user_share_password")
    protected String userSharePassword;

    @c("user_share_username")
    protected String userShareUsername;
    private boolean isSupportRelayK8S = true;
    private boolean isRelayPreConnectionEnable = false;

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceIdMd5() {
        return v70.c.c(this.deviceId);
    }

    public String getDeviceMac() {
        return this.deviceMac;
    }

    public int getHttpPort() {
        return this.httpPort;
    }

    public String getIotThingUrl() {
        return this.iotThingUrl;
    }

    public String getLocalIp() {
        return this.localIp;
    }

    public String getModel() {
        return this.model;
    }

    public String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public String getUserSharePassword() {
        return this.userSharePassword;
    }

    public String getUserShareUsername() {
        return this.userShareUsername;
    }

    public boolean isDeviceLocal() {
        return this.deviceLocal;
    }

    public boolean isDeviceRemoteOnline() {
        return this.deviceRemoteOnline;
    }

    public boolean isForceMainStream() {
        return this.forceMainStream;
    }

    public boolean isP2PAvailable() {
        return this.P2PAvailable;
    }

    public boolean isParentHubDeviceOnline() {
        return this.isParentHubDeviceOnline;
    }

    public boolean isRelayPreConnectionEnable() {
        return this.isRelayPreConnectionEnable;
    }

    public boolean isSubDevice() {
        return this.isSubDevice;
    }

    public boolean isSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public boolean isSupportMinorStream() {
        return this.supportMinorStream;
    }

    public boolean isSupportRelayK8S() {
        return this.isSupportRelayK8S;
    }

    public boolean isUserRoleTypeDevice() {
        return this.userRoleTypeDevice;
    }

    public void setAppServerUrl(String appServerUrl) {
        this.appServerUrl = appServerUrl;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setDeviceLocal(boolean deviceLocal) {
        this.deviceLocal = deviceLocal;
    }

    public void setDeviceMac(String deviceMac) {
        this.deviceMac = deviceMac;
    }

    public void setDeviceRemoteOnline(boolean deviceRemoteOnline) {
        this.deviceRemoteOnline = deviceRemoteOnline;
    }

    public void setForceMainStream(boolean forceMainStream) {
        this.forceMainStream = forceMainStream;
    }

    public void setHttpPort(int httpPort) {
        this.httpPort = httpPort;
    }

    public void setIotThingUrl(String iotThingUrl) {
        this.iotThingUrl = iotThingUrl;
    }

    public void setLocalIp(String localIp) {
        this.localIp = localIp;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setP2PAvailable(boolean p2PAvailable) {
        this.P2PAvailable = p2PAvailable;
    }

    public void setParentDeviceId(String parentDeviceId) {
        this.parentDeviceId = parentDeviceId;
    }

    public void setParentHubDeviceOnline(boolean parentHubDeviceOnline) {
        this.isParentHubDeviceOnline = parentHubDeviceOnline;
    }

    public void setRelayPreConnectionEnable(boolean relayPreConnectionEnable) {
        this.isRelayPreConnectionEnable = relayPreConnectionEnable;
    }

    public void setSoftwareVer(String softwareVer) {
        this.softwareVer = softwareVer;
    }

    public void setSubDevice(boolean subDevice) {
        this.isSubDevice = subDevice;
    }

    public void setSupportIoTCloud(boolean supportIoTCloud) {
        this.isSupportIoTCloud = supportIoTCloud;
    }

    public void setSupportMinorStream(boolean supportMinorStream) {
        this.supportMinorStream = supportMinorStream;
    }

    public void setSupportRelayK8S(boolean supportRelayK8S) {
        this.isSupportRelayK8S = supportRelayK8S;
    }

    public void setUserRoleTypeDevice(boolean userRoleTypeDevice) {
        this.userRoleTypeDevice = userRoleTypeDevice;
    }

    public void setUserSharePassword(String userSharePassword) {
        this.userSharePassword = userSharePassword;
    }

    public void setUserShareUsername(String userShareUsername) {
        this.userShareUsername = userShareUsername;
    }
}
