package com.tplink.hellotp.ui.picker.list;

import com.tplink.hellotp.ui.mvp.c;
import un.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NoMvpAbstractPickerFragment<VM extends b> extends AbstractPickerFragment<VM, c, com.tplink.hellotp.ui.mvp.b<c>> {
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, q4.e
    public com.tplink.hellotp.ui.mvp.b<c> td() {
        return new a();
    }

    class a implements com.tplink.hellotp.ui.mvp.b<c> {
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
