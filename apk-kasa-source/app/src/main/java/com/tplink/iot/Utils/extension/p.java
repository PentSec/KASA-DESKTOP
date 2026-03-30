package com.tplink.iot.Utils.extension;

import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: DialogUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J,\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J,\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010\n\u001a\u00020\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R*\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR*\u0010%\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010(\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u001dR*\u0010,\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b+\u0010$¨\u0006/"}, d2 = {"Lcom/tplink/iot/Utils/extension/p;", "", "", "textId", "colorId", "Lkotlin/Function0;", "Lpf0/j;", "action", "g", "j", "p", "Lcom/tplink/iot/Utils/TPLongMaterialDialogV2$Builder;", "a", "Lcom/tplink/iot/Utils/TPLongMaterialDialogV2$Builder;", "f", "()Lcom/tplink/iot/Utils/TPLongMaterialDialogV2$Builder;", "builder", "b", "I", "c", "()I", "btnColorBlack", "e", "btnColorRed", "d", "btnColorBlue", "value", "getTitle", "n", "(I)V", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "titleText", "getMessage", "l", HitTask.PushType.MESSAGE, "h", "getMessageText", "m", "messageText", "<init>", "(Lcom/tplink/iot/Utils/TPLongMaterialDialogV2$Builder;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPLongMaterialDialogV2.Builder builder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int btnColorBlack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int btnColorRed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int btnColorBlue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @StringRes
    private int title;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String titleText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @StringRes
    private int message;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String messageText;

    public p(TPLongMaterialDialogV2.Builder builder) {
        kotlin.jvm.internal.j.h(builder, "builder");
        this.builder = builder;
        this.btnColorBlack = R.color.common_iot_light_black;
        this.btnColorRed = R.color.common_iot_red;
        this.btnColorBlue = R.color.common_iot_main_blue;
        this.titleText = "";
        this.messageText = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h(p pVar, int i11, int i12, yf0.a aVar, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            aVar = null;
        }
        pVar.g(i11, i12, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(yf0.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(yf0.a aVar, View view) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getBtnColorBlack() {
        return this.btnColorBlack;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getBtnColorBlue() {
        return this.btnColorBlue;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getBtnColorRed() {
        return this.btnColorRed;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TPLongMaterialDialogV2.Builder getBuilder() {
        return this.builder;
    }

    public final void g(@StringRes int i11, @ColorRes int i12, final yf0.a<pf0.j> aVar) {
        this.builder.i(i11, i12, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.Utils.extension.n
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                p.i(aVar, view);
            }
        });
    }

    public final void j(@StringRes int i11, @ColorRes int i12, final yf0.a<pf0.j> aVar) {
        this.builder.l(i11, i12, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.Utils.extension.o
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                p.k(aVar, view);
            }
        });
    }

    public final void l(int i11) {
        this.message = i11;
        if (i11 > 0) {
            this.builder.setMessage(i11);
        } else {
            this.builder.g("");
        }
    }

    public final void m(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.messageText = value;
        this.builder.g(value);
    }

    public final void n(int i11) {
        this.title = i11;
        if (i11 > 0) {
            this.builder.setTitle(i11);
        } else {
            this.builder.q("");
        }
    }

    public final void o(String value) {
        kotlin.jvm.internal.j.h(value, "value");
        this.titleText = value;
        this.builder.q(value);
    }

    public final void p() {
        this.builder.show();
    }
}
