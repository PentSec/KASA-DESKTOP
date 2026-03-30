package com.tplink.libtpnetwork.robotnetwork.bean;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingDetail;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingSetting;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotStatusType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapDoneState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.HeadToPoseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RemoteMovingState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import com.tplink.libutility.Base64TypeAdapter;
import g90.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RobotBaseDeviceInfo implements Serializable {
    protected String avatar;
    private int batteryPercentage;
    private Set<RobotErrorStatus> checkedErrorStatusSet;
    private int cleanArea;
    private int cleanStatus;
    private int cleanTime;

    @c("device_id")
    protected String deviceId;
    private List<RobotErrorStatus> errorStatusList;

    @c("fw_id")
    protected String fwId;

    @c("fw_ver")
    protected String fwVer;

    @c("has_set_location_info")
    protected boolean hasSetLocationInfo;

    @c("hw_id")
    protected String hwId;

    @c("hw_ver")
    protected String hwVer;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    protected String f70741ip;
    protected String lang;
    protected Integer latitude;

    @b(Base64TypeAdapter.class)
    protected String location;
    protected Integer longitude;
    private transient RobotState mAtBaseState;
    private transient RobotState mBuildMapDoneState;
    private transient RobotState mBuildMapPauseState;
    private transient RobotState mBuildMapState;
    private transient RobotState mCleanState;
    private transient RobotState mCollectDustState;
    private transient RobotState mCurRobotState;
    private transient RobotState mGotoChargeState;
    private transient RobotState mHeadToPoseState;
    private transient RobotState mPauseState;
    private transient RobotState mRemoteMovingState;
    private transient RobotState mStandbyState;
    private int mVacStatusShadowCache;
    protected String mac;
    protected String model;
    private boolean mopEquipped;

    @b(Base64TypeAdapter.class)
    protected String nickname;

    @c("oem_id")
    protected String oemId;
    protected String region;
    protected RobotComponent robotComponent;
    protected int rssi;

    @c("signal_level")
    protected int signalLevel;
    protected String specs;

    @b(Base64TypeAdapter.class)
    protected String ssid;

    @c("time_diff")
    protected int timeDiff;
    protected String type;
    private int vacStatus;
    private boolean workStatus;

    public RobotBaseDeviceInfo() {
        this.batteryPercentage = -1;
    }

    private List<RobotErrorStatus> getActualErrorStatusList() {
        ArrayList arrayList = new ArrayList();
        List<RobotErrorStatus> list = this.errorStatusList;
        if (list != null && !list.isEmpty()) {
            for (RobotErrorStatus robotErrorStatus : this.errorStatusList) {
                if (robotErrorStatus.getErrorCode() > 0) {
                    arrayList.add(robotErrorStatus);
                }
            }
        }
        return arrayList;
    }

    private void initRobotStates() {
        this.mStandbyState = new StandbyState(this);
        this.mCleanState = new CleanState(this);
        this.mGotoChargeState = new GotoChargeState(this);
        this.mCollectDustState = new CollectDustState(this);
        this.mAtBaseState = new AtBaseState(this);
        this.mPauseState = new PauseState(this);
        this.mBuildMapState = new BuildMapState(this);
        this.mBuildMapDoneState = new BuildMapDoneState(this);
        this.mBuildMapPauseState = new BuildMapPauseState(this);
        this.mHeadToPoseState = new HeadToPoseState(this);
        this.mRemoteMovingState = new RemoteMovingState(this);
        this.mCurRobotState = this.mStandbyState;
    }

    public void addCheckedErrorStatus(List<RobotErrorStatus> list) {
        if (this.checkedErrorStatusSet == null) {
            this.checkedErrorStatusSet = new HashSet();
        }
        if (list != null) {
            this.checkedErrorStatusSet.addAll(getActualErrorStatusList());
        }
    }

    public RobotState getAtBaseState() {
        if (this.mAtBaseState == null) {
            initRobotStates();
        }
        return this.mAtBaseState;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getBatteryPercentage() {
        return this.batteryPercentage;
    }

    public RobotState getBuildMapDoneState() {
        if (this.mBuildMapDoneState == null) {
            initRobotStates();
        }
        return this.mBuildMapDoneState;
    }

    public RobotState getBuildMapPauseState() {
        if (this.mBuildMapPauseState == null) {
            initRobotStates();
        }
        return this.mBuildMapPauseState;
    }

    public RobotState getBuildMapState() {
        if (this.mBuildMapState == null) {
            initRobotStates();
        }
        return this.mBuildMapState;
    }

    public int getCleanArea() {
        return this.cleanArea;
    }

    public RobotState getCleanState() {
        if (this.mCleanState == null) {
            initRobotStates();
        }
        return this.mCleanState;
    }

    public int getCleanStatus() {
        return this.cleanStatus;
    }

    public int getCleanTime() {
        return this.cleanTime;
    }

    public RobotState getCollectDustState() {
        if (this.mCollectDustState == null) {
            initRobotStates();
        }
        return this.mCollectDustState;
    }

    public RobotState getCurRobotState() {
        if (this.mCurRobotState == null) {
            initRobotStates();
        }
        RobotStatusType robotStatusTypeFromValue = RobotStatusType.INSTANCE.fromValue(Integer.valueOf(this.vacStatus));
        if (robotStatusTypeFromValue != null) {
            RobotState robotStateI = a.i(robotStatusTypeFromValue, this);
            if ((robotStateI instanceof GotoChargeState) && (this.mCurRobotState instanceof BuildMapState)) {
                robotStateI = this.mBuildMapDoneState;
            }
            if (robotStateI != null && this.mCurRobotState != robotStateI) {
                setCurRobotState(robotStateI);
            }
        }
        return this.mCurRobotState;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public List<RobotErrorStatus> getErrorStatusList() {
        return this.errorStatusList;
    }

    public String getFwId() {
        return this.fwId;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public RobotState getGotoChargeState() {
        if (this.mGotoChargeState == null) {
            initRobotStates();
        }
        return this.mGotoChargeState;
    }

    public RobotState getHeadToPoseState() {
        if (this.mHeadToPoseState == null) {
            initRobotStates();
        }
        return this.mHeadToPoseState;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getIp() {
        return this.f70741ip;
    }

    public String getLang() {
        return this.lang;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public String getLocation() {
        return this.location;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getMac() {
        return this.mac;
    }

    public String getModel() {
        return this.model;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOemId() {
        return this.oemId;
    }

    public RobotState getPauseState() {
        if (this.mPauseState == null) {
            initRobotStates();
        }
        return this.mPauseState;
    }

    public String getRegion() {
        return this.region;
    }

    public RobotState getRemoteMovingState() {
        if (this.mRemoteMovingState == null) {
            initRobotStates();
        }
        return this.mRemoteMovingState;
    }

    public RobotComponent getRobotComponent() {
        return this.robotComponent;
    }

    public int getRssi() {
        return this.rssi;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public String getSpecs() {
        return this.specs;
    }

    public String getSsid() {
        return this.ssid;
    }

    public RobotState getStandbyState() {
        if (this.mStandbyState == null) {
            initRobotStates();
        }
        return this.mStandbyState;
    }

    public int getTimeDiff() {
        return this.timeDiff;
    }

    public String getType() {
        return this.type;
    }

    public int getVacStatus() {
        return this.vacStatus;
    }

    public boolean isMopEquipped() {
        return this.mopEquipped;
    }

    public boolean isWorkStatus() {
        return this.workStatus;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBatteryPercentage(int i11) {
        int i12 = this.batteryPercentage;
        if (i11 < 0 && i12 > 0) {
            i11 = i12;
        }
        this.batteryPercentage = i11;
    }

    public void setCleanArea(int i11) {
        this.cleanArea = i11;
    }

    public void setCleanStatus(int i11) {
        this.cleanStatus = i11;
    }

    public void setCleanTime(int i11) {
        this.cleanTime = i11;
    }

    public void setCurRobotState(@NonNull RobotState robotState) {
        this.vacStatus = a.j(robotState).getValue();
        if (this.mCurRobotState == null) {
            initRobotStates();
        }
        this.mCurRobotState = robotState;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setErrorStatusList(List<RobotErrorStatus> list) {
        this.errorStatusList = list;
    }

    public void setFwId(String str) {
        this.fwId = str;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setIp(String str) {
        this.f70741ip = str;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setMopEquipped(boolean z11) {
        this.mopEquipped = z11;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setRobotComponent(RobotComponent robotComponent) {
        this.robotComponent = robotComponent;
    }

    public void setRssi(int i11) {
        this.rssi = i11;
    }

    public void setSignalLevel(int i11) {
        this.signalLevel = i11;
    }

    public void setSpecs(String str) {
        this.specs = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setTimeDiff(int i11) {
        this.timeDiff = i11;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVacStatus(int i11) {
        RobotState robotStateI;
        this.vacStatus = i11;
        if (this.mCurRobotState == null) {
            initRobotStates();
        }
        RobotStatusType robotStatusTypeFromValue = RobotStatusType.INSTANCE.fromValue(Integer.valueOf(i11));
        if (robotStatusTypeFromValue == null || (robotStateI = a.i(robotStatusTypeFromValue, this)) == null || robotStateI == this.mCurRobotState) {
            return;
        }
        setCurRobotState(robotStateI);
    }

    public void setWorkStatus(boolean z11) {
        this.workStatus = z11;
    }

    public boolean showRedPoint() {
        List<RobotErrorStatus> actualErrorStatusList = getActualErrorStatusList();
        if (actualErrorStatusList.isEmpty()) {
            return false;
        }
        Set<RobotErrorStatus> set = this.checkedErrorStatusSet;
        if (set == null || set.isEmpty()) {
            return true;
        }
        Iterator<RobotErrorStatus> it = actualErrorStatusList.iterator();
        while (it.hasNext()) {
            if (!this.checkedErrorStatusSet.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public void updateDeviceRunningInfo(RobotBaseDeviceInfo robotBaseDeviceInfo, boolean z11) {
        if (robotBaseDeviceInfo != null) {
            this.fwVer = robotBaseDeviceInfo.getFwVer();
            this.nickname = robotBaseDeviceInfo.getNickname();
            this.location = robotBaseDeviceInfo.getLocation();
            this.avatar = robotBaseDeviceInfo.getAvatar();
            this.f70741ip = robotBaseDeviceInfo.getIp();
            this.longitude = robotBaseDeviceInfo.getLongitude();
            Integer latitude = robotBaseDeviceInfo.getLatitude();
            this.latitude = latitude;
            Integer num = this.longitude;
            this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
            this.lang = robotBaseDeviceInfo.getLang();
            if (z11) {
                return;
            }
            this.signalLevel = robotBaseDeviceInfo.getSignalLevel();
            this.rssi = robotBaseDeviceInfo.getRssi();
        }
    }

    public void updateDeviceShadow(Map<String, Object> map) {
        if (map != null) {
            if (map.containsKey("batteryRemainingPercent")) {
                Object obj = map.get("batteryRemainingPercent");
                this.batteryPercentage = obj instanceof Number ? ((Number) obj).intValue() : -1;
            }
            if (map.containsKey("vacStatus")) {
                Object obj2 = map.get("vacStatus");
                if (obj2 instanceof Number) {
                    setVacStatus(((Number) obj2).intValue());
                }
            }
            boolean z11 = false;
            if (map.containsKey("cleanStatus")) {
                Object obj3 = map.get("cleanStatus");
                this.cleanStatus = obj3 instanceof Number ? ((Number) obj3).intValue() : 0;
            }
            if (map.containsKey("cleanTime")) {
                Object obj4 = map.get("cleanTime");
                this.cleanTime = obj4 instanceof Number ? ((Number) obj4).intValue() : 0;
            }
            if (map.containsKey("cleanArea")) {
                Object obj5 = map.get("cleanArea");
                this.cleanArea = obj5 instanceof Number ? ((Number) obj5).intValue() : 0;
            }
            List<RobotErrorStatus> listE = a.e(map);
            if (listE != null) {
                this.errorStatusList = listE;
            }
            if (map.containsKey("isWorking")) {
                Object obj6 = map.get("isWorking");
                this.workStatus = (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
            }
            if (map.containsKey("isMop")) {
                Object obj7 = map.get("isMop");
                if ((obj7 instanceof Boolean) && ((Boolean) obj7).booleanValue()) {
                    z11 = true;
                }
                this.mopEquipped = z11;
            }
        }
    }

    public void updateThingRealTimeInfo(ThingRealTimeInfo thingRealTimeInfo) {
        this.rssi = thingRealTimeInfo.getRssi().intValue();
        this.signalLevel = thingRealTimeInfo.getSignalLevel();
    }

    public RobotBaseDeviceInfo(ThingDetail thingDetail, ThingSetting thingSetting, ThingShadowResult thingShadowResult, ThingModel thingModel) {
        this.batteryPercentage = -1;
        this.deviceId = thingShadowResult.getThingName();
        this.type = thingDetail.getDeviceType();
        this.model = thingDetail.getModel();
        this.ssid = thingDetail.getSsid();
        this.mac = thingDetail.getMac();
        this.hwVer = thingDetail.getHwVer();
        this.hwId = thingDetail.getHwId();
        this.fwVer = thingDetail.getFwVer();
        this.fwId = thingDetail.getFwId();
        this.oemId = thingDetail.getOemId();
        this.f70741ip = thingDetail.getIp();
        this.nickname = thingSetting.getNickname();
        this.avatar = thingSetting.getAvatarUrl();
        this.longitude = thingSetting.getLongitude();
        Integer latitude = thingSetting.getLatitude();
        this.latitude = latitude;
        Integer num = this.longitude;
        this.hasSetLocationInfo = num != null && latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
        this.timeDiff = thingSetting.getTimeDiff().intValue();
        this.region = thingSetting.getRegion();
        this.lang = thingSetting.getLang();
        this.specs = thingSetting.getSpecs();
        if (thingModel != null) {
            ThingProperty thingProperty = thingModel.getThingProperty("batteryRemainingPercent");
            if (thingProperty != null) {
                Object reportedValue = thingShadowResult.getReportedValue(thingProperty);
                this.batteryPercentage = reportedValue instanceof Number ? ((Number) reportedValue).intValue() : -1;
            }
            ThingProperty thingProperty2 = thingModel.getThingProperty("vacStatus");
            if (thingProperty2 != null) {
                Object reportedValue2 = thingShadowResult.getReportedValue(thingProperty2);
                if (reportedValue2 instanceof Number) {
                    setVacStatus(((Number) reportedValue2).intValue());
                }
            }
            ThingProperty thingProperty3 = thingModel.getThingProperty("cleanStatus");
            if (thingProperty3 != null) {
                Object reportedValue3 = thingShadowResult.getReportedValue(thingProperty3);
                this.cleanStatus = reportedValue3 instanceof Number ? ((Number) reportedValue3).intValue() : 0;
            }
            ThingProperty thingProperty4 = thingModel.getThingProperty("cleanTime");
            if (thingProperty4 != null) {
                Object reportedValue4 = thingShadowResult.getReportedValue(thingProperty4);
                this.cleanTime = reportedValue4 instanceof Number ? ((Number) reportedValue4).intValue() : 0;
            }
            ThingProperty thingProperty5 = thingModel.getThingProperty("cleanArea");
            if (thingProperty5 != null) {
                Object reportedValue5 = thingShadowResult.getReportedValue(thingProperty5);
                this.cleanArea = reportedValue5 instanceof Number ? ((Number) reportedValue5).intValue() : 0;
            }
            List<RobotErrorStatus> listC = a.c(thingShadowResult, thingModel);
            if (listC != null) {
                this.errorStatusList = listC;
            }
            ThingProperty thingProperty6 = thingModel.getThingProperty("isWorking");
            if (thingProperty6 != null) {
                Object reportedValue6 = thingShadowResult.getReportedValue(thingProperty6);
                this.workStatus = (reportedValue6 instanceof Boolean) && ((Boolean) reportedValue6).booleanValue();
            }
            ThingProperty thingProperty7 = thingModel.getThingProperty("isMop");
            if (thingProperty7 != null) {
                Object reportedValue7 = thingShadowResult.getReportedValue(thingProperty7);
                this.mopEquipped = (reportedValue7 instanceof Boolean) && ((Boolean) reportedValue7).booleanValue();
            }
        }
        initRobotStates();
    }
}
