package com.tplink.iot.devicecommon.utils;

import androidx.fragment.app.FragmentManager;
import com.tplink.iot.view.home.dialog.HomeItemRemoveFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceRemoveUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¨\u0006\b"}, d2 = {"", "deviceId", "Landroidx/fragment/app/FragmentManager;", "fm", "Lkotlin/Function0;", "Lpf0/j;", "removeAction", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final void b(String deviceId, FragmentManager fm2, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        kotlin.jvm.internal.j.h(fm2, "fm");
        HomeItemRemoveFragment homeItemRemoveFragmentA = HomeItemRemoveFragment.INSTANCE.a(deviceId, false);
        homeItemRemoveFragmentA.pd(new HomeItemRemoveFragment.b() { // from class: com.tplink.iot.devicecommon.utils.b
            @Override // com.tplink.iot.view.home.dialog.HomeItemRemoveFragment.b
            public final void a(boolean z11, String str) {
                c.c(aVar, z11, str);
            }
        });
        homeItemRemoveFragmentA.showSingle(fm2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.a aVar, boolean z11, String str) {
        kotlin.jvm.internal.j.h(str, "<anonymous parameter 1>");
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
