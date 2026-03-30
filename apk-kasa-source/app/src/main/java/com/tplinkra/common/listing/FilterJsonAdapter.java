package com.tplinkra.common.listing;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.google.gson.m;
import com.google.gson.n;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.listing.ColumnFilter;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public class FilterJsonAdapter implements n<Filter>, g<Filter> {
    private ColumnFilter.ColumnFilterDeserializer columnFilterDeserializer = new ColumnFilter.ColumnFilterDeserializer();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.g
    public Filter deserialize(h hVar, Type type, f fVar) throws JsonParseException {
        j jVarF;
        String strM;
        jVarF = hVar.f();
        strM = Utils.M(Utils.W(jVarF, "filterType"), ColumnFilter.FILTER_TYPE);
        strM.hashCode();
        switch (strM) {
            case "numeric":
                return (Filter) Utils.B(jVarF, NumericFilter.class);
            case "decimalSet":
                return (Filter) Utils.B(jVarF, DecimalSetFilter.class);
            case "numericSet":
                return (Filter) Utils.B(jVarF, NumericSetFilter.class);
            case "column":
                return this.columnFilterDeserializer.deserialize(hVar, type, fVar);
            case "string":
                return (Filter) Utils.B(jVarF, StringFilter.class);
            case "stringSet":
                return (Filter) Utils.B(jVarF, StringSetFilter.class);
            case "date":
                return (Filter) Utils.B(jVarF, DateFilter.class);
            case "boolean":
                return (Filter) Utils.B(jVarF, BooleanFilter.class);
            case "dateSet":
                return (Filter) Utils.B(jVarF, DateSetFilter.class);
            case "decimal":
                return (Filter) Utils.B(jVarF, DecimalFilter.class);
            default:
                throw new RuntimeException("Invalid request. Filter not found for filterType: " + strM);
        }
    }

    @Override // com.google.gson.n
    public h serialize(Filter filter, Type type, m mVar) {
        return JsonUtils.q(filter);
    }
}
