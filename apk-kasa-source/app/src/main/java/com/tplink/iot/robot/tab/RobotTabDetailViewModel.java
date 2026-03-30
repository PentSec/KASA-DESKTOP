package com.tplink.iot.robot.tab;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotSwitchCleanParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.AtBaseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapDoneState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapPauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CleanState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.CollectDustState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.GotoChargeState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.PauseState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.StandbyState;
import com.tplinkra.smartactions.AbstractSmartActions;
import io.netty.handler.codec.dns.DnsRecord;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\b\u0004\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001e*\u0002nr\u0018\u0000 ¨\u00012\u00020\u0001:\u0002©\u0001B\u0019\u0012\u0006\u0010-\u001a\u00020*\u0012\u0006\u00101\u001a\u00020.¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J)\u0010\n\u001a\u00020\t2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J#\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u00020\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0004H\u0002J\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eJ\u0012\u0010#\u001a\u00020\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100%2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u000107068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R!\u0010?\u001a\b\u0012\u0004\u0012\u00020\u0007068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u0018\u0010B\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010;R!\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\bG\u0010;R!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u00109\u001a\u0004\bJ\u0010;R!\u0010N\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u00109\u001a\u0004\bM\u0010;R!\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u00109\u001a\u0004\bP\u0010;R)\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u00109\u001a\u0004\bS\u0010;R!\u0010W\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u00109\u001a\u0004\bV\u0010;R!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u00109\u001a\u0004\bY\u0010;R!\u0010]\u001a\b\u0012\u0004\u0012\u00020\t068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u00109\u001a\u0004\b\\\u0010;R!\u0010`\u001a\b\u0012\u0004\u0012\u00020\t068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u00109\u001a\u0004\b_\u0010;R!\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000e068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u00109\u001a\u0004\bb\u0010;R\u001b\u0010g\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u00109\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bh\u00109\u001a\u0004\bi\u0010fR\u001b\u0010m\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u00109\u001a\u0004\bl\u0010fR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR!\u0010x\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bv\u00109\u001a\u0004\bw\u0010;R)\u0010|\u001a\u0010\u0012\f\u0012\n y*\u0004\u0018\u00010\u00070\u0007068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bz\u00109\u001a\u0004\b{\u0010;R)\u0010\u007f\u001a\u0010\u0012\f\u0012\n y*\u0004\u0018\u00010\u00070\u0007068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b}\u00109\u001a\u0004\b~\u0010;R$\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u0007068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u00109\u001a\u0005\b\u0081\u0001\u0010;R$\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u00109\u001a\u0005\b\u0084\u0001\u0010;R$\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0001\u00109\u001a\u0005\b\u0087\u0001\u0010;R$\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0089\u0001\u00109\u001a\u0005\b\u008a\u0001\u0010;R&\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u008c\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u00109\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R$\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u0007068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0091\u0001\u00109\u001a\u0005\b\u0092\u0001\u0010;R&\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u008c\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u00109\u001a\u0006\b\u0095\u0001\u0010\u008f\u0001R,\u0010\u0099\u0001\u001a\u0010\u0012\f\u0012\n y*\u0004\u0018\u00010\u00100\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0097\u0001\u00109\u001a\u0005\b\u0098\u0001\u0010;R&\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020\t0\u008c\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009a\u0001\u00109\u001a\u0006\b\u009b\u0001\u0010\u008f\u0001R,\u0010\u009f\u0001\u001a\u0010\u0012\f\u0012\n y*\u0004\u0018\u00010\t0\t068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009d\u0001\u00109\u001a\u0005\b\u009e\u0001\u0010;R,\u0010¢\u0001\u001a\u0010\u0012\f\u0012\n y*\u0004\u0018\u00010\u00100\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b \u0001\u00109\u001a\u0005\b¡\u0001\u0010;R$\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u0010068FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b£\u0001\u00109\u001a\u0005\b¤\u0001\u0010;¨\u0006ª\u0001"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotTabDetailViewModel;", "Lcom/tplink/iot/robot/detail/viewmodel/RobotDetailViewModel;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "cleanRecords", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "N9", "", "areaUnit", "", "R9", "(Ljava/util/List;Ljava/lang/Integer;)Ljava/lang/String;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "robotState", "Landroid/text/SpannableStringBuilder;", "K9", "", "supportMapManagement", "y9", "(Ljava/lang/Boolean;Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;)I", "isSupportDustCollection", "n9", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;Ljava/lang/Boolean;)Z", "isSupportDustCollectionL", "Landroid/graphics/drawable/Drawable;", "o9", "q9", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "mapInfoList", "h9", "Lpf0/j;", "T9", "l9", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "cleanMode", "W9", "cleanOn", "Lze0/q;", "aa", "", AbstractSmartActions.delay, "j9", "Landroid/app/Application;", "P6", "Landroid/app/Application;", "mApplication", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "Q6", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "tPRobotDeviceContext", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "R6", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tPIoTClientManager", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/ALRobotDevice;", "S6", "Lpf0/f;", "u9", "()Landroidx/lifecycle/LiveData;", "robotDeviceLiveData", "T6", "B9", "robotVacStatusLiveData", "U6", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanModeType;", "curCleanModeType", "V6", "S9", "isOnlyDeviceUser", "W6", "D9", "showLocateOnly", "X6", "t9", "onlineLiveData", "Y6", "s9", "offlineLiveData", "Z6", "getShowStopLiveData", "showStopLiveData", "a7", "O9", "todayRecordsLiveData", "b7", "G9", "showTodaySummaryEmptyLiveData", "c7", "H9", "showTodaySummaryLiveData", "d7", "Q9", "todayTotalTimeLiveData", "e7", "P9", "todayTotalAreaLiveData", "f7", "L9", "stateTextLiveData", "g7", "M9", "()Ljava/lang/String;", "stopGoChargeText", "h7", "v9", "robotDockText", "i7", "w9", "robotNotInBaseText", "com/tplink/iot/robot/tab/RobotTabDetailViewModel$b", "j7", "Lcom/tplink/iot/robot/tab/RobotTabDetailViewModel$b;", "dockClickListener", "com/tplink/iot/robot/tab/RobotTabDetailViewModel$c", "k7", "Lcom/tplink/iot/robot/tab/RobotTabDetailViewModel$c;", "stopGoChargeListener", "l7", "getShowRecallLiveData", "showRecallLiveData", "kotlin.jvm.PlatformType", "m7", "x9", "robotStateBgImage", "n7", "A9", "robotTabModelImageLiveData", "o7", "z9", "robotStateImageLiveData", "p7", "I9", "showTodaySummaryViewLiveData", "q7", "J9", "showWorkingDataLiveData", "r7", "E9", "showMainControllerLiveData", "Landroidx/lifecycle/MediatorLiveData;", "s7", "getHomeClickableLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "homeClickableLiveData", "t7", "i9", "backgroundLiveData", "u7", "p9", "homeImgLiveData", "v7", "getShowCollectDustAnimLiveData", "showCollectDustAnimLiveData", "w7", "r9", "homeTextLiveData", "x7", "m9", "enterDetailTextLiveData", "y7", "F9", "showMapOperationLiveData", "z7", "C9", "showDetailRedPointLiveData", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "A7", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotTabDetailViewModel extends RobotDetailViewModel {

    /* JADX INFO: renamed from: P6, reason: from kotlin metadata */
    private final Application mApplication;

    /* JADX INFO: renamed from: Q6, reason: from kotlin metadata */
    private final TPRobotDeviceContext tPRobotDeviceContext;

    /* JADX INFO: renamed from: R6, reason: from kotlin metadata */
    private final TPIoTClientManager tPIoTClientManager;

    /* JADX INFO: renamed from: S6, reason: from kotlin metadata */
    private final pf0.f robotDeviceLiveData;

    /* JADX INFO: renamed from: T6, reason: from kotlin metadata */
    private final pf0.f robotVacStatusLiveData;

    /* JADX INFO: renamed from: U6, reason: from kotlin metadata */
    private RobotCleanModeType curCleanModeType;

    /* JADX INFO: renamed from: V6, reason: from kotlin metadata */
    private final pf0.f isOnlyDeviceUser;

    /* JADX INFO: renamed from: W6, reason: from kotlin metadata */
    private final pf0.f showLocateOnly;

    /* JADX INFO: renamed from: X6, reason: from kotlin metadata */
    private final pf0.f onlineLiveData;

    /* JADX INFO: renamed from: Y6, reason: from kotlin metadata */
    private final pf0.f offlineLiveData;

    /* JADX INFO: renamed from: Z6, reason: from kotlin metadata */
    private final pf0.f showStopLiveData;

    /* JADX INFO: renamed from: a7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f todayRecordsLiveData;

    /* JADX INFO: renamed from: b7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showTodaySummaryEmptyLiveData;

    /* JADX INFO: renamed from: c7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showTodaySummaryLiveData;

    /* JADX INFO: renamed from: d7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f todayTotalTimeLiveData;

    /* JADX INFO: renamed from: e7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f todayTotalAreaLiveData;

    /* JADX INFO: renamed from: f7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f stateTextLiveData;

    /* JADX INFO: renamed from: g7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f stopGoChargeText;

    /* JADX INFO: renamed from: h7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotDockText;

    /* JADX INFO: renamed from: i7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotNotInBaseText;

    /* JADX INFO: renamed from: j7, reason: collision with root package name and from kotlin metadata */
    private final b dockClickListener;

    /* JADX INFO: renamed from: k7, reason: collision with root package name and from kotlin metadata */
    private final c stopGoChargeListener;

    /* JADX INFO: renamed from: l7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showRecallLiveData;

    /* JADX INFO: renamed from: m7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotStateBgImage;

    /* JADX INFO: renamed from: n7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotTabModelImageLiveData;

    /* JADX INFO: renamed from: o7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotStateImageLiveData;

    /* JADX INFO: renamed from: p7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showTodaySummaryViewLiveData;

    /* JADX INFO: renamed from: q7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showWorkingDataLiveData;

    /* JADX INFO: renamed from: r7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showMainControllerLiveData;

    /* JADX INFO: renamed from: s7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f homeClickableLiveData;

    /* JADX INFO: renamed from: t7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f backgroundLiveData;

    /* JADX INFO: renamed from: u7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f homeImgLiveData;

    /* JADX INFO: renamed from: v7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showCollectDustAnimLiveData;

    /* JADX INFO: renamed from: w7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f homeTextLiveData;

    /* JADX INFO: renamed from: x7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f enterDetailTextLiveData;

    /* JADX INFO: renamed from: y7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showMapOperationLiveData;

    /* JADX INFO: renamed from: z7, reason: collision with root package name and from kotlin metadata */
    private final pf0.f showDetailRedPointLiveData;

    /* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/tab/RobotTabDetailViewModel$b", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Lpf0/j;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ClickableSpan {
        b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            kotlin.jvm.internal.j.h(view, "view");
            RobotTabDetailViewModel.this.n6().C();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            kotlin.jvm.internal.j.h(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(ContextCompat.getColor(RobotTabDetailViewModel.this.mApplication.getApplicationContext(), R.color.quick_setup_text_under_line));
        }
    }

    /* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/tab/RobotTabDetailViewModel$c", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "Lpf0/j;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends ClickableSpan {
        c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            kotlin.jvm.internal.j.h(view, "view");
            RobotState value = RobotTabDetailViewModel.this.B5().getValue();
            if (value instanceof GotoChargeState) {
                RobotTabDetailViewModel.this.e8();
            } else if (value instanceof CollectDustState) {
                RobotTabDetailViewModel.this.X7();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            kotlin.jvm.internal.j.h(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(ContextCompat.getColor(RobotTabDetailViewModel.this.mApplication.getApplicationContext(), R.color.quick_setup_text_under_line));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotTabDetailViewModel(Application mApplication, TPRobotDeviceContext tPRobotDeviceContext) {
        super(mApplication, tPRobotDeviceContext);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(tPRobotDeviceContext, "tPRobotDeviceContext");
        this.mApplication = mApplication;
        this.tPRobotDeviceContext = tPRobotDeviceContext;
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…Manager::class.java\n    )");
        this.tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.robotDeviceLiveData = kotlin.b.b(new RobotTabDetailViewModel$robotDeviceLiveData$2(this));
        this.robotVacStatusLiveData = kotlin.b.b(new yf0.a<LiveData<Integer>>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotVacStatusLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LiveData<Integer> invoke() {
                return this.this$0.W3().L3();
            }
        });
        this.isOnlyDeviceUser = kotlin.b.b(new RobotTabDetailViewModel$isOnlyDeviceUser$2(this));
        this.showLocateOnly = kotlin.b.b(new RobotTabDetailViewModel$showLocateOnly$2(this));
        this.onlineLiveData = kotlin.b.b(new RobotTabDetailViewModel$onlineLiveData$2(this));
        this.offlineLiveData = kotlin.b.b(new RobotTabDetailViewModel$offlineLiveData$2(this));
        this.showStopLiveData = kotlin.b.b(new RobotTabDetailViewModel$showStopLiveData$2(this));
        this.todayRecordsLiveData = kotlin.b.b(new RobotTabDetailViewModel$todayRecordsLiveData$2(this));
        this.showTodaySummaryEmptyLiveData = kotlin.b.b(new RobotTabDetailViewModel$showTodaySummaryEmptyLiveData$2(this));
        this.showTodaySummaryLiveData = kotlin.b.b(new RobotTabDetailViewModel$showTodaySummaryLiveData$2(this));
        this.todayTotalTimeLiveData = kotlin.b.b(new RobotTabDetailViewModel$todayTotalTimeLiveData$2(this));
        this.todayTotalAreaLiveData = kotlin.b.b(new RobotTabDetailViewModel$todayTotalAreaLiveData$2(this));
        this.stateTextLiveData = kotlin.b.b(new RobotTabDetailViewModel$stateTextLiveData$2(this));
        this.stopGoChargeText = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$stopGoChargeText$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.mApplication.getString(R.string.common_stop);
            }
        });
        this.robotDockText = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotDockText$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.mApplication.getString(R.string.robot_dock);
            }
        });
        this.robotNotInBaseText = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotNotInBaseText$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return this.this$0.mApplication.getString(R.string.robot_not_in_base) + ' ' + this.this$0.mApplication.getString(R.string.robot_dock);
            }
        });
        this.dockClickListener = new b();
        this.stopGoChargeListener = new c();
        this.showRecallLiveData = kotlin.b.b(new RobotTabDetailViewModel$showRecallLiveData$2(this));
        this.robotStateBgImage = kotlin.b.b(new RobotTabDetailViewModel$robotStateBgImage$2(this));
        this.robotTabModelImageLiveData = kotlin.b.b(new RobotTabDetailViewModel$robotTabModelImageLiveData$2(this));
        this.robotStateImageLiveData = kotlin.b.b(new RobotTabDetailViewModel$robotStateImageLiveData$2(this));
        this.showTodaySummaryViewLiveData = kotlin.b.b(new RobotTabDetailViewModel$showTodaySummaryViewLiveData$2(this));
        this.showWorkingDataLiveData = kotlin.b.b(new RobotTabDetailViewModel$showWorkingDataLiveData$2(this));
        this.showMainControllerLiveData = kotlin.b.b(new RobotTabDetailViewModel$showMainControllerLiveData$2(this));
        this.homeClickableLiveData = kotlin.b.b(new RobotTabDetailViewModel$homeClickableLiveData$2(this));
        this.backgroundLiveData = kotlin.b.b(new RobotTabDetailViewModel$backgroundLiveData$2(this));
        this.homeImgLiveData = kotlin.b.b(new RobotTabDetailViewModel$homeImgLiveData$2(this));
        this.showCollectDustAnimLiveData = kotlin.b.b(new RobotTabDetailViewModel$showCollectDustAnimLiveData$2(this));
        this.homeTextLiveData = kotlin.b.b(new RobotTabDetailViewModel$homeTextLiveData$2(this));
        this.enterDetailTextLiveData = kotlin.b.b(new RobotTabDetailViewModel$enterDetailTextLiveData$2(this));
        this.showMapOperationLiveData = kotlin.b.b(new RobotTabDetailViewModel$showMapOperationLiveData$2(this));
        this.showDetailRedPointLiveData = kotlin.b.b(new RobotTabDetailViewModel$showDetailRedPointLiveData$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveData<Integer> B9() {
        return (LiveData) this.robotVacStatusLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpannableStringBuilder K9(RobotState robotState) {
        Object objM139constructorimpl;
        Object objM139constructorimpl2;
        Object objM139constructorimpl3;
        if (robotState instanceof CleanState) {
            if (!kotlin.jvm.internal.j.c(F6().getValue(), Boolean.TRUE)) {
                return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_cleaning));
            }
            RobotCleanModeType value = T3().getValue();
            if (kotlin.jvm.internal.j.c(value, RobotCleanModeType.StandardType.INSTANCE)) {
                return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_cleaning_everywhere));
            }
            if (kotlin.jvm.internal.j.c(value, RobotCleanModeType.PoseType.INSTANCE)) {
                return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_clean_mode_spot_cleaning));
            }
            if (kotlin.jvm.internal.j.c(value, RobotCleanModeType.RoomType.INSTANCE)) {
                return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_clean_mode_room_cleaning));
            }
            if (kotlin.jvm.internal.j.c(value, RobotCleanModeType.AreaType.INSTANCE)) {
                return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_clean_mode_area_cleaning));
            }
            if (value instanceof RobotCleanModeType.CustomType) {
                return new SpannableStringBuilder(((RobotCleanModeType.CustomType) value).getMCustomRuleId() == 0 ? this.mApplication.getString(R.string.robot_cleaning_everywhere) : this.mApplication.getString(R.string.robot_clean_mode_room_cleaning));
            }
            return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_cleaning_everywhere));
        }
        if (robotState instanceof PauseState) {
            return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_pausing));
        }
        if (robotState instanceof BuildMapState) {
            return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_in_mapping));
        }
        if (robotState instanceof BuildMapPauseState) {
            return new SpannableStringBuilder("");
        }
        if (robotState instanceof BuildMapDoneState) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String str = this.mApplication.getString(R.string.robot_initiated_map_tips_info) + ' ' + M9();
                String stopGoChargeText = M9();
                kotlin.jvm.internal.j.g(stopGoChargeText, "stopGoChargeText");
                int iV = StringsKt__StringsKt.V(str, stopGoChargeText, 0, false, 6, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(this.stopGoChargeListener, iV, str.length(), 33);
                objM139constructorimpl = Result.m139constructorimpl(spannableStringBuilder);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM139constructorimpl = Result.m139constructorimpl(pf0.g.a(th2));
            }
            SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) (Result.m145isFailureimpl(objM139constructorimpl) ? null : objM139constructorimpl);
            return spannableStringBuilder2 == null ? new SpannableStringBuilder("") : spannableStringBuilder2;
        }
        if (robotState instanceof GotoChargeState) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                String str2 = this.mApplication.getString(R.string.robot_goto_charge_tips_info) + ' ' + M9();
                String stopGoChargeText2 = M9();
                kotlin.jvm.internal.j.g(stopGoChargeText2, "stopGoChargeText");
                int iV2 = StringsKt__StringsKt.V(str2, stopGoChargeText2, 0, false, 6, null);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str2);
                spannableStringBuilder3.setSpan(this.stopGoChargeListener, iV2, str2.length(), 33);
                objM139constructorimpl2 = Result.m139constructorimpl(spannableStringBuilder3);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                objM139constructorimpl2 = Result.m139constructorimpl(pf0.g.a(th3));
            }
            SpannableStringBuilder spannableStringBuilder4 = (SpannableStringBuilder) (Result.m145isFailureimpl(objM139constructorimpl2) ? null : objM139constructorimpl2);
            return spannableStringBuilder4 == null ? new SpannableStringBuilder("") : spannableStringBuilder4;
        }
        if (robotState instanceof CollectDustState) {
            return new SpannableStringBuilder(this.mApplication.getString(R.string.robot_collecting_dust));
        }
        if (!(robotState instanceof StandbyState)) {
            return new SpannableStringBuilder("");
        }
        if (!kotlin.jvm.internal.j.c(l6().getValue(), Boolean.TRUE)) {
            return new SpannableStringBuilder("");
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(w9());
            String strW9 = w9();
            String robotDockText = v9();
            kotlin.jvm.internal.j.g(robotDockText, "robotDockText");
            spannableStringBuilder5.setSpan(this.dockClickListener, StringsKt__StringsKt.V(strW9, robotDockText, 0, false, 6, null), w9().length(), 33);
            objM139constructorimpl3 = Result.m139constructorimpl(spannableStringBuilder5);
        } catch (Throwable th4) {
            Result.Companion companion6 = Result.INSTANCE;
            objM139constructorimpl3 = Result.m139constructorimpl(pf0.g.a(th4));
        }
        SpannableStringBuilder spannableStringBuilder6 = (SpannableStringBuilder) (Result.m145isFailureimpl(objM139constructorimpl3) ? null : objM139constructorimpl3);
        return spannableStringBuilder6 == null ? new SpannableStringBuilder("") : spannableStringBuilder6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CleanRecord> N9(CleanRecords cleanRecords) {
        List<CleanRecord> recordList;
        if (cleanRecords == null || (recordList = cleanRecords.getRecordList()) == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : recordList) {
            if (com.tplink.libbaseui.base.utils.b0.e(new Timestamp(((CleanRecord) obj).getTimestamp() * 1000))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveData<List<CleanRecord>> O9() {
        return (LiveData) this.todayRecordsLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String R9(List<CleanRecord> cleanRecords, Integer areaUnit) {
        String string = this.mApplication.getString((areaUnit != null && areaUnit.intValue() == 1) ? R.string.unit_square_feet : R.string.unit_square_meter);
        kotlin.jvm.internal.j.g(string, "mApplication.getString(i…t_square_meter\n        })");
        List<CleanRecord> list = cleanRecords;
        if (list == null || list.isEmpty()) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format("<%d %s", Arrays.copyOf(new Object[]{1, string}, 2));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
        Iterator<T> it = cleanRecords.iterator();
        int cleanArea = 0;
        while (it.hasNext()) {
            cleanArea += ((CleanRecord) it.next()).getCleanArea();
        }
        kotlin.jvm.internal.p pVar2 = kotlin.jvm.internal.p.f81172a;
        String str2 = String.format("%s%s", Arrays.copyOf(new Object[]{Q2((int) RobotUtils.f48893a.d(Integer.valueOf(cleanArea), areaUnit)), string}, 2));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e V9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e Y9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t ba(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h9(List<RobotMapInfo> mapInfoList) {
        Object next;
        if (mapInfoList == null || mapInfoList.size() < 4) {
            return false;
        }
        Iterator<T> it = mapInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((RobotMapInfo) next).getSaved()) {
                break;
            }
        }
        return ((RobotMapInfo) next) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k9(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n9(RobotState robotState, Boolean isSupportDustCollection) {
        if (robotState instanceof CollectDustState) {
            return false;
        }
        if (robotState instanceof AtBaseState) {
            return kotlin.jvm.internal.j.c(isSupportDustCollection, Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable o9(RobotState robotState, boolean isSupportDustCollectionL) {
        return robotState instanceof CleanState ? true : robotState instanceof StandbyState ? true : robotState instanceof PauseState ? true : robotState instanceof BuildMapState ? true : robotState instanceof GotoChargeState ? ContextCompat.getDrawable(this.mApplication, R.drawable.ic_robot_goto_charge) : robotState instanceof AtBaseState ? isSupportDustCollectionL ? ContextCompat.getDrawable(this.mApplication, R.drawable.ic_robot_collecting_dust) : ContextCompat.getDrawable(this.mApplication, R.drawable.ic_robot_goto_charge) : robotState instanceof CollectDustState ? ContextCompat.getDrawable(this.mApplication, R.drawable.ic_robot_collecting_dust) : ContextCompat.getDrawable(this.mApplication, R.drawable.ic_robot_goto_charge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String q9(RobotState robotState, boolean isSupportDustCollectionL) {
        if (robotState instanceof CleanState ? true : robotState instanceof StandbyState ? true : robotState instanceof PauseState ? true : robotState instanceof BuildMapState ? true : robotState instanceof GotoChargeState) {
            String string = this.mApplication.getString(R.string.robot_dock);
            kotlin.jvm.internal.j.g(string, "{\n                mAppli…robot_dock)\n            }");
            return string;
        }
        if (robotState instanceof AtBaseState) {
            String string2 = isSupportDustCollectionL ? this.mApplication.getString(R.string.robot_empty_bin) : this.mApplication.getString(R.string.robot_dock);
            kotlin.jvm.internal.j.g(string2, "{\n                if (is…          }\n            }");
            return string2;
        }
        if (robotState instanceof CollectDustState) {
            String string3 = this.mApplication.getString(R.string.robot_empty_bin);
            kotlin.jvm.internal.j.g(string3, "{\n                mAppli…_empty_bin)\n            }");
            return string3;
        }
        String string4 = this.mApplication.getString(R.string.robot_dock);
        kotlin.jvm.internal.j.g(string4, "{\n                mAppli…robot_dock)\n            }");
        return string4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveData<ALRobotDevice> u9() {
        return (LiveData) this.robotDeviceLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int y9(Boolean supportMapManagement, RobotState robotState) {
        Boolean bool = Boolean.TRUE;
        if (!kotlin.jvm.internal.j.c(supportMapManagement, bool)) {
            if (kotlin.jvm.internal.j.c(b6().getValue(), bool)) {
                return R.drawable.img_rv10_error;
            }
            if (robotState instanceof AtBaseState) {
                return R.drawable.img_rv10_charging;
            }
            if (robotState instanceof PauseState ? true : robotState instanceof CleanState ? true : robotState instanceof BuildMapState ? true : robotState instanceof CollectDustState) {
                return R.drawable.img_rv10_cleaning;
            }
            if (robotState instanceof GotoChargeState ? true : robotState instanceof StandbyState) {
                return R.drawable.img_rv10_idle;
            }
            boolean z11 = robotState instanceof BuildMapDoneState;
            return R.drawable.img_rv10_idle;
        }
        if (!kotlin.jvm.internal.j.c(supportMapManagement, bool)) {
            return R.drawable.img_rv10_idle;
        }
        if (kotlin.jvm.internal.j.c(b6().getValue(), bool)) {
            return R.drawable.img_rv30_error;
        }
        if (robotState instanceof AtBaseState) {
            return R.drawable.img_rv30_charging;
        }
        if (robotState instanceof PauseState ? true : robotState instanceof CleanState ? true : robotState instanceof BuildMapState ? true : robotState instanceof CollectDustState) {
            return R.drawable.img_rv30_working;
        }
        if (!(robotState instanceof GotoChargeState ? true : robotState instanceof StandbyState)) {
            boolean z12 = robotState instanceof BuildMapDoneState;
        }
        return R.drawable.img_rv30_idle;
    }

    public final LiveData<Integer> A9() {
        return (LiveData) this.robotTabModelImageLiveData.getValue();
    }

    public final LiveData<Boolean> C9() {
        return (LiveData) this.showDetailRedPointLiveData.getValue();
    }

    public final LiveData<Boolean> D9() {
        Object value = this.showLocateOnly.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showLocateOnly>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> E9() {
        Object value = this.showMainControllerLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showMainControllerLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> F9() {
        return (LiveData) this.showMapOperationLiveData.getValue();
    }

    public final LiveData<Boolean> G9() {
        Object value = this.showTodaySummaryEmptyLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showTodaySummaryEmptyLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> H9() {
        return (LiveData) this.showTodaySummaryLiveData.getValue();
    }

    public final LiveData<Boolean> I9() {
        Object value = this.showTodaySummaryViewLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showTodaySummaryViewLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> J9() {
        Object value = this.showWorkingDataLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-showWorkingDataLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<SpannableStringBuilder> L9() {
        return (LiveData) this.stateTextLiveData.getValue();
    }

    public final String M9() {
        return (String) this.stopGoChargeText.getValue();
    }

    public final LiveData<String> P9() {
        return (LiveData) this.todayTotalAreaLiveData.getValue();
    }

    public final LiveData<String> Q9() {
        Object value = this.todayTotalTimeLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-todayTotalTimeLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> S9() {
        Object value = this.isOnlyDeviceUser.getValue();
        kotlin.jvm.internal.j.g(value, "<get-isOnlyDeviceUser>(...)");
        return (LiveData) value;
    }

    public final void T9() {
        W3().P3();
        ze0.q<RobotComponent> qVarI6 = I6();
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$refreshTabData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent it) {
                RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotTabDetailViewModel.a5(it);
            }
        };
        ze0.q<RobotComponent> qVarG = qVarI6.G(new df0.g() { // from class: com.tplink.iot.robot.tab.x0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotTabDetailViewModel.U9(lVar, obj);
            }
        });
        final RobotTabDetailViewModel$refreshTabData$2 robotTabDetailViewModel$refreshTabData$2 = new RobotTabDetailViewModel$refreshTabData$2(this);
        io.reactivex.disposables.b bVarC = qVarG.T(new df0.l() { // from class: com.tplink.iot.robot.tab.y0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel.V9(robotTabDetailViewModel$refreshTabData$2, obj);
            }
        }).C();
        kotlin.jvm.internal.j.g(bVarC, "fun refreshTabData() {\n …ompositeDisposable)\n    }");
        ku.a.a(bVarC, z3());
    }

    public final void W9(RobotCleanModeType robotCleanModeType) {
        RobotState value = B5().getValue();
        if (robotCleanModeType == null && (robotCleanModeType = this.curCleanModeType) == null) {
            robotCleanModeType = RobotCleanModeType.StandardType.INSTANCE;
        }
        z2(robotCleanModeType);
        ze0.q<Boolean> qVarR0 = aa(true, robotCleanModeType).R0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$startClean$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.W3().T3(true);
                this.this$0.N6(RobotState.RobotOperation.START_CLEAN);
                this.this$0.I2();
                this.this$0.r4().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarQ = qVarR0.H(new df0.g() { // from class: com.tplink.iot.robot.tab.z0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotTabDetailViewModel.X9(lVar, obj);
            }
        }).q(1500L, TimeUnit.MILLISECONDS);
        final yf0.l<Boolean, ze0.e> lVar2 = new yf0.l<Boolean, ze0.e>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$startClean$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.r4().postValue(Boolean.FALSE);
                this.this$0.W3().T3(false);
                if (!it.booleanValue()) {
                    return ze0.a.e();
                }
                this.this$0.I2();
                return RobotDetailViewModel.f5(this.this$0, true, false, 2, null);
            }
        };
        ze0.a aVarT = qVarQ.T(new df0.l() { // from class: com.tplink.iot.robot.tab.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel.Y9(lVar2, obj);
            }
        });
        final RobotTabDetailViewModel$startClean$3 robotTabDetailViewModel$startClean$3 = new RobotTabDetailViewModel$startClean$3(this, value);
        aVarT.m(new df0.g() { // from class: com.tplink.iot.robot.tab.b1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotTabDetailViewModel.Z9(robotTabDetailViewModel$startClean$3, obj);
            }
        }).C();
    }

    public final ze0.q<Boolean> aa(final boolean cleanOn, final RobotCleanModeType cleanMode) {
        kotlin.jvm.internal.j.h(cleanMode, "cleanMode");
        if (!(cleanMode instanceof RobotCleanModeType.CustomType)) {
            this.curCleanModeType = cleanMode;
            T3().postValue(cleanMode);
            return W3().Z3(new RobotSwitchCleanParams(cleanOn, 0, null, false, false, null, null, null, DnsRecord.CLASS_NONE, null));
        }
        RobotCleanModeType.CustomType customType = (RobotCleanModeType.CustomType) cleanMode;
        final int mMapId = customType.getMMapId();
        final int mCustomRuleId = customType.getMCustomRuleId();
        CustomCleanRuleData customCleanRuleDataT2 = V3().t2(mMapId, mCustomRuleId);
        if (customCleanRuleDataT2 == null) {
            ze0.q<CustomCleanRuleData> qVarQ2 = V3().q2(mMapId, mCustomRuleId);
            final yf0.l<CustomCleanRuleData, ze0.t<? extends Boolean>> lVar = new yf0.l<CustomCleanRuleData, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$switchRobotCleanState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends Boolean> invoke(CustomCleanRuleData it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    RobotSwitchCleanParams robotSwitchCleanParams = new RobotSwitchCleanParams(cleanOn, cleanMode.getValue(), Integer.valueOf(mMapId), false, true, null, it.getCleanItemList(), Integer.valueOf(mCustomRuleId), 40, null);
                    this.curCleanModeType = cleanMode;
                    this.T3().postValue(cleanMode);
                    return this.W3().Z3(robotSwitchCleanParams);
                }
            };
            ze0.q qVarP = qVarQ2.P(new df0.l() { // from class: com.tplink.iot.robot.tab.d1
                @Override // df0.l
                public final Object apply(Object obj) {
                    return RobotTabDetailViewModel.ba(lVar, obj);
                }
            });
            kotlin.jvm.internal.j.g(qVarP, "fun switchRobotCleanStat…cleanOn))\n        }\n    }");
            return qVarP;
        }
        RobotSwitchCleanParams robotSwitchCleanParams = new RobotSwitchCleanParams(cleanOn, cleanMode.getValue(), Integer.valueOf(mMapId), false, true, null, customCleanRuleDataT2.getCleanItemList(), Integer.valueOf(mCustomRuleId), 40, null);
        this.curCleanModeType = cleanMode;
        T3().postValue(cleanMode);
        return W3().Z3(robotSwitchCleanParams);
    }

    public final LiveData<Integer> i9() {
        Object value = this.backgroundLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-backgroundLiveData>(...)");
        return (LiveData) value;
    }

    public final void j9(long j11) {
        ze0.q qVarQ = ze0.q.h0(Boolean.TRUE).q(j11, TimeUnit.SECONDS);
        final yf0.l<Boolean, ze0.t<? extends CleanRecords>> lVar = new yf0.l<Boolean, ze0.t<? extends CleanRecords>>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$getCleanRecords$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CleanRecords> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.e4().Y2();
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarQ.P(new df0.l() { // from class: com.tplink.iot.robot.tab.c1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel.k9(lVar, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getCleanRecords(dela…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, z3());
    }

    public final void l9() {
        z3().c(V3().u2().L0());
    }

    public final LiveData<String> m9() {
        return (LiveData) this.enterDetailTextLiveData.getValue();
    }

    public final MediatorLiveData<Drawable> p9() {
        return (MediatorLiveData) this.homeImgLiveData.getValue();
    }

    public final MediatorLiveData<String> r9() {
        return (MediatorLiveData) this.homeTextLiveData.getValue();
    }

    public final LiveData<Boolean> s9() {
        Object value = this.offlineLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-offlineLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> t9() {
        Object value = this.onlineLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-onlineLiveData>(...)");
        return (LiveData) value;
    }

    public final String v9() {
        return (String) this.robotDockText.getValue();
    }

    public final String w9() {
        return (String) this.robotNotInBaseText.getValue();
    }

    public final LiveData<Integer> x9() {
        return (LiveData) this.robotStateBgImage.getValue();
    }

    public final LiveData<Integer> z9() {
        return (LiveData) this.robotStateImageLiveData.getValue();
    }
}
