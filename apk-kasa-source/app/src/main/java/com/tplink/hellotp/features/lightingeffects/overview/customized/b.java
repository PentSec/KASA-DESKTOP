package com.tplink.hellotp.features.lightingeffects.overview.customized;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: CustomizedEffectsSectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nJ\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "", "Lyh/a;", "w0", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/d;", "viewState", "Lpf0/j;", "rf", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends rn.c, lo.a {

    /* JADX INFO: compiled from: CustomizedEffectsSectionContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "onEvent", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void onEvent(c cVar);
    }

    void rf(d dVar);

    List<LightingEffectItemViewModel> w0();
}
