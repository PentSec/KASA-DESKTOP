package jt;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MFAUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Ljt/c;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jt.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MFAUtils.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0018"}, d2 = {"Ljt/c$a;", "", "", "deviceMeta", "", "d", "Landroid/content/Context;", "context", "terminalName", "e", "Landroid/app/Activity;", "activity", "Lpf0/j;", "h", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "f", "c", "TYPE_ANDROID", "Ljava/lang/String;", "TYPE_IPAD", "TYPE_IPHONE_FULL_SCREEN", "TYPE_IPHONE_NOT_FULL_SCREEN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(TPLongMaterialDialogV2 mProcessTimeoutDialog, BaseActivity activity, View view) {
            j.h(mProcessTimeoutDialog, "$mProcessTimeoutDialog");
            j.h(activity, "$activity");
            mProcessTimeoutDialog.dismiss();
            activity.gotoActivity(LoginSecurityActivity.class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(TPLongMaterialDialogV2 mTooMuchCodeDialog, View view) {
            j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
            mTooMuchCodeDialog.dismiss();
        }

        public final int c() {
            return m.i() ? R.string.text_kasa : R.string.text_tapo;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int d(String deviceMeta) {
            if (deviceMeta != null) {
                switch (deviceMeta.hashCode()) {
                    case 49:
                        if (deviceMeta.equals("1")) {
                            return m.i() ? R.mipmap.android_phone_kasa : R.mipmap.android_phone;
                        }
                        break;
                    case 50:
                        if (deviceMeta.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                            return m.i() ? R.mipmap.iphone_full_screen_kasa : R.mipmap.iphone_full_screen;
                        }
                        break;
                    case 51:
                        if (deviceMeta.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                            return m.i() ? R.mipmap.iphone_not_full_screen_kasa : R.mipmap.iphone_not_full_screen;
                        }
                        break;
                    case 52:
                        if (deviceMeta.equals("4")) {
                            return m.i() ? R.mipmap.pad_kasa : R.mipmap.pad;
                        }
                        break;
                }
            }
            return m.i() ? R.mipmap.phone_type_unknown_kasa : R.mipmap.phone_type_unknown;
        }

        public final String e(Context context, String terminalName) {
            j.h(context, "context");
            if (!(terminalName == null || terminalName.length() == 0)) {
                return terminalName;
            }
            String string = context.getString(R.string.text_unknown);
            j.g(string, "{\n                contex…xt_unknown)\n            }");
            return string;
        }

        public final void f(final BaseActivity activity) {
            j.h(activity, "activity");
            TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
            final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
            j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
            builder.g(activity.getString(R.string.two_many_code_request_in_24_hours)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: jt.a
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    c.Companion.g(tPLongMaterialDialogV2Create, activity, view);
                }
            }).d(8, 0).setCancelable(false).c(false).create();
            tPLongMaterialDialogV2Create.show();
        }

        public final void h(Activity activity) {
            j.h(activity, "activity");
            TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
            final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
            j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
            builder.g(activity.getString(R.string.two_many_code_request_in_24_hours)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: jt.b
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    c.Companion.i(tPLongMaterialDialogV2Create, view);
                }
            }).d(8, 0).setCancelable(false).c(false).create();
            tPLongMaterialDialogV2Create.show();
        }

        private Companion() {
        }
    }
}
