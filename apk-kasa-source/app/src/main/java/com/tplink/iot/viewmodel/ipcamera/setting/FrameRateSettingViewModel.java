package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.LiveVideoRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.FrameRate;
import com.tplink.libtapocameranetwork.model.VideoCapability;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: FrameRateSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\bJ\b\u0010\n\u001a\u00020\u0006H\u0014R\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n \f*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\b0)8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\b028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006>"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/FrameRateSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "frameRate", "position", "oldPosition", "Lpf0/j;", "B", "", "z", "onCleared", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/libtapocameraapi/repo/LiveVideoRepository;", "liveVideoRepository", "Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "b", "Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "batterySettingRepository", "Ljava/util/ArrayList;", "c", "Ljava/util/ArrayList;", "t", "()Ljava/util/ArrayList;", "setFrameRates", "(Ljava/util/ArrayList;)V", "frameRates", "d", "I", "y", "()I", "F", "(I)V", "selectIndex", "Landroidx/databinding/ObservableBoolean;", "e", "Landroidx/databinding/ObservableBoolean;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "v", "()Landroidx/lifecycle/MutableLiveData;", "mSelectIndexLiveData", "g", "u", "mErrorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "i", "Landroidx/lifecycle/MediatorLiveData;", "w", "()Landroidx/lifecycle/MediatorLiveData;", "powerSaveModeLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FrameRateSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LiveVideoRepository liveVideoRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final BatterySettingRepository batterySettingRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Integer> frameRates;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int selectIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> mSelectIndexLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mErrorLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> powerSaveModeLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameRateSettingViewModel(Application application, TPCameraDeviceContext deviceContext) {
        Integer next;
        List<String> frameRates;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        LiveVideoRepository liveVideoRepository = (LiveVideoRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, LiveVideoRepository.class);
        this.liveVideoRepository = liveVideoRepository;
        this.batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, BatterySettingRepository.class);
        this.frameRates = new ArrayList<>();
        this.isLoading = new ObservableBoolean(false);
        this.mSelectIndexLiveData = new MutableLiveData<>();
        this.mErrorLiveData = new MutableLiveData<>();
        this.powerSaveModeLiveData = new MediatorLiveData<>();
        VideoCapability videoCapabilityQ = liveVideoRepository.Q();
        if (videoCapabilityQ != null && (frameRates = videoCapabilityQ.getFrameRates()) != null) {
            for (String str : frameRates) {
                Integer numK = kotlin.text.s.k(str);
                if (numK != null) {
                    numK.intValue();
                    this.frameRates.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
        }
        List listG0 = CollectionsKt___CollectionsKt.g0(this.frameRates);
        this.frameRates.clear();
        this.frameRates.addAll(listG0);
        String strL = this.liveVideoRepository.L();
        if (strL != null) {
            Iterator<Integer> it = kotlin.collections.r.j(this.frameRates).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.j.c(kotlin.text.s.k(strL), this.frameRates.get(next.intValue()))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Integer num = next;
            this.selectIndex = num != null ? num.intValue() : 0;
        }
        this.mSelectIndexLiveData.postValue(Integer.valueOf(this.selectIndex));
        MediatorLiveData<Boolean> mediatorLiveData = this.powerSaveModeLiveData;
        MutableLiveData<BatteryPowerSave> mutableLiveData = this.batterySettingRepository.f65931d;
        final yf0.l<BatteryPowerSave, pf0.j> lVar = new yf0.l<BatteryPowerSave, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BatteryPowerSave batteryPowerSave) {
                invoke2(batteryPowerSave);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BatteryPowerSave batteryPowerSave) {
                FrameRateSettingViewModel.this.w().postValue(Boolean.valueOf(FrameRateSettingViewModel.this.z()));
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FrameRateSettingViewModel.s(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(FrameRateSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final void B(int i11, final int i12, final int i13) {
        ze0.q<Boolean> qVarL0 = this.liveVideoRepository.l0(new FrameRate("main", String.valueOf(i11)));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel$setFrameRate$1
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
                this.this$0.v().setValue(Integer.valueOf(i12));
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarH = qVarL0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f9
            @Override // df0.g
            public final void accept(Object obj) {
                FrameRateSettingViewModel.C(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel$setFrameRate$2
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
                this.this$0.v().setValue(Integer.valueOf(i13));
                this.this$0.u().setValue(Boolean.TRUE);
            }
        };
        qVarH.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g9
            @Override // df0.g
            public final void accept(Object obj) {
                FrameRateSettingViewModel.D(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h9
            @Override // df0.a
            public final void run() {
                FrameRateSettingViewModel.E(this.f61154a);
            }
        }).L0();
    }

    public final void F(int i11) {
        this.selectIndex = i11;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.powerSaveModeLiveData.removeSource(this.batterySettingRepository.f65931d);
    }

    public final ArrayList<Integer> t() {
        return this.frameRates;
    }

    public final MutableLiveData<Boolean> u() {
        return this.mErrorLiveData;
    }

    public final MutableLiveData<Integer> v() {
        return this.mSelectIndexLiveData;
    }

    public final MediatorLiveData<Boolean> w() {
        return this.powerSaveModeLiveData;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final int getSelectIndex() {
        return this.selectIndex;
    }

    public final boolean z() {
        return this.batterySettingRepository.e0();
    }
}
