package com.tplink.iot.kasasmart.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaSceneTemplateBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/kasasmart/model/KasaSceneTemplateBean;", "Lcom/tplink/iot/model/smart/SmartTemplateBaseBean;", "typeName", "", "titleId", "", "iconId", "recommendName", "(Ljava/lang/String;IILjava/lang/String;)V", "getIconId", "()I", "getRecommendName", "()Ljava/lang/String;", "getTitleId", "getTypeName", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KasaSceneTemplateBean extends SmartTemplateBaseBean {
    private final int iconId;
    private final String recommendName;
    private final int titleId;
    private final String typeName;

    public KasaSceneTemplateBean(String typeName, @StringRes int i11, @DrawableRes int i12, String recommendName) {
        j.h(typeName, "typeName");
        j.h(recommendName, "recommendName");
        this.typeName = typeName;
        this.titleId = i11;
        this.iconId = i12;
        this.recommendName = recommendName;
        setType(2);
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getRecommendName() {
        return this.recommendName;
    }

    public final int getTitleId() {
        return this.titleId;
    }

    public final String getTypeName() {
        return this.typeName;
    }
}
