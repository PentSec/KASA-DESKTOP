package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import com.tplink.libtapocameranetwork.model.Response;

/* JADX INFO: loaded from: classes6.dex */
public class ResolutionRepository extends CameraRepository {
    public ResolutionRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean A(Response response) throws Exception {
        return Boolean.TRUE;
    }

    public ze0.q<Boolean> B(ResolutionType resolutionType) {
        return t().O8(resolutionType).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.qg
            @Override // df0.l
            public final Object apply(Object obj) {
                return ResolutionRepository.A((Response) obj);
            }
        });
    }
}
