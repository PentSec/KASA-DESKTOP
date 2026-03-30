package com.tplink.libtapoiotapi.repository.child;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TRVRepository$setTempCorrectionInfo$3$1$1 extends FunctionReferenceImpl implements yf0.l<TemperatureCorrectionBean, pf0.j> {
    TRVRepository$setTempCorrectionInfo$3$1$1(Object obj) {
        super(1, obj, MutableLiveData.class, "postValue", "postValue(Ljava/lang/Object;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
        invoke2(temperatureCorrectionBean);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
        ((MutableLiveData) this.receiver).postValue(temperatureCorrectionBean);
    }
}
