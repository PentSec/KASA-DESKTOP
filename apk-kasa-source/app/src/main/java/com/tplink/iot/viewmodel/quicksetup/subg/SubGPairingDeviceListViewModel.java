package com.tplink.iot.viewmodel.quicksetup.subg;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceListResult;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import com.tplink.libtpnetwork.enumerate.EnumSubDeviceCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGPairingDeviceListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGPairingDeviceListViewModel;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceInfo;", "pairingDeviceList", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubChildControlRepository;", "u", "", "hubDeviceIdMD5", "B", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceList;", "v", "pairingDeviceInfo", "Lze0/a;", "s", "a", "Ljava/lang/String;", "mHubDeviceIdMD5", "", "b", "Ljava/util/List;", "mPairingDeviceList", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "mPairingDeviceListLiveData", "Landroidx/lifecycle/LiveData;", "d", "Landroidx/lifecycle/LiveData;", "z", "()Landroidx/lifecycle/LiveData;", "pairingDeviceListLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGPairingDeviceListViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mHubDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<PairingDeviceInfo> mPairingDeviceList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<PairingDeviceInfo>> mPairingDeviceListLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PairingDeviceInfo>> pairingDeviceListLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubGPairingDeviceListViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.mHubDeviceIdMD5 = "";
        this.mPairingDeviceList = new ArrayList();
        MutableLiveData<List<PairingDeviceInfo>> mutableLiveData = new MutableLiveData<>();
        this.mPairingDeviceListLiveData = mutableLiveData;
        this.pairingDeviceListLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(List<PairingDeviceInfo> list) {
        this.mPairingDeviceList.clear();
        List<PairingDeviceInfo> list2 = list;
        if (!(list2 == null || list2.isEmpty())) {
            this.mPairingDeviceList.addAll(list2);
        }
        this.mPairingDeviceListLiveData.postValue(this.mPairingDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final CameraHubChildControlRepository u() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mHubDeviceIdMD5, CameraHubChildControlRepository.class);
        kotlin.jvm.internal.j.g(bVarE, "createCamera(mHubDeviceI…olRepository::class.java)");
        return (CameraHubChildControlRepository) bVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B(String hubDeviceIdMD5) {
        kotlin.jvm.internal.j.h(hubDeviceIdMD5, "hubDeviceIdMD5");
        this.mHubDeviceIdMD5 = hubDeviceIdMD5;
        A(null);
    }

    public final ze0.a s(PairingDeviceInfo pairingDeviceInfo) {
        kotlin.jvm.internal.j.h(pairingDeviceInfo, "pairingDeviceInfo");
        final String mac = pairingDeviceInfo.getMac();
        ze0.q<AddPairingDeviceListResult> qVarG = u().G(kotlin.collections.q.d(new AddPairingDeviceInfo(mac, null, 2, null)));
        final yf0.l<AddPairingDeviceListResult, ze0.e> lVar = new yf0.l<AddPairingDeviceListResult, ze0.e>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel$addCameraPairingDevice$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(AddPairingDeviceListResult result) {
                Object next;
                kotlin.jvm.internal.j.h(result, "result");
                List<AddPairingDeviceInfo> pairingDeviceList = result.getPairingDeviceList();
                Integer errorCode = null;
                if (pairingDeviceList != null) {
                    String str = mac;
                    Iterator<T> it = pairingDeviceList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.j.c(((AddPairingDeviceInfo) next).getMac(), str)) {
                            break;
                        }
                    }
                    AddPairingDeviceInfo addPairingDeviceInfo = (AddPairingDeviceInfo) next;
                    if (addPairingDeviceInfo != null) {
                        errorCode = addPairingDeviceInfo.getErrorCode();
                    }
                }
                if (errorCode != null && errorCode.intValue() == 0) {
                    return ze0.a.e();
                }
                return ze0.a.p(new Throwable("Camera Hub addPairingDeviceList fail. Error Code: " + errorCode));
            }
        };
        ze0.a aVarT = qVarG.T(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGPairingDeviceListViewModel.t(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "deviceMac = pairingDevic…          }\n            }");
        return aVarT;
    }

    public final ze0.q<PairingDeviceList> v() {
        List listI;
        CameraHubChildControlRepository cameraHubChildControlRepositoryU = u();
        List<SubThingCategoryBean> value = cameraHubChildControlRepositoryU.S().getValue();
        if (value != null) {
            listI = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                EnumSubDeviceCategory enumSubDeviceCategoryFromString = EnumSubDeviceCategory.fromString(((SubThingCategoryBean) it.next()).getCategory());
                if (enumSubDeviceCategoryFromString != null) {
                    listI.add(enumSubDeviceCategoryFromString);
                }
            }
        } else {
            listI = null;
        }
        if (listI == null) {
            listI = kotlin.collections.r.i();
        }
        List<String> listN = kotlin.collections.r.n(EnumSubDeviceCategory.IPCAMERA.getCategory());
        EnumSubDeviceCategory enumSubDeviceCategory = EnumSubDeviceCategory.DOORBELL;
        if (listI.contains(enumSubDeviceCategory)) {
            listN.add(enumSubDeviceCategory.getCategory());
        }
        ze0.q<PairingDeviceList> qVarN = cameraHubChildControlRepositoryU.N(listN);
        final yf0.l<PairingDeviceList, pf0.j> lVar = new yf0.l<PairingDeviceList, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel$getCameraHubPairingDeviceList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PairingDeviceList pairingDeviceList) {
                invoke2(pairingDeviceList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PairingDeviceList pairingDeviceList) {
                this.this$0.A(pairingDeviceList.getPairingDeviceList());
            }
        };
        ze0.q<PairingDeviceList> qVarG = qVarN.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.g
            @Override // df0.g
            public final void accept(Object obj) {
                SubGPairingDeviceListViewModel.w(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel$getCameraHubPairingDeviceList$2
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
                this.this$0.A(null);
            }
        };
        ze0.q<PairingDeviceList> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.h
            @Override // df0.g
            public final void accept(Object obj) {
                SubGPairingDeviceListViewModel.y(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getCameraHubPairingD…null)\n            }\n    }");
        return qVarE;
    }

    public final LiveData<List<PairingDeviceInfo>> z() {
        return this.pairingDeviceListLiveData;
    }
}
