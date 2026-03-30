package com.tplink.hellotp.domain.kasacare;

import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.c;

/* JADX INFO: compiled from: KasaCareCameraFreeOfferingEligibilityInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/domain/kasacare/a;", "Lv8/b;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "devices", "Lkotlin/Pair;", "Lcom/tplink/hellotp/features/kasacare/model/KasaCareSubscriptionPlan;", "J", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {
    Object J(List<? extends DeviceContext> list, c<? super List<? extends Pair<? extends DeviceContext, ? extends KasaCareSubscriptionPlan>>> cVar);
}
