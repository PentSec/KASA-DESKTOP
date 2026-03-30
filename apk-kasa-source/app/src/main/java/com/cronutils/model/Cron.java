package com.cronutils.model;

import com.cronutils.model.definition.CronConstraint;
import com.cronutils.model.definition.CronDefinition;
import com.cronutils.model.field.CronField;
import com.cronutils.model.field.CronFieldName;
import i1.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k1.a;

/* JADX INFO: loaded from: classes.dex */
public class Cron implements Serializable {
    private String asString;
    private CronDefinition cronDefinition;
    private Map<CronFieldName, CronField> fields;

    public Cron(CronDefinition cronDefinition, List<CronField> list) {
        this.cronDefinition = (CronDefinition) a.b(cronDefinition, "CronDefinition must not be null");
        a.b(list, "CronFields cannot be null");
        this.fields = new HashMap();
        for (CronField cronField : list) {
            this.fields.put(cronField.getField(), cronField);
        }
    }

    public String asString() {
        if (this.asString == null) {
            ArrayList arrayList = new ArrayList(this.fields.values());
            Collections.sort(arrayList, CronField.createFieldComparator());
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sb2.append(String.format("%s ", ((CronField) arrayList.get(i11)).getExpression().asString()));
            }
            this.asString = sb2.toString().trim();
        }
        return this.asString;
    }

    public boolean equivalent(f1.a aVar, Cron cron) {
        asString();
        throw null;
    }

    public CronDefinition getCronDefinition() {
        return this.cronDefinition;
    }

    public CronField retrieve(CronFieldName cronFieldName) {
        return this.fields.get(a.b(cronFieldName, "CronFieldName must not be null"));
    }

    public Map<CronFieldName, CronField> retrieveFieldsAsMap() {
        return Collections.unmodifiableMap(this.fields);
    }

    public Cron validate() {
        for (Map.Entry<CronFieldName, CronField> entry : retrieveFieldsAsMap().entrySet()) {
            entry.getValue().getExpression().accept(new b(getCronDefinition().getFieldDefinition(entry.getKey()).getConstraints(), this.cronDefinition.isStrictRanges()));
        }
        for (CronConstraint cronConstraint : getCronDefinition().getCronConstraints()) {
            if (!cronConstraint.validate(this)) {
                throw new IllegalArgumentException(String.format("Invalid cron expression: %s. %s", asString(), cronConstraint.getDescription()));
            }
        }
        return this;
    }

    public boolean equivalent(Cron cron) {
        return asString().equals(cron.asString());
    }
}
