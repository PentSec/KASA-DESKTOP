package com.tplink.hellotp.features.promotions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity;
import com.tplink.hellotp.features.kasaweb.KasaWebType;
import ph.e;
import ph.g;
import qh.a;
import u7.p;
import ul.d;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class KasaAppPromotionsWebActivity extends AbstractKasaWebActivity {
    public static Intent Dh(Context context) {
        return new Intent(context, (Class<?>) KasaAppPromotionsWebActivity.class);
    }

    private void Eh(a.ShareAction shareAction) {
        startActivity(Intent.createChooser(d.a(shareAction.getShareUrl(), shareAction.getShareText()), getString(p.share_sheet_title)));
    }

    public static void Fh(Activity activity) {
        activity.startActivity(Dh(activity));
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected void Ch(String str) {
        a aVarJ = this.f17918o.j(str);
        if (aVarJ instanceof a.ShareAction) {
            Eh((a.ShareAction) aVarJ);
        }
        super.Ch(str);
    }

    @Override // com.tplink.hellotp.features.kasaweb.AbstractKasaWebActivity
    protected e zh() {
        return new e(g.a(KasaWebType.KASA_OFFERS), c.i().f());
    }
}
