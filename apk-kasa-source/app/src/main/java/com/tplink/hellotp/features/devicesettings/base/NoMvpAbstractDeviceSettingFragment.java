package com.tplink.hellotp.features.devicesettings.base;

import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NoMvpAbstractDeviceSettingFragment extends AbstractDeviceSettingFragment<c, b<c>> {
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, q4.e
    public b<c> td() {
        return new a();
    }

    class a implements b<c> {
        a() {
        }

        @Override // p4.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void D1(c cVar) {
        }

        @Override // p4.a
        public void s4(boolean z11) {
        }
    }
}
