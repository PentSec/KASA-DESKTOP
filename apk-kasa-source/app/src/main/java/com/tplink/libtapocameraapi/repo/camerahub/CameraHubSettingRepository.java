package com.tplink.libtapocameraapi.repo.camerahub;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtapocameraapi.repo.ih;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.HardDiskInfo;
import com.tplink.libtapocameranetwork.model.HardDiskLoop;
import com.tplink.libtapocameranetwork.model.LedStatus;
import com.tplink.libtapocameranetwork.model.LocationInfo;
import com.tplink.libtapocameranetwork.model.NetworkConnectInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingComposite;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingsData;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfigComposite;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.events.EventConstants;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: CameraHubSettingRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\r\u001a\u00020\u000bJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\bJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00072\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000eJ\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010#\u001a\u00020\"J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0007J\u000e\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020'J\u000e\u0010+\u001a\u00020 2\u0006\u0010*\u001a\u00020'J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0007J\n\u0010.\u001a\u0004\u0018\u00010'H\u0016J\u001c\u00101\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010'2\b\u00100\u001a\u0004\u0018\u00010'H\u0016J\"\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\u0010/\u001a\u0004\u0018\u00010'2\b\u00100\u001a\u0004\u0018\u00010'H\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0007H\u0016J\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007J\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u00107\u001a\u000206J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010#\u001a\u00020\"J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007J\u000e\u0010=\u001a\u00020 2\u0006\u0010<\u001a\u00020;J \u0010@\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\u0010\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010>R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER(\u0010L\u001a\u0004\u0018\u00010%2\b\u0010G\u001a\u0004\u0018\u00010%8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001f\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0Q8\u0006¢\u0006\f\n\u0004\b2\u0010R\u001a\u0004\bS\u0010TR(\u0010[\u001a\u0004\u0018\u00010V2\b\u0010G\u001a\u0004\u0018\u00010V8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010OR\u001f\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0Q8\u0006¢\u0006\f\n\u0004\b^\u0010R\u001a\u0004\b_\u0010TR(\u0010d\u001a\u0004\u0018\u00010\u000b2\b\u0010G\u001a\u0004\u0018\u00010\u000b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u0010a\"\u0004\bb\u0010cR\u001c\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010OR\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0Q8\u0006¢\u0006\f\n\u0004\bg\u0010R\u001a\u0004\bh\u0010TR(\u0010n\u001a\u0004\u0018\u00010\b2\b\u0010G\u001a\u0004\u0018\u00010\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010OR\u001f\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0Q8\u0006¢\u0006\f\n\u0004\bp\u0010R\u001a\u0004\bq\u0010TR(\u0010w\u001a\u0004\u0018\u00010\u00142\b\u0010G\u001a\u0004\u0018\u00010\u00148\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001c\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010OR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Q8\u0006¢\u0006\f\n\u0004\bz\u0010R\u001a\u0004\b{\u0010TR+\u0010\u0082\u0001\u001a\u0004\u0018\u00010}2\b\u0010G\u001a\u0004\u0018\u00010}8\u0002@BX\u0082\u000e¢\u0006\u000e\n\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0084\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010}0M8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010OR\"\u0010\u0087\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010}0Q8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010R\u001a\u0005\b\u0086\u0001\u0010TR\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000b8F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubBaseRepository;", "Lcom/tplink/libtapocameraapi/repo/ih;", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingComposite;", StreamControlType.RESPONSE, "Lpf0/j;", "V0", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "M0", "O0", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "E0", "config", "", "p1", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfigComposite;", "G0", "sirenTypeList", "C1", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "J0", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusParams;", "statusParams", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "t1", "sirenOn", "x1", "S0", "inAlarm", "A1", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lze0/a;", "c1", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "component", "A0", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "p0", "", "alias", "Z0", "avatar", "W0", "Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;", "t0", "m", Location.TIMEZONE, "zoneId", "i", "e", "Lcom/tplink/libtapocameranetwork/model/Timezone;", AbstractSmartDevice.getTimeZone, "v0", "Lcom/tplink/libtapocameranetwork/model/RebootInfo;", "rebootInfo", "m1", "y0", "T0", "Lcom/tplink/libtapocameranetwork/model/LocationInfo;", "locationInfo", "f1", "", "deviceIdList", "l1", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "b", "Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "D0", "()Lcom/tplink/libtapocameranetwork/model/camerahub/CameraHubSettingsData;", "settingsData", "value", "c", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "g1", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;)V", "mDeviceLoadInfo", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mDeviceLoadInfoLiveData", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "r0", "()Landroidx/lifecycle/LiveData;", "deviceLoadInfoLiveData", "Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;", "f", "Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;", "setMSdCardInfoCache", "(Lcom/tplink/libtapocameranetwork/model/SdCardInfoCache;)V", "mSdCardInfoCache", "g", "mSdCardInfoCacheLiveData", "h", "getSdCardInfoCacheLiveData", "sdCardInfoCacheLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "i1", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;)V", "mSirenConfig", "j", "mSirenConfigLiveData", "k", "I0", "sirenConfigLiveData", "l", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "k1", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;)V", "mSirenTypeList", "mSirenTypeListLiveData", "n", "P0", "sirenTypeListLiveData", "o", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "j1", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", "mSirenStatus", "p", "mSirenStatusLiveData", "q", "L0", "sirenStatusLiveData", "Lcom/tplink/libtapocameranetwork/model/LedStatus;", "r", "Lcom/tplink/libtapocameranetwork/model/LedStatus;", "h1", "(Lcom/tplink/libtapocameranetwork/model/LedStatus;)V", "mLedStatus", "s", "mLedStatusLiveData", "t", "s0", "ledStatusLiveData", "Lio/reactivex/disposables/b;", "u", "Lio/reactivex/disposables/b;", "mSetSirenStatusFromHomeDisposable", "o0", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "cachedSirenConfig", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSettingRepository extends CameraHubBaseRepository implements ih {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CameraHubSettingsData settingsData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private DeviceLoadInfo mDeviceLoadInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<DeviceLoadInfo> mDeviceLoadInfoLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<DeviceLoadInfo> deviceLoadInfoLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SdCardInfoCache mSdCardInfoCache;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SdCardInfoCache> mSdCardInfoCacheLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SdCardInfoCache> sdCardInfoCacheLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SirenConfig mSirenConfig;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SirenConfig> mSirenConfigLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenConfig> sirenConfigLiveData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private SirenTypeList mSirenTypeList;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SirenTypeList> mSirenTypeListLiveData;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenTypeList> sirenTypeListLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SirenStatusResult mSirenStatus;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<SirenStatusResult> mSirenStatusLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenStatusResult> sirenStatusLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LedStatus mLedStatus;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<LedStatus> mLedStatusLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final LiveData<LedStatus> ledStatusLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mSetSirenStatusFromHomeDisposable;

    /* JADX INFO: compiled from: CameraHubSettingRepository.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016R\u001c\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"com/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository$a", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "o1", "o2", "", "a", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "hasNumPattern", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Comparator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Pattern hasNumPattern = Pattern.compile("(.*) ([0-9]*)");

        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String o12, String o22) {
            Integer numK;
            Integer numK2;
            kotlin.jvm.internal.j.h(o12, "o1");
            kotlin.jvm.internal.j.h(o22, "o2");
            Matcher matcher = this.hasNumPattern.matcher(o12);
            Matcher matcher2 = this.hasNumPattern.matcher(o22);
            if (!matcher.matches() || !matcher2.matches() || matcher.groupCount() != 2 || matcher2.groupCount() != 2 || !TextUtils.equals(matcher.group(1), matcher2.group(1))) {
                return o12.compareTo(o22);
            }
            String strGroup = matcher.group(2);
            int iIntValue = 0;
            int iIntValue2 = (strGroup == null || (numK2 = kotlin.text.s.k(strGroup)) == null) ? 0 : numK2.intValue();
            String strGroup2 = matcher2.group(2);
            if (strGroup2 != null && (numK = kotlin.text.s.k(strGroup2)) != null) {
                iIntValue = numK.intValue();
            }
            return iIntValue2 - iIntValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubSettingRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        this.settingsData = new CameraHubSettingsData();
        MutableLiveData<DeviceLoadInfo> mutableLiveData = new MutableLiveData<>(this.mDeviceLoadInfo);
        this.mDeviceLoadInfoLiveData = mutableLiveData;
        this.deviceLoadInfoLiveData = mutableLiveData;
        MutableLiveData<SdCardInfoCache> mutableLiveData2 = new MutableLiveData<>(this.mSdCardInfoCache);
        this.mSdCardInfoCacheLiveData = mutableLiveData2;
        this.sdCardInfoCacheLiveData = mutableLiveData2;
        MutableLiveData<SirenConfig> mutableLiveData3 = new MutableLiveData<>();
        this.mSirenConfigLiveData = mutableLiveData3;
        this.sirenConfigLiveData = mutableLiveData3;
        MutableLiveData<SirenTypeList> mutableLiveData4 = new MutableLiveData<>();
        this.mSirenTypeListLiveData = mutableLiveData4;
        this.sirenTypeListLiveData = mutableLiveData4;
        MutableLiveData<SirenStatusResult> mutableLiveData5 = new MutableLiveData<>();
        this.mSirenStatusLiveData = mutableLiveData5;
        this.sirenStatusLiveData = mutableLiveData5;
        MutableLiveData<LedStatus> mutableLiveData6 = new MutableLiveData<>();
        this.mLedStatusLiveData = mutableLiveData6;
        this.ledStatusLiveData = mutableLiveData6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraHubSettingComposite B0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (CameraHubSettingComposite) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Timezone Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Timezone) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean U0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(CameraHubSettingComposite cameraHubSettingComposite) {
        HardDiskInfo hardDiskInfo = cameraHubSettingComposite.getHardDiskInfo();
        HardDiskLoop hardDiskLoop = cameraHubSettingComposite.getHardDiskLoop();
        boolean z11 = hardDiskLoop != null && OptionSwitch.INSTANCE.isOn(hardDiskLoop.getLoop());
        if (hardDiskInfo != null) {
            CameraHubSettingsData cameraHubSettingsData = this.settingsData;
            SdCardInfoCache sdCardInfoCache = new SdCardInfoCache(SdCardStatus.INSTANCE.fromString(hardDiskInfo.getStatus()), hardDiskInfo.getDetectStatus(), hardDiskInfo.getTotalVideoSpace(), SdCardRepository.K(hardDiskInfo.getTotalVideoSpace(), hardDiskInfo.getFreeVideoSpace()), hardDiskInfo.getFreeVideoSpace(), z11, hardDiskInfo.getTotalSpace());
            String realTotalSpace = sdCardInfoCache.getRealTotalSpace();
            if (realTotalSpace != null && g80.n.b(realTotalSpace, "2GB") <= 0 && g80.n.b(realTotalSpace, "0B") > 0) {
                sdCardInfoCache.setStatus(SdCardStatus.ABNORMAL);
            }
            cameraHubSettingsData.setSdCardInfoCache(sdCardInfoCache);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(CameraHubSettingRepository this$0, String newEnabled) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(newEnabled, "$newEnabled");
        this$0.h1(new LedStatus(newEnabled));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g1(DeviceLoadInfo deviceLoadInfo) {
        this.mDeviceLoadInfo = deviceLoadInfo;
        this.mDeviceLoadInfoLiveData.postValue(deviceLoadInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h1(LedStatus ledStatus) {
        this.mLedStatus = ledStatus;
        this.settingsData.setLedStatus(ledStatus);
        this.mLedStatusLiveData.postValue(ledStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i1(SirenConfig sirenConfig) {
        this.mSirenConfig = sirenConfig;
        this.mSirenConfigLiveData.postValue(sirenConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1(SirenStatusResult sirenStatusResult) {
        this.mSirenStatus = sirenStatusResult;
        this.mSirenStatusLiveData.postValue(sirenStatusResult);
        ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
        if (ioTDevice == null) {
            return;
        }
        ioTDevice.setCameraHubSirenStatus(this.mSirenStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1(SirenTypeList sirenTypeList) {
        C1(sirenTypeList);
        this.mSirenTypeList = sirenTypeList;
        this.mSirenTypeListLiveData.postValue(sirenTypeList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean x0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    public final ze0.q<Boolean> A0(final CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        ze0.q<Response<CameraHubSettingComposite>> qVarZ0 = z().v(component).z0(1L);
        final CameraHubSettingRepository$getSettings$1 cameraHubSettingRepository$getSettings$1 = new PropertyReference1Impl() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSettings$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.jvm.internal.PropertyReference1
            public Object get(Object obj) {
                return ((Response) obj).getResult();
            }
        };
        ze0.q<R> qVarI0 = qVarZ0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.B0(cameraHubSettingRepository$getSettings$1, obj);
            }
        });
        final yf0.l<CameraHubSettingComposite, Boolean> lVar = new yf0.l<CameraHubSettingComposite, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSettings$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(CameraHubSettingComposite response) {
                ALCameraDevice ioTDevice;
                kotlin.jvm.internal.j.h(response, "response");
                if (component.hasComponent(ComponentType.SYSTEM)) {
                    BasicInfo basicInfo = response.getBasicInfo();
                    if (basicInfo != null && (ioTDevice = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mThingContext).getIoTDevice()) != null) {
                        ioTDevice.setBasicInfo(basicInfo);
                    }
                    RebootInfo rebootInfo = response.getRebootInfo();
                    if (rebootInfo != null) {
                        this.getSettingsData().setRebootInfo(rebootInfo);
                    }
                }
                if (component.hasComponent(ComponentType.SD_CARD)) {
                    this.V0(response);
                }
                if (component.hasComponent(ComponentType.LED)) {
                    this.h1(response.getLedStatus());
                }
                if (component.hasComponent(ComponentType.DEVICE_LOAD)) {
                    this.getSettingsData().setDeviceLoadInfo(response.getDeviceLoadInfo());
                }
                if (component.hasComponent(ComponentType.DATE_TIME)) {
                    this.getSettingsData().setTimezone(response.getTimezone());
                }
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this).mClientManager.b3();
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.C0(lVar, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getSettings(componen…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final void A1(boolean z11) {
        j1(new SirenStatusResult(OptionSwitch.INSTANCE.fromBoolean(z11).getRaw(), 0));
    }

    public final void C1(SirenTypeList sirenTypeList) {
        List<String> sirenTypeList2;
        if (sirenTypeList == null || (sirenTypeList2 = sirenTypeList.getSirenTypeList()) == null) {
            return;
        }
        sirenTypeList.setSirenTypeList(CollectionsKt___CollectionsKt.i0(sirenTypeList2, new a()));
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final CameraHubSettingsData getSettingsData() {
        return this.settingsData;
    }

    public final ze0.q<SirenConfig> E0() {
        ze0.q qVarR0 = z().p().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<SirenConfig, pf0.j> lVar = new yf0.l<SirenConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSirenConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenConfig sirenConfig) {
                invoke2(sirenConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SirenConfig sirenConfig) {
                this.this$0.i1(sirenConfig);
            }
        };
        ze0.q<SirenConfig> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.e
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.F0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSirenConfig(): Ob…mSirenConfig = it }\n    }");
        return qVarG;
    }

    public final ze0.q<SirenConfigComposite> G0() {
        ze0.q qVarR0 = z().y().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<SirenConfigComposite, pf0.j> lVar = new yf0.l<SirenConfigComposite, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSirenConfigAndSirenTypeList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenConfigComposite sirenConfigComposite) {
                invoke2(sirenConfigComposite);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SirenConfigComposite sirenConfigComposite) {
                this.this$0.i1(sirenConfigComposite.getSirenConfig());
                this.this$0.k1(sirenConfigComposite.getSirenTypeList());
            }
        };
        ze0.q<SirenConfigComposite> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.f0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.H0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSirenConfigAndSir…eList\n            }\n    }");
        return qVarG;
    }

    public final LiveData<SirenConfig> I0() {
        return this.sirenConfigLiveData;
    }

    public final ze0.q<SirenStatusResult> J0() {
        ze0.q qVarR0 = z().a().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<SirenStatusResult, pf0.j> lVar = new yf0.l<SirenStatusResult, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSirenStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenStatusResult sirenStatusResult) {
                invoke2(sirenStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SirenStatusResult sirenStatusResult) {
                this.this$0.j1(sirenStatusResult);
            }
        };
        ze0.q<SirenStatusResult> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.r
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.K0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSirenStatus(): Ob… = it\n            }\n    }");
        return qVarG;
    }

    public final LiveData<SirenStatusResult> L0() {
        return this.sirenStatusLiveData;
    }

    public final ze0.q<SirenTypeList> M0() {
        ze0.q qVarR0 = z().j().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<SirenTypeList, pf0.j> lVar = new yf0.l<SirenTypeList, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSirenTypeList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenTypeList sirenTypeList) {
                invoke2(sirenTypeList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SirenTypeList sirenTypeList) {
                this.this$0.k1(sirenTypeList);
            }
        };
        ze0.q<SirenTypeList> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.e0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.N0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSirenTypeList(): …irenTypeList = it }\n    }");
        return qVarG;
    }

    public final ze0.q<SirenTypeList> O0() {
        SirenTypeList sirenTypeList = this.mSirenTypeList;
        List<String> sirenTypeList2 = sirenTypeList != null ? sirenTypeList.getSirenTypeList() : null;
        if (sirenTypeList2 == null || sirenTypeList2.isEmpty()) {
            return M0();
        }
        ze0.q<SirenTypeList> qVarH0 = ze0.q.h0(this.mSirenTypeList);
        kotlin.jvm.internal.j.g(qVarH0, "{\n            Observable…mSirenTypeList)\n        }");
        return qVarH0;
    }

    public final LiveData<SirenTypeList> P0() {
        return this.sirenTypeListLiveData;
    }

    public final ze0.q<SetSirenStatusResult> S0(SirenStatusParams statusParams) {
        kotlin.jvm.internal.j.h(statusParams, "statusParams");
        ze0.q<SetSirenStatusResult> qVarR0 = z().h(statusParams).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<Boolean> T0() {
        ze0.q qVarR0 = t().s7().k(t20.m.o()).R0(jf0.a.c());
        final CameraHubSettingRepository$reboot$1 cameraHubSettingRepository$reboot$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$reboot$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.U0(cameraHubSettingRepository$reboot$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.reboot()\n  …            .map { true }");
        return qVarI0;
    }

    public final ze0.a W0(final String avatar) {
        kotlin.jvm.internal.j.h(avatar, "avatar");
        ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
        final String deviceIcon = ioTDevice != null ? ioTDevice.getDeviceIcon() : null;
        ze0.q<Response> qVarR0 = t().P7(avatar).R0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setDeviceAvatar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ALCameraDevice ioTDevice2 = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                if (ioTDevice2 != null) {
                    ioTDevice2.setCameraAvatar(avatar);
                }
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
            }
        };
        ze0.q<Response> qVarH = qVarR0.H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.c0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.X0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setDeviceAvatar$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ALCameraDevice ioTDevice2 = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                if (ioTDevice2 != null) {
                    ioTDevice2.setCameraAvatar(deviceIcon);
                }
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.d0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.Y0(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setDeviceAvatar(avat…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a Z0(final String alias) {
        kotlin.jvm.internal.j.h(alias, "alias");
        ALCameraDevice ioTDevice = ((TPCameraDeviceContext) this.mThingContext).getIoTDevice();
        final String deviceAlias = ioTDevice != null ? ioTDevice.getDeviceAlias() : null;
        ze0.q<Response> qVarR0 = t().N7(alias).R0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setDeviceName$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ALCameraDevice ioTDevice2 = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                if (ioTDevice2 != null) {
                    ioTDevice2.setDeviceAlias(alias);
                }
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
            }
        };
        ze0.q<Response> qVarH = qVarR0.H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.p
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.a1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setDeviceName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                ALCameraDevice ioTDevice2 = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                if (ioTDevice2 != null) {
                    ioTDevice2.setDeviceAlias(deviceAlias);
                }
                ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
            }
        };
        ze0.a aVarB0 = qVarH.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.a0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.b1(lVar2, obj);
            }
        }).b0();
        kotlin.jvm.internal.j.g(aVarB0, "fun setDeviceName(alias:…  .ignoreElements()\n    }");
        return aVarB0;
    }

    public final ze0.a c1(boolean enabled) {
        final String raw = OptionSwitch.INSTANCE.fromBoolean(enabled).getRaw();
        LedStatus ledStatus = this.mLedStatus;
        final LedStatus ledStatusCopy$default = ledStatus != null ? LedStatus.copy$default(ledStatus, null, 1, null) : null;
        ze0.a aVarL = t().k8(raw).k(t20.m.i()).b0().l(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.camerahub.g0
            @Override // df0.a
            public final void run() {
                CameraHubSettingRepository.d1(this.f66286a, raw);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setLedStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.h1(ledStatusCopy$default);
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.h0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.e1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun setLedStatus(enabled…tatus\n            }\n    }");
        return aVarM;
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    public ze0.q<Boolean> e(String timezone, String zoneId) {
        ze0.q<Response> qVarO0 = t().W8(timezone, zoneId).R0(jf0.a.c()).o0(bf0.a.a());
        final CameraHubSettingRepository$setTimezone$1 cameraHubSettingRepository$setTimezone$1 = new yf0.l<Response<?>, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setTimezone$1
            @Override // yf0.l
            public final Boolean invoke(Response<?> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarO0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.B1(cameraHubSettingRepository$setTimezone$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setTimezone…            .map { true }");
        return qVarI0;
    }

    public final ze0.a f1(LocationInfo locationInfo) {
        kotlin.jvm.internal.j.h(locationInfo, "locationInfo");
        ze0.a aVarB0 = t().q8(locationInfo).k(t20.m.o()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "cameraClient.setLocation…        .ignoreElements()");
        return aVarB0;
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    public ze0.q<Timezone> getTimeZone() {
        ze0.q<Response<Timezone>> qVarR0 = t().j4().R0(jf0.a.c());
        final AnonymousClass1 anonymousClass1 = new yf0.l<Response<Timezone>, Timezone>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository.getTimeZone.1
            @Override // yf0.l
            public final Timezone invoke(Response<Timezone> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.getResult();
            }
        };
        ze0.q<R> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.Q0(anonymousClass1, obj);
            }
        });
        final yf0.l<Timezone, pf0.j> lVar = new yf0.l<Timezone, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository.getTimeZone.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Timezone timezone) {
                invoke2(timezone);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Timezone timezone) {
                CameraHubSettingRepository.this.getSettingsData().setTimezone(timezone);
            }
        };
        ze0.q<Timezone> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.t
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.R0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "override fun getTimeZone… = it\n            }\n    }");
        return qVarG;
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    public void i(String str, String str2) {
        CameraHubSettingsData cameraHubSettingsData = this.settingsData;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        cameraHubSettingsData.setTimezone(new Timezone(str, str2));
    }

    public final ze0.q<Boolean> l1(List<String> deviceIdList) {
        return z().l(deviceIdList).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
    }

    @Override // com.tplink.libtapocameraapi.repo.ih
    public String m() {
        Timezone timezone = this.settingsData.getTimezone();
        if (timezone != null) {
            return timezone.getZoneId();
        }
        return null;
    }

    public final ze0.q<Boolean> m1(final RebootInfo rebootInfo) {
        kotlin.jvm.internal.j.h(rebootInfo, "rebootInfo");
        ze0.q qVarO0 = t().L8(rebootInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final CameraHubSettingRepository$setRebootSchedule$1 cameraHubSettingRepository$setRebootSchedule$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setRebootSchedule$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarO0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.n1(cameraHubSettingRepository$setRebootSchedule$1, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setRebootSchedule$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.getSettingsData().setRebootInfo(rebootInfo);
            }
        };
        ze0.q<Boolean> qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.n
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.o1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setRebootSchedule(re…tInfo\n            }\n    }");
        return qVarG;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final SirenConfig getMSirenConfig() {
        return this.mSirenConfig;
    }

    public final ze0.q<DeviceLoadInfo> p0() {
        ze0.q<R> qVarK = z().e().k(t20.m.i());
        final yf0.l<DeviceLoadInfo, pf0.j> lVar = new yf0.l<DeviceLoadInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getDeviceLoadInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceLoadInfo deviceLoadInfo) {
                invoke2(deviceLoadInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceLoadInfo deviceLoadInfo) {
                this.this$0.g1(deviceLoadInfo);
            }
        };
        ze0.q<DeviceLoadInfo> qVarR0 = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.z
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.q0(lVar, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getDeviceLoadInfo():…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final ze0.q<Boolean> p1(final SirenConfig config) {
        kotlin.jvm.internal.j.h(config, "config");
        SirenConfig sirenConfig = this.mSirenConfig;
        final SirenConfig sirenConfigCopy$default = sirenConfig != null ? SirenConfig.copy$default(sirenConfig, null, null, 0, 7, null) : null;
        ze0.q qVarR0 = z().f(config).k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.i1(config);
            }
        };
        ze0.q qVarH = qVarR0.H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.i
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.q1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenConfig$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.i1(sirenConfigCopy$default);
            }
        };
        ze0.q qVarE = qVarH.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.j
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.r1(lVar2, obj);
            }
        });
        final CameraHubSettingRepository$setSirenConfig$3 cameraHubSettingRepository$setSirenConfig$3 = new yf0.l<EmptyMap, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenConfig$3
            @Override // yf0.l
            public final Boolean invoke(EmptyMap it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.s1(cameraHubSettingRepository$setSirenConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun setSirenConfig(confi…      .map { true }\n    }");
        return qVarI0;
    }

    public final LiveData<DeviceLoadInfo> r0() {
        return this.deviceLoadInfoLiveData;
    }

    public final LiveData<LedStatus> s0() {
        return this.ledStatusLiveData;
    }

    public final ze0.q<NetworkConnectInfo> t0() {
        ze0.q<R> qVarK = t().D3().R0(jf0.a.c()).k(t20.m.i());
        final yf0.l<NetworkConnectInfo, pf0.j> lVar = new yf0.l<NetworkConnectInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getNetworkConnectionInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NetworkConnectInfo networkConnectInfo) {
                invoke2(networkConnectInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NetworkConnectInfo networkConnectInfo) {
                this.this$0.getSettingsData().setNetworkConnectInfo(networkConnectInfo);
            }
        };
        ze0.q<NetworkConnectInfo> qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.l
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.u0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getNetworkConnection… = it\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<SetSirenStatusResult> t1(final SirenStatusParams statusParams) {
        kotlin.jvm.internal.j.h(statusParams, "statusParams");
        SirenStatusResult sirenStatusResult = this.mSirenStatus;
        final SirenStatusResult sirenStatusResultCopy$default = sirenStatusResult != null ? SirenStatusResult.copy$default(sirenStatusResult, null, 0, 3, null) : null;
        ze0.q qVarR0 = z().h(statusParams).k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                CameraHubSettingRepository cameraHubSettingRepository = this.this$0;
                String status = statusParams.getStatus();
                Integer duration = statusParams.getDuration();
                cameraHubSettingRepository.j1(new SirenStatusResult(status, duration != null ? duration.intValue() : 0));
            }
        };
        ze0.q qVarH = qVarR0.H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.w
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.u1(lVar, obj);
            }
        });
        final yf0.l<SetSirenStatusResult, pf0.j> lVar2 = new yf0.l<SetSirenStatusResult, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SetSirenStatusResult setSirenStatusResult) {
                invoke2(setSirenStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SetSirenStatusResult setSirenStatusResult) {
                CameraHubSettingRepository cameraHubSettingRepository = this.this$0;
                String status = statusParams.getStatus();
                Integer timeLeft = setSirenStatusResult.getTimeLeft();
                cameraHubSettingRepository.j1(new SirenStatusResult(status, timeLeft != null ? timeLeft.intValue() : 0));
            }
        };
        ze0.q qVarG = qVarH.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.x
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.v1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.j1(sirenStatusResultCopy$default);
            }
        };
        ze0.q<SetSirenStatusResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.y
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.w1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setSirenStatus(statu…tatus\n            }\n    }");
        return qVarE;
    }

    public final ze0.q<Boolean> v0() {
        ze0.q qVarO0 = t().V3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<RebootInfo, pf0.j> lVar = new yf0.l<RebootInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getRebootConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RebootInfo rebootInfo) {
                invoke2(rebootInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RebootInfo rebootInfo) {
                if (rebootInfo != null) {
                    this.this$0.getSettingsData().setRebootInfo(rebootInfo);
                }
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.u
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingRepository.w0(lVar, obj);
            }
        });
        final CameraHubSettingRepository$getRebootConfig$2 cameraHubSettingRepository$getRebootConfig$2 = new yf0.l<RebootInfo, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getRebootConfig$2
            @Override // yf0.l
            public final Boolean invoke(RebootInfo it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.x0(cameraHubSettingRepository$getRebootConfig$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun getRebootConfig(): O…     }.map { true }\n    }");
        return qVarI0;
    }

    public final void x1(boolean z11) {
        SirenStatusParams sirenStatusParams = new SirenStatusParams(OptionSwitch.INSTANCE.fromBoolean(z11).getRaw(), null, null, null);
        io.reactivex.disposables.b bVar = this.mSetSirenStatusFromHomeDisposable;
        if (bVar != null) {
            bVar.dispose();
            this.mSetSirenStatusFromHomeDisposable = null;
        }
        if (!z11) {
            t1(sirenStatusParams).L0();
            return;
        }
        ze0.q<SetSirenStatusResult> qVarT1 = t1(sirenStatusParams);
        final CameraHubSettingRepository$setSirenStatusFromHome$2 cameraHubSettingRepository$setSirenStatusFromHome$2 = new CameraHubSettingRepository$setSirenStatusFromHome$2(this);
        ze0.q<R> qVarP = qVarT1.P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.y1(cameraHubSettingRepository$setSirenStatusFromHome$2, obj);
            }
        });
        final yf0.l<Long, ze0.t<? extends SirenStatusResult>> lVar = new yf0.l<Long, ze0.t<? extends SirenStatusResult>>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$setSirenStatusFromHome$3
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SirenStatusResult> invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.J0();
            }
        };
        this.mSetSirenStatusFromHomeDisposable = qVarP.P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.z1(lVar, obj);
            }
        }).L0();
    }

    public final ze0.q<Boolean> y0(final CameraComponent component) {
        kotlin.jvm.internal.j.h(component, "component");
        ze0.q qVarR0 = z().m(component).k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<CameraHubSettingComposite, Boolean> lVar = new yf0.l<CameraHubSettingComposite, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository$getSdCardStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(CameraHubSettingComposite response) {
                kotlin.jvm.internal.j.h(response, "response");
                if (component.hasComponent(ComponentType.SD_CARD)) {
                    this.V0(response);
                }
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingRepository.z0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun getSdCardStatus(comp… true\n            }\n    }");
        return qVarI0;
    }
}
