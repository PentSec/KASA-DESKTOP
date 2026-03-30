package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.dailysummary.network.bean.common.DeleteSummaryInfo;
import com.tplink.iot.dailysummary.network.bean.params.DeleteSummaryParams;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import eq.SummaryItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryHistoryViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u0002J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\u0002R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!¨\u00061"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;", "Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryListViewModel;", "Lpf0/j;", "U1", "T1", "Landroidx/lifecycle/MutableLiveData;", "", "M1", "P1", "", "Q1", "O1", "refreshing", "V1", "S1", "edit", "G1", "H1", "itemPosition", "I1", "J1", "", "Lcom/tplink/iot/dailysummary/network/bean/common/DeleteSummaryInfo;", "H", "Ljava/util/Set;", "mDeleteSet", "Landroidx/lifecycle/LiveData;", "I", "Landroidx/lifecycle/LiveData;", "N1", "()Landroidx/lifecycle/LiveData;", "hasSummaryList", "L", "Landroidx/lifecycle/MutableLiveData;", "mEditMode", "M", "mSelectAll", "P", "mSelectNum", "Q", "mChangedSummaryPosition", ExifInterface.LONGITUDE_WEST, "mRefreshingSummaryList", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHistoryViewModel extends BaseSummaryListViewModel {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Set<DeleteSummaryInfo> mDeleteSet;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<Boolean> hasSummaryList;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mEditMode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mSelectAll;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final MutableLiveData<Integer> mSelectNum;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableLiveData<Integer> mChangedSummaryPosition;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> mRefreshingSummaryList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryHistoryViewModel(Application application, ALCameraDevice cameraDevice) {
        super(application, cameraDevice);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.mDeleteSet = new LinkedHashSet();
        LiveData<Boolean> map = Transformations.map(K0(), new Function() { // from class: com.tplink.iot.dailysummary.viewmodel.t0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SummaryHistoryViewModel.R1((ArrayList) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mSummaryList) {\n        it.size > 0\n    }");
        this.hasSummaryList = map;
        this.mEditMode = new MutableLiveData<>();
        this.mSelectAll = new MutableLiveData<>();
        this.mSelectNum = new MutableLiveData<>();
        this.mChangedSummaryPosition = new MutableLiveData<>();
        this.mRefreshingSummaryList = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(SummaryHistoryViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryManager.f24937a.l(true);
        this$0.U1();
        this$0.m1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean R1(ArrayList arrayList) {
        return Boolean.valueOf(arrayList.size() > 0);
    }

    private final void T1() {
        this.mSelectAll.setValue(Boolean.FALSE);
        this.mSelectNum.setValue(0);
        this.mDeleteSet.clear();
    }

    private final void U1() {
        this.mEditMode.setValue(Boolean.FALSE);
        T1();
    }

    public final void G1(boolean z11) {
        this.mEditMode.setValue(Boolean.valueOf(z11));
        T1();
    }

    public final void H1() {
        int i11;
        Boolean value = this.mSelectAll.getValue();
        boolean z11 = false;
        mDeletableSummaryItemNum = 0;
        int mDeletableSummaryItemNum = 0;
        if (value != null) {
            boolean z12 = !value.booleanValue();
            ArrayList<SummaryItem> value2 = K0().getValue();
            if (value2 != null) {
                for (SummaryItem summaryItem : value2) {
                    if (summaryItem.getEditable()) {
                        summaryItem.r(z12);
                    }
                }
                if (z12) {
                    mDeletableSummaryItemNum = getMDeletableSummaryItemNum();
                }
            }
            int i12 = mDeletableSummaryItemNum;
            z11 = z12;
            i11 = i12;
        } else {
            i11 = 0;
        }
        this.mSelectAll.setValue(Boolean.valueOf(z11));
        this.mSelectNum.setValue(Integer.valueOf(i11));
        K0().setValue(K0().getValue());
    }

    public final void I1(int i11) {
        ArrayList<SummaryItem> value = K0().getValue();
        if (value != null) {
            SummaryItem summaryItem = value.get(i11);
            kotlin.jvm.internal.j.g(summaryItem, "it[itemPosition]");
            SummaryItem summaryItem2 = summaryItem;
            if (summaryItem2.getEditable() && summaryItem2.getDeletable()) {
                boolean z11 = !summaryItem2.getChoosed();
                value.get(i11).r(z11);
                Integer value2 = this.mSelectNum.getValue();
                if (value2 != null) {
                    int mDeletableSummaryItemNum = getMDeletableSummaryItemNum();
                    int iIntValue = value2.intValue();
                    int i12 = z11 ? iIntValue + 1 : iIntValue - 1;
                    this.mSelectAll.setValue(Boolean.valueOf(i12 == mDeletableSummaryItemNum));
                    this.mSelectNum.setValue(Integer.valueOf(Math.min(Math.max(i12, 0), mDeletableSummaryItemNum)));
                }
            }
        }
    }

    public final void J1() {
        ArrayList<SummaryItem> value;
        if (!kotlin.jvm.internal.j.c(this.mEditMode.getValue(), Boolean.TRUE) || (value = K0().getValue()) == null) {
            return;
        }
        for (SummaryItem summaryItem : value) {
            if (summaryItem.getChoosed() && summaryItem.getDeletable()) {
                DeleteSummaryInfo deleteSummaryInfo = new DeleteSummaryInfo();
                deleteSummaryInfo.setDate(summaryItem.getDate());
                deleteSummaryInfo.setUuidList(new ArrayList());
                String uuid = summaryItem.getUuid();
                if (uuid != null) {
                    deleteSummaryInfo.getUuidList().add(uuid);
                }
                this.mDeleteSet.add(deleteSummaryInfo);
            }
        }
        DeleteSummaryParams deleteSummaryParams = new DeleteSummaryParams();
        deleteSummaryParams.setDeviceId(getCameraDevice().getDeviceId());
        ArrayList arrayList = new ArrayList();
        Iterator<DeleteSummaryInfo> it = this.mDeleteSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        deleteSummaryParams.setDateList(arrayList);
        ze0.a aVarL = u0(deleteSummaryParams).l(new df0.a() { // from class: com.tplink.iot.dailysummary.viewmodel.u0
            @Override // df0.a
            public final void run() {
                SummaryHistoryViewModel.K1(this.f25338a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel$deleteSummary$1$2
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
                qb0.a.b("deleteSummary failed: " + th2.getMessage());
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.v0
            @Override // df0.g
            public final void accept(Object obj) {
                SummaryHistoryViewModel.L1(lVar, obj);
            }
        }).C();
    }

    public final MutableLiveData<Boolean> M1() {
        return this.mEditMode;
    }

    public final LiveData<Boolean> N1() {
        return this.hasSummaryList;
    }

    public final MutableLiveData<Boolean> O1() {
        return this.mRefreshingSummaryList;
    }

    public final MutableLiveData<Boolean> P1() {
        return this.mSelectAll;
    }

    public final MutableLiveData<Integer> Q1() {
        return this.mSelectNum;
    }

    public final void S1() {
        BaseSummaryListViewModel.n1(this, false, 1, null);
        U1();
        SummaryManager.f24937a.o(false);
    }

    public final void V1(boolean z11) {
        this.mRefreshingSummaryList.setValue(Boolean.valueOf(z11));
    }
}
