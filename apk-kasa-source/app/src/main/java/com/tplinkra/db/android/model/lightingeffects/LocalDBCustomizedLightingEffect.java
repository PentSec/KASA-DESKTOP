package com.tplinkra.db.android.model.lightingeffects;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

/* JADX INFO: loaded from: classes7.dex */
@DatabaseTable(tableName = "customized_effects")
public class LocalDBCustomizedLightingEffect extends LocalDBAbstractLightingEffect {
    public static final String ACCOUNTID = "accountId";
    public static final String ID = "id";
    public static final String PREDEFINEDEFFECTID = "predefinedEffectId";
    public static final String TEMPLATEINPUT = "templateInput";

    @DatabaseField
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @DatabaseField(id = true, unique = true)
    private String f72549id;

    @DatabaseField
    private String predefinedEffectId;

    @DatabaseField
    private String templateInput;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f72549id;
    }

    public String getPredefinedEffectId() {
        return this.predefinedEffectId;
    }

    public String getTemplateInput() {
        return this.templateInput;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f72549id = str;
    }

    public void setPredefinedEffectId(String str) {
        this.predefinedEffectId = str;
    }

    public void setTemplateInput(String str) {
        this.templateInput = str;
    }
}
