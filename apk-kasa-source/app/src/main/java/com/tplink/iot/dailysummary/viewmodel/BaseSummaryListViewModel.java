package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.iot.dailysummary.network.DailySummaryRepository;
import com.tplink.iot.dailysummary.network.bean.common.Summary;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.dailysummary.network.bean.params.CancelCreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.CreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.DeleteSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.SummaryCreateEventParams;
import com.tplink.iot.dailysummary.network.bean.result.RecentSummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryEventIdResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryListCreateResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.widget.SummaryExpiredDialogFragment;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import eq.SummaryItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: BaseSummaryListViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0085\u0001B\u001b\u0012\u0006\u0010\u007f\u001a\u00020~\u0012\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0002J<\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004H\u0002J\u0016\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0002J \u0010\u0017\u001a\u00020\n2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013H\u0002J \u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J \u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\nH\u0016J\u0010\u0010\"\u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\u0004J\u0016\u0010$\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010%\u001a\u00020\nJ\u0006\u0010&\u001a\u00020\nJ\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0006J\u0006\u0010)\u001a\u00020\nJ\u0006\u0010*\u001a\u00020\nJ(\u0010-\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0004H\u0004J\"\u0010/\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u0004H\u0004J\u0010\u00102\u001a\u0002012\u0006\u0010\u0019\u001a\u000200H\u0004J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020'0\u0006H\u0004J\u0010\u00105\u001a\u0002012\u0006\u0010\u0019\u001a\u000204H\u0004J\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000406J\u001c\u00108\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u001306J\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000406J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000406J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000406J\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000406J\u0014\u0010>\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010\u00040\u000406J\u000e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'06J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000406J\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A06R\"\u0010I\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010Q\u001a\u0004\u0018\u00010J8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR6\u0010Y\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020S0Rj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020S`T8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR-\u0010_\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001b0Z068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R1\u0010b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\ba\u0010^R!\u0010e\u001a\b\u0012\u0004\u0012\u00020\u0004068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bc\u0010\\\u001a\u0004\bd\u0010^R!\u0010h\u001a\b\u0012\u0004\u0012\u00020\u0004068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\\\u001a\u0004\bg\u0010^R!\u0010k\u001a\b\u0012\u0004\u0012\u00020\u0004068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\\\u001a\u0004\bj\u0010^R!\u0010n\u001a\b\u0012\u0004\u0012\u00020\u0004068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bl\u0010\\\u001a\u0004\bm\u0010^R!\u0010q\u001a\b\u0012\u0004\u0012\u00020'068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bo\u0010\\\u001a\u0004\bp\u0010^R!\u0010t\u001a\b\u0012\u0004\u0012\u00020A068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\br\u0010\\\u001a\u0004\bs\u0010^R#\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'068DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bu\u0010\\\u001a\u0004\bv\u0010^R)\u0010z\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010\u00040\u0004068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010\\\u001a\u0004\by\u0010^R!\u0010}\u001a\b\u0012\u0004\u0012\u00020\u0004068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010\\\u001a\u0004\b|\u0010^¨\u0006\u0086\u0001"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryListViewModel;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;", "", "deviceId", "", "i1", "Lze0/q;", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryListCreateResult;", "q0", "updateSummaryList", "Lpf0/j;", "f1", "", "Lcom/tplink/iot/dailysummary/network/bean/result/SummaryResult;", "summaryResultList", "chooseCreateAll", "getMore", "Ljava/util/ArrayList;", "Leq/a;", "Lkotlin/collections/ArrayList;", "g1", "summaryItemList", "C1", "B1", "Lcom/tplink/iot/dailysummary/network/bean/params/CreateSummaryParams;", "params", "date", "", "itemPos", "r0", "Lcom/tplink/iot/dailysummary/network/bean/params/CancelCreateSummaryParams;", "l0", "p1", "showDialog", "m1", "status", "o0", "p0", "j1", "Leq/c;", "e1", "v1", "A1", "page", "pageSize", "X0", "size", "O0", "Lcom/tplink/iot/dailysummary/network/bean/params/DeleteSummaryParams;", "Lze0/a;", "u0", "c1", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryConfig;", "q1", "Landroidx/lifecycle/MutableLiveData;", "w0", "W0", "v0", "T0", "V0", "U0", "kotlin.jvm.PlatformType", "x0", "M0", "N0", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "y0", "g", "I", "C0", "()I", "setMDeletableSummaryItemNum", "(I)V", "mDeletableSummaryItemNum", "Lio/reactivex/disposables/b;", "i", "Lio/reactivex/disposables/b;", "getMCheckCreateStatusTask", "()Lio/reactivex/disposables/b;", "u1", "(Lio/reactivex/disposables/b;)V", "mCheckCreateStatusTask", "Ljava/util/HashMap;", "Lcom/tplink/iot/dailysummary/network/bean/params/SummaryCreateEventParams;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "A0", "()Ljava/util/HashMap;", "mCreatingSummaries", "", "o", "Lpf0/f;", "L0", "()Landroidx/lifecycle/MutableLiveData;", "mSummaryStatusList", "p", "K0", "mSummaryList", "q", "z0", "mCreateSummarySuccess", "r", "G0", "mOpenAutoCreateSuccessLiveData", "s", "J0", "mShowLoadingDialogLiveData", "v", "I0", "mShowErrorDialogLiveData", "w", "F0", "mOldSummarySettingLiveData", "x", "D0", "mExpiredDialogStatusLiveData", "y", "E0", "mNewSummarySettingLiveData", "z", "B0", "mDefaultStateLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "H0", "mRefreshingSummaryListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseSummaryListViewModel extends BaseSummaryViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f mRefreshingSummaryListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mDeletableSummaryItemNum;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mCheckCreateStatusTask;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, SummaryCreateEventParams> mCreatingSummaries;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSummaryStatusList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSummaryList;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCreateSummarySuccess;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mOpenAutoCreateSuccessLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowLoadingDialogLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mShowErrorDialogLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mOldSummarySettingLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mExpiredDialogStatusLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mNewSummarySettingLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDefaultStateLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSummaryListViewModel(Application application, final ALCameraDevice cameraDevice) {
        super(application, cameraDevice);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.mCreatingSummaries = new HashMap<>();
        this.mSummaryStatusList = kotlin.b.b(new yf0.a<MutableLiveData<Map<String, ? extends Integer>>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mSummaryStatusList$2
            {
                super(0);
            }

            @Override // yf0.a
            public final MutableLiveData<Map<String, ? extends Integer>> invoke() {
                MutableLiveData<Map<String, ? extends Integer>> mutableLiveData = new MutableLiveData<>();
                Map<String, Integer> mapF = SummaryManager.f24937a.f(cameraDevice.getDeviceId());
                if (mapF != null) {
                    mutableLiveData.setValue(mapF);
                }
                return mutableLiveData;
            }
        });
        this.mSummaryList = kotlin.b.b(new yf0.a<MutableLiveData<ArrayList<SummaryItem>>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mSummaryList$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<ArrayList<SummaryItem>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mCreateSummarySuccess = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mCreateSummarySuccess$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mOpenAutoCreateSuccessLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mOpenAutoCreateSuccessLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mShowLoadingDialogLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mShowLoadingDialogLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mShowErrorDialogLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mShowErrorDialogLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mOldSummarySettingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<eq.c>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mOldSummarySettingLiveData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<eq.c> invoke() {
                DailySummaryRepository mDailySummaryRepository = this.this$0.getMDailySummaryRepository();
                String deviceId = cameraDevice.getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
                return mDailySummaryRepository.U0(deviceId);
            }
        });
        this.mExpiredDialogStatusLiveData = kotlin.b.b(new yf0.a<MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mExpiredDialogStatusLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mNewSummarySettingLiveData = kotlin.b.b(new yf0.a<MutableLiveData<eq.c>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mNewSummarySettingLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<eq.c> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.mDefaultStateLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mDefaultStateLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>(Boolean.TRUE);
            }
        });
        this.mRefreshingSummaryListLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$mRefreshingSummaryListLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    private final MutableLiveData<Boolean> B0() {
        return (MutableLiveData) this.mDefaultStateLiveData.getValue();
    }

    private final void B1(ArrayList<SummaryItem> arrayList) {
        this.mDeletableSummaryItemNum = 0;
        for (SummaryItem summaryItem : arrayList) {
            if (summaryItem.getStatus() != 0 && summaryItem.getStatus() != 0) {
                this.mDeletableSummaryItemNum++;
            }
        }
    }

    private final void C1(List<SummaryItem> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SummaryItem summaryItem : list) {
            int status = summaryItem.getStatus();
            boolean z11 = true;
            if (status != 2 && status != 0 && status != 1) {
                z11 = false;
            }
            if (!z11) {
                summaryItem = null;
            }
            if (summaryItem != null) {
                linkedHashMap.put(summaryItem.getDate(), Integer.valueOf(summaryItem.getStatus()));
            }
        }
        SummaryManager summaryManager = SummaryManager.f24937a;
        summaryManager.h(getCameraDevice().getDeviceId(), linkedHashMap);
        Map<String, Integer> mapF = summaryManager.f(getCameraDevice().getDeviceId());
        if (mapF != null) {
            L0().postValue(mapF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> H0() {
        return (MutableLiveData) this.mRefreshingSummaryListLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(BaseSummaryListViewModel this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MutableLiveData<Boolean> mutableLiveDataB0 = this$0.B0();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataB0.postValue(bool);
        this$0.H0().postValue(bool);
        if (z11) {
            this$0.J0().postValue(bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(BaseSummaryListViewModel this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        MutableLiveData<Boolean> mutableLiveDataB0 = this$0.B0();
        Boolean bool = Boolean.FALSE;
        mutableLiveDataB0.postValue(bool);
        this$0.H0().postValue(bool);
        this$0.J0().postValue(bool);
        if (z11) {
            this$0.J0().postValue(bool);
        }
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
    public static final void d1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f1(SummaryListCreateResult summaryListCreateResult) {
        Object next;
        List<Summary> summaryList = summaryListCreateResult.getSummaryList();
        boolean z11 = false;
        if (summaryList != null) {
            for (Summary updateSummary : summaryList) {
                if (updateSummary.getStatus() != 1) {
                    kotlin.jvm.internal.q.d(this.mCreatingSummaries).remove(updateSummary.getDate());
                    ArrayList<SummaryItem> value = K0().getValue();
                    if (value != null) {
                        Iterator<T> it = value.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (kotlin.jvm.internal.j.c(((SummaryItem) next).getDate(), updateSummary.getDate())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        SummaryItem summaryItem = (SummaryItem) next;
                        if (summaryItem != null) {
                            kotlin.jvm.internal.j.g(updateSummary, "updateSummary");
                            SummaryItem summaryItemE = com.tplink.iot.dailysummary.util.a.e(updateSummary);
                            if (summaryItemE != null) {
                                summaryItem.a(summaryItemE);
                                z11 = true;
                            }
                        }
                    }
                }
            }
        }
        ArrayList<SummaryItem> value2 = K0().getValue();
        if (value2 != null) {
            ArrayList<SummaryItem> arrayList = z11 ? value2 : null;
            if (arrayList != null) {
                K0().postValue(arrayList);
            }
        }
    }

    private final ArrayList<SummaryItem> g1(List<? extends SummaryResult> summaryResultList, boolean chooseCreateAll, boolean getMore) {
        ArrayList<SummaryItem> arrayList;
        List<Summary> summaryList;
        String date;
        if (!getMore || (arrayList = K0().getValue()) == null) {
            arrayList = new ArrayList<>();
        }
        if (summaryResultList != null) {
            for (SummaryResult summaryResult : summaryResultList) {
                SummaryItem summaryItemF = com.tplink.iot.dailysummary.util.a.f(summaryResult, chooseCreateAll);
                if (summaryItemF != null) {
                    arrayList.add(summaryItemF);
                    if (summaryItemF.getStatus() == 1 && (summaryList = summaryResult.getSummaryList()) != null) {
                        kotlin.jvm.internal.j.g(summaryList, "summaryList");
                        Summary summary = (Summary) CollectionsKt___CollectionsKt.N(summaryList);
                        if (summary != null && (date = summary.getDate()) != null) {
                            HashMap<String, SummaryCreateEventParams> map = this.mCreatingSummaries;
                            kotlin.jvm.internal.j.g(date, "date");
                            SummaryCreateEventParams summaryCreateEventParams = new SummaryCreateEventParams();
                            summaryCreateEventParams.setEventId(summary.getEventId());
                            summaryCreateEventParams.setDate(summary.getDate());
                            map.put(date, summaryCreateEventParams);
                        }
                    }
                }
            }
        }
        B1(arrayList);
        C1(arrayList);
        return arrayList;
    }

    static /* synthetic */ ArrayList h1(BaseSummaryListViewModel baseSummaryListViewModel, List list, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleSummaryListResult");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return baseSummaryListViewModel.g1(list, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i1(String deviceId) {
        HashMap<String, SummaryCreateEventParams> map = this.mCreatingSummaries;
        if (!(!map.isEmpty())) {
            map = null;
        }
        if (map == null) {
            return false;
        }
        if (kotlin.jvm.internal.j.c(deviceId, SummaryManager.f24937a.a())) {
            return true;
        }
        map.clear();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final void l0(CancelCreateSummaryParams cancelCreateSummaryParams, final String str, final int i11) {
        ArrayList<SummaryItem> value = K0().getValue();
        if ((value != null ? value.size() : 0) <= i11) {
            return;
        }
        ze0.q<SummaryEventIdResult> qVarV = getMDailySummaryRepository().V(cancelCreateSummaryParams);
        final yf0.l<SummaryEventIdResult, pf0.j> lVar = new yf0.l<SummaryEventIdResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$cancelCreateSummary$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryEventIdResult summaryEventIdResult) {
                invoke2(summaryEventIdResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryEventIdResult summaryEventIdResult) {
                ArrayList<SummaryItem> value2 = this.this$0.K0().getValue();
                if (value2 != null) {
                    int i12 = i11;
                    BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                    value2.get(i12).u(0);
                    baseSummaryListViewModel.K0().postValue(value2);
                }
                this.this$0.A0().remove(str);
            }
        };
        ze0.q<SummaryEventIdResult> qVarG = qVarV.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.m
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.m0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$cancelCreateSummary$1$2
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
                this.this$0.I0().postValue(Boolean.TRUE);
                qb0.a.e("cancel create summary failed: " + th2.getMessage());
                th2.printStackTrace();
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.n
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.n0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(BaseSummaryListViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.G0().postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static /* synthetic */ void n1(BaseSummaryListViewModel baseSummaryListViewModel, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshSummaryList");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        baseSummaryListViewModel.m1(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<SummaryListCreateResult> q0(String deviceId) {
        DailySummaryRepository dailySummaryRepositoryH = getMDailySummaryRepository();
        Collection<SummaryCreateEventParams> collectionValues = this.mCreatingSummaries.values();
        kotlin.jvm.internal.j.g(collectionValues, "mCreatingSummaries.values");
        return dailySummaryRepositoryH.X(deviceId, CollectionsKt___CollectionsKt.o0(collectionValues));
    }

    private final void r0(final CreateSummaryParams createSummaryParams, final String str, final int i11) {
        ArrayList<SummaryItem> value = K0().getValue();
        if ((value != null ? value.size() : 0) <= i11) {
            return;
        }
        final DailySummaryRepository dailySummaryRepositoryH = getMDailySummaryRepository();
        ze0.q<SummaryEventIdResult> qVarE0 = dailySummaryRepositoryH.e0(createSummaryParams);
        final yf0.l<SummaryEventIdResult, pf0.j> lVar = new yf0.l<SummaryEventIdResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$createSummary$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryEventIdResult summaryEventIdResult) {
                invoke2(summaryEventIdResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryEventIdResult summaryEventIdResult) {
                ArrayList<SummaryItem> value2 = this.this$0.K0().getValue();
                if (value2 != null) {
                    value2.get(i11).u(1);
                }
                this.this$0.K0().setValue(this.this$0.K0().getValue());
                this.this$0.z0().setValue(Boolean.TRUE);
                HashMap<String, SummaryCreateEventParams> mapA0 = this.this$0.A0();
                String str2 = str;
                SummaryCreateEventParams summaryCreateEventParams = new SummaryCreateEventParams();
                summaryCreateEventParams.setDate(str);
                summaryCreateEventParams.setEventId(summaryEventIdResult.getEventId());
                mapA0.put(str2, summaryCreateEventParams);
                SummaryManager summaryManager = SummaryManager.f24937a;
                summaryManager.l(true);
                summaryManager.o(true);
            }
        };
        ze0.q<SummaryEventIdResult> qVarG = qVarE0.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.w
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.s0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$createSummary$1$2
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
                qb0.a.e("create summary failed: " + th2.getMessage());
                pf0.j jVar = null;
                IoTCloudException ioTCloudException = th2 instanceof IoTCloudException ? (IoTCloudException) th2 : null;
                if (ioTCloudException != null) {
                    CreateSummaryParams createSummaryParams2 = createSummaryParams;
                    BaseSummaryListViewModel baseSummaryListViewModel = this;
                    int i12 = i11;
                    int code = ioTCloudException.getCode();
                    if (code == 27101) {
                        w10.c.s0(createSummaryParams2.getDeviceId(), createSummaryParams2.getDate());
                        SummaryManager summaryManager = SummaryManager.f24937a;
                        summaryManager.l(true);
                        summaryManager.o(true);
                        BaseSummaryListViewModel.n1(baseSummaryListViewModel, false, 1, null);
                        baseSummaryListViewModel.I0().postValue(Boolean.TRUE);
                    } else if (code != 27102) {
                        baseSummaryListViewModel.I0().postValue(Boolean.TRUE);
                    } else {
                        ArrayList<SummaryItem> value2 = baseSummaryListViewModel.K0().getValue();
                        if (value2 != null) {
                            value2.get(i12).u(1);
                        }
                        baseSummaryListViewModel.K0().setValue(baseSummaryListViewModel.K0().getValue());
                        SummaryManager summaryManager2 = SummaryManager.f24937a;
                        summaryManager2.l(true);
                        summaryManager2.o(true);
                    }
                    jVar = pf0.j.f86523a;
                }
                if (jVar == null) {
                    this.I0().postValue(Boolean.TRUE);
                }
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.t0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(BaseSummaryListViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.J0().postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t x1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (String) tmp0.invoke(obj);
    }

    protected final HashMap<String, SummaryCreateEventParams> A0() {
        return this.mCreatingSummaries;
    }

    public final void A1() {
        io.reactivex.disposables.b bVar = this.mCheckCreateStatusTask;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    protected final int getMDeletableSummaryItemNum() {
        return this.mDeletableSummaryItemNum;
    }

    protected final MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus> D0() {
        return (MutableLiveData) this.mExpiredDialogStatusLiveData.getValue();
    }

    protected final MutableLiveData<eq.c> E0() {
        return (MutableLiveData) this.mNewSummarySettingLiveData.getValue();
    }

    protected final MutableLiveData<eq.c> F0() {
        return (MutableLiveData) this.mOldSummarySettingLiveData.getValue();
    }

    protected final MutableLiveData<Boolean> G0() {
        return (MutableLiveData) this.mOpenAutoCreateSuccessLiveData.getValue();
    }

    protected final MutableLiveData<Boolean> I0() {
        return (MutableLiveData) this.mShowErrorDialogLiveData.getValue();
    }

    protected final MutableLiveData<Boolean> J0() {
        return (MutableLiveData) this.mShowLoadingDialogLiveData.getValue();
    }

    protected final MutableLiveData<ArrayList<SummaryItem>> K0() {
        return (MutableLiveData) this.mSummaryList.getValue();
    }

    protected final MutableLiveData<Map<String, Integer>> L0() {
        return (MutableLiveData) this.mSummaryStatusList.getValue();
    }

    public final MutableLiveData<eq.c> M0() {
        return E0();
    }

    public final MutableLiveData<Boolean> N0() {
        return G0();
    }

    protected final void O0(final String deviceId, final int i11, final boolean z11) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        final DailySummaryRepository dailySummaryRepositoryH = getMDailySummaryRepository();
        ze0.q<RecentSummaryListResult> qVarD0 = dailySummaryRepositoryH.D0(deviceId, i11, true);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getRecentSummaryList$1$1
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
                List<SummaryResult> listR0 = dailySummaryRepositoryH.R0(deviceId);
                if ((listR0 != null ? listR0.size() : 0) > 1) {
                    qb0.a.p("getRecentSummaryList: showing CACHE summary date");
                    this.K0().postValue(BaseSummaryListViewModel.h1(this, listR0, false, false, 6, null));
                }
                MutableLiveData mutableLiveDataH0 = this.H0();
                Boolean bool = Boolean.TRUE;
                mutableLiveDataH0.postValue(bool);
                if (z11) {
                    this.J0().postValue(bool);
                }
            }
        };
        ze0.q<RecentSummaryListResult> qVarA = qVarD0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.c
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.P0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.d
            @Override // df0.a
            public final void run() {
                BaseSummaryListViewModel.Q0(this.f25289a, z11);
            }
        });
        final yf0.l<RecentSummaryListResult, pf0.j> lVar2 = new yf0.l<RecentSummaryListResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getRecentSummaryList$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RecentSummaryListResult recentSummaryListResult) {
                invoke2(recentSummaryListResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RecentSummaryListResult recentSummaryListResult) {
                ArrayList<SummaryItem> arrayListH1 = BaseSummaryListViewModel.h1(this.this$0, recentSummaryListResult.getDateList(), false, false, 6, null);
                int i12 = i11;
                BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                if (i12 == 30) {
                    SummaryManager.f24937a.m(true);
                }
                baseSummaryListViewModel.K0().setValue(arrayListH1);
            }
        };
        df0.g<? super RecentSummaryListResult> gVar = new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.e
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.R0(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getRecentSummaryList$1$4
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
                qb0.a.e("getRecentSummaryList failed: \n" + th2.getMessage());
                this.this$0.I0().postValue(Boolean.TRUE);
            }
        };
        qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.f
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.S0(lVar3, obj);
            }
        });
    }

    public final MutableLiveData<Boolean> T0() {
        return H0();
    }

    public final MutableLiveData<Boolean> U0() {
        return I0();
    }

    public final MutableLiveData<Boolean> V0() {
        return J0();
    }

    public final MutableLiveData<ArrayList<SummaryItem>> W0() {
        return K0();
    }

    protected final void X0(final String deviceId, int i11, int i12, final boolean z11) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        if (deviceId.length() == 0) {
            return;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ze0.q<eq.c> qVarE1 = e1();
        final yf0.l<eq.c, ze0.t<? extends Boolean>> lVar = new yf0.l<eq.c, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getSummaryList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(eq.c it) {
                kotlin.jvm.internal.j.h(it, "it");
                ref$BooleanRef.element = it.getMRotationAll();
                List<SummaryResult> listR0 = this.getMDailySummaryRepository().R0(deviceId);
                if ((listR0 != null ? listR0.size() : 0) > 1) {
                    qb0.a.p("getSummaryList: showing CACHE summary date");
                    this.K0().postValue(BaseSummaryListViewModel.h1(this, listR0, ref$BooleanRef.element, false, 4, null));
                }
                MutableLiveData mutableLiveDataH0 = this.H0();
                Boolean bool = Boolean.TRUE;
                mutableLiveDataH0.postValue(bool);
                if (z11) {
                    this.J0().postValue(bool);
                }
                return this.getMDailySummaryRepository().n0(deviceId, 30);
            }
        };
        ze0.q qVarA = qVarE1.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryListViewModel.Y0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.t
            @Override // df0.a
            public final void run() {
                BaseSummaryListViewModel.Z0(this.f25335a, z11);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getSummaryList$3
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
                MutableLiveData<ArrayList<SummaryItem>> mutableLiveDataK0 = this.this$0.K0();
                BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                mutableLiveDataK0.postValue(BaseSummaryListViewModel.h1(baseSummaryListViewModel, baseSummaryListViewModel.getMDailySummaryRepository().R0(deviceId), ref$BooleanRef.element, false, 4, null));
            }
        };
        ze0.q qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.u
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.a1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getSummaryList$4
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
                qb0.a.e("getSummaryList failed: \n" + th2.getMessage());
                MutableLiveData<ArrayList<SummaryItem>> mutableLiveDataK0 = this.this$0.K0();
                BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                mutableLiveDataK0.postValue(BaseSummaryListViewModel.h1(baseSummaryListViewModel, baseSummaryListViewModel.getMDailySummaryRepository().R0(deviceId), ref$BooleanRef.element, false, 4, null));
                this.this$0.J0().postValue(Boolean.FALSE);
                if (kotlin.jvm.internal.j.c("parameter error", th2.getMessage()) || kotlin.jvm.internal.j.c("Index: 0", th2.getMessage())) {
                    return;
                }
                this.this$0.I0().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.v
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.b1(lVar3, obj);
            }
        }).L0();
    }

    protected final ze0.q<eq.c> c1() {
        DailySummaryRepository dailySummaryRepositoryH = getMDailySummaryRepository();
        String deviceId = getCameraDevice().getDeviceId();
        kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
        ze0.q<eq.c> qVarO0 = dailySummaryRepositoryH.S0(deviceId).o0(bf0.a.a());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$getSummarySetting$1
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
                qb0.a.e("getSummaryConfig Request failed: " + th2.getMessage());
                this.this$0.I0().postValue(Boolean.FALSE);
            }
        };
        ze0.q<eq.c> qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.o
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.d1(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "protected fun getSummary…alse)\n            }\n    }");
        return qVarE;
    }

    public final ze0.q<eq.c> e1() {
        eq.c value = F0().getValue();
        if (value == null) {
            return c1();
        }
        ze0.q<eq.c> qVarH0 = ze0.q.h0(value);
        kotlin.jvm.internal.j.g(qVarH0, "just(it)");
        return qVarH0;
    }

    public final void j1() {
        ze0.q<eq.c> qVarE1 = e1();
        final yf0.l<eq.c, ze0.e> lVar = new yf0.l<eq.c, ze0.e>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$openAutoCreateSummary$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(eq.c it) {
                kotlin.jvm.internal.j.h(it, "it");
                eq.c cVarA = it.a();
                cVarA.g(true);
                String deviceId = this.this$0.getCameraDevice().getDeviceId();
                kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
                return this.this$0.q1(cVarA.i(deviceId));
            }
        };
        qVarE1.T(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryListViewModel.k1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.k
            @Override // df0.a
            public final void run() {
                BaseSummaryListViewModel.l1(this.f25309a);
            }
        }).C();
    }

    public final void m1(final boolean z11) {
        ze0.q<Boolean> qVarW = w();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$refreshSummaryList$1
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
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                    String deviceId = baseSummaryListViewModel.getCameraDevice().getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "cameraDevice.deviceId");
                    baseSummaryListViewModel.X0(deviceId, 0, 30, z11);
                    return;
                }
                BaseSummaryListViewModel baseSummaryListViewModel2 = this.this$0;
                String deviceId2 = baseSummaryListViewModel2.getCameraDevice().getDeviceId();
                kotlin.jvm.internal.j.g(deviceId2, "cameraDevice.deviceId");
                baseSummaryListViewModel2.O0(deviceId2, 30, z11);
            }
        };
        qVarW.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.r
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.o1(lVar, obj);
            }
        }).L0();
    }

    public final void o0(int i11, int i12) {
        String eventId;
        ArrayList<SummaryItem> value;
        ArrayList<SummaryItem> value2 = K0().getValue();
        if ((value2 != null ? value2.size() : 0) <= i11) {
            return;
        }
        if (i12 != 0) {
            if (i12 == 1 && (value = K0().getValue()) != null) {
                String date = value.get(i11).getDate();
                CreateSummaryParams createSummaryParams = new CreateSummaryParams();
                createSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
                createSummaryParams.setDate(date);
                r0(createSummaryParams, date, i11);
                return;
            }
            return;
        }
        ArrayList<SummaryItem> value3 = K0().getValue();
        if (value3 != null) {
            String date2 = value3.get(i11).getDate();
            CancelCreateSummaryParams cancelCreateSummaryParams = new CancelCreateSummaryParams();
            cancelCreateSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
            SummaryCreateEventParams summaryCreateEventParams = this.mCreatingSummaries.get(date2);
            if (summaryCreateEventParams == null || (eventId = summaryCreateEventParams.getEventId()) == null) {
                eventId = "";
            }
            cancelCreateSummaryParams.setEventId(eventId);
            l0(cancelCreateSummaryParams, date2, i11);
        }
    }

    public void p1() {
        A1();
    }

    protected final ze0.a q1(SummaryConfig params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.a aVarA1 = getMDailySummaryRepository().a1(params);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$saveSummaryConfig$1$1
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
                this.this$0.J0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarL = aVarA1.o(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.g
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.r1(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.h
            @Override // df0.a
            public final void run() {
                BaseSummaryListViewModel.s1(this.f25302a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$saveSummaryConfig$1$3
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
                qb0.a.e("saveSummaryConfig failed: " + th2.getMessage());
                this.this$0.I0().postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.i
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.t1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "mDailySummaryRepository.…              }\n        }");
        return aVarM;
    }

    protected final ze0.a u0(DeleteSummaryParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return getMDailySummaryRepository().g0(params);
    }

    protected final void u1(io.reactivex.disposables.b bVar) {
        this.mCheckCreateStatusTask = bVar;
    }

    public final MutableLiveData<Boolean> v0() {
        return z0();
    }

    public final void v1() {
        A1();
        ze0.q<Long> qVarE0 = ze0.q.e0(3L, TimeUnit.SECONDS);
        final yf0.l<Long, String> lVar = new yf0.l<Long, String>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$startCheckSummaryCreateStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public final String invoke(Long it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.getCameraDevice().getDeviceId();
            }
        };
        ze0.q<R> qVarI0 = qVarE0.i0(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryListViewModel.z1(lVar, obj);
            }
        });
        final yf0.l<String, Boolean> lVar2 = new yf0.l<String, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$startCheckSummaryCreateStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(this.this$0.i1(it));
            }
        };
        ze0.q qVarN = qVarI0.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.l
            @Override // df0.n
            public final boolean test(Object obj) {
                return BaseSummaryListViewModel.w1(lVar2, obj);
            }
        });
        final yf0.l<String, ze0.t<? extends SummaryListCreateResult>> lVar3 = new yf0.l<String, ze0.t<? extends SummaryListCreateResult>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$startCheckSummaryCreateStatus$3
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends SummaryListCreateResult> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.q0(it);
            }
        };
        ze0.q qVarP = qVarN.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryListViewModel.x1(lVar3, obj);
            }
        });
        final yf0.l<SummaryListCreateResult, pf0.j> lVar4 = new yf0.l<SummaryListCreateResult, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryListViewModel$startCheckSummaryCreateStatus$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SummaryListCreateResult summaryListCreateResult) {
                invoke2(summaryListCreateResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SummaryListCreateResult it) {
                BaseSummaryListViewModel baseSummaryListViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                baseSummaryListViewModel.f1(it);
            }
        };
        this.mCheckCreateStatusTask = qVarP.G(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.q
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryListViewModel.y1(lVar4, obj);
            }
        }).R0(jf0.a.d()).y0().L0();
    }

    public final MutableLiveData<Boolean> w0() {
        return J();
    }

    public final MutableLiveData<Boolean> x0() {
        return B0();
    }

    public final MutableLiveData<SummaryExpiredDialogFragment.ExpiredStatus> y0() {
        return D0();
    }

    protected final MutableLiveData<Boolean> z0() {
        return (MutableLiveData) this.mCreateSummarySuccess.getValue();
    }

    public final void p0() {
    }
}
