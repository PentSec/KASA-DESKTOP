package com.tplink.iot.kasasmart.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaSmartActionTemplateBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasasmart/model/KasaSmartActionTemplateBean;", "Lcom/tplink/iot/model/smart/SmartTemplateBaseBean;", "smartActionType", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "titleId", "", "iconId", "recommendName", "", "(Lcom/tplink/hellotp/features/smartactions/SmartActionType;IILjava/lang/String;)V", "getIconId", "()I", "getRecommendName", "()Ljava/lang/String;", "getSmartActionType", "()Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "getTitleId", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KasaSmartActionTemplateBean extends SmartTemplateBaseBean {
    private final int iconId;
    private final String recommendName;
    private final SmartActionType smartActionType;
    private final int titleId;

    public KasaSmartActionTemplateBean(SmartActionType smartActionType, @StringRes int i11, @DrawableRes int i12, String recommendName) {
        j.h(smartActionType, "smartActionType");
        j.h(recommendName, "recommendName");
        this.smartActionType = smartActionType;
        this.titleId = i11;
        this.iconId = i12;
        this.recommendName = recommendName;
        setType(3);
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getRecommendName() {
        return this.recommendName;
    }

    public final SmartActionType getSmartActionType() {
        return this.smartActionType;
    }

    public final int getTitleId() {
        return this.titleId;
    }
}
