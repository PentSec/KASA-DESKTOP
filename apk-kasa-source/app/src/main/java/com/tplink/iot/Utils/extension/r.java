package com.tplink.iot.Utils.extension;

import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b(\u0010)J,\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R*\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010$\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R*\u0010'\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001a\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001e¨\u0006*"}, d2 = {"Lcom/tplink/iot/Utils/extension/r;", "", "", "textId", "colorId", "Lkotlin/Function0;", "Lpf0/j;", "action", "d", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$Builder;", "a", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$Builder;", "c", "()Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$Builder;", "builder", "b", "I", "getBtnColorBlack", "()I", "btnColorBlack", "getBtnColorRed", "btnColorRed", "btnColorBlue", "", "value", "e", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "titleText", "f", "getMessage", "g", "(I)V", HitTask.PushType.MESSAGE, "getMessageText", "setMessageText", "messageText", "<init>", "(Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2$Builder;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPMaterialDialogV2.Builder builder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int btnColorBlack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int btnColorRed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int btnColorBlue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String titleText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @StringRes
    private int message;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String messageText;

    public r(TPMaterialDialogV2.Builder builder) {
        kotlin.jvm.internal.j.h(builder, "builder");
        this.builder = builder;
        this.btnColorBlack = R.color.common_iot_light_black;
        this.btnColorRed = R.color.common_iot_red;
        this.btnColorBlue = R.color.common_iot_main_blue;
        this.titleText = "";
        this.messageText = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(r rVar, int i11, int i12, yf0.a aVar, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            aVar = null;
        }
        rVar.d(i11, i12, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBtnColorBlue() {
        return this.btnColorBlue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TPMaterialDialogV2.Builder getBuilder() {
        return this.builder;
    }

    public final void d(@StringRes int i11, @ColorRes int i12, final yf0.a<pf0.j> aVar) {
        this.builder.o(i11, i12, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.Utils.extension.q
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                r.f(aVar, view);
            }
        });
    }

    public final void g(int i11) {
        this.message = i11;
        if (i11 > 0) {
            this.builder.setMessage(i11);
        } else {
            this.builder.j("");
        }
    }
}
