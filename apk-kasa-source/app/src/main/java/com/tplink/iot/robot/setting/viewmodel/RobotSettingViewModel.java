package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.iot.robot.setting.model.CarpetCleanType;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libcommonapi.HomeRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CarpetClean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: RobotSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010¬\u0001\u001a\u00030«\u0001\u0012\u0006\u00107\u001a\u000202¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0016J\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cJ\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\u0018J\u0006\u0010#\u001a\u00020\u0018J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0004J\b\u0010'\u001a\u00020\u0018H\u0014J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0003J\u0010\u0010+\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u0016J\u0018\u0010-\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0016H\u0016J\u000e\u00100\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0016J\u0006\u00101\u001a\u00020\u0018R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010<\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010@\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b=\u0010\t\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010;R\u0017\u0010F\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bD\u0010\t\u001a\u0004\bE\u0010?R\u001a\u0010L\u001a\u00020G8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010\\R\u001a\u0010c\u001a\u00020^8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\f0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\f0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00160j8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\n0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0p8\u0006¢\u0006\f\n\u0004\bt\u0010r\u001a\u0004\bu\u0010vR \u0010z\u001a\b\u0012\u0004\u0012\u00020\f0p8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bx\u0010r\u001a\u0004\by\u0010vR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\n0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010rR\u001a\u0010\u0082\u0001\u001a\u00020}8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R'\u0010\u0087\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R+\u0010\u008c\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0084\u00010\u00058\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R/\u0010\u0090\u0001\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010\u008d\u00010\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0086\u0001R3\u0010\u0093\u0001\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010\u008d\u00010\u0084\u00010\u00058\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0089\u0001\u001a\u0006\b\u0092\u0001\u0010\u008b\u0001R(\u0010\u0097\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010\u00058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0095\u0001\u0010O\u001a\u0006\b\u0096\u0001\u0010\u008b\u0001R(\u0010\u009b\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00010\u00058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010U\u001a\u0006\b\u009a\u0001\u0010\u008b\u0001R\u001b\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010rR\"\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0089\u0001\u001a\u0006\b\u009e\u0001\u0010\u008b\u0001R\"\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010\u0089\u0001\u001a\u0006\b¡\u0001\u0010\u008b\u0001R&\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010\u00058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0001\u0010U\u001a\u0006\b¤\u0001\u0010\u008b\u0001R&\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010\u00058FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0096\u0001\u0010U\u001a\u0006\b§\u0001\u0010\u008b\u0001R$\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u00058FX\u0086\u0084\u0002¢\u0006\u000e\n\u0004\b\u0007\u0010U\u001a\u0006\b©\u0001\u0010\u008b\u0001¨\u0006¯\u0001"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "Lze0/q;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "M0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "Y", "Lcom/tplink/iot/robot/setting/model/CarpetCleanType;", "Z", "", "b0", "", "x0", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "B0", "v0", "r0", "q0", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "C0", "z0", "", Device.DEVICE_NAME, "Lpf0/j;", "e1", FirebaseAnalytics.Param.LOCATION, "b1", "", "Lcom/tplink/iot/cloud/bean/family/common/RoomInfo;", "g0", AbstractDevice.getDeviceInfo, "status", "T0", "j0", "O0", "", "throwable", "R0", "onCleared", "component", "u0", "type", "c0", "config", "W0", "deviceIdMD5", "M", "h1", "n0", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "a", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "p0", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "b", "Ljava/lang/String;", "s0", "()Ljava/lang/String;", "mDeviceID", "c", "K0", "()Z", "isOnlyDeviceUser", "d", "i0", Device.DEVICE_MODEL, "e", "L0", "isSupportIoTCloud", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "G0", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tPIoTClientManager", "Lcom/tplink/libcommonapi/HomeRepository;", "g", "Lbg0/d;", "t0", "()Lcom/tplink/libcommonapi/HomeRepository;", "mHomeRepository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository;", "i", "Lpf0/f;", "w0", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository;", "repository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotDetailRepository;", "k", "h0", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotDetailRepository;", "detailRepository", "Lio/reactivex/disposables/a;", "o", "Lio/reactivex/disposables/a;", "f0", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/MediatorLiveData;", "p", "Landroidx/lifecycle/MediatorLiveData;", "nameResultLiveData", "q", "locationResultLiveData", "Landroidx/databinding/ObservableField;", "r", "Landroidx/databinding/ObservableField;", "F0", "()Landroidx/databinding/ObservableField;", "roomLocation", "Landroidx/lifecycle/MutableLiveData;", "s", "Landroidx/lifecycle/MutableLiveData;", "locateResultLiveData", "v", "getRebootResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "rebootResultLiveData", "w", "y0", "resultLiveData", "x", "robotCleanConfigResultLiveData", "Landroidx/databinding/ObservableBoolean;", "y", "Landroidx/databinding/ObservableBoolean;", "J0", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "Lzy/n;", "z", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "_unbindDeviceListLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/LiveData;", "H0", "()Landroidx/lifecycle/LiveData;", "unbindDeviceListLiveData", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "B", "_abandonDeviceUserRoleLiveData", "H", ExifInterface.LONGITUDE_WEST, "abandonDeviceUserRoleLiveData", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "I", "X", "alIoTDeviceLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "L", "m0", "doNotDisturbLiveData", "_robotComponentLiveData", "P", "A0", "robotComponentLiveData", "Q", "E0", "robotSupportMapManage", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "o0", "firmwareLatestInfoData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "D0", "robotStateLiveData", "I0", "isInSpotCleanTaskLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class RobotSettingViewModel extends RobotSettingsBaseViewModel {
    static final /* synthetic */ fg0.j<Object>[] Z = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(RobotSettingViewModel.class, "mHomeRepository", "getMHomeRepository()Lcom/tplink/libcommonapi/HomeRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(RobotSettingViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<zy.n<pf0.j>> unbindDeviceListLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final SingleLiveEvent<zy.n<CloudResult<Void>>> _abandonDeviceUserRoleLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final LiveData<zy.n<CloudResult<Void>>> abandonDeviceUserRoleLiveData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final pf0.f doNotDisturbLiveData;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<RobotComponent> _robotComponentLiveData;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final LiveData<RobotComponent> robotComponentLiveData;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final LiveData<Boolean> robotSupportMapManage;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final pf0.f firmwareLatestInfoData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final pf0.f robotStateLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final pf0.f isInSpotCleanTaskLiveData;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext iotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceID;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isOnlyDeviceUser;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportIoTCloud;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tPIoTClientManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mHomeRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f repository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f detailRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> nameResultLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> locationResultLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> roomLocation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> locateResultLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> rebootResultLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> resultLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> robotCleanConfigResultLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<zy.n<pf0.j>> _unbindDeviceListLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, HomeRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HomeRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.tplink.libcommonapi.HomeRepository, java.lang.Object, s7.a] */
        public a() {
            ?? A = s7.b.a(u10.a.g(), HomeRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(TPAppCloudC…text(), REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSettingViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.iotDeviceContext = iotDeviceContext;
        this.mDeviceID = iotDeviceContext.getDeviceId();
        ALRobotDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.isOnlyDeviceUser = ioTDevice != null ? ioTDevice.isUserRoleTypeDevice() : false;
        ALRobotDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice2 != null ? ioTDevice2.getDeviceModel() : null;
        this.deviceModel = deviceModel == null ? "" : deviceModel;
        ALRobotDevice ioTDevice3 = iotDeviceContext.getIoTDevice();
        this.isSupportIoTCloud = ioTDevice3 != null ? ioTDevice3.isSupportIoTCloud() : false;
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…Manager::class.java\n    )");
        this.tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.mHomeRepository = new a();
        this.repository = kotlin.b.b(new yf0.a<RobotSettingsRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$repository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotSettingsRepository invoke() {
                return (RobotSettingsRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getIotDeviceContext(), RobotSettingsRepository.class);
            }
        });
        this.detailRepository = kotlin.b.b(new yf0.a<RobotDetailRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$detailRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotDetailRepository invoke() {
                return (RobotDetailRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.getIotDeviceContext(), RobotDetailRepository.class);
            }
        });
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        this.compositeDisposable = aVar;
        this.nameResultLiveData = new MediatorLiveData<>();
        this.locationResultLiveData = new MediatorLiveData<>();
        this.roomLocation = new ObservableField<>();
        this.locateResultLiveData = new MutableLiveData<>();
        this.rebootResultLiveData = new MutableLiveData<>();
        this.resultLiveData = new MutableLiveData<>();
        this.robotCleanConfigResultLiveData = new MutableLiveData<>();
        this.isLoading = new ObservableBoolean(false);
        SingleLiveEvent<zy.n<pf0.j>> singleLiveEvent = new SingleLiveEvent<>();
        this._unbindDeviceListLiveData = singleLiveEvent;
        this.unbindDeviceListLiveData = singleLiveEvent;
        SingleLiveEvent<zy.n<CloudResult<Void>>> singleLiveEvent2 = new SingleLiveEvent<>();
        this._abandonDeviceUserRoleLiveData = singleLiveEvent2;
        this.abandonDeviceUserRoleLiveData = singleLiveEvent2;
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
        this.doNotDisturbLiveData = kotlin.b.b(new RobotSettingViewModel$doNotDisturbLiveData$2(this));
        MutableLiveData<RobotComponent> mutableLiveData = new MutableLiveData<>();
        this._robotComponentLiveData = mutableLiveData;
        this.robotComponentLiveData = mutableLiveData;
        LiveData<Boolean> map = Transformations.map(mutableLiveData, new Function() { // from class: com.tplink.iot.robot.setting.viewmodel.s3
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotSettingViewModel.S0((RobotComponent) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(robotComponentLiveDa…portMapManagement()\n    }");
        this.robotSupportMapManage = map;
        this.firmwareLatestInfoData = kotlin.b.b(new RobotSettingViewModel$firmwareLatestInfoData$2(this));
        this.robotStateLiveData = kotlin.b.b(new RobotSettingViewModel$robotStateLiveData$2(this));
        this.isInSpotCleanTaskLiveData = kotlin.b.b(new RobotSettingViewModel$isInSpotCleanTaskLiveData$2(this));
        io.reactivex.disposables.b bVarL0 = M0().L0();
        kotlin.jvm.internal.j.g(bVarL0, "loadRobotComponent().subscribe()");
        ku.a.a(bVarL0, aVar);
    }

    private final ze0.q<RobotComponent> M0() {
        ze0.q<RobotComponent> componentNegotiation;
        RobotComponent robotComponent = this.iotDeviceContext.getRobotComponent();
        if (robotComponent == null || (componentNegotiation = ze0.q.h0(robotComponent)) == null) {
            componentNegotiation = w0().getComponentNegotiation();
        }
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$loadRobotComponent$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent2) {
                invoke2(robotComponent2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent2) {
                this.this$0._robotComponentLiveData.postValue(robotComponent2);
            }
        };
        ze0.q<RobotComponent> qVarG = componentNegotiation.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.N0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "private fun loadRobotCom…Value(it)\n        }\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(RobotSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0._abandonDeviceUserRoleLiveData.setValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S0(RobotComponent robotComponent) {
        return Boolean.valueOf(robotComponent.isSupportMapManagement());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(RobotSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarpetCleanType a0(CarpetClean carpetClean) {
        String carpetCleanPrefer = carpetClean != null ? carpetClean.getCarpetCleanPrefer() : null;
        CarpetCleanType carpetCleanType = CarpetCleanType.BOOST;
        return kotlin.jvm.internal.j.c(carpetCleanPrefer, carpetCleanType.getValue()) ? carpetCleanType : CarpetCleanType.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(RobotSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(RobotSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.nameResultLiveData.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final HomeRepository t0() {
        return (HomeRepository) this.mHomeRepository.getValue(this, Z[0]);
    }

    public final LiveData<RobotComponent> A0() {
        return this.robotComponentLiveData;
    }

    public final LiveData<RobotBaseDeviceInfo> B0() {
        return w0().q3();
    }

    public final LiveData<RobotCleanConfig> C0() {
        return w0().t3();
    }

    public final LiveData<RobotState> D0() {
        return (LiveData) this.robotStateLiveData.getValue();
    }

    public final LiveData<Boolean> E0() {
        return this.robotSupportMapManage;
    }

    public final ObservableField<String> F0() {
        return this.roomLocation;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    protected final TPIoTClientManager getTPIoTClientManager() {
        return this.tPIoTClientManager;
    }

    public final LiveData<zy.n<pf0.j>> H0() {
        return this.unbindDeviceListLiveData;
    }

    public final LiveData<Boolean> I0() {
        return (LiveData) this.isInSpotCleanTaskLiveData.getValue();
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final boolean getIsOnlyDeviceUser() {
        return this.isOnlyDeviceUser;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final boolean getIsSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public void M(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.a aVarL = t0().f(kotlin.collections.q.d(deviceIdMD5)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.g4
            @Override // df0.a
            public final void run() {
                RobotSettingViewModel.N(this.f48542a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$abandonDeviceUserRole$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                if (th2 instanceof CloudException) {
                    this.this$0._abandonDeviceUserRoleLiveData.setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0._abandonDeviceUserRoleLiveData.setValue(new zy.n(1, null));
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.h4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.O(lVar, obj);
            }
        }).C();
    }

    public final void O0() {
        ze0.q<Boolean> qVarV3 = w0().v3(PlaySelectAudioParams.TYPE_SEEK_ME);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$locateRobot$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.locateResultLiveData.setValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.k4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.P0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$locateRobot$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
                this.this$0.locateResultLiveData.setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarV3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.l4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.Q0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun locateRobot() {\n//  …ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    protected final void R0(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        this.resultLiveData.setValue(Integer.valueOf(com.tplink.iot.Utils.n0.d(throwable) ? -1012 : g80.u.a(throwable)));
    }

    public final void T0(boolean z11) {
        ze0.q<Boolean> qVarC3 = w0().C3(z11);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setChildLock$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.y0().setValue(0);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.t3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.U0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setChildLock$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                RobotSettingViewModel robotSettingViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotSettingViewModel.R0(it);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarC3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.u3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.V0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setChildLock(status:…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    public final LiveData<zy.n<CloudResult<Void>>> W() {
        return this.abandonDeviceUserRoleLiveData;
    }

    public final void W0(RobotCleanConfig config, String type) {
        kotlin.jvm.internal.j.h(config, "config");
        kotlin.jvm.internal.j.h(type, "type");
        ze0.q<Boolean> qVarF3 = w0().F3(config.getSweepLevel(), config.getMopLevel(), config.getCleanTimes(), type);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setCleanAttr$1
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
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarF3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.v3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.X0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.w3
            @Override // df0.a
            public final void run() {
                RobotSettingViewModel.Y0(this.f48626a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setCleanAttr$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.robotCleanConfigResultLiveData.setValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.x3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.Z0(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setCleanAttr$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.robotCleanConfigResultLiveData.setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.y3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.a1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setCleanAttr(config:…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    public final LiveData<BaseALIoTDevice> X() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, Z[1]);
    }

    public final LiveData<EmptyingSettings> Y() {
        return w0().T2();
    }

    public final LiveData<CarpetCleanType> Z() {
        LiveData<CarpetCleanType> map = Transformations.map(w0().U2(), new Function() { // from class: com.tplink.iot.robot.setting.viewmodel.z3
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotSettingViewModel.a0((CarpetClean) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(repository.getCarpet…L\n            }\n        }");
        return map;
    }

    public final LiveData<Boolean> b0() {
        return w0().V2();
    }

    public final void b1(String location) {
        kotlin.jvm.internal.j.h(location, "location");
        ze0.q<Boolean> qVarK3 = w0().K3(location);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setDeviceLocation$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.locationResultLiveData.setValue(0);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.c1(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setDeviceLocation$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.locationResultLiveData.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : -1);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarK3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.b4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.d1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setDeviceLocation(lo…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    public final void c0(String type) {
        kotlin.jvm.internal.j.h(type, "type");
        ze0.q<RobotCleanConfig> qVarW2 = w0().W2(type);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$getCleanAttr$1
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
                this.this$0.getIsLoading().set(true);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarW2.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.r3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.d0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.c4
            @Override // df0.a
            public final void run() {
                RobotSettingViewModel.e0(this.f48518a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getCleanAttr(type: S…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void e1(String deviceName) {
        kotlin.jvm.internal.j.h(deviceName, "deviceName");
        ze0.a aVarN3 = w0().N3(deviceName);
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.e4
            @Override // df0.a
            public final void run() {
                RobotSettingViewModel.f1(this.f48530a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$setDeviceName$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.nameResultLiveData.setValue(com.tplink.iot.Utils.n0.d(th2) ? -1012 : -1);
            }
        };
        io.reactivex.disposables.b bVarE = aVarN3.E(aVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.f4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.g1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarE, "fun setDeviceName(device…ompositeDisposable)\n    }");
        ku.a.a(bVarE, this.compositeDisposable);
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    protected final io.reactivex.disposables.a getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final List<RoomInfo> g0() {
        if (this.tPIoTClientManager.i1() != null) {
            return this.tPIoTClientManager.i1().getRooms();
        }
        return null;
    }

    public final void getDeviceInfo() {
        io.reactivex.disposables.b bVarL0 = w0().getDeviceInfo().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getDeviceInfo().subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    protected final RobotDetailRepository h0() {
        Object value = this.detailRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-detailRepository>(...)");
        return (RobotDetailRepository) value;
    }

    public final void h1(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ze0.q<Boolean> qVarO0 = t0().q(deviceIdMD5).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$unbindDeviceList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0._unbindDeviceListLiveData.setValue(new zy.n(0, null));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.i4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.i1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$unbindDeviceList$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                if (th2 instanceof CloudException) {
                    this.this$0._unbindDeviceListLiveData.setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0._unbindDeviceListLiveData.setValue(new zy.n(1, null));
                }
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.j4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.j1(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void j0() {
        ze0.q<DoNotDisturb> qVarK3 = w0().k3();
        final yf0.l<DoNotDisturb, pf0.j> lVar = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$getDoNotDisturb$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoNotDisturb doNotDisturb) {
                this.this$0.y0().setValue(0);
            }
        };
        df0.g<? super DoNotDisturb> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.m4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.k0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel$getDoNotDisturb$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                RobotSettingViewModel robotSettingViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                robotSettingViewModel.R0(it);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarK3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.n4
            @Override // df0.g
            public final void accept(Object obj) {
                RobotSettingViewModel.l0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun getDoNotDisturb() {\n…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    public final LiveData<DoNotDisturb> m0() {
        return (LiveData) this.doNotDisturbLiveData.getValue();
    }

    public final void n0() {
        io.reactivex.disposables.b bVarL0 = w0().getFirmwareLatestInfo().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.firmwareLatestInfo.subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<ThingFirmware> o0() {
        Object value = this.firmwareLatestInfoData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-firmwareLatestInfoData>(...)");
        return (LiveData) value;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final TPRobotDeviceContext getIotDeviceContext() {
        return this.iotDeviceContext;
    }

    public final LiveData<Boolean> q0() {
        return this.locateResultLiveData;
    }

    public final LiveData<Integer> r0() {
        return this.locationResultLiveData;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final String getMDeviceID() {
        return this.mDeviceID;
    }

    public final void u0(RobotComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        io.reactivex.disposables.b bVarL0 = w0().m3(component).L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getMultipleData(component).subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<Integer> v0() {
        return this.nameResultLiveData;
    }

    protected final RobotSettingsRepository w0() {
        Object value = this.repository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-repository>(...)");
        return (RobotSettingsRepository) value;
    }

    public final LiveData<Integer> x0() {
        return this.resultLiveData;
    }

    protected final MutableLiveData<Integer> y0() {
        return this.resultLiveData;
    }

    public final LiveData<Boolean> z0() {
        return this.robotCleanConfigResultLiveData;
    }
}
