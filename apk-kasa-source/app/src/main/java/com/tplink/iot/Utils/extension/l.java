package com.tplink.iot.Utils.extension;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a\u001c\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a(\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a&\u0010\r\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\f2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a(\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a&\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\f2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u001a\u001e\u0010\u0015\u001a\u00020\u0014*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011\u001a\u001e\u0010\u0017\u001a\u00020\u0003*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0011\u001a\u001e\u0010\u0019\u001a\u00020\u0003*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u0011\u001a\u001e\u0010\u001b\u001a\u00020\u001a*\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u0011¨\u0006\u001c"}, d2 = {"Landroid/app/Activity;", "", NotificationCompat.CATEGORY_MESSAGE, "Lpf0/j;", "w", "j", "Lkotlin/Function0;", "onDismiss", "k", ExifInterface.LONGITUDE_EAST, "n", "z", "", "y", "r", "q", "Landroid/content/Context;", "Lkotlin/Function1;", "Lcom/tplink/iot/Utils/extension/r;", "configs", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$Builder;", "i", "Lcom/tplink/iot/Utils/extension/u;", "I", "Lcom/tplink/iot/Utils/extension/p;", "H", "Lcom/tplink/iot/Utils/TPLongMaterialDialogV2$Builder;", "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class l {
    public static /* synthetic */ void A(Activity activity, int i11, yf0.a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        y(activity, i11, aVar);
    }

    public static /* synthetic */ void B(Activity activity, String str, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        z(activity, str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(yf0.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(yf0.a aVar) {
        aVar.invoke();
    }

    public static final void E(Activity activity, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.B(activity, R.string.operation_failed_try_again, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.k
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.G(aVar);
            }
        } : null);
    }

    public static /* synthetic */ void F(Activity activity, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        E(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.a aVar) {
        aVar.invoke();
    }

    public static final void H(Context context, yf0.l<? super p, pf0.j> configs) {
        kotlin.jvm.internal.j.h(context, "<this>");
        kotlin.jvm.internal.j.h(configs, "configs");
        p pVar = new p(new TPLongMaterialDialogV2.Builder(context));
        configs.invoke(pVar);
        pVar.p();
    }

    public static final void I(Context context, yf0.l<? super u, pf0.j> configs) {
        kotlin.jvm.internal.j.h(context, "<this>");
        kotlin.jvm.internal.j.h(configs, "configs");
        u uVar = new u(new TPMaterialDialogV3.Builder(context));
        configs.invoke(uVar);
        uVar.n();
    }

    public static final TPLongMaterialDialogV2.Builder h(Context context, yf0.l<? super p, pf0.j> configs) {
        kotlin.jvm.internal.j.h(context, "<this>");
        kotlin.jvm.internal.j.h(configs, "configs");
        p pVar = new p(new TPLongMaterialDialogV2.Builder(context));
        configs.invoke(pVar);
        return pVar.getBuilder();
    }

    public static final TPMaterialDialogV2.Builder i(Context context, yf0.l<? super r, pf0.j> configs) {
        kotlin.jvm.internal.j.h(context, "<this>");
        kotlin.jvm.internal.j.h(configs, "configs");
        r rVar = new r(new TPMaterialDialogV2.Builder(context));
        configs.invoke(rVar);
        return rVar.getBuilder();
    }

    public static final void j() {
        f0.j();
    }

    public static final void k(Activity activity, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.B(activity, R.string.common_operation_failed, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.e
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.m(aVar);
            }
        } : null);
    }

    public static /* synthetic */ void l(Activity activity, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        k(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(yf0.a aVar) {
        aVar.invoke();
    }

    public static final void n(Activity activity, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.P(activity, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.h
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.p(aVar);
            }
        } : null);
    }

    public static /* synthetic */ void o(Activity activity, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aVar = null;
        }
        n(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(yf0.a aVar) {
        aVar.invoke();
    }

    public static final void q(Activity activity, @StringRes int i11, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.B(activity, i11, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.i
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.v(aVar);
            }
        } : null);
    }

    public static final void r(Activity activity, String str, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.D(activity, str, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.g
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.u(aVar);
            }
        } : null);
    }

    public static /* synthetic */ void s(Activity activity, int i11, yf0.a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        q(activity, i11, aVar);
    }

    public static /* synthetic */ void t(Activity activity, String str, yf0.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        r(activity, str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(yf0.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(yf0.a aVar) {
        aVar.invoke();
    }

    public static final void w(Activity activity, String str) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        if (str != null) {
            f0.y(activity, str);
        } else {
            f0.w(activity);
        }
    }

    public static /* synthetic */ void x(Activity activity, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        w(activity, str);
    }

    public static final void y(Activity activity, @StringRes int i11, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.G(activity, i11, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.f
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.D(aVar);
            }
        } : null);
    }

    public static final void z(Activity activity, String str, final yf0.a<pf0.j> aVar) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        f0.J(activity, str, aVar != null ? new f0.g() { // from class: com.tplink.iot.Utils.extension.j
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                l.C(aVar);
            }
        } : null);
    }
}
