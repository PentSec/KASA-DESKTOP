package com.tplink.hellotp.util;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.tplink.hellotp.shared.ConnectionStatusEnum;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: AppResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends AndroidResponseHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f22977c;

    public c(b bVar) {
        this.f22977c = bVar;
    }

    @NonNull
    private String j(b bVar) {
        return bVar.c() != null ? bVar.c().getDeviceId() : "";
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    @CallSuper
    public void d(IOTResponse iOTResponse) {
        ve0.c.b().i(new cn.e(ConnectionStatusEnum.AVAILABLE, j(this.f22977c)));
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void e(IOTResponse iOTResponse) {
        b bVar = this.f22977c;
        if (bVar == null || !bVar.d()) {
            return;
        }
        ve0.c.b().i(new cn.e(ConnectionStatusEnum.CONTEXT_SWITCH_ERROR, j(this.f22977c)));
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    @CallSuper
    public void f(IOTResponse iOTResponse) {
        b bVar = this.f22977c;
        if (bVar == null || bVar.b() == null || iOTResponse == null || iOTResponse.getException() == null) {
            return;
        }
        if ((iOTResponse.getException() instanceof NoRouteToHostException) || (iOTResponse.getException() instanceof UnknownHostException)) {
            ve0.c.b().i(this.f22977c.b());
        }
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    @CallSuper
    public void h(IOTResponse iOTResponse) {
        super.h(iOTResponse);
    }

    @Override // com.tplinkra.android.AndroidResponseHandler
    public void g(IOTResponse iOTResponse) {
    }
}
