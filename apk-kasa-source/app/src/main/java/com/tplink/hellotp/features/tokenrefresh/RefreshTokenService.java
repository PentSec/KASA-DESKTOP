package com.tplink.hellotp.features.tokenrefresh;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.tplink.hellotp.service.AppJobIntentService;
import com.tplink.hellotp.service.b;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class RefreshTokenService extends AppJobIntentService {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f21182r = b.a();

    @Override // com.tplink.hellotp.service.AppJobIntentService
    protected void h(@NonNull Intent intent) {
        r.e("RefreshTokenService", "refresh the token");
        k();
    }

    private void k() {
    }
}
