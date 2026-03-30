package com.tplink.iot.dailysummary.network;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.dailysummary.network.bean.common.SummaryCanaryEnable;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.dailysummary.network.bean.params.CancelCreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.CreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.DeleteSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.SummaryCreateEventParams;
import com.tplink.iot.dailysummary.network.bean.params.SummaryCreateProgressParams;
import com.tplink.iot.dailysummary.network.bean.result.RecentSummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryClipInfoResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryEventIdResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryListCreateResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.dailysummary.network.bean.result.SummarySupportResult;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.libiotcloud.repository.AppUrlRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplinkra.db.android.model.Location;
import eq.c;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: DailySummaryRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ~2\u00020\u0001:\u0001\u007fB\u000f\u0012\u0006\u0010{\u001a\u00020z¢\u0006\u0004\b|\u0010}J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\r\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002J!\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J!\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J!\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$J \u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u0002J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u000fJ\"\u0010/\u001a\b\u0012\u0004\u0012\u00020.0$2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0006J&\u00103\u001a\b\u0012\u0004\u0012\u0002020$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u000f2\b\b\u0002\u00101\u001a\u00020\u000bJ\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002J\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00140$2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u00109\u001a\u0002082\u0006\u00107\u001a\u000206J\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020;0$2\u0006\u00107\u001a\u00020:J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020;0$2\u0006\u00107\u001a\u00020=J\u000e\u0010@\u001a\u0002082\u0006\u00107\u001a\u00020?J$\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u0002R\u001e\u0010G\u001a\n D*\u0004\u0018\u00010C0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010N\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0016\u0010Q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010IRC\u0010Z\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00120Tj\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0012`U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R!\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00140^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010W\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010W\u001a\u0004\be\u0010fR\u0016\u0010j\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010IR\u0016\u0010n\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010IR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010\\RC\u0010s\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00060Tj\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0006`U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010W\u001a\u0004\br\u0010YRC\u0010v\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060Tj\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010W\u001a\u0004\bu\u0010YR7\u0010y\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002060Tj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000206`U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010W\u001a\u0004\bx\u0010Y¨\u0006\u0080\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/network/DailySummaryRepository;", "Lcom/tplink/libiotcloud/repository/AppUrlRepository;", "", "deviceId", "Lpf0/j;", "i0", "", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryResult;", "list", "d1", "W0", "", "V0", "w0", "v0", "", "C0", "t0", "Landroidx/lifecycle/MutableLiveData;", "M0", "Leq/c;", "U0", "R0", "date", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClip;", "Q0", "canCreate", "X0", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "s0", "showEntrance", "Z0", "G0", "needUpdate", "Y0", "u0", "Lze0/q;", "J0", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "device", Location.TIMEZONE, "a0", "maxSize", "n0", "Lcom/tplink/iot/dailysummary/network/bean/params/SummaryCreateEventParams;", "dateEventIdList", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryListCreateResult;", "X", "size", "needCache", "Lcom/tplink/iot/dailysummary/network/bean/result/RecentSummaryListResult;", "D0", "H0", "S0", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryConfig;", "params", "Lze0/a;", "a1", "Lcom/tplink/iot/dailysummary/network/bean/params/CreateSummaryParams;", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryEventIdResult;", "e0", "Lcom/tplink/iot/dailysummary/network/bean/params/CancelCreateSummaryParams;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/iot/dailysummary/network/bean/params/DeleteSummaryParams;", "g0", "uuid", "N0", "Lcom/tplink/iot/dailysummary/network/a;", "kotlin.jvm.PlatformType", "n", "Lcom/tplink/iot/dailysummary/network/a;", "mDailySummaryApi", "o", "Z", "mUserSupportDailySummary", "p", "mDdeviceSupportDailySummary", "q", "mDeviceNeedUpdate", "r", "I", "mPrivacyStatus", "s", "mDailySummaryInit", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "t", "Lpf0/f;", "A0", "()Ljava/util/HashMap;", "mSummarySettingLiveDataMap", "u", "Landroidx/lifecycle/MutableLiveData;", "mSummaryCanaryEnableLiveData", "Lio/reactivex/subjects/c;", "v", "B0", "()Lio/reactivex/subjects/c;", "mSummarySettingSubject", "Ljava/util/concurrent/atomic/AtomicBoolean;", "w", "x0", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "mGettingSummaryConfig", "x", "Ljava/lang/String;", "mDeviceIdCache", "y", "mShowDailySummaryEntranceCache", "z", "mDailySummaryNeedUpdateCache", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mDailySummaryCanCreateCacheLiveData", "B", "y0", "mSummaryClipListMap", "C", "z0", "mSummaryListResultCacheMap", "D", "getMSummaryConfigCacheMap", "mSummaryConfigCacheMap", "Lzp/a;", "accountContext", "<init>", "(Lzp/a;)V", ExifInterface.LONGITUDE_EAST, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DailySummaryRepository extends AppUrlRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mDailySummaryCanCreateCacheLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f mSummaryClipListMap;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final pf0.f mSummaryListResultCacheMap;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final pf0.f mSummaryConfigCacheMap;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private a mDailySummaryApi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mUserSupportDailySummary;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mDdeviceSupportDailySummary;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mDeviceNeedUpdate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mPrivacyStatus;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mDailySummaryInit;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSummarySettingLiveDataMap;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> mSummaryCanaryEnableLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSummarySettingSubject;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGettingSummaryConfig;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdCache;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean mShowDailySummaryEntranceCache;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean mDailySummaryNeedUpdateCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailySummaryRepository(zp.a accountContext) {
        super(accountContext);
        kotlin.jvm.internal.j.h(accountContext, "accountContext");
        this.mDailySummaryApi = (a) accountContext.p().w1(a.class);
        this.mSummarySettingLiveDataMap = kotlin.b.b(new yf0.a<HashMap<String, MutableLiveData<eq.c>>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mSummarySettingLiveDataMap$2
            @Override // yf0.a
            public final HashMap<String, MutableLiveData<eq.c>> invoke() {
                return new HashMap<>();
            }
        });
        this.mSummaryCanaryEnableLiveData = new MutableLiveData<>();
        this.mSummarySettingSubject = kotlin.b.b(new yf0.a<PublishSubject<eq.c>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mSummarySettingSubject$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PublishSubject<eq.c> invoke() {
                return PublishSubject.x1();
            }
        });
        this.mGettingSummaryConfig = kotlin.b.b(new yf0.a<AtomicBoolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mGettingSummaryConfig$2
            @Override // yf0.a
            public final AtomicBoolean invoke() {
                return new AtomicBoolean(false);
            }
        });
        this.mDeviceIdCache = "";
        this.mDailySummaryCanCreateCacheLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.mSummaryClipListMap = kotlin.b.b(new yf0.a<HashMap<String, List<? extends SummaryClip>>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mSummaryClipListMap$2
            @Override // yf0.a
            public final HashMap<String, List<? extends SummaryClip>> invoke() {
                return new HashMap<>();
            }
        });
        this.mSummaryListResultCacheMap = kotlin.b.b(new yf0.a<HashMap<String, List<? extends SummaryResult>>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mSummaryListResultCacheMap$2
            @Override // yf0.a
            public final HashMap<String, List<? extends SummaryResult>> invoke() {
                return new HashMap<>();
            }
        });
        this.mSummaryConfigCacheMap = kotlin.b.b(new yf0.a<HashMap<String, SummaryConfig>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$mSummaryConfigCacheMap$2
            @Override // yf0.a
            public final HashMap<String, SummaryConfig> invoke() {
                return new HashMap<>();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, MutableLiveData<eq.c>> A0() {
        return (HashMap) this.mSummarySettingLiveDataMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.reactivex.subjects.c<eq.c> B0() {
        Object value = this.mSummarySettingSubject.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mSummarySettingSubject>(...)");
        return (io.reactivex.subjects.c) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t I0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t K0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t O0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void W0(String str) {
        if (str == null || kotlin.jvm.internal.j.c(this.mDeviceIdCache, str)) {
            return;
        }
        this.mUserSupportDailySummary = false;
        this.mDdeviceSupportDailySummary = false;
        this.mDeviceNeedUpdate = false;
        this.mPrivacyStatus = 0;
        this.mDailySummaryInit = false;
        this.mDeviceIdCache = str;
        this.mDailySummaryCanCreateCacheLiveData.setValue(Boolean.FALSE);
        this.mShowDailySummaryEntranceCache = false;
        this.mDailySummaryNeedUpdateCache = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e b1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(SummaryConfig params, DailySummaryRepository this$0) {
        pf0.j jVar;
        kotlin.jvm.internal.j.h(params, "$params");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        eq.c cVarA = eq.c.INSTANCE.a(params);
        MutableLiveData<eq.c> mutableLiveData = this$0.A0().get(params.getDeviceId());
        if (mutableLiveData != null) {
            mutableLiveData.postValue(cVarA);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            HashMap<String, MutableLiveData<eq.c>> mapA0 = this$0.A0();
            String deviceId = params.getDeviceId();
            kotlin.jvm.internal.j.g(deviceId, "params.deviceId");
            mapA0.put(deviceId, new MutableLiveData<>(cVarA));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d1(String str, List<? extends SummaryResult> list) {
        if (str != null) {
            z0().put(str, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e h0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(final String str) {
        ze0.q<String> qVarF = f();
        final yf0.l<String, Boolean> lVar = new yf0.l<String, Boolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$doGetSummarySetting$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(!this.this$0.x0().get());
            }
        };
        ze0.q<String> qVarR0 = qVarF.N(new df0.n() { // from class: com.tplink.iot.dailysummary.network.p
            @Override // df0.n
            public final boolean test(Object obj) {
                return DailySummaryRepository.j0(lVar, obj);
            }
        }).R0(jf0.a.c());
        final yf0.l<String, ze0.t<? extends SummaryConfig>> lVar2 = new yf0.l<String, ze0.t<? extends SummaryConfig>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$doGetSummarySetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryConfig> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.x0().set(true);
                return this.this$0.mDailySummaryApi.e(it, str);
            }
        };
        ze0.q<R> qVarP = qVarR0.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.q
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.k0(lVar2, obj);
            }
        });
        final yf0.l<SummaryConfig, pf0.j> lVar3 = new yf0.l<SummaryConfig, pf0.j>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$doGetSummarySetting$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryConfig summaryConfig) {
                invoke2(summaryConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryConfig summaryConfig) {
                pf0.j jVar;
                c.Companion companion = eq.c.INSTANCE;
                kotlin.jvm.internal.j.g(summaryConfig, "summaryConfig");
                eq.c cVarA = companion.a(summaryConfig);
                DailySummaryRepository dailySummaryRepository = this.this$0;
                String str2 = str;
                MutableLiveData mutableLiveData = (MutableLiveData) dailySummaryRepository.A0().get(str2);
                if (mutableLiveData != null) {
                    mutableLiveData.postValue(cVarA);
                    jVar = pf0.j.f86523a;
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    dailySummaryRepository.A0().put(str2, new MutableLiveData(cVarA));
                }
                dailySummaryRepository.B0().onNext(cVarA);
                this.this$0.x0().set(false);
            }
        };
        ze0.q qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.dailysummary.network.r
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryRepository.l0(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$doGetSummarySetting$4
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
                qb0.a.e("doGetSummarySetting Failed: \n " + th2.getMessage());
                th2.printStackTrace();
                this.this$0.x0().set(false);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.network.s
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryRepository.m0(lVar4, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t o0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(DailySummaryRepository this$0, String deviceId, List summaryResultList) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceId, "$deviceId");
        kotlin.jvm.internal.j.h(summaryResultList, "$summaryResultList");
        this$0.d1(deviceId, summaryResultList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AtomicBoolean x0() {
        return (AtomicBoolean) this.mGettingSummaryConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, List<SummaryClip>> y0() {
        return (HashMap) this.mSummaryClipListMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, List<SummaryResult>> z0() {
        return (HashMap) this.mSummaryListResultCacheMap.getValue();
    }

    public final int C0(String deviceId) {
        W0(deviceId);
        return this.mPrivacyStatus;
    }

    public final ze0.q<RecentSummaryListResult> D0(final String deviceId, final int size, final boolean needCache) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends RecentSummaryListResult>> lVar = new yf0.l<String, ze0.t<? extends RecentSummaryListResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getRecentSummaryList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RecentSummaryListResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.g(it, deviceId, size);
            }
        };
        ze0.q<R> qVarP = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.E0(lVar, obj);
            }
        });
        final yf0.l<RecentSummaryListResult, ze0.t<? extends RecentSummaryListResult>> lVar2 = new yf0.l<RecentSummaryListResult, ze0.t<? extends RecentSummaryListResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getRecentSummaryList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RecentSummaryListResult> invoke(RecentSummaryListResult result) {
                kotlin.jvm.internal.j.h(result, "result");
                if (needCache) {
                    List<SummaryResult> dateList = result.getDateList();
                    DailySummaryRepository dailySummaryRepository = this;
                    String str = deviceId;
                    List<SummaryResult> dateList2 = result.getDateList();
                    int size2 = dateList2 != null ? dateList2.size() : 0;
                    List list = (List) dailySummaryRepository.z0().get(str);
                    if (!(size2 >= (list != null ? list.size() : 0))) {
                        dateList = null;
                    }
                    if (dateList != null) {
                        this.d1(deviceId, dateList);
                    }
                }
                return ze0.q.h0(result);
            }
        };
        ze0.q<RecentSummaryListResult> qVarO0 = qVarP.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.F0(lVar2, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getRecentSummaryList…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final boolean G0(String deviceId) {
        W0(deviceId);
        return this.mShowDailySummaryEntranceCache;
    }

    public final ze0.q<SummaryResult> H0(final String deviceId, final String date) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        kotlin.jvm.internal.j.h(date, "date");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummaryByDate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.h(it, deviceId, date);
            }
        };
        ze0.q<SummaryResult> qVarO0 = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.y
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.I0(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getSummaryByDate(dev…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<Boolean> J0() {
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryCanaryEnable>> lVar = new yf0.l<String, ze0.t<? extends SummaryCanaryEnable>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummaryCanaryEnable$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryCanaryEnable> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.k(it);
            }
        };
        ze0.q<R> qVarP = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.K0(lVar, obj);
            }
        });
        final yf0.l<SummaryCanaryEnable, Boolean> lVar2 = new yf0.l<SummaryCanaryEnable, Boolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummaryCanaryEnable$2
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(SummaryCanaryEnable it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.mSummaryCanaryEnableLiveData.postValue(Boolean.valueOf(it.getCanaryEnable()));
                return Boolean.valueOf(it.getCanaryEnable());
            }
        };
        ze0.q<Boolean> qVarO0 = qVarP.i0(new df0.l() { // from class: com.tplink.iot.dailysummary.network.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.L0(lVar2, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getSummaryCanaryEnab…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final MutableLiveData<Boolean> M0() {
        return this.mSummaryCanaryEnableLiveData;
    }

    public final ze0.q<Boolean> N0(final String deviceId, final String date, final String uuid) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        kotlin.jvm.internal.j.h(date, "date");
        kotlin.jvm.internal.j.h(uuid, "uuid");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryClipInfoResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryClipInfoResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummaryClipInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryClipInfoResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.b(it, deviceId, date, uuid);
            }
        };
        ze0.q<R> qVarP = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.O0(lVar, obj);
            }
        });
        final yf0.l<SummaryClipInfoResult, ze0.t<? extends Boolean>> lVar2 = new yf0.l<SummaryClipInfoResult, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummaryClipInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(SummaryClipInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                if (com.tplink.iot.Utils.o.b(it.getClipList())) {
                    return ze0.q.L(new Exception("Summary clipList is Empty!"));
                }
                this.this$0.y0().put(deviceId + date, it.getClipList());
                return ze0.q.h0(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarO0 = qVarP.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.P0(lVar2, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getSummaryClipInfo(\n…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final List<SummaryClip> Q0(String deviceId, String date) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        kotlin.jvm.internal.j.h(date, "date");
        return y0().get(deviceId + date);
    }

    public final List<SummaryResult> R0(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        return z0().get(deviceId);
    }

    public final ze0.q<eq.c> S0(final String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        ze0.q<eq.c> qVarW0 = B0().W0(1L);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getSummarySetting$1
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
                this.this$0.i0(deviceId);
            }
        };
        ze0.q<eq.c> qVarH = qVarW0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.network.o
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryRepository.T0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarH, "fun getSummarySetting(de…ceId)\n            }\n    }");
        return qVarH;
    }

    public final MutableLiveData<eq.c> U0(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        MutableLiveData<eq.c> mutableLiveData = A0().get(deviceId);
        if (mutableLiveData != null) {
            return mutableLiveData;
        }
        MutableLiveData<eq.c> mutableLiveData2 = new MutableLiveData<>();
        A0().put(deviceId, mutableLiveData2);
        return mutableLiveData2;
    }

    public final ze0.q<SummaryEventIdResult> V(final CancelCreateSummaryParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryEventIdResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryEventIdResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$cancelCreateSummary$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryEventIdResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.l(it, params);
            }
        };
        ze0.q<SummaryEventIdResult> qVarO0 = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.W(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun cancelCreateSummary(…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final boolean V0(String deviceId) {
        W0(deviceId);
        return this.mUserSupportDailySummary;
    }

    public final ze0.q<SummaryListCreateResult> X(final String deviceId, final List<? extends SummaryCreateEventParams> dateEventIdList) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        kotlin.jvm.internal.j.h(dateEventIdList, "dateEventIdList");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryListCreateResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryListCreateResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$checkSummaryCreateProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryListCreateResult> invoke(String url) {
                kotlin.jvm.internal.j.h(url, "url");
                SummaryCreateProgressParams summaryCreateProgressParams = new SummaryCreateProgressParams();
                String str = deviceId;
                List<SummaryCreateEventParams> list = dateEventIdList;
                summaryCreateProgressParams.setDeviceId(str);
                summaryCreateProgressParams.setDateEventIdList(list);
                return this.mDailySummaryApi.c(url, summaryCreateProgressParams);
            }
        };
        ze0.q<R> qVarP = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.Y(lVar, obj);
            }
        });
        final DailySummaryRepository$checkSummaryCreateProgress$2 dailySummaryRepository$checkSummaryCreateProgress$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$checkSummaryCreateProgress$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("checkSummaryCreateProgress failed: " + th2.getMessage());
                th2.printStackTrace();
            }
        };
        ze0.q<SummaryListCreateResult> qVarE = qVarP.E(new df0.g() { // from class: com.tplink.iot.dailysummary.network.m
            @Override // df0.g
            public final void accept(Object obj) {
                DailySummaryRepository.Z(dailySummaryRepository$checkSummaryCreateProgress$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun checkSummaryCreatePr…ckTrace()\n        }\n    }");
        return qVarE;
    }

    public final void X0(Boolean canCreate, String deviceId) {
        if (canCreate != null) {
            canCreate.booleanValue();
            W0(deviceId);
            this.mDailySummaryCanCreateCacheLiveData.setValue(canCreate);
        }
    }

    public final void Y0(Boolean needUpdate, String deviceId) {
        if (needUpdate != null) {
            boolean zBooleanValue = needUpdate.booleanValue();
            W0(deviceId);
            this.mDailySummaryNeedUpdateCache = zBooleanValue;
        }
    }

    public final void Z0(Boolean showEntrance, String deviceId) {
        if (showEntrance != null) {
            this.mShowDailySummaryEntranceCache = showEntrance.booleanValue();
            W0(deviceId);
        }
    }

    public final ze0.q<Boolean> a0(final ALCameraDevice device, final String timezone) {
        ze0.q<Boolean> qVarR0;
        if (device != null) {
            ze0.q<String> qVarF = f();
            final yf0.l<String, ze0.t<? extends SummarySupportResult>> lVar = new yf0.l<String, ze0.t<? extends SummarySupportResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$checkSupportDailySummary$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final ze0.t<? extends SummarySupportResult> invoke(String it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    return this.this$0.mDailySummaryApi.f(it, device.getDeviceId(), device.getDeviceType(), timezone);
                }
            };
            ze0.q<R> qVarP = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.u
                @Override // df0.l
                public final Object apply(Object obj) {
                    return DailySummaryRepository.b0(lVar, obj);
                }
            });
            final yf0.l<SummarySupportResult, Boolean> lVar2 = new yf0.l<SummarySupportResult, Boolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$checkSupportDailySummary$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public final Boolean invoke(SummarySupportResult it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    this.this$0.mUserSupportDailySummary = org.apache.commons.lang.b.d(it.getSummaryFeatureEnable());
                    this.this$0.mDdeviceSupportDailySummary = org.apache.commons.lang.b.d(it.getDeviceSupport());
                    this.this$0.mDeviceNeedUpdate = org.apache.commons.lang.b.d(it.getDeviceUpgrade());
                    this.this$0.mPrivacyStatus = it.getSummaryPrivacyStatus();
                    this.this$0.mDailySummaryInit = org.apache.commons.lang.b.d(it.getSummaryInit());
                    SummaryManager.f24937a.j(device, this.this$0.mUserSupportDailySummary);
                    return Boolean.valueOf(timezone == null);
                }
            };
            ze0.q qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.iot.dailysummary.network.v
                @Override // df0.l
                public final Object apply(Object obj) {
                    return DailySummaryRepository.c0(lVar2, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$checkSupportDailySummary$1$3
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
                    if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 27007) {
                        SummaryManager.f24937a.j(device, false);
                    }
                }
            };
            qVarR0 = qVarI0.E(new df0.g() { // from class: com.tplink.iot.dailysummary.network.w
                @Override // df0.g
                public final void accept(Object obj) {
                    DailySummaryRepository.d0(lVar3, obj);
                }
            }).R0(jf0.a.c());
        } else {
            qVarR0 = null;
        }
        if (qVarR0 != null) {
            return qVarR0;
        }
        ze0.q<Boolean> qVarL = ze0.q.L(new Exception("DailySummaryRepository checkSupportDailySummary: device is NULL"));
        kotlin.jvm.internal.j.g(qVarL, "error(\n            Excep…evice is NULL\")\n        )");
        return qVarL;
    }

    public final ze0.a a1(final SummaryConfig params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.e> lVar = new yf0.l<String, ze0.e>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$setSummaryConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.d(it, params);
            }
        };
        ze0.a aVarU = qVarF.T(new df0.l() { // from class: com.tplink.iot.dailysummary.network.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.b1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.dailysummary.network.n
            @Override // df0.a
            public final void run() {
                DailySummaryRepository.c1(params, this);
            }
        }).G(jf0.a.c()).u(bf0.a.a());
        kotlin.jvm.internal.j.g(aVarU, "fun setSummaryConfig(par…ulers.mainThread())\n    }");
        return aVarU;
    }

    public final ze0.q<SummaryEventIdResult> e0(final CreateSummaryParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.t<? extends SummaryEventIdResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryEventIdResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$createSummary$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryEventIdResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.a(it, params);
            }
        };
        ze0.q<SummaryEventIdResult> qVarO0 = qVarF.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.f0(lVar, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun createSummary(params…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.a g0(final DeleteSummaryParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<String> qVarF = f();
        final yf0.l<String, ze0.e> lVar = new yf0.l<String, ze0.e>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$deleteSummary$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.j(it, params);
            }
        };
        ze0.a aVarU = qVarF.T(new df0.l() { // from class: com.tplink.iot.dailysummary.network.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.h0(lVar, obj);
            }
        }).G(jf0.a.c()).u(bf0.a.a());
        kotlin.jvm.internal.j.g(aVarU, "fun deleteSummary(params…ulers.mainThread())\n    }");
        return aVarU;
    }

    public final ze0.q<Boolean> n0(final String deviceId, final int maxSize) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        final ArrayList arrayList = new ArrayList();
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ze0.q<String> qVarR0 = f().R0(jf0.a.c());
        final yf0.l<String, ze0.t<? extends SummaryListResult>> lVar = new yf0.l<String, ze0.t<? extends SummaryListResult>>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getAllSummaryListV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryListResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.mDailySummaryApi.i(it, deviceId, ref$IntRef.element, 10);
            }
        };
        ze0.q<R> qVarP = qVarR0.P(new df0.l() { // from class: com.tplink.iot.dailysummary.network.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.o0(lVar, obj);
            }
        });
        final yf0.l<SummaryListResult, Boolean> lVar2 = new yf0.l<SummaryListResult, Boolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getAllSummaryListV2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(SummaryListResult it) throws CloudException {
                kotlin.jvm.internal.j.h(it, "it");
                ref$IntRef.element = ((int) it.getPage()) + 1;
                List<SummaryResult> list = arrayList;
                List<SummaryResult> dateList = it.getDateList();
                kotlin.jvm.internal.j.g(dateList, "it.dateList");
                list.addAll(dateList);
                if (ref$IntRef.element * 10 >= maxSize) {
                    return Boolean.TRUE;
                }
                throw new CloudException(0, "summary_list_not_last_page_msg");
            }
        };
        ze0.q qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.iot.dailysummary.network.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return DailySummaryRepository.p0(lVar2, obj);
            }
        });
        final DailySummaryRepository$getAllSummaryListV2$3 dailySummaryRepository$getAllSummaryListV2$3 = new yf0.l<Throwable, Boolean>() { // from class: com.tplink.iot.dailysummary.network.DailySummaryRepository$getAllSummaryListV2$3
            @Override // yf0.l
            public final Boolean invoke(Throwable throwable) {
                kotlin.jvm.internal.j.h(throwable, "throwable");
                return Boolean.valueOf((throwable instanceof CloudException) && kotlin.jvm.internal.j.c(((CloudException) throwable).getMsg(), "summary_list_not_last_page_msg"));
            }
        };
        ze0.q<Boolean> qVarO0 = qVarI0.B0(new df0.n() { // from class: com.tplink.iot.dailysummary.network.f
            @Override // df0.n
            public final boolean test(Object obj) {
                return DailySummaryRepository.q0(dailySummaryRepository$getAllSummaryListV2$3, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.dailysummary.network.g
            @Override // df0.a
            public final void run() {
                DailySummaryRepository.r0(this.f24914a, deviceId, arrayList);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getAllSummaryListV2(…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final MutableLiveData<Boolean> s0(String deviceId) {
        W0(deviceId);
        return this.mDailySummaryCanCreateCacheLiveData;
    }

    public final boolean t0(String deviceId) {
        W0(deviceId);
        return this.mDailySummaryInit;
    }

    public final boolean u0(String deviceId) {
        W0(deviceId);
        return this.mDailySummaryNeedUpdateCache;
    }

    public final boolean v0(String deviceId) {
        W0(deviceId);
        return this.mDeviceNeedUpdate;
    }

    public final boolean w0(String deviceId) {
        W0(deviceId);
        return this.mDdeviceSupportDailySummary;
    }
}
