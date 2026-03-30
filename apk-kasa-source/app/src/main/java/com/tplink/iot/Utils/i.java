package com.tplink.iot.Utils;

import android.app.Activity;
import android.view.View;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.kasa_android.R;
import com.tplink.libcloud.repository.TCProtocolRepository;

/* JADX INFO: compiled from: CloudUnavailableUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: compiled from: CloudUnavailableUtils.java */
    class a implements TPMaterialDialog.c {
        a() {
        }

        @Override // com.tplink.iot.Utils.TPMaterialDialog.c
        public void onClick(View view) {
            ((TCProtocolRepository) s7.b.a(u10.a.g(), TCProtocolRepository.class)).f().R0(jf0.a.c()).L0();
        }
    }

    public static void a(Activity activity) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        TPMaterialDialog.Builder builder = new TPMaterialDialog.Builder(activity);
        builder.o(activity.getString(R.string.cloud_unavailable));
        builder.g(activity.getString(R.string.cloud_unavailable_message));
        builder.setCancelable(false);
        builder.c(false);
        builder.k(R.string.common_ok, R.color.common_iot_main_blue, new a());
        builder.create().show();
    }
}
