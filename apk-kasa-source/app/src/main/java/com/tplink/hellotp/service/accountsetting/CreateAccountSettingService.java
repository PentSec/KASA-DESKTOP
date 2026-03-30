package com.tplink.hellotp.service.accountsetting;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.service.b;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.UpdateAccountSettingRequest;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import td0.c;
import zd0.a;

/* JADX INFO: loaded from: classes3.dex */
public class CreateAccountSettingService extends JobIntentService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f21890d;

    static {
        String simpleName = CreateAccountSettingService.class.getSimpleName();
        f21887a = simpleName + ".KEY_COUNTRY_CODE";
        f21888b = simpleName + ".KEY_LOCALE";
        f21889c = simpleName + ".KEY_IS_CREATE_SETTING";
        f21890d = b.a();
    }

    @Nullable
    private String a(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra(f21887a);
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return stringExtra;
    }

    private boolean b(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return true;
        }
        return intent.getBooleanExtra(f21889c, true);
    }

    @Nullable
    private String c(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra(f21888b);
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return stringExtra;
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@Nullable Intent intent) {
        Object obj;
        CloudClient authenticationClient = ClientFactory.getAuthenticationClient();
        String strA = a(intent);
        String strC = c(intent);
        boolean zB = b(intent);
        AccountSetting accountSettingBuild = AccountSetting.builder().build();
        if (strA != null) {
            accountSettingBuild.setCountryCode(strA);
        }
        if (strC != null) {
            accountSettingBuild.setLocale(strC);
        }
        if (zB) {
            CreateAccountSettingRequest createAccountSettingRequest = new CreateAccountSettingRequest();
            createAccountSettingRequest.setAccountSetting(accountSettingBuild);
            obj = createAccountSettingRequest;
        } else {
            UpdateAccountSettingRequest updateAccountSettingRequest = new UpdateAccountSettingRequest();
            updateAccountSettingRequest.setAccountSetting(accountSettingBuild);
            obj = updateAccountSettingRequest;
        }
        authenticationClient.invoke(IOTRequest.builder().withRequest(obj).withUserContext(c.o(a.s(this))).build());
    }
}
