package com.tplink.hellotp.features.smartactions.manage.picker;

import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.smartactions.model.Rule;

/* JADX INFO: compiled from: SmartActionsPickerPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.smartactions.manage.picker.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21135c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final km.c f21136b;

    /* JADX INFO: compiled from: SmartActionsPickerPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rule f21137c;

        a(Rule rule) {
            this.f21137c = rule;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().S0();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f21135c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().F1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f21135c, "onFailed to update rule - " + this.f21137c.getAlias());
            if (c.this.C8()) {
                c.this.B8().F1();
            }
        }
    }

    c(km.c cVar) {
        this.f21136b = cVar;
    }

    @Override // com.tplink.hellotp.features.smartactions.manage.picker.a
    public void c7(Rule rule) {
        this.f21136b.e(rule, new a(rule));
    }
}
