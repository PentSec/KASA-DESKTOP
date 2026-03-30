package com.tplink.iot.devicefeature.matter.view;

import com.tplink.iot.devicefeature.matter.viewmodel.MatterSetupCodeViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MatterBindToMatterFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class MatterBindToMatterFragment$handleSetupInfoRequestEvent$1 extends FunctionReferenceImpl implements yf0.a<pf0.j> {
    MatterBindToMatterFragment$handleSetupInfoRequestEvent$1(Object obj) {
        super(0, obj, MatterSetupCodeViewModel.class, "getMatterSetupInfoIfNull", "getMatterSetupInfoIfNull()V", 0);
    }

    @Override // yf0.a
    public /* bridge */ /* synthetic */ pf0.j invoke() {
        invoke2();
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MatterSetupCodeViewModel) this.receiver).f();
    }
}
