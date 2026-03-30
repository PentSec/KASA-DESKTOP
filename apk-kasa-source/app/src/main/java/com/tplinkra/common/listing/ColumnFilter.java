package com.tplinkra.common.listing;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class ColumnFilter<T> extends AbstractFilter {
    public static final String FILTER_TYPE = "column";
    public static final String TYPE_BOOLEAN = "boolean";
    public static final String TYPE_DATE = "date";
    public static final String TYPE_DATETIME = "datetime";
    public static final String TYPE_DOUBLE = "double";
    public static final String TYPE_FLOAT = "float";
    public static final String TYPE_INTEGER = "integer";
    public static final String TYPE_LIST = "list";
    public static final String TYPE_LONG = "long";
    public static final String TYPE_OBJECT = "object";
    public static final String TYPE_STRING = "string";
    private static final SDKLogger logger = SDKLogger.v(ColumnFilter.class);
    private Operation operation;
    private String type;
    private T value;

    public static final class ColumnFilterDeserializer implements g<ColumnFilter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public ColumnFilter deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            String strJ;
            j jVarF = hVar.f();
            String strW = Utils.W(jVarF, "key");
            String strJ2 = jVarF.v("type") ? jVarF.s("type").j() : "string";
            h hVarS = jVarF.v("value") ? jVarF.s("value") : null;
            ColumnFilter columnFilter = new ColumnFilter();
            if (!hVarS.k()) {
                strJ = jVarF.v("value") ? jVarF.s("value").j() : null;
                strJ2.hashCode();
                switch (strJ2) {
                    case "double":
                        columnFilter.setValue(Double.valueOf(Double.parseDouble(strJ)));
                        break;
                    case "object":
                        columnFilter.setValue(strJ, strJ2);
                        break;
                    case "string":
                        columnFilter.setValue(strJ);
                        break;
                    case "date":
                    case "datetime":
                        try {
                            columnFilter.setValue(Utils.q0(strJ));
                            break;
                        } catch (ParseException e11) {
                            ColumnFilter.logger.n(e11.getMessage(), e11);
                            break;
                        }
                        break;
                    case "long":
                        columnFilter.setValue(Long.valueOf(Long.parseLong(strJ)));
                        break;
                    case "boolean":
                        columnFilter.setValue(Boolean.valueOf(Boolean.parseBoolean(strJ)));
                        break;
                    case "float":
                        columnFilter.setValue(Float.valueOf(Float.parseFloat(strJ)));
                        break;
                    case "integer":
                        columnFilter.setValue(Integer.valueOf(Integer.parseInt(strJ)));
                        break;
                }
            } else {
                columnFilter.setValue(Utils.E(hVarS.e()), strJ2);
            }
            String strJ3 = jVarF.s("operation").j();
            columnFilter.setKey(strW);
            columnFilter.setOperation(Operation.valueOf(strJ3));
            return columnFilter;
        }
    }

    public ColumnFilter() {
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return FILTER_TYPE;
    }

    public Operation getOperation() {
        return this.operation;
    }

    public String getType() {
        return this.type;
    }

    public T getValue() {
        return this.value;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setValue(T t11) {
        setValue(t11, getType(t11));
    }

    public ColumnFilter(String str, T t11, Operation operation) {
        this.key = str;
        this.value = t11;
        this.operation = operation;
        this.type = getType(t11);
    }

    public static String getType(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? "string" : obj instanceof Integer ? "integer" : obj instanceof Long ? "long" : obj instanceof Float ? "float" : obj instanceof Double ? "double" : obj instanceof Date ? "datetime" : obj instanceof Boolean ? "boolean" : "string";
    }

    public void setValue(T t11, String str) {
        this.value = t11;
        this.type = str;
    }

    public ColumnFilter(String str, T t11, String str2, Operation operation) {
        this.key = str;
        this.value = t11;
        this.operation = operation;
        this.type = str2;
    }
}
