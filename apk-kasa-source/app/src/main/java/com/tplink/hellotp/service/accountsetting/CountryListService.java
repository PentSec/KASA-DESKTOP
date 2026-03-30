package com.tplink.hellotp.service.accountsetting;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.service.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponseType;
import e9.c;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public class CountryListService extends JobIntentService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21885a = "CountryListService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f21886b = b.a();

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@Nullable Intent intent) {
        ByteArrayInputStream byteArrayInputStream;
        String string;
        try {
            HttpClient httpClient = new HttpClient(Utils.G(), "https://assets.tplinkra.com/datasets/country-codes.json");
            httpClient.setResponseType(HttpResponseType.BYTES);
            httpClient.setRequestMethod(SSLClient.HTTP_GET);
            byteArrayInputStream = new ByteArrayInputStream(httpClient.k().getBytes());
        } catch (Exception unused) {
            r.b(f21885a, "Download country list failed.");
            byteArrayInputStream = null;
        }
        if (byteArrayInputStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, Charset.forName("UTF-8")), 8);
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line + "\n");
                }
                byteArrayInputStream.close();
                string = sb2.toString();
            } catch (Exception unused2) {
                r.b(f21885a, "Parse country list failed.");
                string = "";
            }
        } else {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        r.a(f21885a, "Downloaded country list " + string.replace("\n", "").replace("\r", ""));
        c.d(this).f(string);
    }
}
