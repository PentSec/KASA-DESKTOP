package com.tplink.hellotp.features.kasaweb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import ph.e;
import ph.g;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareWebActivity extends AbstractKasaWebActivity {
    public static Intent Dh(Context context) {
        return new Intent(context, (Class<?>) KasaCareWebActivity.class);
    }

    public static void Eh(Activity activity) {
        activity.startActivity(Dh(activity));
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected e zh() {
        return new e(g.a(KasaWebType.KASA_CARE), c.i().f());
    }
}
