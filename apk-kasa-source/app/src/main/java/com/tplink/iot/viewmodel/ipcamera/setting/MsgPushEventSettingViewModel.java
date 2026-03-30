package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.MsgPushRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.MsgPushEvent;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MsgPushEventSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004JB\u0010\u000f\u001a\u00020\u00042\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b%\u0010\u0007\u0012\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00062"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/MsgPushEventSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "homeAwayStatus", "Lpf0/j;", "C", ExifInterface.LONGITUDE_EAST, "I", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/PushEventItem;", "Lkotlin/collections/ArrayList;", "pushEventItems", "Lkotlin/Function0;", "onSuccess", "onFailure", "N", "Lcom/tplink/libtapocameraapi/repo/MsgPushRepository;", "a", "Lcom/tplink/libtapocameraapi/repo/MsgPushRepository;", "mRepository", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "D", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "", "d", "Landroidx/lifecycle/MutableLiveData;", "B", "()Landroidx/lifecycle/MutableLiveData;", "pushEventItemsLiveData", "e", "getHomeAwayStatus$annotations", "()V", "", "f", "Z", "inHomeMode", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MsgPushEventSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MsgPushRepository mRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<PushEventItem>> pushEventItemsLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean inHomeMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgPushEventSettingViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarE = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceContext.getDeviceIdMD5(), MsgPushRepository.class);
        kotlin.jvm.internal.j.g(bVarE, "createCamera(\n        de…ository::class.java\n    )");
        this.mRepository = (MsgPushRepository) bVarE;
        String deviceIdMD5 = deviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "deviceContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.isLoading = new ObservableBoolean();
        this.pushEventItemsLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(MsgPushEventSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(final MsgPushEventSettingViewModel this$0, com.tplink.libtpmediaother.database.model.e eVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (eVar.a0() != null && !eVar.a0().isEmpty()) {
            this$0.pushEventItemsLiveData.postValue(com.tplink.iot.view.ipcamera.preview.mode.a.j(eVar.a0()));
            return;
        }
        ze0.q<MsgPushEvent> qVarH = this$0.mRepository.H();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$loadDataListFromDBorOriginalFromDevice$1$1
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
        ze0.q<MsgPushEvent> qVarH2 = qVarH.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.K(lVar, obj);
            }
        });
        final yf0.l<MsgPushEvent, pf0.j> lVar2 = new yf0.l<MsgPushEvent, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$loadDataListFromDBorOriginalFromDevice$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MsgPushEvent msgPushEvent) {
                invoke2(msgPushEvent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MsgPushEvent msgPushEvent) {
                this.this$0.B().postValue(msgPushEvent.getMsgPushEventList());
            }
        };
        qVarH2.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.L(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gb
            @Override // df0.a
            public final void run() {
                MsgPushEventSettingViewModel.M(this.f61138a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(MsgPushEventSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(MsgPushEventSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(ArrayList pushEventItems, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(pushEventItems, "$pushEventItems");
        kotlin.jvm.internal.j.h(info, "info");
        info.k1(com.tplink.iot.view.ipcamera.preview.mode.a.g(pushEventItems));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<List<PushEventItem>> B() {
        return this.pushEventItemsLiveData;
    }

    public final void C(int i11) {
        this.homeAwayStatus = i11;
        this.inHomeMode = i11 == 1;
        if (i11 == 3) {
            E();
        } else {
            I();
        }
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final void E() {
        ze0.q<MsgPushEvent> qVarH = this.mRepository.H();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$loadConfigFromLocalNet$1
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
        ze0.q<MsgPushEvent> qVarH2 = qVarH.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.eb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.F(lVar, obj);
            }
        });
        final yf0.l<MsgPushEvent, pf0.j> lVar2 = new yf0.l<MsgPushEvent, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$loadConfigFromLocalNet$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MsgPushEvent msgPushEvent) {
                invoke2(msgPushEvent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MsgPushEvent msgPushEvent) {
                this.this$0.B().postValue(msgPushEvent.getMsgPushEventList());
            }
        };
        qVarH2.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.hb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.G(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ib
            @Override // df0.a
            public final void run() {
                MsgPushEventSettingViewModel.H(this.f61180a);
            }
        }).L0();
    }

    public final void I() {
        z70.o.s(this.mDeviceIdMD5, this.inHomeMode, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ob
            @Override // h80.b
            public final void a(Object obj) {
                MsgPushEventSettingViewModel.J(this.f61304a, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public final void N(final ArrayList<PushEventItem> pushEventItems, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        kotlin.jvm.internal.j.h(pushEventItems, "pushEventItems");
        int i11 = this.homeAwayStatus;
        if (i11 != 3) {
            z70.o.H(this.mDeviceIdMD5, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.nb
                @Override // h80.b
                public final void a(Object obj) {
                    MsgPushEventSettingViewModel.P(pushEventItems, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        ze0.a aVarQ = this.mRepository.Q(pushEventItems);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$setMsgPushEventList$1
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
        ze0.a aVarL = aVarQ.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.Q(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kb
            @Override // df0.a
            public final void run() {
                MsgPushEventSettingViewModel.R(aVar);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel$setMsgPushEventList$3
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
                yf0.a<pf0.j> aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.invoke();
                }
                this.B().postValue(this.B().getValue());
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.lb
            @Override // df0.g
            public final void accept(Object obj) {
                MsgPushEventSettingViewModel.S(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.mb
            @Override // df0.a
            public final void run() {
                MsgPushEventSettingViewModel.O(this.f61264a);
            }
        }).C();
    }
}
