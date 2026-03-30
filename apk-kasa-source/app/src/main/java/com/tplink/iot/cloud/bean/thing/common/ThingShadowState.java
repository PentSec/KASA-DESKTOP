package com.tplink.iot.cloud.bean.thing.common;

import androidx.annotation.NonNull;
import com.google.gson.l;
import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import z3.b;

/* JADX INFO: loaded from: classes4.dex */
public class ThingShadowState {

    @b(MapJsonAdapter.class)
    private Map<String, Object> desired;

    @b(MapJsonAdapter.class)
    private Map<String, Object> reported;

    public ThingShadowState() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private Object getFormattedValue(Map<String, Object> map, @NonNull ThingProperty thingProperty) {
        Object obj;
        String dataType = thingProperty.getDataType();
        if (map == null || dataType == null) {
            return null;
        }
        Object objValueOf = map.get(thingProperty.getId());
        ThingPropertySpec specs = thingProperty.getSpecs();
        byte b11 = -1;
        switch (dataType.hashCode()) {
            case -1325958191:
                if (dataType.equals("double")) {
                    b11 = 0;
                }
                break;
            case -1023368385:
                if (dataType.equals("object")) {
                    b11 = 1;
                }
                break;
            case 104431:
                if (dataType.equals("int")) {
                    b11 = 2;
                }
                break;
            case 3029738:
                if (dataType.equals("bool")) {
                    b11 = 3;
                }
                break;
            case 3076014:
                if (dataType.equals("date")) {
                    b11 = 4;
                }
                break;
            case 3118337:
                if (dataType.equals("enum")) {
                    b11 = 5;
                }
                break;
            case 3327612:
                if (dataType.equals("long")) {
                    b11 = 6;
                }
                break;
            case 3556653:
                if (dataType.equals("text")) {
                    b11 = 7;
                }
                break;
            case 93090393:
                if (dataType.equals("array")) {
                    b11 = 8;
                }
                break;
        }
        switch (b11) {
            case 0:
                if (objValueOf instanceof Number) {
                    Number number = (Number) objValueOf;
                    Double dValueOf = Double.valueOf(number.doubleValue());
                    obj = dValueOf;
                    if (specs != null) {
                        if (specs.getWhiteList() != null) {
                            obj = dValueOf;
                            if (!specs.getWhiteList().r(new l(number))) {
                            }
                        }
                        if (dValueOf.doubleValue() > specs.getMax()) {
                            objValueOf = Double.valueOf(specs.getMax());
                        } else {
                            double dDoubleValue = dValueOf.doubleValue();
                            obj = dValueOf;
                            if (dDoubleValue < specs.getMin()) {
                                objValueOf = Double.valueOf(specs.getMin());
                            }
                        }
                    }
                } else {
                    objValueOf = specs != null ? Double.valueOf(specs.getMin()) : Double.valueOf(0.0d);
                }
                break;
            case 1:
                if (!(objValueOf instanceof Map)) {
                }
                break;
            case 2:
                if (objValueOf instanceof Number) {
                    Number number2 = (Number) objValueOf;
                    Integer numValueOf = Integer.valueOf(number2.intValue());
                    obj = numValueOf;
                    if (specs != null) {
                        if (specs.getWhiteList() != null) {
                            obj = numValueOf;
                            if (!specs.getWhiteList().r(new l(number2))) {
                            }
                        }
                        if (numValueOf.intValue() > specs.getMax()) {
                            objValueOf = Integer.valueOf((int) specs.getMax());
                        } else {
                            double dIntValue = numValueOf.intValue();
                            obj = numValueOf;
                            if (dIntValue < specs.getMin()) {
                                objValueOf = Integer.valueOf((int) specs.getMin());
                            }
                        }
                    }
                } else {
                    objValueOf = specs != null ? Integer.valueOf((int) specs.getMin()) : 0;
                }
                break;
            case 3:
                if (!(objValueOf instanceof Boolean)) {
                }
                break;
            case 4:
                break;
            case 5:
                if (!(objValueOf instanceof String) || specs == null || specs.getValues() == null || !specs.getValues().contains(objValueOf)) {
                }
                break;
            case 6:
                if (objValueOf instanceof Number) {
                    Number number3 = (Number) objValueOf;
                    Long lValueOf = Long.valueOf(number3.longValue());
                    obj = lValueOf;
                    if (specs != null) {
                        if (specs.getWhiteList() != null) {
                            obj = lValueOf;
                            if (!specs.getWhiteList().r(new l(number3))) {
                            }
                        }
                        if (lValueOf.longValue() > specs.getMax()) {
                            objValueOf = Long.valueOf((long) specs.getMax());
                        } else {
                            double dLongValue = lValueOf.longValue();
                            obj = lValueOf;
                            if (dLongValue < specs.getMin()) {
                                objValueOf = Long.valueOf((long) specs.getMin());
                            }
                        }
                    }
                } else {
                    objValueOf = specs != null ? Long.valueOf((long) specs.getMin()) : 0L;
                }
                break;
            case 7:
                if (!(objValueOf instanceof String)) {
                }
                break;
            case 8:
                if (specs != null) {
                    if (!(objValueOf instanceof String[])) {
                        if (!(objValueOf instanceof Number[])) {
                            if (objValueOf instanceof ArrayList) {
                                if ("text".equals(specs.getItemType()) || "enum".equals(specs.getItemType())) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : (ArrayList) objValueOf) {
                                        if (obj2 instanceof String) {
                                            arrayList.add((String) obj2);
                                        }
                                    }
                                } else if ("int".equals(specs.getItemType()) || "long".equals(specs.getItemType()) || "double".equals(specs.getItemType())) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj3 : (ArrayList) objValueOf) {
                                        if (obj3 instanceof Number) {
                                            arrayList2.add((Number) obj3);
                                        }
                                    }
                                }
                            }
                            break;
                        } else if (!"int".equals(specs.getItemType()) && !"long".equals(specs.getItemType()) && !"double".equals(specs.getItemType())) {
                        }
                    } else if (!"text".equals(specs.getItemType()) && !"enum".equals(specs.getItemType())) {
                    }
                    break;
                }
                break;
        }
        return null;
    }

    public Map<String, Object> getDesired() {
        return this.desired;
    }

    public Object getDesiredValue(@NonNull ThingProperty thingProperty) {
        return getFormattedValue(this.desired, thingProperty);
    }

    public Map<String, Object> getReported() {
        return this.reported;
    }

    public Object getReportedValue(@NonNull ThingProperty thingProperty) {
        return getFormattedValue(this.reported, thingProperty);
    }

    public void setDesired(Map<String, Object> map) {
        this.desired = map;
    }

    public void setReported(Map<String, Object> map) {
        this.reported = map;
    }

    public ThingShadowState(Map<String, Object> map) {
        this.desired = map;
    }

    public ThingShadowState(Map<String, Object> map, Map<String, Object> map2) {
        this.desired = map;
        this.reported = map2;
    }
}
