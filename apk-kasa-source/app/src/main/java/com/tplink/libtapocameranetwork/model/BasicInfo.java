package com.tplink.libtapocameranetwork.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\bl\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010.J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0012HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010l\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010ZJ\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010r\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\u0010\u0010u\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010z\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010{\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010}\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010~\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00100J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003JÈ\u0003\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0003\u0010\u0086\u0001J\u0015\u0010\u0087\u0001\u001a\u00020\u00122\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0015HÖ\u0001J\n\u0010\u008a\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010,\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u001a\u0010&\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u001a\u0010$\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b9\u00100R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u00103R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00103R\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bA\u00100R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u00103R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00103R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u00103R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bF\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bG\u00100R\u001a\u0010)\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00108\u001a\u0004\bH\u00107R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00103R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00103R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u00103R\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bL\u00100R\u001a\u0010-\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\bM\u00100R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u00103R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u00103R\u0015\u0010\"\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00108\u001a\u0004\bP\u00107R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u00103R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u00103R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00103R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u00103R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u00103R\u0015\u0010*\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u00101\u001a\u0004\bV\u00100R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00103R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00103R\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010[\u001a\u0004\bY\u0010ZR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u00103R\u0015\u0010!\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u00108\u001a\u0004\b]\u00107¨\u0006\u008b\u0001"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "", "type", "", "model", AppMeasurementSdk.ConditionalUserProperty.NAME, "info", "hardwareVer", "softwareVer", Device.DEVICE_ALIAS, "avatar", "feature", "barcode", "mac", "deviceId", Device.OEM_ID, "hardwareDesc", "ffs", "", "oenName", "lockStatus", "", "lockMessage", "longitude", "Ljava/lang/Integer;", "latitude", "hasSetLocationInfo", "needSyncSha1Password", "parentDeviceId", "parentLinkType", "systemTime", "", "ledStatus", "updating", IoTSubDevice.STATUS_ONLINE, "power", "batteryPercent", "batteryCharging", "batteryOverheated", "powerSaveMode", "powerSaveStatus", "lowBattery", "rssi", "status", "antiTheftStatus", "noRtspConstrain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAntiTheftStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAvatar", "()Ljava/lang/String;", "getBarcode", "getBatteryCharging", "getBatteryOverheated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBatteryPercent", AbstractRangeExtender.getDeviceAlias, "getDeviceId", "getFeature", "getFfs", "()Z", "getHardwareDesc", "getHardwareVer", "getHasSetLocationInfo", "getInfo", "getLatitude", "getLedStatus", "getLockMessage", "getLockStatus", "getLongitude", "getLowBattery", "getMac", "getModel", "getName", "getNeedSyncSha1Password", "getNoRtspConstrain", "getOemId", "getOenName", "getOnline", "getParentDeviceId", "getParentLinkType", "getPower", AbstractCamera.getPowerSaveMode, "getPowerSaveStatus", "getRssi", "getSoftwareVer", "getStatus", "getSystemTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getType", "getUpdating", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "equals", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BasicInfo {

    @z3.c("anti_theft_status")
    private final Integer antiTheftStatus;

    @z3.c("avatar")
    private final String avatar;
    private final String barcode;

    @z3.c("battery_charging")
    private final String batteryCharging;

    @z3.c("battery_overheated")
    private final Boolean batteryOverheated;

    @z3.c("battery_percent")
    private final Integer batteryPercent;

    @z3.c("device_alias")
    private final String deviceAlias;

    @z3.c("dev_id")
    private final String deviceId;

    @z3.c("features")
    private final String feature;

    @z3.c("ffs")
    private final boolean ffs;

    @z3.c("hw_desc")
    private final String hardwareDesc;

    @z3.c("hw_version")
    private final String hardwareVer;

    @z3.c("has_set_location_info")
    private final Integer hasSetLocationInfo;

    @z3.c("device_info")
    private final String info;
    private final Integer latitude;

    @z3.c("led_status")
    private final String ledStatus;

    @z3.c("lock_message")
    private final String lockMessage;

    @z3.c("lock_status")
    private final Integer lockStatus;
    private final Integer longitude;

    @z3.c(EnumTRVState.TRV_LOW_BATTERY)
    private final Boolean lowBattery;
    private final String mac;

    @z3.c("device_model")
    private final String model;

    @z3.c("device_name")
    private final String name;

    @z3.c("need_sync_sha1_password")
    private final Integer needSyncSha1Password;

    @z3.c("no_rtsp_constrain")
    private final Integer noRtspConstrain;

    @z3.c("oem_id")
    private final String oemId;

    @z3.c("oem_name")
    private final String oenName;
    private final Boolean online;

    @z3.c("parent_device_id")
    private final String parentDeviceId;

    @z3.c("parent_link_type")
    private final String parentLinkType;
    private final String power;

    @z3.c("power_save_mode")
    private final String powerSaveMode;

    @z3.c("power_save_status")
    private final String powerSaveStatus;
    private final Integer rssi;

    @z3.c("sw_version")
    private final String softwareVer;
    private final String status;

    @z3.c("system_time")
    private final Long systemTime;

    @z3.c("device_type")
    private final String type;
    private final Boolean updating;

    public BasicInfo(String type, String model, String name, String info, String hardwareVer, String softwareVer, String deviceAlias, String str, String feature, String barcode, String mac, String deviceId, String oemId, String hardwareDesc, boolean z11, String str2, Integer num, String str3, Integer num2, Integer num3, Integer num4, Integer num5, String str4, String str5, Long l11, String str6, Boolean bool, Boolean bool2, String str7, Integer num6, String str8, Boolean bool3, String str9, String str10, Boolean bool4, Integer num7, String str11, Integer num8, Integer num9) {
        j.h(type, "type");
        j.h(model, "model");
        j.h(name, "name");
        j.h(info, "info");
        j.h(hardwareVer, "hardwareVer");
        j.h(softwareVer, "softwareVer");
        j.h(deviceAlias, "deviceAlias");
        j.h(feature, "feature");
        j.h(barcode, "barcode");
        j.h(mac, "mac");
        j.h(deviceId, "deviceId");
        j.h(oemId, "oemId");
        j.h(hardwareDesc, "hardwareDesc");
        this.type = type;
        this.model = model;
        this.name = name;
        this.info = info;
        this.hardwareVer = hardwareVer;
        this.softwareVer = softwareVer;
        this.deviceAlias = deviceAlias;
        this.avatar = str;
        this.feature = feature;
        this.barcode = barcode;
        this.mac = mac;
        this.deviceId = deviceId;
        this.oemId = oemId;
        this.hardwareDesc = hardwareDesc;
        this.ffs = z11;
        this.oenName = str2;
        this.lockStatus = num;
        this.lockMessage = str3;
        this.longitude = num2;
        this.latitude = num3;
        this.hasSetLocationInfo = num4;
        this.needSyncSha1Password = num5;
        this.parentDeviceId = str4;
        this.parentLinkType = str5;
        this.systemTime = l11;
        this.ledStatus = str6;
        this.updating = bool;
        this.online = bool2;
        this.power = str7;
        this.batteryPercent = num6;
        this.batteryCharging = str8;
        this.batteryOverheated = bool3;
        this.powerSaveMode = str9;
        this.powerSaveStatus = str10;
        this.lowBattery = bool4;
        this.rssi = num7;
        this.status = str11;
        this.antiTheftStatus = num8;
        this.noRtspConstrain = num9;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBarcode() {
        return this.barcode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOemId() {
        return this.oemId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHardwareDesc() {
        return this.hardwareDesc;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getFfs() {
        return this.ffs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOenName() {
        return this.oenName;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getLockStatus() {
        return this.lockStatus;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getLockMessage() {
        return this.lockMessage;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Integer getHasSetLocationInfo() {
        return this.hasSetLocationInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getNeedSyncSha1Password() {
        return this.needSyncSha1Password;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getParentDeviceId() {
        return this.parentDeviceId;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getParentLinkType() {
        return this.parentLinkType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Long getSystemTime() {
        return this.systemTime;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getLedStatus() {
        return this.ledStatus;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getUpdating() {
        return this.updating;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getOnline() {
        return this.online;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getPower() {
        return this.power;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getPowerSaveMode() {
        return this.powerSaveMode;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getPowerSaveStatus() {
        return this.powerSaveStatus;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Integer getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final Integer getAntiTheftStatus() {
        return this.antiTheftStatus;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Integer getNoRtspConstrain() {
        return this.noRtspConstrain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceAlias() {
        return this.deviceAlias;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFeature() {
        return this.feature;
    }

    public final BasicInfo copy(String type, String model, String name, String info, String hardwareVer, String softwareVer, String deviceAlias, String avatar, String feature, String barcode, String mac, String deviceId, String oemId, String hardwareDesc, boolean ffs, String oenName, Integer lockStatus, String lockMessage, Integer longitude, Integer latitude, Integer hasSetLocationInfo, Integer needSyncSha1Password, String parentDeviceId, String parentLinkType, Long systemTime, String ledStatus, Boolean updating, Boolean online, String power, Integer batteryPercent, String batteryCharging, Boolean batteryOverheated, String powerSaveMode, String powerSaveStatus, Boolean lowBattery, Integer rssi, String status, Integer antiTheftStatus, Integer noRtspConstrain) {
        j.h(type, "type");
        j.h(model, "model");
        j.h(name, "name");
        j.h(info, "info");
        j.h(hardwareVer, "hardwareVer");
        j.h(softwareVer, "softwareVer");
        j.h(deviceAlias, "deviceAlias");
        j.h(feature, "feature");
        j.h(barcode, "barcode");
        j.h(mac, "mac");
        j.h(deviceId, "deviceId");
        j.h(oemId, "oemId");
        j.h(hardwareDesc, "hardwareDesc");
        return new BasicInfo(type, model, name, info, hardwareVer, softwareVer, deviceAlias, avatar, feature, barcode, mac, deviceId, oemId, hardwareDesc, ffs, oenName, lockStatus, lockMessage, longitude, latitude, hasSetLocationInfo, needSyncSha1Password, parentDeviceId, parentLinkType, systemTime, ledStatus, updating, online, power, batteryPercent, batteryCharging, batteryOverheated, powerSaveMode, powerSaveStatus, lowBattery, rssi, status, antiTheftStatus, noRtspConstrain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicInfo)) {
            return false;
        }
        BasicInfo basicInfo = (BasicInfo) other;
        return j.c(this.type, basicInfo.type) && j.c(this.model, basicInfo.model) && j.c(this.name, basicInfo.name) && j.c(this.info, basicInfo.info) && j.c(this.hardwareVer, basicInfo.hardwareVer) && j.c(this.softwareVer, basicInfo.softwareVer) && j.c(this.deviceAlias, basicInfo.deviceAlias) && j.c(this.avatar, basicInfo.avatar) && j.c(this.feature, basicInfo.feature) && j.c(this.barcode, basicInfo.barcode) && j.c(this.mac, basicInfo.mac) && j.c(this.deviceId, basicInfo.deviceId) && j.c(this.oemId, basicInfo.oemId) && j.c(this.hardwareDesc, basicInfo.hardwareDesc) && this.ffs == basicInfo.ffs && j.c(this.oenName, basicInfo.oenName) && j.c(this.lockStatus, basicInfo.lockStatus) && j.c(this.lockMessage, basicInfo.lockMessage) && j.c(this.longitude, basicInfo.longitude) && j.c(this.latitude, basicInfo.latitude) && j.c(this.hasSetLocationInfo, basicInfo.hasSetLocationInfo) && j.c(this.needSyncSha1Password, basicInfo.needSyncSha1Password) && j.c(this.parentDeviceId, basicInfo.parentDeviceId) && j.c(this.parentLinkType, basicInfo.parentLinkType) && j.c(this.systemTime, basicInfo.systemTime) && j.c(this.ledStatus, basicInfo.ledStatus) && j.c(this.updating, basicInfo.updating) && j.c(this.online, basicInfo.online) && j.c(this.power, basicInfo.power) && j.c(this.batteryPercent, basicInfo.batteryPercent) && j.c(this.batteryCharging, basicInfo.batteryCharging) && j.c(this.batteryOverheated, basicInfo.batteryOverheated) && j.c(this.powerSaveMode, basicInfo.powerSaveMode) && j.c(this.powerSaveStatus, basicInfo.powerSaveStatus) && j.c(this.lowBattery, basicInfo.lowBattery) && j.c(this.rssi, basicInfo.rssi) && j.c(this.status, basicInfo.status) && j.c(this.antiTheftStatus, basicInfo.antiTheftStatus) && j.c(this.noRtspConstrain, basicInfo.noRtspConstrain);
    }

    public final Integer getAntiTheftStatus() {
        return this.antiTheftStatus;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBarcode() {
        return this.barcode;
    }

    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    public final Boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    public final String getDeviceAlias() {
        return this.deviceAlias;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getFeature() {
        return this.feature;
    }

    public final boolean getFfs() {
        return this.ffs;
    }

    public final String getHardwareDesc() {
        return this.hardwareDesc;
    }

    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    public final Integer getHasSetLocationInfo() {
        return this.hasSetLocationInfo;
    }

    public final String getInfo() {
        return this.info;
    }

    public final Integer getLatitude() {
        return this.latitude;
    }

    public final String getLedStatus() {
        return this.ledStatus;
    }

    public final String getLockMessage() {
        return this.lockMessage;
    }

    public final Integer getLockStatus() {
        return this.lockStatus;
    }

    public final Integer getLongitude() {
        return this.longitude;
    }

    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNeedSyncSha1Password() {
        return this.needSyncSha1Password;
    }

    public final Integer getNoRtspConstrain() {
        return this.noRtspConstrain;
    }

    public final String getOemId() {
        return this.oemId;
    }

    public final String getOenName() {
        return this.oenName;
    }

    public final Boolean getOnline() {
        return this.online;
    }

    public final String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public final String getParentLinkType() {
        return this.parentLinkType;
    }

    public final String getPower() {
        return this.power;
    }

    public final String getPowerSaveMode() {
        return this.powerSaveMode;
    }

    public final String getPowerSaveStatus() {
        return this.powerSaveStatus;
    }

    public final Integer getRssi() {
        return this.rssi;
    }

    public final String getSoftwareVer() {
        return this.softwareVer;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Long getSystemTime() {
        return this.systemTime;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean getUpdating() {
        return this.updating;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v122 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v28, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((((((this.type.hashCode() * 31) + this.model.hashCode()) * 31) + this.name.hashCode()) * 31) + this.info.hashCode()) * 31) + this.hardwareVer.hashCode()) * 31) + this.softwareVer.hashCode()) * 31) + this.deviceAlias.hashCode()) * 31;
        String str = this.avatar;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.feature.hashCode()) * 31) + this.barcode.hashCode()) * 31) + this.mac.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.oemId.hashCode()) * 31) + this.hardwareDesc.hashCode()) * 31;
        boolean z11 = this.ffs;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode2 + r12) * 31;
        String str2 = this.oenName;
        int iHashCode3 = (i11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.lockStatus;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.lockMessage;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.longitude;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.latitude;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.hasSetLocationInfo;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.needSyncSha1Password;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str4 = this.parentDeviceId;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.parentLinkType;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l11 = this.systemTime;
        int iHashCode12 = (iHashCode11 + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str6 = this.ledStatus;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.updating;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.online;
        int iHashCode15 = (iHashCode14 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.power;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num6 = this.batteryPercent;
        int iHashCode17 = (iHashCode16 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str8 = this.batteryCharging;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool3 = this.batteryOverheated;
        int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str9 = this.powerSaveMode;
        int iHashCode20 = (iHashCode19 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.powerSaveStatus;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool4 = this.lowBattery;
        int iHashCode22 = (iHashCode21 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num7 = this.rssi;
        int iHashCode23 = (iHashCode22 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str11 = this.status;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num8 = this.antiTheftStatus;
        int iHashCode25 = (iHashCode24 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.noRtspConstrain;
        return iHashCode25 + (num9 != null ? num9.hashCode() : 0);
    }

    public String toString() {
        return "BasicInfo(type=" + this.type + ", model=" + this.model + ", name=" + this.name + ", info=" + this.info + ", hardwareVer=" + this.hardwareVer + ", softwareVer=" + this.softwareVer + ", deviceAlias=" + this.deviceAlias + ", avatar=" + this.avatar + ", feature=" + this.feature + ", barcode=" + this.barcode + ", mac=" + this.mac + ", deviceId=" + this.deviceId + ", oemId=" + this.oemId + ", hardwareDesc=" + this.hardwareDesc + ", ffs=" + this.ffs + ", oenName=" + this.oenName + ", lockStatus=" + this.lockStatus + ", lockMessage=" + this.lockMessage + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", hasSetLocationInfo=" + this.hasSetLocationInfo + ", needSyncSha1Password=" + this.needSyncSha1Password + ", parentDeviceId=" + this.parentDeviceId + ", parentLinkType=" + this.parentLinkType + ", systemTime=" + this.systemTime + ", ledStatus=" + this.ledStatus + ", updating=" + this.updating + ", online=" + this.online + ", power=" + this.power + ", batteryPercent=" + this.batteryPercent + ", batteryCharging=" + this.batteryCharging + ", batteryOverheated=" + this.batteryOverheated + ", powerSaveMode=" + this.powerSaveMode + ", powerSaveStatus=" + this.powerSaveStatus + ", lowBattery=" + this.lowBattery + ", rssi=" + this.rssi + ", status=" + this.status + ", antiTheftStatus=" + this.antiTheftStatus + ", noRtspConstrain=" + this.noRtspConstrain + ')';
    }
}
