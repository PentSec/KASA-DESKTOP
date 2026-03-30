package com.tplink.libtapoiotapi.repository.child;

import com.tplink.libtpnetwork.IoTNetwork.bean.trv.LocalPast24hTempAndHumidityData;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: TRVRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/LocalPast24hTempAndHumidityData;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TRVRepository$getTempAndHumidityReport$1 extends Lambda implements yf0.l<Throwable, ze0.t<? extends LocalPast24hTempAndHumidityData>> {
    final /* synthetic */ TRVRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TRVRepository$getTempAndHumidityReport$1(TRVRepository tRVRepository) {
        super(1);
        this.this$0 = tRVRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalPast24hTempAndHumidityData b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (LocalPast24hTempAndHumidityData) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.t<? extends LocalPast24hTempAndHumidityData> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        ze0.q thingFeature = this.this$0.getThingFeature(EnumFeatureType.TEMP_HUMIDITY_RECORDS.getValue());
        final AnonymousClass1 anonymousClass1 = new yf0.l<com.google.gson.h, LocalPast24hTempAndHumidityData>() { // from class: com.tplink.libtapoiotapi.repository.child.TRVRepository$getTempAndHumidityReport$1.1
            @Override // yf0.l
            public final LocalPast24hTempAndHumidityData invoke(com.google.gson.h it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (LocalPast24hTempAndHumidityData) xc0.b.a(it, LocalPast24hTempAndHumidityData.class);
            }
        };
        return thingFeature.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.repository.child.ab
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVRepository$getTempAndHumidityReport$1.b(anonymousClass1, obj);
            }
        });
    }
}
