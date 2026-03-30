package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.db.android.model.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bs\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 ¡\u00012\u00020\u0001:\u0002¡\u0001Bç\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010&\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010,\u001a\u0004\u0018\u00010*¢\u0006\u0002\u0010-J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0011\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010mJ\u0012\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dHÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\"HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010(HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010*HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u009e\u0002\u0010\u0099\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010*HÆ\u0001¢\u0006\u0003\u0010\u009a\u0001J\u0015\u0010\u009b\u0001\u001a\u00020\u001b2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u009d\u0001\u001a\u00030\u009e\u0001HÖ\u0001J\u000b\u0010\u009f\u0001\u001a\u00030 \u0001HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010,\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00103\"\u0004\bO\u00105R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010p\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001c\u0010+\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u00103\"\u0004\bv\u00105R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SettingComposite;", "", "hardDiskLoop", "Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;", "hardDiskInfo", "Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", Location.TIMEZONE, "Lcom/tplink/libtapocameranetwork/model/Timezone;", "accountInfo", "Lcom/tplink/libtapocameranetwork/model/AccountInfo;", "ledStatus", "Lcom/tplink/libtapocameranetwork/model/LedStatus;", "imageFlip", "Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "rebootInfo", "Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "cameraInfo", "Lcom/tplink/libtapocameranetwork/model/CameraInfo;", "videoQuality", "Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "videoCapability", "Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "needPayServiceList", "Lcom/tplink/libtapocameranetwork/model/ServiceList;", "batWhiteLampConfig", "Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;", "patrolStatus", "", "patrolInfo", "", "Lcom/tplink/libtapocameranetwork/model/MarkPointInfo;", "patrolAction", "Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "infLampTypeCapability", "Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "infLampTypeBean", "Lcom/tplink/libtapocameranetwork/model/InfLampTypeBean;", "dnSwitchCapability", "Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "dnSwitchModeConfig", "Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "antiTheftEnable", "Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "ringStatus", "hubRingStatus", "(Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;Lcom/tplink/libtapocameranetwork/model/Timezone;Lcom/tplink/libtapocameranetwork/model/AccountInfo;Lcom/tplink/libtapocameranetwork/model/LedStatus;Lcom/tplink/libtapocameranetwork/model/ImageFlip;Lcom/tplink/libtapocameranetwork/model/RebootInfo;Lcom/tplink/libtapocameranetwork/model/CameraInfo;Lcom/tplink/libtapocameranetwork/model/VideoQuality;Lcom/tplink/libtapocameranetwork/model/VideoCapability;Lcom/tplink/libtapocameranetwork/model/ServiceList;Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;Ljava/lang/Boolean;Ljava/util/List;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;Lcom/tplink/libtapocameranetwork/model/InfLampTypeBean;Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/CommonStatus;)V", "getAccountInfo", "()Lcom/tplink/libtapocameranetwork/model/AccountInfo;", "setAccountInfo", "(Lcom/tplink/libtapocameranetwork/model/AccountInfo;)V", "getAntiTheftEnable", "()Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "setAntiTheftEnable", "(Lcom/tplink/libtapocameranetwork/model/CommonStatus;)V", "getBatWhiteLampConfig", "()Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;", "setBatWhiteLampConfig", "(Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;)V", "getCameraInfo", "()Lcom/tplink/libtapocameranetwork/model/CameraInfo;", "setCameraInfo", "(Lcom/tplink/libtapocameranetwork/model/CameraInfo;)V", "getDnSwitchCapability", "()Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "setDnSwitchCapability", "(Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;)V", "getDnSwitchModeConfig", "()Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "setDnSwitchModeConfig", "(Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;)V", "getHardDiskInfo", "()Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;", "setHardDiskInfo", "(Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;)V", "getHardDiskLoop", "()Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;", "setHardDiskLoop", "(Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;)V", "getHubRingStatus", "setHubRingStatus", "getImageFlip", "()Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "setImageFlip", "(Lcom/tplink/libtapocameranetwork/model/ImageFlip;)V", "getInfLampTypeBean", "()Lcom/tplink/libtapocameranetwork/model/InfLampTypeBean;", "setInfLampTypeBean", "(Lcom/tplink/libtapocameranetwork/model/InfLampTypeBean;)V", "getInfLampTypeCapability", "()Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "setInfLampTypeCapability", "(Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;)V", "getLedStatus", "()Lcom/tplink/libtapocameranetwork/model/LedStatus;", "setLedStatus", "(Lcom/tplink/libtapocameranetwork/model/LedStatus;)V", "getNeedPayServiceList", "()Lcom/tplink/libtapocameranetwork/model/ServiceList;", "setNeedPayServiceList", "(Lcom/tplink/libtapocameranetwork/model/ServiceList;)V", "getPatrolAction", "()Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "setPatrolAction", "(Lcom/tplink/libtapocameranetwork/model/PatrolAction;)V", "getPatrolInfo", "()Ljava/util/List;", "setPatrolInfo", "(Ljava/util/List;)V", "getPatrolStatus", "()Ljava/lang/Boolean;", "setPatrolStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getRebootInfo", "()Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "setRebootInfo", "(Lcom/tplink/libtapocameranetwork/model/RebootInfo;)V", "getRingStatus", "setRingStatus", "getTimezone", "()Lcom/tplink/libtapocameranetwork/model/Timezone;", "setTimezone", "(Lcom/tplink/libtapocameranetwork/model/Timezone;)V", "getVideoCapability", "()Lcom/tplink/libtapocameranetwork/model/VideoCapability;", "setVideoCapability", "(Lcom/tplink/libtapocameranetwork/model/VideoCapability;)V", "getVideoQuality", "()Lcom/tplink/libtapocameranetwork/model/VideoQuality;", "setVideoQuality", "(Lcom/tplink/libtapocameranetwork/model/VideoQuality;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/tplink/libtapocameranetwork/model/HardDiskLoop;Lcom/tplink/libtapocameranetwork/model/HardDiskInfo;Lcom/tplink/libtapocameranetwork/model/Timezone;Lcom/tplink/libtapocameranetwork/model/AccountInfo;Lcom/tplink/libtapocameranetwork/model/LedStatus;Lcom/tplink/libtapocameranetwork/model/ImageFlip;Lcom/tplink/libtapocameranetwork/model/RebootInfo;Lcom/tplink/libtapocameranetwork/model/CameraInfo;Lcom/tplink/libtapocameranetwork/model/VideoQuality;Lcom/tplink/libtapocameranetwork/model/VideoCapability;Lcom/tplink/libtapocameranetwork/model/ServiceList;Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;Ljava/lang/Boolean;Ljava/util/List;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;Lcom/tplink/libtapocameranetwork/model/InfLampTypeBean;Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/CommonStatus;)Lcom/tplink/libtapocameranetwork/model/SettingComposite;", "equals", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SettingComposite {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AccountInfo accountInfo;
    private CommonStatus antiTheftEnable;
    private BatCamWhiteLampConfig batWhiteLampConfig;
    private CameraInfo cameraInfo;
    private DnSwitchCapability dnSwitchCapability;
    private DnSwitchModeConfig dnSwitchModeConfig;
    private HardDiskInfo hardDiskInfo;
    private HardDiskLoop hardDiskLoop;
    private CommonStatus hubRingStatus;
    private ImageFlip imageFlip;
    private InfLampTypeBean infLampTypeBean;
    private InfLampTypeCapability infLampTypeCapability;
    private LedStatus ledStatus;
    private ServiceList needPayServiceList;
    private PatrolAction patrolAction;
    private List<MarkPointInfo> patrolInfo;
    private Boolean patrolStatus;
    private RebootInfo rebootInfo;
    private CommonStatus ringStatus;
    private Timezone timezone;
    private VideoCapability videoCapability;
    private VideoQuality videoQuality;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SettingComposite$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/SettingComposite;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<SettingComposite> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public SettingComposite fromMultipleResponse(MultipleResponse response) {
            String str;
            String str2;
            String str3;
            String str4;
            j.h(response, "response");
            SettingComposite settingComposite = new SettingComposite(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            Iterator<Response<Wrappers>> it = response.getResponses().iterator();
            while (it.hasNext()) {
                Response<Wrappers> next = it.next();
                Wrappers result = next.getResult();
                String method = next.getMethod();
                if (j.c(method, Method.GET_CIRCULAR_RECORDING_CONFIG.getValue())) {
                    settingComposite.setHardDiskLoop((HardDiskLoop) Model.typeCast(result, Module.HARD_DISK_MANAGE, Section.HARD_DISK_LOOP));
                } else {
                    HardDiskInfo hardDiskInfo = null;
                    if (j.c(method, Method.GET_SD_CARD_STATUS.getValue())) {
                        List list = (List) Model.typeCast(result, Module.HARD_DISK_MANAGE, Section.HARD_DISK_INFO);
                        if (list != null) {
                            List list2 = list;
                            ArrayList arrayList = new ArrayList(s.s(list2, 10));
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add((HardDiskInfo) CollectionsKt___CollectionsKt.K(((Map) it2.next()).values()));
                            }
                            hardDiskInfo = (HardDiskInfo) CollectionsKt___CollectionsKt.L(arrayList);
                        }
                        settingComposite.setHardDiskInfo(hardDiskInfo);
                    } else if (j.c(method, Method.GET_TIMEZONE.getValue())) {
                        settingComposite.setTimezone((Timezone) Model.typeCast(result, Module.SYSTEM, Section.BASIC));
                    } else if (j.c(method, Method.GET_LED_STATUS.getValue())) {
                        settingComposite.setLedStatus((LedStatus) Model.typeCast(result, Module.LED, Section.CONFIG));
                    } else if (j.c(method, Method.GET_ROTATION_STATUS.getValue())) {
                        settingComposite.setImageFlip((ImageFlip) Model.typeCastJson(result, Module.IMAGE, Section.SWITCH, ImageFlip.class));
                    } else if (j.c(method, Method.GET_REBOOT.getValue())) {
                        settingComposite.setRebootInfo((RebootInfo) Model.typeCast(result, Module.TIMING_REBOOT, Section.REBOOT));
                    } else if (j.c(method, Method.GET_DEVICE_INFO.getValue())) {
                        settingComposite.setCameraInfo(new CameraInfo(result));
                    } else if (j.c(method, Method.GET_VIDEO_QUALITIES.getValue())) {
                        settingComposite.setVideoQuality((VideoQuality) Model.typeCastJson(result, Module.VIDEO, Section.VIDEO_MAIN, VideoQuality.class));
                    } else if (j.c(method, Method.GET_VIDEO_CAPABILITY.getValue())) {
                        settingComposite.setVideoCapability((VideoCapability) Model.typeCast(result, Module.VIDEO_CAPABILITY, Section.VIDEO_MAIN));
                    } else if (j.c(method, Method.GET_TAPO_CARE_SERVICE_LIST.getValue())) {
                        settingComposite.setNeedPayServiceList((ServiceList) Model.typeCast(result, Module.TAPO_CARE, Section.SERVICE_LIST));
                    } else if (j.c(method, Method.GET_WHITE_LAMP_CONFIG.getValue())) {
                        settingComposite.setBatWhiteLampConfig((BatCamWhiteLampConfig) Model.typeCastJson(result, Module.IMAGE, Section.SWITCH, BatCamWhiteLampConfig.class));
                    } else {
                        int i11 = 0;
                        if (j.c(method, Method.GET_PATROL_INFO.getValue())) {
                            AllPatrolInfo allPatrolInfo = (AllPatrolInfo) Model.typeCastFromWrappers(result, AllPatrolInfo.class);
                            if (allPatrolInfo != null) {
                                List<String> index = allPatrolInfo.getIndex();
                                List<String> id2 = allPatrolInfo.getId();
                                List<String> enabled = allPatrolInfo.getEnabled();
                                List<String> name = allPatrolInfo.getName();
                                List<String> wait_time = allPatrolInfo.getWait_time();
                                ArrayList arrayList2 = new ArrayList();
                                int size = index != null ? index.size() : 0;
                                while (i11 < size) {
                                    j.e(index);
                                    String str5 = index.get(i11);
                                    if (id2 == null || (str = id2.get(i11)) == null) {
                                        str = "";
                                    }
                                    if (enabled == null || (str2 = enabled.get(i11)) == null) {
                                        str2 = "";
                                    }
                                    if (name == null || (str3 = name.get(i11)) == null) {
                                        str3 = "";
                                    }
                                    if (wait_time == null || (str4 = wait_time.get(i11)) == null) {
                                        str4 = "";
                                    }
                                    arrayList2.add(new MarkPointInfo(str5, str, str2, str3, str4));
                                    i11++;
                                    it = it;
                                }
                                settingComposite.setPatrolInfo(arrayList2);
                            }
                        } else {
                            Iterator<Response<Wrappers>> it3 = it;
                            if (j.c(method, Method.GET_PATROL_STATUS.getValue())) {
                                if ((!result.getWrapperList().isEmpty()) && result.getWrapperList().get(0).getData() != null) {
                                    settingComposite.setPatrolStatus(Boolean.valueOf(StringsKt__StringsKt.F(String.valueOf(result.getWrapperList().get(0).getData()), Switch.ON.getValue(), false, 2, null)));
                                }
                            } else if (j.c(method, Method.GET_PATROL_ACTION.getValue())) {
                                settingComposite.setPatrolAction((PatrolAction) Model.typeCastFromWrappers(result, PatrolAction.class));
                            } else if (j.c(method, Method.GET_INF_LAMP_TYPE.getValue())) {
                                settingComposite.setInfLampTypeBean((InfLampTypeBean) Model.typeCastFromWrappers(result, InfLampTypeBean.class));
                            } else if (j.c(method, Method.GET_INF_LAMP_CAPABILITY.getValue())) {
                                settingComposite.setInfLampTypeCapability((InfLampTypeCapability) Model.typeCast(result, Module.IMAGE_CAPABILITY, Section.INFRARED_LAMP));
                            } else if (j.c(method, Method.GET_DN_SWITCH_MODE_CAPABILITY.getValue())) {
                                settingComposite.setDnSwitchCapability((DnSwitchCapability) Model.typeCast(result, Module.IMAGE_CAPABILITY, Section.DN_SWITCH_MODE));
                            } else if (j.c(method, Method.GET_DN_SWITCH_MODE_CONFIG.getValue())) {
                                settingComposite.setDnSwitchModeConfig((DnSwitchModeConfig) Model.typeCast(result, Module.IMAGE, Section.DN_SWITCH_MODE));
                            } else if (j.c(method, Method.GET_ANTI_THEFT_ENABLE.getValue())) {
                                settingComposite.setAntiTheftEnable((CommonStatus) Model.typeCast(result, Module.ANTI_THEFT, Section.CONFIG));
                            } else if (j.c(method, Method.GET_RING_STATUS.getValue())) {
                                settingComposite.setRingStatus((CommonStatus) Model.typeCastFromWrappers(result, CommonStatus.class));
                            } else if (j.c(method, Method.GET_HUB_RING_STATUS.getValue())) {
                                settingComposite.setHubRingStatus((CommonStatus) Model.typeCastFromWrappers(result, CommonStatus.class));
                            }
                            it = it3;
                        }
                    }
                }
            }
            return settingComposite;
        }
    }

    public SettingComposite(HardDiskLoop hardDiskLoop, HardDiskInfo hardDiskInfo, Timezone timezone, AccountInfo accountInfo, LedStatus ledStatus, ImageFlip imageFlip, RebootInfo rebootInfo, CameraInfo cameraInfo, VideoQuality videoQuality, VideoCapability videoCapability, ServiceList serviceList, BatCamWhiteLampConfig batCamWhiteLampConfig, Boolean bool, List<MarkPointInfo> list, PatrolAction patrolAction, InfLampTypeCapability infLampTypeCapability, InfLampTypeBean infLampTypeBean, DnSwitchCapability dnSwitchCapability, DnSwitchModeConfig dnSwitchModeConfig, CommonStatus commonStatus, CommonStatus commonStatus2, CommonStatus commonStatus3) {
        this.hardDiskLoop = hardDiskLoop;
        this.hardDiskInfo = hardDiskInfo;
        this.timezone = timezone;
        this.accountInfo = accountInfo;
        this.ledStatus = ledStatus;
        this.imageFlip = imageFlip;
        this.rebootInfo = rebootInfo;
        this.cameraInfo = cameraInfo;
        this.videoQuality = videoQuality;
        this.videoCapability = videoCapability;
        this.needPayServiceList = serviceList;
        this.batWhiteLampConfig = batCamWhiteLampConfig;
        this.patrolStatus = bool;
        this.patrolInfo = list;
        this.patrolAction = patrolAction;
        this.infLampTypeCapability = infLampTypeCapability;
        this.infLampTypeBean = infLampTypeBean;
        this.dnSwitchCapability = dnSwitchCapability;
        this.dnSwitchModeConfig = dnSwitchModeConfig;
        this.antiTheftEnable = commonStatus;
        this.ringStatus = commonStatus2;
        this.hubRingStatus = commonStatus3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HardDiskLoop getHardDiskLoop() {
        return this.hardDiskLoop;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final VideoCapability getVideoCapability() {
        return this.videoCapability;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ServiceList getNeedPayServiceList() {
        return this.needPayServiceList;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BatCamWhiteLampConfig getBatWhiteLampConfig() {
        return this.batWhiteLampConfig;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    public final List<MarkPointInfo> component14() {
        return this.patrolInfo;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InfLampTypeCapability getInfLampTypeCapability() {
        return this.infLampTypeCapability;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final InfLampTypeBean getInfLampTypeBean() {
        return this.infLampTypeBean;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final DnSwitchCapability getDnSwitchCapability() {
        return this.dnSwitchCapability;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final DnSwitchModeConfig getDnSwitchModeConfig() {
        return this.dnSwitchModeConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HardDiskInfo getHardDiskInfo() {
        return this.hardDiskInfo;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final CommonStatus getAntiTheftEnable() {
        return this.antiTheftEnable;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final CommonStatus getRingStatus() {
        return this.ringStatus;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final CommonStatus getHubRingStatus() {
        return this.hubRingStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Timezone getTimezone() {
        return this.timezone;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LedStatus getLedStatus() {
        return this.ledStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ImageFlip getImageFlip() {
        return this.imageFlip;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RebootInfo getRebootInfo() {
        return this.rebootInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CameraInfo getCameraInfo() {
        return this.cameraInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final VideoQuality getVideoQuality() {
        return this.videoQuality;
    }

    public final SettingComposite copy(HardDiskLoop hardDiskLoop, HardDiskInfo hardDiskInfo, Timezone timezone, AccountInfo accountInfo, LedStatus ledStatus, ImageFlip imageFlip, RebootInfo rebootInfo, CameraInfo cameraInfo, VideoQuality videoQuality, VideoCapability videoCapability, ServiceList needPayServiceList, BatCamWhiteLampConfig batWhiteLampConfig, Boolean patrolStatus, List<MarkPointInfo> patrolInfo, PatrolAction patrolAction, InfLampTypeCapability infLampTypeCapability, InfLampTypeBean infLampTypeBean, DnSwitchCapability dnSwitchCapability, DnSwitchModeConfig dnSwitchModeConfig, CommonStatus antiTheftEnable, CommonStatus ringStatus, CommonStatus hubRingStatus) {
        return new SettingComposite(hardDiskLoop, hardDiskInfo, timezone, accountInfo, ledStatus, imageFlip, rebootInfo, cameraInfo, videoQuality, videoCapability, needPayServiceList, batWhiteLampConfig, patrolStatus, patrolInfo, patrolAction, infLampTypeCapability, infLampTypeBean, dnSwitchCapability, dnSwitchModeConfig, antiTheftEnable, ringStatus, hubRingStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingComposite)) {
            return false;
        }
        SettingComposite settingComposite = (SettingComposite) other;
        return j.c(this.hardDiskLoop, settingComposite.hardDiskLoop) && j.c(this.hardDiskInfo, settingComposite.hardDiskInfo) && j.c(this.timezone, settingComposite.timezone) && j.c(this.accountInfo, settingComposite.accountInfo) && j.c(this.ledStatus, settingComposite.ledStatus) && j.c(this.imageFlip, settingComposite.imageFlip) && j.c(this.rebootInfo, settingComposite.rebootInfo) && j.c(this.cameraInfo, settingComposite.cameraInfo) && j.c(this.videoQuality, settingComposite.videoQuality) && j.c(this.videoCapability, settingComposite.videoCapability) && j.c(this.needPayServiceList, settingComposite.needPayServiceList) && j.c(this.batWhiteLampConfig, settingComposite.batWhiteLampConfig) && j.c(this.patrolStatus, settingComposite.patrolStatus) && j.c(this.patrolInfo, settingComposite.patrolInfo) && j.c(this.patrolAction, settingComposite.patrolAction) && j.c(this.infLampTypeCapability, settingComposite.infLampTypeCapability) && j.c(this.infLampTypeBean, settingComposite.infLampTypeBean) && j.c(this.dnSwitchCapability, settingComposite.dnSwitchCapability) && j.c(this.dnSwitchModeConfig, settingComposite.dnSwitchModeConfig) && j.c(this.antiTheftEnable, settingComposite.antiTheftEnable) && j.c(this.ringStatus, settingComposite.ringStatus) && j.c(this.hubRingStatus, settingComposite.hubRingStatus);
    }

    public final AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public final CommonStatus getAntiTheftEnable() {
        return this.antiTheftEnable;
    }

    public final BatCamWhiteLampConfig getBatWhiteLampConfig() {
        return this.batWhiteLampConfig;
    }

    public final CameraInfo getCameraInfo() {
        return this.cameraInfo;
    }

    public final DnSwitchCapability getDnSwitchCapability() {
        return this.dnSwitchCapability;
    }

    public final DnSwitchModeConfig getDnSwitchModeConfig() {
        return this.dnSwitchModeConfig;
    }

    public final HardDiskInfo getHardDiskInfo() {
        return this.hardDiskInfo;
    }

    public final HardDiskLoop getHardDiskLoop() {
        return this.hardDiskLoop;
    }

    public final CommonStatus getHubRingStatus() {
        return this.hubRingStatus;
    }

    public final ImageFlip getImageFlip() {
        return this.imageFlip;
    }

    public final InfLampTypeBean getInfLampTypeBean() {
        return this.infLampTypeBean;
    }

    public final InfLampTypeCapability getInfLampTypeCapability() {
        return this.infLampTypeCapability;
    }

    public final LedStatus getLedStatus() {
        return this.ledStatus;
    }

    public final ServiceList getNeedPayServiceList() {
        return this.needPayServiceList;
    }

    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    public final List<MarkPointInfo> getPatrolInfo() {
        return this.patrolInfo;
    }

    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    public final RebootInfo getRebootInfo() {
        return this.rebootInfo;
    }

    public final CommonStatus getRingStatus() {
        return this.ringStatus;
    }

    public final Timezone getTimezone() {
        return this.timezone;
    }

    public final VideoCapability getVideoCapability() {
        return this.videoCapability;
    }

    public final VideoQuality getVideoQuality() {
        return this.videoQuality;
    }

    public int hashCode() {
        HardDiskLoop hardDiskLoop = this.hardDiskLoop;
        int iHashCode = (hardDiskLoop == null ? 0 : hardDiskLoop.hashCode()) * 31;
        HardDiskInfo hardDiskInfo = this.hardDiskInfo;
        int iHashCode2 = (iHashCode + (hardDiskInfo == null ? 0 : hardDiskInfo.hashCode())) * 31;
        Timezone timezone = this.timezone;
        int iHashCode3 = (iHashCode2 + (timezone == null ? 0 : timezone.hashCode())) * 31;
        AccountInfo accountInfo = this.accountInfo;
        int iHashCode4 = (iHashCode3 + (accountInfo == null ? 0 : accountInfo.hashCode())) * 31;
        LedStatus ledStatus = this.ledStatus;
        int iHashCode5 = (iHashCode4 + (ledStatus == null ? 0 : ledStatus.hashCode())) * 31;
        ImageFlip imageFlip = this.imageFlip;
        int iHashCode6 = (iHashCode5 + (imageFlip == null ? 0 : imageFlip.hashCode())) * 31;
        RebootInfo rebootInfo = this.rebootInfo;
        int iHashCode7 = (iHashCode6 + (rebootInfo == null ? 0 : rebootInfo.hashCode())) * 31;
        CameraInfo cameraInfo = this.cameraInfo;
        int iHashCode8 = (iHashCode7 + (cameraInfo == null ? 0 : cameraInfo.hashCode())) * 31;
        VideoQuality videoQuality = this.videoQuality;
        int iHashCode9 = (iHashCode8 + (videoQuality == null ? 0 : videoQuality.hashCode())) * 31;
        VideoCapability videoCapability = this.videoCapability;
        int iHashCode10 = (iHashCode9 + (videoCapability == null ? 0 : videoCapability.hashCode())) * 31;
        ServiceList serviceList = this.needPayServiceList;
        int iHashCode11 = (iHashCode10 + (serviceList == null ? 0 : serviceList.hashCode())) * 31;
        BatCamWhiteLampConfig batCamWhiteLampConfig = this.batWhiteLampConfig;
        int iHashCode12 = (iHashCode11 + (batCamWhiteLampConfig == null ? 0 : batCamWhiteLampConfig.hashCode())) * 31;
        Boolean bool = this.patrolStatus;
        int iHashCode13 = (iHashCode12 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<MarkPointInfo> list = this.patrolInfo;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        PatrolAction patrolAction = this.patrolAction;
        int iHashCode15 = (iHashCode14 + (patrolAction == null ? 0 : patrolAction.hashCode())) * 31;
        InfLampTypeCapability infLampTypeCapability = this.infLampTypeCapability;
        int iHashCode16 = (iHashCode15 + (infLampTypeCapability == null ? 0 : infLampTypeCapability.hashCode())) * 31;
        InfLampTypeBean infLampTypeBean = this.infLampTypeBean;
        int iHashCode17 = (iHashCode16 + (infLampTypeBean == null ? 0 : infLampTypeBean.hashCode())) * 31;
        DnSwitchCapability dnSwitchCapability = this.dnSwitchCapability;
        int iHashCode18 = (iHashCode17 + (dnSwitchCapability == null ? 0 : dnSwitchCapability.hashCode())) * 31;
        DnSwitchModeConfig dnSwitchModeConfig = this.dnSwitchModeConfig;
        int iHashCode19 = (iHashCode18 + (dnSwitchModeConfig == null ? 0 : dnSwitchModeConfig.hashCode())) * 31;
        CommonStatus commonStatus = this.antiTheftEnable;
        int iHashCode20 = (iHashCode19 + (commonStatus == null ? 0 : commonStatus.hashCode())) * 31;
        CommonStatus commonStatus2 = this.ringStatus;
        int iHashCode21 = (iHashCode20 + (commonStatus2 == null ? 0 : commonStatus2.hashCode())) * 31;
        CommonStatus commonStatus3 = this.hubRingStatus;
        return iHashCode21 + (commonStatus3 != null ? commonStatus3.hashCode() : 0);
    }

    public final void setAccountInfo(AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public final void setAntiTheftEnable(CommonStatus commonStatus) {
        this.antiTheftEnable = commonStatus;
    }

    public final void setBatWhiteLampConfig(BatCamWhiteLampConfig batCamWhiteLampConfig) {
        this.batWhiteLampConfig = batCamWhiteLampConfig;
    }

    public final void setCameraInfo(CameraInfo cameraInfo) {
        this.cameraInfo = cameraInfo;
    }

    public final void setDnSwitchCapability(DnSwitchCapability dnSwitchCapability) {
        this.dnSwitchCapability = dnSwitchCapability;
    }

    public final void setDnSwitchModeConfig(DnSwitchModeConfig dnSwitchModeConfig) {
        this.dnSwitchModeConfig = dnSwitchModeConfig;
    }

    public final void setHardDiskInfo(HardDiskInfo hardDiskInfo) {
        this.hardDiskInfo = hardDiskInfo;
    }

    public final void setHardDiskLoop(HardDiskLoop hardDiskLoop) {
        this.hardDiskLoop = hardDiskLoop;
    }

    public final void setHubRingStatus(CommonStatus commonStatus) {
        this.hubRingStatus = commonStatus;
    }

    public final void setImageFlip(ImageFlip imageFlip) {
        this.imageFlip = imageFlip;
    }

    public final void setInfLampTypeBean(InfLampTypeBean infLampTypeBean) {
        this.infLampTypeBean = infLampTypeBean;
    }

    public final void setInfLampTypeCapability(InfLampTypeCapability infLampTypeCapability) {
        this.infLampTypeCapability = infLampTypeCapability;
    }

    public final void setLedStatus(LedStatus ledStatus) {
        this.ledStatus = ledStatus;
    }

    public final void setNeedPayServiceList(ServiceList serviceList) {
        this.needPayServiceList = serviceList;
    }

    public final void setPatrolAction(PatrolAction patrolAction) {
        this.patrolAction = patrolAction;
    }

    public final void setPatrolInfo(List<MarkPointInfo> list) {
        this.patrolInfo = list;
    }

    public final void setPatrolStatus(Boolean bool) {
        this.patrolStatus = bool;
    }

    public final void setRebootInfo(RebootInfo rebootInfo) {
        this.rebootInfo = rebootInfo;
    }

    public final void setRingStatus(CommonStatus commonStatus) {
        this.ringStatus = commonStatus;
    }

    public final void setTimezone(Timezone timezone) {
        this.timezone = timezone;
    }

    public final void setVideoCapability(VideoCapability videoCapability) {
        this.videoCapability = videoCapability;
    }

    public final void setVideoQuality(VideoQuality videoQuality) {
        this.videoQuality = videoQuality;
    }

    public String toString() {
        return "SettingComposite(hardDiskLoop=" + this.hardDiskLoop + ", hardDiskInfo=" + this.hardDiskInfo + ", timezone=" + this.timezone + ", accountInfo=" + this.accountInfo + ", ledStatus=" + this.ledStatus + ", imageFlip=" + this.imageFlip + ", rebootInfo=" + this.rebootInfo + ", cameraInfo=" + this.cameraInfo + ", videoQuality=" + this.videoQuality + ", videoCapability=" + this.videoCapability + ", needPayServiceList=" + this.needPayServiceList + ", batWhiteLampConfig=" + this.batWhiteLampConfig + ", patrolStatus=" + this.patrolStatus + ", patrolInfo=" + this.patrolInfo + ", patrolAction=" + this.patrolAction + ", infLampTypeCapability=" + this.infLampTypeCapability + ", infLampTypeBean=" + this.infLampTypeBean + ", dnSwitchCapability=" + this.dnSwitchCapability + ", dnSwitchModeConfig=" + this.dnSwitchModeConfig + ", antiTheftEnable=" + this.antiTheftEnable + ", ringStatus=" + this.ringStatus + ", hubRingStatus=" + this.hubRingStatus + ')';
    }
}
