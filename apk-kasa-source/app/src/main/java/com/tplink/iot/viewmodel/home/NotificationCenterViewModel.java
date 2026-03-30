package com.tplink.iot.viewmodel.home;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.cloud.bean.share.params.DeviceShareActionListParams;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleListResult;
import com.tplink.iot.cloud.bean.share.result.DeviceShareActionHandleResult;
import com.tplink.iot.model.notification.NotificationCategoryBean;
import com.tplink.iot.model.notification.NotificationCenterManager;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.ICEDataFromCloudPCResult;
import com.tplink.libtpnetwork.IoTNetwork.repository.DeviceShareRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationCenterViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0018\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\u000e\u001a\u00020\b2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002J\u0016\u0010\u0011\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000fJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0+8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u00102R\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0+8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u00102R\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000f0+8F¢\u0006\u0006\u001a\u0004\b7\u00102R\u001d\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u000f0+8F¢\u0006\u0006\u001a\u0004\b:\u00102R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010B\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006G"}, d2 = {"Lcom/tplink/iot/viewmodel/home/NotificationCenterViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "hasReadList", "Lze0/a;", "I", "msgBean", "Lpf0/j;", "J", "", "foregroundStatus", "K", "delMsgList", "w", "", "list", "v", "Lcom/tplink/iot/cloud/bean/share/params/DeviceShareActionListParams;", "params", "Lze0/q;", "", "G", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "a", "Lcom/tplink/iot/privacypolicy/repository/TapoCarePrivacyPolicyRepository;", "mPrivacyPolicyRepository", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "b", "Lcom/tplink/libiotcloud/repository/CloudVideoRepository;", "mCloudVideoRepository", "Lcom/tplink/iot/model/notification/NotificationCenterManager;", "c", "Lcom/tplink/iot/model/notification/NotificationCenterManager;", "mNotificationCenterManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/DeviceShareRepository;", "d", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/DeviceShareRepository;", "mShareRepository", "Landroidx/lifecycle/MediatorLiveData;", "e", "Landroidx/lifecycle/MediatorLiveData;", "mNotificationMsgListLiveData", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "mDelOperationLiveData", "", "g", "C", "()Landroidx/lifecycle/MutableLiveData;", "gotoPrivacyPolicyFlagLiveData", "i", ExifInterface.LONGITUDE_EAST, "loadingLiveData", "D", "importantMsgListLiveData", "Lcom/tplink/iot/model/notification/e;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "categoryMsgListLiveData", "Landroidx/lifecycle/LiveData;", "B", "()Landroidx/lifecycle/LiveData;", "delOperationLiveData", "F", "()Lpf0/j;", "notificationByPage", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationCenterViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TapoCarePrivacyPolicyRepository mPrivacyPolicyRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CloudVideoRepository mCloudVideoRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final NotificationCenterManager mNotificationCenterManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final DeviceShareRepository mShareRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<NotificationMsgBean>> mNotificationMsgListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mDelOperationLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> gotoPrivacyPolicyFlagLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> loadingLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCenterViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        MediatorLiveData<List<NotificationMsgBean>> mediatorLiveData = new MediatorLiveData<>();
        this.mNotificationMsgListLiveData = mediatorLiveData;
        this.mDelOperationLiveData = new MutableLiveData<>();
        this.gotoPrivacyPolicyFlagLiveData = new MutableLiveData<>();
        this.loadingLiveData = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        s7.a aVarA = s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n            tcAc…ory::class.java\n        )");
        this.mPrivacyPolicyRepository = (TapoCarePrivacyPolicyRepository) aVarA;
        s7.a aVarA2 = s7.b.a(aVarG, CloudVideoRepository.class);
        kotlin.jvm.internal.j.g(aVarA2, "create(tcAccountContext,…eoRepository::class.java)");
        this.mCloudVideoRepository = (CloudVideoRepository) aVarA2;
        s7.a aVarA3 = s7.b.a(aVarG, NotificationCenterManager.class);
        kotlin.jvm.internal.j.g(aVarA3, "create(tcAccountContext,…enterManager::class.java)");
        NotificationCenterManager notificationCenterManager = (NotificationCenterManager) aVarA3;
        this.mNotificationCenterManager = notificationCenterManager;
        s7.a aVarA4 = s7.b.a(aVarG, DeviceShareRepository.class);
        kotlin.jvm.internal.j.g(aVarA4, "create(tcAccountContext,…reRepository::class.java)");
        this.mShareRepository = (DeviceShareRepository) aVarA4;
        MutableLiveData<List<NotificationMsgBean>> mutableLiveDataE = notificationCenterManager.E();
        final yf0.l<List<NotificationMsgBean>, pf0.j> lVar = new yf0.l<List<NotificationMsgBean>, pf0.j>() { // from class: com.tplink.iot.viewmodel.home.NotificationCenterViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<NotificationMsgBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<NotificationMsgBean> list) {
                NotificationCenterViewModel.this.mNotificationMsgListLiveData.postValue(list);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataE, new Observer() { // from class: com.tplink.iot.viewmodel.home.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationCenterViewModel.s(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Integer) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(NotificationCenterViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mDelOperationLiveData.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<List<NotificationCategoryBean>> A() {
        MutableLiveData<List<NotificationCategoryBean>> mutableLiveDataA = this.mNotificationCenterManager.A();
        kotlin.jvm.internal.j.g(mutableLiveDataA, "mNotificationCenterManager.categoryMsgLiveData");
        return mutableLiveDataA;
    }

    public final LiveData<Boolean> B() {
        return this.mDelOperationLiveData;
    }

    public final MutableLiveData<String> C() {
        return this.gotoPrivacyPolicyFlagLiveData;
    }

    public final MutableLiveData<List<NotificationMsgBean>> D() {
        MutableLiveData<List<NotificationMsgBean>> mutableLiveDataB = this.mNotificationCenterManager.B();
        kotlin.jvm.internal.j.g(mutableLiveDataB, "mNotificationCenterManager.importantMsgLiveData");
        return mutableLiveDataB;
    }

    public final MutableLiveData<Boolean> E() {
        return this.loadingLiveData;
    }

    public final pf0.j F() {
        this.mNotificationCenterManager.y().L0();
        return pf0.j.f86523a;
    }

    public final ze0.q<Integer> G(DeviceShareActionListParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<DeviceShareActionHandleListResult> qVarY = this.mShareRepository.y(params);
        final NotificationCenterViewModel$handleDeviceShare$1 notificationCenterViewModel$handleDeviceShare$1 = new yf0.l<DeviceShareActionHandleListResult, Integer>() { // from class: com.tplink.iot.viewmodel.home.NotificationCenterViewModel$handleDeviceShare$1
            @Override // yf0.l
            public final Integer invoke(DeviceShareActionHandleListResult shareActionHandleListResult) {
                ICEDataFromCloudPCResult iCEDataFromCloudPCResult;
                kotlin.jvm.internal.j.h(shareActionHandleListResult, "shareActionHandleListResult");
                List<DeviceShareActionHandleResult> failList = shareActionHandleListResult.getFailList();
                int iIntValue = 0;
                if (failList != null && !failList.isEmpty()) {
                    DeviceShareActionHandleResult deviceShareActionHandleResult = failList.get(0);
                    if (deviceShareActionHandleResult.getCode() == null) {
                        iIntValue = -1;
                    } else {
                        Integer code = deviceShareActionHandleResult.getCode();
                        kotlin.jvm.internal.j.g(code, "failHandleResult.code");
                        iIntValue = code.intValue();
                        if (iIntValue == 12301 && (iCEDataFromCloudPCResult = (ICEDataFromCloudPCResult) xc0.b.a(deviceShareActionHandleResult.getData(), ICEDataFromCloudPCResult.class)) != null) {
                            iIntValue = iCEDataFromCloudPCResult.getCodeFromPC();
                        }
                    }
                }
                return Integer.valueOf(iIntValue);
            }
        };
        ze0.q qVarI0 = qVarY.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.home.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return NotificationCenterViewModel.H(notificationCenterViewModel$handleDeviceShare$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "mShareRepository.handSha…  errorCode\n            }");
        return qVarI0;
    }

    public final ze0.a I(List<? extends NotificationMsgBean> hasReadList) {
        ze0.a aVarG = this.mNotificationCenterManager.b0(hasReadList).G(jf0.a.c());
        kotlin.jvm.internal.j.g(aVarG, "mNotificationCenterManag…scribeOn(Schedulers.io())");
        return aVarG;
    }

    public final void J(NotificationMsgBean msgBean) {
        kotlin.jvm.internal.j.h(msgBean, "msgBean");
        this.mNotificationCenterManager.a0(msgBean).G(jf0.a.c()).C();
    }

    public final void K(boolean z11) {
        this.mNotificationCenterManager.h0(z11);
    }

    public final boolean v(List<NotificationMsgBean> list) {
        kotlin.jvm.internal.j.h(list, "list");
        if (list.isEmpty()) {
            return false;
        }
        Iterator<NotificationMsgBean> it = list.iterator();
        while (it.hasNext()) {
            NotificationMsgBean next = it.next();
            if ((next == null || next.isReadFlag()) ? false : true) {
                return true;
            }
        }
        return false;
    }

    public final void w(List<? extends NotificationMsgBean> list) {
        ze0.a aVarL = this.mNotificationCenterManager.w(list).l(new df0.a() { // from class: com.tplink.iot.viewmodel.home.m0
            @Override // df0.a
            public final void run() {
                NotificationCenterViewModel.y(this.f58518a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.home.NotificationCenterViewModel$delMsg$2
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
                this.this$0.mDelOperationLiveData.postValue(Boolean.FALSE);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.home.n0
            @Override // df0.g
            public final void accept(Object obj) {
                NotificationCenterViewModel.z(lVar, obj);
            }
        }).C();
    }
}
