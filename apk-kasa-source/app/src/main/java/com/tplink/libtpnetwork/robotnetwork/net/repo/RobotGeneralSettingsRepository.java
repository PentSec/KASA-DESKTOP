package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.AreaUnit;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CurrentVoiceLanguage;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DelWirelessConnectedItem;
import com.tplink.libtpnetwork.robotnetwork.datamodel.LedInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.LedInfoResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SignedUrl;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoiceDownloadState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoiceLanguageParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackages;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VolumeParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VolumeResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedList;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessScanInfoResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotGeneralSettingsRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 g2\u00020\u0001:\u0001hB\u000f\u0012\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002J\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002J\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f0\u0002J\u0014\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f0\u0002J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0012J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0018\u001a\u00020\u0007J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u001a\u001a\u00020\u0007J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0012J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0012J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010'\u001a\u00020 J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0012J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00122\u0006\u0010+\u001a\u00020 J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0012J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\u001c\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f0\u00122\u0006\u00103\u001a\u000202J\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\u000e\u00108\u001a\u0002072\u0006\u0010\u001a\u001a\u00020\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0003098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0003098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0007098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010;R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u0007098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010;R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010;R\"\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010;R\"\u0010L\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010;R!\u0010Q\u001a\b\u0012\u0004\u0012\u00020)0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR!\u0010U\u001a\b\u0012\u0004\u0012\u00020)0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u0010TR!\u0010X\u001a\b\u0012\u0004\u0012\u00020%0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010N\u001a\u0004\bW\u0010PR!\u0010[\u001a\b\u0012\u0004\u0012\u00020%0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010N\u001a\u0004\bZ\u0010TR!\u0010_\u001a\b\u0012\u0004\u0012\u00020 098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010N\u001a\u0004\b]\u0010^R!\u0010b\u001a\b\u0012\u0004\u0012\u00020 0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b`\u0010N\u001a\u0004\ba\u0010T¨\u0006i"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "Landroidx/lifecycle/LiveData;", "", "T2", "m3", "a3", "", "u3", "S2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "A3", "", "z3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "P2", "buttonLed", "statusLed", "Lze0/q;", "O3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/LedInfoResult;", "X2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VolumeResult;", "r3", "volume", "V3", "areaUnit", "L3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/AreaUnit;", "Q2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CurrentVoiceLanguage;", "V2", "", FFmpegMediaMetadataRetriever.METADATA_KEY_LANGUAGE, "url", "md5", "S3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoiceDownloadState;", "n3", "ssid", "N2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackages;", "h3", "voicePackageId", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SignedUrl;", "e3", "x3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedList;", "v3", "b3", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/params/WirelessScanInfoParams;", "params", "B3", "J3", "H3", "Lpf0/j;", "Y3", "Landroidx/lifecycle/MutableLiveData;", "o", "Landroidx/lifecycle/MutableLiveData;", "buttonLedLiveData", "p", "statusLedLiveData", "Landroidx/lifecycle/MediatorLiveData;", "q", "Landroidx/lifecycle/MediatorLiveData;", "ledResultLiveData", "r", "volumeLiveData", "s", "areaUnitLiveData", "t", "wirelessLiveData", "u", "wirelessListLiveData", "v", "apListLiveData", "w", "Lpf0/f;", "F3", "()Landroidx/lifecycle/MediatorLiveData;", "_robotVoicePackagesLiveData", "x", "l3", "()Landroidx/lifecycle/LiveData;", "robotVoicePackagesLiveData", "y", "G3", "_voiceDownloadStateLiveData", "z", "q3", "voiceDownloadStateLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "E3", "()Landroidx/lifecycle/MutableLiveData;", "_currentLanguageLiveData", "B", "U2", "currentLanguageLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "C", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotGeneralSettingsRepository extends RobotRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f _currentLanguageLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f currentLanguageLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> buttonLedLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> statusLedLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> ledResultLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> volumeLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> areaUnitLiveData;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<WirelessConnectedStatus> wirelessLiveData;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<WirelessConnectedStatus>> wirelessListLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<WirelessScanInfoBean>> apListLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f _robotVoicePackagesLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotVoicePackagesLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f _voiceDownloadStateLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f voiceDownloadStateLiveData;

    /* JADX INFO: compiled from: RobotGeneralSettingsRepository.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository$b", "Ldf0/l;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessScanInfoResult;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "result", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements df0.l<WirelessScanInfoResult, List<? extends WirelessScanInfoBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<WirelessScanInfoBean> f70784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WirelessScanInfoParams f70785b;

        b(List<WirelessScanInfoBean> list, WirelessScanInfoParams wirelessScanInfoParams) {
            this.f70784a = list;
            this.f70785b = wirelessScanInfoParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<WirelessScanInfoBean> apply(WirelessScanInfoResult result) throws CloudException {
            kotlin.jvm.internal.j.h(result, "result");
            int sum = result.getSum();
            if (sum == 0) {
                return new ArrayList();
            }
            if (this.f70784a.size() >= sum) {
                return this.f70784a;
            }
            List<WirelessScanInfoBean> apList = result.getApList();
            if (apList != null) {
                List<WirelessScanInfoBean> list = apList;
                if (!list.isEmpty()) {
                    this.f70784a.addAll(list);
                }
            }
            if (this.f70784a.size() >= sum) {
                return this.f70784a;
            }
            this.f70785b.setStartIndex(this.f70784a.size());
            throw new CloudException(-2, "retry_get_data");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotGeneralSettingsRepository(TPRobotDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.buttonLedLiveData = new MutableLiveData<>();
        this.statusLedLiveData = new MutableLiveData<>();
        this.ledResultLiveData = new MediatorLiveData<>();
        this.volumeLiveData = new MutableLiveData<>();
        this.areaUnitLiveData = new MutableLiveData<>();
        this.wirelessLiveData = new MutableLiveData<>();
        this.wirelessListLiveData = new MutableLiveData<>();
        this.apListLiveData = new MutableLiveData<>();
        this._robotVoicePackagesLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<VoicePackages>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$_robotVoicePackagesLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<VoicePackages> invoke() {
                return new MediatorLiveData<>();
            }
        });
        this.robotVoicePackagesLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<VoicePackages>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$robotVoicePackagesLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<VoicePackages> invoke() {
                return this.this$0.F3();
            }
        });
        this._voiceDownloadStateLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<VoiceDownloadState>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$_voiceDownloadStateLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<VoiceDownloadState> invoke() {
                return new MediatorLiveData<>();
            }
        });
        this.voiceDownloadStateLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<VoiceDownloadState>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$voiceDownloadStateLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<VoiceDownloadState> invoke() {
                return this.this$0.G3();
            }
        });
        this._currentLanguageLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$_currentLanguageLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.currentLanguageLiveData = kotlin.b.b(new yf0.a<MutableLiveData<String>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$currentLanguageLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<String> invoke() {
                return this.this$0.E3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<String> E3() {
        return (MutableLiveData) this._currentLanguageLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<VoicePackages> F3() {
        return (MediatorLiveData) this._robotVoicePackagesLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediatorLiveData<VoiceDownloadState> G3() {
        return (MediatorLiveData) this._voiceDownloadStateLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean I3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean N3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean W3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean d3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SignedUrl f3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (SignedUrl) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePackages i3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (VoicePackages) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<WirelessConnectedStatus> A3() {
        return this.wirelessLiveData;
    }

    public final ze0.q<List<WirelessScanInfoBean>> B3(WirelessScanInfoParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q qVarI0 = q0(new Request(Method.SCAN_AP_LIST, params), WirelessScanInfoResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new b(new ArrayList(), params));
        final RobotGeneralSettingsRepository$getWirelessScanInfo$2 robotGeneralSettingsRepository$getWirelessScanInfo$2 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getWirelessScanInfo$2
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
            @Override // yf0.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean invoke(java.lang.Throwable r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "throwable"
                    kotlin.jvm.internal.j.h(r3, r0)
                    boolean r0 = r3 instanceof com.tplink.cloud.define.CloudException
                    if (r0 == 0) goto L20
                    com.tplink.cloud.define.CloudException r3 = (com.tplink.cloud.define.CloudException) r3
                    int r0 = r3.getErrCode()
                    r1 = -2
                    if (r1 != r0) goto L20
                    java.lang.String r0 = "retry_get_data"
                    java.lang.String r3 = r3.getMsg()
                    boolean r3 = kotlin.jvm.internal.j.c(r0, r3)
                    if (r3 == 0) goto L20
                    r3 = 1
                    goto L21
                L20:
                    r3 = 0
                L21:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getWirelessScanInfo$2.invoke(java.lang.Throwable):java.lang.Boolean");
            }
        };
        ze0.q qVarB0 = qVarI0.B0(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m1
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotGeneralSettingsRepository.C3(robotGeneralSettingsRepository$getWirelessScanInfo$2, obj);
            }
        });
        final yf0.l<List<? extends WirelessScanInfoBean>, pf0.j> lVar = new yf0.l<List<? extends WirelessScanInfoBean>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getWirelessScanInfo$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends WirelessScanInfoBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends WirelessScanInfoBean> list) {
                this.this$0.apListLiveData.setValue(list);
            }
        };
        ze0.q<List<WirelessScanInfoBean>> qVarG = qVarB0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.D3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getWirelessScanInfo(… = it\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> H3() {
        ze0.q qVarK = q0(new Request(Method.DEVICE_RESET, new ResetParams(ResetParams.ON_BOARDING)), Void.class, null).k(e90.g.j());
        final RobotGeneralSettingsRepository$goOnBoarding$1 robotGeneralSettingsRepository$goOnBoarding$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$goOnBoarding$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.I3(robotGeneralSettingsRepository$goOnBoarding$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> J3() {
        ze0.q qVarK = q0(new Request(Method.DEVICE_RESET, new ResetParams(ResetParams.WIFI)), Void.class, null).k(e90.g.j());
        final RobotGeneralSettingsRepository$resetNetwork$1 robotGeneralSettingsRepository$resetNetwork$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$resetNetwork$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.K3(robotGeneralSettingsRepository$resetNetwork$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> L3(final int areaUnit) {
        Request request = new Request(Method.SET_AREA_UNIT, new AreaUnit(areaUnit));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotGeneralSettingsRepository$setAreaUnit$1 robotGeneralSettingsRepository$setAreaUnit$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setAreaUnit$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.N3(robotGeneralSettingsRepository$setAreaUnit$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setAreaUnit$2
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
                this.this$0.areaUnitLiveData.setValue(Integer.valueOf(areaUnit));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.M3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setAreaUnit(areaUnit…aUnit\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> N2(String ssid) {
        kotlin.jvm.internal.j.h(ssid, "ssid");
        Request request = new Request(Method.DEL_WIRELESS_CONNECTED_ITEM, new DelWirelessConnectedItem(ssid));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotGeneralSettingsRepository$delWirelessConnectedItem$1 robotGeneralSettingsRepository$delWirelessConnectedItem$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$delWirelessConnectedItem$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.O2(robotGeneralSettingsRepository$delWirelessConnectedItem$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "postSingle(request, Void…dSchedulers.mainThread())");
        return qVarO0;
    }

    public final ze0.q<Boolean> O3(final boolean buttonLed, final boolean statusLed) {
        Request request = new Request(Method.SET_LED_INFO, new LedInfoParams(buttonLed, statusLed));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotGeneralSettingsRepository$setLedInfo$1 robotGeneralSettingsRepository$setLedInfo$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setLedInfo$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.P3(robotGeneralSettingsRepository$setLedInfo$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setLedInfo$2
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
                this.this$0.buttonLedLiveData.setValue(Boolean.valueOf(buttonLed));
                this.this$0.statusLedLiveData.setValue(Boolean.valueOf(statusLed));
                this.this$0.ledResultLiveData.setValue(Boolean.TRUE);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.Q3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setLedInfo$3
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
                this.this$0.ledResultLiveData.setValue(Boolean.FALSE);
            }
        };
        ze0.q<Boolean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.R3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setLedInfo(buttonLed…false\n            }\n    }");
        return qVarE;
    }

    public final LiveData<List<WirelessScanInfoBean>> P2() {
        return this.apListLiveData;
    }

    public final ze0.q<AreaUnit> Q2() {
        ze0.q qVarO0 = q0(new Request(Method.GET_AREA_UNIT, (Object) null), AreaUnit.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<AreaUnit, pf0.j> lVar = new yf0.l<AreaUnit, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getAreaUnit$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AreaUnit areaUnit) {
                invoke2(areaUnit);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AreaUnit areaUnit) {
                this.this$0.areaUnitLiveData.setValue(Integer.valueOf(areaUnit.getAreaUnit()));
            }
        };
        ze0.q<AreaUnit> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.R2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getAreaUnit(): Obser…aUnit\n            }\n    }");
        return qVarG;
    }

    public final LiveData<Integer> S2() {
        return this.areaUnitLiveData;
    }

    public final ze0.q<Boolean> S3(String language, String url, String md5) {
        kotlin.jvm.internal.j.h(language, "language");
        kotlin.jvm.internal.j.h(url, "url");
        kotlin.jvm.internal.j.h(md5, "md5");
        ze0.q qVarK = q0(new Request(Method.SET_VOICE_LANGUAGE, new VoiceLanguageParams(language, url, md5)), Void.class, EnumRobotTransportType.IOT_REMOTE).k(e90.g.j());
        final RobotGeneralSettingsRepository$setVoiceLanguage$1 robotGeneralSettingsRepository$setVoiceLanguage$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setVoiceLanguage$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarR0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.T3(robotGeneralSettingsRepository$setVoiceLanguage$1, obj);
            }
        }).R0(jf0.a.c());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setVoiceLanguage$2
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
                this.this$0.G3().postValue(new VoiceDownloadState(0, 4, 1, null));
            }
        };
        ze0.q<Boolean> qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.U3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setVoiceLanguage(lan…sult)\n            }\n    }");
        return qVarE;
    }

    public final LiveData<Boolean> T2() {
        return this.buttonLedLiveData;
    }

    public final LiveData<String> U2() {
        return (LiveData) this.currentLanguageLiveData.getValue();
    }

    public final ze0.q<CurrentVoiceLanguage> V2() {
        ze0.q qVarR0 = q0(new Request(Method.GET_CURRENT_VOICE_LANGUAGE, (Object) null), CurrentVoiceLanguage.class, EnumRobotTransportType.IOT_REMOTE).k(e90.g.g()).R0(jf0.a.c());
        final yf0.l<CurrentVoiceLanguage, pf0.j> lVar = new yf0.l<CurrentVoiceLanguage, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getCurrentVoiceLanguage$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CurrentVoiceLanguage currentVoiceLanguage) {
                invoke2(currentVoiceLanguage);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CurrentVoiceLanguage currentVoiceLanguage) {
                this.this$0.E3().postValue(currentVoiceLanguage.getName());
            }
        };
        ze0.q<CurrentVoiceLanguage> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.W2(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getCurrentVoiceLangu…name)\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<Boolean> V3(final int volume) {
        Request request = new Request(Method.SET_VOLUME, new VolumeParams(volume));
        ze0.q qVarK = q0(request, Void.class, null).k(e90.g.k(request));
        final RobotGeneralSettingsRepository$setVolume$1 robotGeneralSettingsRepository$setVolume$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setVolume$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarO0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.W3(robotGeneralSettingsRepository$setVolume$1, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$setVolume$2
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
                this.this$0.volumeLiveData.setValue(Integer.valueOf(volume));
            }
        };
        ze0.q<Boolean> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.X3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun setVolume(volume: In…olume\n            }\n    }");
        return qVarG;
    }

    public final ze0.q<LedInfoResult> X2() {
        ze0.q qVarO0 = q0(new Request(Method.GET_LED_INFO, (Object) null), LedInfoResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<LedInfoResult, pf0.j> lVar = new yf0.l<LedInfoResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getLedInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoResult ledInfoResult) {
                invoke2(ledInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoResult ledInfoResult) {
                this.this$0.buttonLedLiveData.setValue(Boolean.valueOf(ledInfoResult.getButtonLed()));
                this.this$0.statusLedLiveData.setValue(Boolean.valueOf(ledInfoResult.getStatusLed()));
                this.this$0.ledResultLiveData.setValue(Boolean.TRUE);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.Y2(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getLedInfo$2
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
                this.this$0.ledResultLiveData.setValue(Boolean.FALSE);
            }
        };
        ze0.q<LedInfoResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.Z2(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getLedInfo(): Observ…false\n            }\n    }");
        return qVarE;
    }

    public final void Y3(int i11) {
        this.areaUnitLiveData.postValue(Integer.valueOf(i11));
    }

    public final LiveData<Boolean> a3() {
        return this.ledResultLiveData;
    }

    public final ze0.q<Boolean> b3() {
        Request<MultipleRequest> request = new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(kotlin.collections.r.l(new Request(Method.GET_VOLUME, (Object) null), new Request(Method.GET_AREA_UNIT, (Object) null), new Request(Method.GET_WIRELESS_CONNECTED_LIST, (Object) null), new Request(Method.GET_WIRELESS_CONNECTED_STATUS, (Object) null), new Request(Method.GET_CURRENT_VOICE_LANGUAGE, (Object) null))));
        ze0.q qVarR0 = m0(request).k(e90.g.i(request)).R0(jf0.a.c());
        final yf0.l<Response<MultipleResponse>, pf0.j> lVar = new yf0.l<Response<MultipleResponse>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getMultipleData$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Response<MultipleResponse> response) {
                invoke2(response);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<MultipleResponse> response) {
                List<Response<?>> responses;
                CurrentVoiceLanguage currentVoiceLanguage;
                MultipleResponse result = response.getResult();
                if (result != null) {
                    if (!response.isSuccess()) {
                        result = null;
                    }
                    if (result == null || (responses = result.getResponses()) == null) {
                        return;
                    }
                    RobotGeneralSettingsRepository robotGeneralSettingsRepository = this.this$0;
                    Iterator<T> it = responses.iterator();
                    while (it.hasNext()) {
                        Response response2 = (Response) it.next();
                        String method = response2.getMethod();
                        if (kotlin.jvm.internal.j.c(method, Method.GET_VOLUME.getValue())) {
                            VolumeResult volumeResult = (VolumeResult) e90.g.p(response2.getResult(), VolumeResult.class);
                            if (volumeResult != null) {
                                robotGeneralSettingsRepository.volumeLiveData.postValue(Integer.valueOf(volumeResult.getVolume()));
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_AREA_UNIT.getValue())) {
                            AreaUnit areaUnit = (AreaUnit) e90.g.p(response2.getResult(), AreaUnit.class);
                            if (areaUnit != null) {
                                robotGeneralSettingsRepository.areaUnitLiveData.postValue(Integer.valueOf(areaUnit.getAreaUnit()));
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_WIRELESS_CONNECTED_LIST.getValue())) {
                            WirelessConnectedList wirelessConnectedList = (WirelessConnectedList) e90.g.p(response2.getResult(), WirelessConnectedList.class);
                            if (wirelessConnectedList != null) {
                                robotGeneralSettingsRepository.wirelessListLiveData.postValue(wirelessConnectedList.getConnectedList());
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_WIRELESS_CONNECTED_STATUS.getValue())) {
                            WirelessConnectedStatus wirelessConnectedStatus = (WirelessConnectedStatus) e90.g.p(response2.getResult(), WirelessConnectedStatus.class);
                            if (wirelessConnectedStatus != null) {
                                robotGeneralSettingsRepository.wirelessLiveData.postValue(wirelessConnectedStatus);
                            }
                        } else if (kotlin.jvm.internal.j.c(method, Method.GET_CURRENT_VOICE_LANGUAGE.getValue()) && (currentVoiceLanguage = (CurrentVoiceLanguage) e90.g.p(response2.getResult(), CurrentVoiceLanguage.class)) != null) {
                            robotGeneralSettingsRepository.E3().postValue(currentVoiceLanguage.getName());
                        }
                    }
                }
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.c3(lVar, obj);
            }
        });
        final RobotGeneralSettingsRepository$getMultipleData$2 robotGeneralSettingsRepository$getMultipleData$2 = new yf0.l<Response<MultipleResponse>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getMultipleData$2
            @Override // yf0.l
            public final Boolean invoke(Response<MultipleResponse> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.d3(robotGeneralSettingsRepository$getMultipleData$2, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getMultipleData(): O…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<SignedUrl> e3(String voicePackageId) {
        kotlin.jvm.internal.j.h(voicePackageId, "voicePackageId");
        ze0.q<com.tplink.iot.cloud.bean.robot.SignedUrl> qVarH0 = this.f70843b.h0(((TPRobotDeviceContext) this.mThingContext).getThingUrl(), voicePackageId);
        final RobotGeneralSettingsRepository$getRobotVoicePackageUrl$1 robotGeneralSettingsRepository$getRobotVoicePackageUrl$1 = new yf0.l<com.tplink.iot.cloud.bean.robot.SignedUrl, SignedUrl>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getRobotVoicePackageUrl$1
            @Override // yf0.l
            public final SignedUrl invoke(com.tplink.iot.cloud.bean.robot.SignedUrl it) {
                kotlin.jvm.internal.j.h(it, "it");
                return SignedUrl.INSTANCE.createFromCloudModel(it);
            }
        };
        ze0.q<R> qVarI0 = qVarH0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r1
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.f3(robotGeneralSettingsRepository$getRobotVoicePackageUrl$1, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getRobotVoicePackageUrl$2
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
                this.this$0.G3().postValue(new VoiceDownloadState(0, 4, 1, null));
                qb0.a.g("RobotGeneralSettingsRepository", th2, "getRobotVoicePackageUrl: ", new Object[0]);
            }
        };
        ze0.q<SignedUrl> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.g3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getRobotVoicePackage…l: \")\n            }\n    }");
        return qVarE;
    }

    public final ze0.q<VoicePackages> h3() {
        ze0.q<com.tplink.iot.cloud.bean.robot.VoicePackages> qVarI0 = this.f70843b.i0(((TPRobotDeviceContext) this.mThingContext).getThingUrl());
        final RobotGeneralSettingsRepository$getRobotVoicePackages$1 robotGeneralSettingsRepository$getRobotVoicePackages$1 = new yf0.l<com.tplink.iot.cloud.bean.robot.VoicePackages, VoicePackages>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getRobotVoicePackages$1
            @Override // yf0.l
            public final VoicePackages invoke(com.tplink.iot.cloud.bean.robot.VoicePackages it) {
                kotlin.jvm.internal.j.h(it, "it");
                return VoicePackages.INSTANCE.createFromCloudModel(it);
            }
        };
        ze0.q<R> qVarI02 = qVarI0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotGeneralSettingsRepository.i3(robotGeneralSettingsRepository$getRobotVoicePackages$1, obj);
            }
        });
        final yf0.l<VoicePackages, pf0.j> lVar = new yf0.l<VoicePackages, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getRobotVoicePackages$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(VoicePackages voicePackages) {
                invoke2(voicePackages);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(VoicePackages voicePackages) {
                this.this$0.F3().postValue(voicePackages);
            }
        };
        ze0.q qVarG = qVarI02.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.j3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getRobotVoicePackages$3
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
                this.this$0.G3().postValue(new VoiceDownloadState(0, 4, 1, null));
                qb0.a.g("RobotGeneralSettingsRepository", th2, "getRobotVoicePackages: ", new Object[0]);
            }
        };
        ze0.q<VoicePackages> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.k3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getRobotVoicePackage…s: \")\n            }\n    }");
        return qVarE;
    }

    public final LiveData<VoicePackages> l3() {
        return (LiveData) this.robotVoicePackagesLiveData.getValue();
    }

    public final LiveData<Boolean> m3() {
        return this.statusLedLiveData;
    }

    public final ze0.q<VoiceDownloadState> n3() {
        ze0.q qVarR0 = q0(new Request(Method.GET_VOICE_DOWNLOAD_STATE, (Object) null), VoiceDownloadState.class, EnumRobotTransportType.IOT_REMOTE).k(e90.g.g()).R0(jf0.a.c());
        final yf0.l<VoiceDownloadState, pf0.j> lVar = new yf0.l<VoiceDownloadState, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getVoiceDownloadState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(VoiceDownloadState voiceDownloadState) {
                invoke2(voiceDownloadState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(VoiceDownloadState voiceDownloadState) {
                this.this$0.G3().postValue(voiceDownloadState);
                qb0.a.d("RobotGeneralSettingsRepository", "getVoiceDownloadState: " + voiceDownloadState);
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.o3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getVoiceDownloadState$2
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
                this.this$0.G3().postValue(new VoiceDownloadState(0, 4, 1, null));
                qb0.a.d("RobotGeneralSettingsRepository", "getVoiceDownloadState: " + th2);
            }
        };
        ze0.q<VoiceDownloadState> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.p3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getVoiceDownloadStat…$it\")\n            }\n    }");
        return qVarE;
    }

    public final LiveData<VoiceDownloadState> q3() {
        return (LiveData) this.voiceDownloadStateLiveData.getValue();
    }

    public final ze0.q<VolumeResult> r3() {
        ze0.q qVarO0 = q0(new Request(Method.GET_VOLUME, (Object) null), VolumeResult.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<VolumeResult, pf0.j> lVar = new yf0.l<VolumeResult, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getVolume$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(VolumeResult volumeResult) {
                invoke2(volumeResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(VolumeResult volumeResult) {
                this.this$0.volumeLiveData.setValue(Integer.valueOf(volumeResult.getVolume()));
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.s3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getVolume$2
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
                this.this$0.volumeLiveData.setValue(-1);
            }
        };
        ze0.q<VolumeResult> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.t3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getVolume(): Observa… = -1\n            }\n    }");
        return qVarE;
    }

    public final LiveData<Integer> u3() {
        return this.volumeLiveData;
    }

    public final ze0.q<WirelessConnectedList> v3() {
        ze0.q qVarR0 = q0(new Request(Method.GET_WIRELESS_CONNECTED_LIST, (Object) null), WirelessConnectedList.class, null).k(e90.g.g()).R0(jf0.a.c());
        final yf0.l<WirelessConnectedList, pf0.j> lVar = new yf0.l<WirelessConnectedList, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getWirelessConnectedList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WirelessConnectedList wirelessConnectedList) {
                invoke2(wirelessConnectedList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WirelessConnectedList wirelessConnectedList) {
                this.this$0.wirelessListLiveData.postValue(wirelessConnectedList.getConnectedList());
            }
        };
        ze0.q<WirelessConnectedList> qVarO0 = qVarR0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.w3(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getWirelessConnected…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<WirelessConnectedStatus> x3() {
        ze0.q qVarO0 = q0(new Request(Method.GET_WIRELESS_CONNECTED_STATUS, (Object) null), WirelessConnectedStatus.class, null).k(e90.g.g()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<WirelessConnectedStatus, pf0.j> lVar = new yf0.l<WirelessConnectedStatus, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository$getWirelessConnectedStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WirelessConnectedStatus wirelessConnectedStatus) {
                invoke2(wirelessConnectedStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WirelessConnectedStatus wirelessConnectedStatus) {
                this.this$0.wirelessLiveData.setValue(wirelessConnectedStatus);
            }
        };
        ze0.q<WirelessConnectedStatus> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingsRepository.y3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getWirelessConnected… = it\n            }\n    }");
        return qVarG;
    }

    public final LiveData<List<WirelessConnectedStatus>> z3() {
        return this.wirelessListLiveData;
    }
}
