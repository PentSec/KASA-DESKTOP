package com.tplink.iot.devices.camerahub.view.siren;

import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CameraHubSirenSoundFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CameraHubSirenSoundFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements yf0.l<SirenTypeList, pf0.j> {
    CameraHubSirenSoundFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, CameraHubSirenSoundFragment.class, "updateSirenTypesView", "updateSirenTypesView(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(SirenTypeList sirenTypeList) {
        invoke2(sirenTypeList);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SirenTypeList sirenTypeList) {
        ((CameraHubSirenSoundFragment) this.receiver).me(sirenTypeList);
    }
}
