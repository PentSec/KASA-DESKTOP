package com.tplink.hellotp.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.model.AccountManager;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SendVerificationEmailService extends JobIntentService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f21883a = b.a();

    public static void a(Context context, String str) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) SendVerificationEmailService.class);
        intent.putExtra("EXTRA_KEY_EMAIL", str);
        JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) SendVerificationEmailService.class, f21883a, intent);
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra("EXTRA_KEY_EMAIL");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        i.u();
        AccountManager.getInstance().d(stringExtra);
    }
}
