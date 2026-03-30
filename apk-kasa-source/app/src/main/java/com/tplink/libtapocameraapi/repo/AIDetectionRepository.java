package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BabyCryingDetectionInfo;
import com.tplink.libtapocameranetwork.model.HumanRecognitionInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import kotlin.Metadata;

/* JADX INFO: compiled from: AIDetectionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bJ%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001b¨\u0006*"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/AIDetectionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "", "enableBabyCryingDetection", "Lpf0/j;", "K", "", "sensitivity", "", ExifInterface.LONGITUDE_WEST, "sensitivityDigital", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libtapocameranetwork/model/BabyCryingDetectionInfo;", "babyCryingDetectionInfo", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapocameranetwork/model/HumanRecognitionInfo;", "humanRecognitionInfo", "U", "Lze0/q;", "L", PreviewAudio.AUDIO_ENABLE, "P", "(ZLjava/lang/Integer;)Lze0/q;", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "I", "()Landroidx/lifecycle/MutableLiveData;", "humanRecognitionEnabled", "c", "J", "humanRecognitionSensitivity", "d", "G", "babyCryingDetectionEnabled", "e", "H", "babyCryingSensitivity", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AIDetectionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> humanRecognitionEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> humanRecognitionSensitivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> babyCryingDetectionEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> babyCryingSensitivity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDetectionRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.humanRecognitionEnabled = new MutableLiveData<>();
        this.humanRecognitionSensitivity = new MutableLiveData<>();
        this.babyCryingDetectionEnabled = new MutableLiveData<>();
        this.babyCryingSensitivity = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(boolean z11) {
        if (getIoTDeviceContext() == null || getIoTDeviceContext().getDeviceIdMD5() == null || w10.e.a(getIoTDeviceContext().getDeviceIdMD5()).booleanValue() || !z11) {
            return;
        }
        w10.e.n(getIoTDeviceContext().getDeviceIdMD5(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    private final String V(int sensitivityDigital) {
        return sensitivityDigital != 0 ? sensitivityDigital != 50 ? sensitivityDigital != 100 ? "low" : "high" : "medium" : "low";
    }

    private final int W(String sensitivity) {
        int iHashCode = sensitivity.hashCode();
        if (iHashCode == -1078030475) {
            return !sensitivity.equals("medium") ? 0 : 50;
        }
        if (iHashCode != 107348) {
            return (iHashCode == 3202466 && sensitivity.equals("high")) ? 100 : 0;
        }
        sensitivity.equals("low");
        return 0;
    }

    public final MutableLiveData<Boolean> G() {
        return this.babyCryingDetectionEnabled;
    }

    public final MutableLiveData<Integer> H() {
        return this.babyCryingSensitivity;
    }

    public final MutableLiveData<Boolean> I() {
        return this.humanRecognitionEnabled;
    }

    public final MutableLiveData<Integer> J() {
        return this.humanRecognitionSensitivity;
    }

    public final ze0.q<Boolean> L(final boolean enableBabyCryingDetection, final int sensitivity) {
        ze0.q qVarO0 = t().J7(enableBabyCryingDetection, V(sensitivity)).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setBabyCryingDetectionConfig$1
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
                this.this$0.G().setValue(Boolean.valueOf(enableBabyCryingDetection));
                this.this$0.H().setValue(Integer.valueOf(sensitivity));
                this.this$0.K(enableBabyCryingDetection);
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.d
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionRepository.M(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setBabyCryingDetectionConfig$2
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
                this.this$0.G().setValue(this.this$0.G().getValue());
                this.this$0.H().setValue(this.this$0.H().getValue());
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.e
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionRepository.N(lVar2, obj);
            }
        });
        final AIDetectionRepository$setBabyCryingDetectionConfig$3 aIDetectionRepository$setBabyCryingDetectionConfig$3 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setBabyCryingDetectionConfig$3
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return AIDetectionRepository.O(aIDetectionRepository$setBabyCryingDetectionConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun setBabyCryingDetecti…      .map { true }\n    }");
        return qVarI0;
    }

    public final ze0.q<Boolean> P(final boolean enable, Integer sensitivity) {
        ze0.q qVarO0 = t().d8(enable, sensitivity).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setHumanRecognitionConfig$1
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
                this.this$0.I().setValue(Boolean.valueOf(enable));
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.a
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionRepository.Q(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setHumanRecognitionConfig$2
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
                this.this$0.I().setValue(this.this$0.I().getValue());
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.b
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionRepository.R(lVar2, obj);
            }
        });
        final AIDetectionRepository$setHumanRecognitionConfig$3 aIDetectionRepository$setHumanRecognitionConfig$3 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.AIDetectionRepository$setHumanRecognitionConfig$3
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return AIDetectionRepository.S(aIDetectionRepository$setHumanRecognitionConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun setHumanRecognitionC…      .map { true }\n    }");
        return qVarI0;
    }

    public final void T(BabyCryingDetectionInfo babyCryingDetectionInfo) {
        kotlin.jvm.internal.j.h(babyCryingDetectionInfo, "babyCryingDetectionInfo");
        this.babyCryingDetectionEnabled.postValue(Boolean.valueOf(OptionSwitch.INSTANCE.isOn(babyCryingDetectionInfo.getEnabled())));
        this.babyCryingSensitivity.postValue(Integer.valueOf(W(babyCryingDetectionInfo.getSensitivity())));
    }

    public final void U(HumanRecognitionInfo humanRecognitionInfo) {
        kotlin.jvm.internal.j.h(humanRecognitionInfo, "humanRecognitionInfo");
        this.humanRecognitionEnabled.postValue(Boolean.valueOf(OptionSwitch.INSTANCE.isOn(humanRecognitionInfo.getEnabled())));
        MutableLiveData<Integer> mutableLiveData = this.humanRecognitionSensitivity;
        String sensitivity = humanRecognitionInfo.getSensitivity();
        mutableLiveData.postValue(sensitivity != null ? Integer.valueOf(Integer.parseInt(sensitivity)) : null);
    }
}
