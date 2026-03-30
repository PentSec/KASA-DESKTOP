package com.tplink.iot.dailysummary.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.dailysummary.network.DailySummaryRepository;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseSummaryViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/iot/dailysummary/viewmodel/BaseSummaryViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "z", "Lze0/q;", "", "w", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "a", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", ExifInterface.LONGITUDE_EAST, "()Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "cameraDevice", "Lcom/tplink/iot/dailysummary/network/DailySummaryRepository;", "b", "Lcom/tplink/iot/dailysummary/network/DailySummaryRepository;", "H", "()Lcom/tplink/iot/dailysummary/network/DailySummaryRepository;", "setMDailySummaryRepository", "(Lcom/tplink/iot/dailysummary/network/DailySummaryRepository;)V", "mDailySummaryRepository", "Landroidx/lifecycle/LiveData;", "", "c", "Lpf0/f;", "F", "()Landroidx/lifecycle/LiveData;", "deviceNameLiveData", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "J", "()Landroidx/lifecycle/MutableLiveData;", "mIsCurDeviceCanCreateSummary", "Lio/reactivex/subjects/c;", "e", "I", "()Lio/reactivex/subjects/c;", "mDeviceSupportSubject", "Ljava/util/concurrent/atomic/AtomicBoolean;", "f", "G", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "mCheckingDeviceSupport", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class BaseSummaryViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ALCameraDevice cameraDevice;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DailySummaryRepository mDailySummaryRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceNameLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mIsCurDeviceCanCreateSummary;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceSupportSubject;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCheckingDeviceSupport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSummaryViewModel(Application application, ALCameraDevice cameraDevice) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDevice, "cameraDevice");
        this.cameraDevice = cameraDevice;
        s7.a aVarA = s7.b.a(u10.a.g(), DailySummaryRepository.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…ository::class.java\n    )");
        this.mDailySummaryRepository = (DailySummaryRepository) aVarA;
        this.deviceNameLiveData = kotlin.b.b(new yf0.a<MediatorLiveData<String>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$deviceNameLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MediatorLiveData<String> invoke() {
                MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
                BaseSummaryViewModel baseSummaryViewModel = this.this$0;
                String deviceAlias = baseSummaryViewModel.getCameraDevice().getDeviceAlias();
                if (deviceAlias == null && (deviceAlias = baseSummaryViewModel.getCameraDevice().getDeviceModel()) == null) {
                    deviceAlias = "";
                }
                mediatorLiveData.setValue(deviceAlias);
                return mediatorLiveData;
            }
        });
        this.mIsCurDeviceCanCreateSummary = new MutableLiveData<>();
        this.mDeviceSupportSubject = kotlin.b.b(new yf0.a<PublishSubject<Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$mDeviceSupportSubject$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PublishSubject<Boolean> invoke() {
                return PublishSubject.x1();
            }
        });
        this.mCheckingDeviceSupport = kotlin.b.b(new yf0.a<AtomicBoolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$mCheckingDeviceSupport$2
            @Override // yf0.a
            public final AtomicBoolean invoke() {
                return new AtomicBoolean(false);
            }
        });
        SummaryManager.f24937a.k(cameraDevice);
        w().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AtomicBoolean G() {
        return (AtomicBoolean) this.mCheckingDeviceSupport.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.reactivex.subjects.c<Boolean> I() {
        Object value = this.mDeviceSupportSubject.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mDeviceSupportSubject>(...)");
        return (io.reactivex.subjects.c) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        ze0.q qVarH0 = ze0.q.h0(1);
        final yf0.l<Integer, Boolean> lVar = new yf0.l<Integer, Boolean>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$doCheckDeviceSupportDailySummary$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Integer it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(!this.this$0.G().get());
            }
        };
        ze0.q qVarN = qVarH0.N(new df0.n() { // from class: com.tplink.iot.dailysummary.viewmodel.y
            @Override // df0.n
            public final boolean test(Object obj) {
                return BaseSummaryViewModel.A(lVar, obj);
            }
        });
        final yf0.l<Integer, ze0.t<? extends Boolean>> lVar2 = new yf0.l<Integer, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$doCheckDeviceSupportDailySummary$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Integer it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.G().set(true);
                return this.this$0.getMDailySummaryRepository().a0(this.this$0.getCameraDevice(), null);
            }
        };
        ze0.q qVarO0 = qVarN.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryViewModel.B(lVar2, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar3 = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$doCheckDeviceSupportDailySummary$3
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.G().set(false);
                Boolean boolG = SummaryManager.f24937a.g(this.this$0.getCameraDevice().getDeviceId());
                boolean zBooleanValue = boolG != null ? boolG.booleanValue() : false;
                BaseSummaryViewModel baseSummaryViewModel = this.this$0;
                baseSummaryViewModel.J().setValue(Boolean.valueOf(zBooleanValue));
                baseSummaryViewModel.I().onNext(Boolean.valueOf(zBooleanValue));
                return ze0.q.h0(Boolean.valueOf(zBooleanValue));
            }
        };
        ze0.q qVarP = qVarO0.P(new df0.l() { // from class: com.tplink.iot.dailysummary.viewmodel.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return BaseSummaryViewModel.C(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$doCheckDeviceSupportDailySummary$4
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
                this.this$0.G().set(false);
                this.this$0.J().postValue(Boolean.FALSE);
                qb0.a.e("checkSupportDailySummary failed " + th2.getMessage());
            }
        };
        qVarP.E(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.b0
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryViewModel.D(lVar4, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final ALCameraDevice getCameraDevice() {
        return this.cameraDevice;
    }

    public final LiveData<String> F() {
        return (LiveData) this.deviceNameLiveData.getValue();
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    protected final DailySummaryRepository getMDailySummaryRepository() {
        return this.mDailySummaryRepository;
    }

    protected final MutableLiveData<Boolean> J() {
        return this.mIsCurDeviceCanCreateSummary;
    }

    public final ze0.q<Boolean> w() {
        ze0.q<Boolean> qVarH0;
        Boolean boolG = SummaryManager.f24937a.g(this.cameraDevice.getDeviceId());
        if (boolG != null) {
            boolean zBooleanValue = boolG.booleanValue();
            this.mIsCurDeviceCanCreateSummary.setValue(Boolean.valueOf(zBooleanValue));
            qVarH0 = ze0.q.h0(Boolean.valueOf(zBooleanValue));
        } else {
            qVarH0 = null;
        }
        if (qVarH0 != null) {
            return qVarH0;
        }
        ze0.q<Boolean> qVarW0 = I().W0(1L);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.dailysummary.viewmodel.BaseSummaryViewModel$checkDeviceSupportDailySummary$2$1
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
                this.$this_run.z();
            }
        };
        ze0.q<Boolean> qVarH = qVarW0.H(new df0.g() { // from class: com.tplink.iot.dailysummary.viewmodel.x
            @Override // df0.g
            public final void accept(Object obj) {
                BaseSummaryViewModel.y(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarH, "run {\n            // 不存在…              }\n        }");
        return qVarH;
    }
}
