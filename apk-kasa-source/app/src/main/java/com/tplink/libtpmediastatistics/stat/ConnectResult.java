package com.tplink.libtpmediastatistics.stat;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class ConnectResult {

    @c("draw_frame_time")
    private Long drawFrameTime;

    @c("get_data_time")
    private Long getDataTime;

    @c(ImagesContract.LOCAL)
    private List<CameraConnInfo> localConnInfoList;

    @c("p2p")
    private List<CameraConnInfo> p2pConnInfoList;

    @c("relay")
    private List<CameraConnInfo> relayConnInfoList;

    @c("start_time")
    private Long startTime;

    @c("stop_rsn")
    private String stopReason;

    @c("stop_time")
    private Long stopTime;

    @c("suc_time")
    private Long sucTime;

    @c("suc_type")
    private Integer sucType;

    @c("busi_type")
    private Integer type;

    @c("upnp")
    private List<CameraConnInfo> upnpConnInfoList;

    public static ConnectResult parser(BasicConnInfo info) {
        ConnectResult connectResult = new ConnectResult();
        connectResult.setType(info.getType());
        connectResult.setStartTime(info.getStartTime());
        connectResult.setStopTime(info.getStopTime());
        connectResult.setStopReason(info.getStopReason());
        connectResult.setSucType(info.getSucType());
        connectResult.setSucTime(info.getSucTime());
        connectResult.setGetDataTime(info.getGetDataTime());
        connectResult.setDrawFrameTime(info.getDrawFrameTime());
        return connectResult;
    }

    public Long getDrawFrameTime() {
        return this.drawFrameTime;
    }

    public Long getGetDataTime() {
        return this.getDataTime;
    }

    public List<CameraConnInfo> getLocalConnInfoList() {
        return this.localConnInfoList;
    }

    public List<CameraConnInfo> getP2pConnInfoList() {
        return this.p2pConnInfoList;
    }

    public List<CameraConnInfo> getRelayConnInfoList() {
        return this.relayConnInfoList;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public String getStopReason() {
        return this.stopReason;
    }

    public Long getStopTime() {
        return this.stopTime;
    }

    public Long getSucTime() {
        return this.sucTime;
    }

    public Integer getSucType() {
        return this.sucType;
    }

    public Integer getType() {
        return this.type;
    }

    public List<CameraConnInfo> getUpnpConnInfoList() {
        return this.upnpConnInfoList;
    }

    public void setDrawFrameTime(Long drawFrameTime) {
        this.drawFrameTime = drawFrameTime;
    }

    public void setGetDataTime(Long getDataTime) {
        this.getDataTime = getDataTime;
    }

    public void setLocalConnInfoList(List<CameraConnInfo> localConnInfoList) {
        this.localConnInfoList = localConnInfoList;
    }

    public void setP2pConnInfoList(List<CameraConnInfo> p2pConnInfoList) {
        this.p2pConnInfoList = p2pConnInfoList;
    }

    public void setRelayConnInfoList(List<CameraConnInfo> relayConnInfoList) {
        this.relayConnInfoList = relayConnInfoList;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public void setStopReason(String stopReason) {
        this.stopReason = stopReason;
    }

    public void setStopTime(Long stopTime) {
        this.stopTime = stopTime;
    }

    public void setSucTime(Long sucTime) {
        this.sucTime = sucTime;
    }

    public void setSucType(Integer sucType) {
        this.sucType = sucType;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setUpnpConnInfoList(List<CameraConnInfo> upnpConnInfoList) {
        this.upnpConnInfoList = upnpConnInfoList;
    }
}
