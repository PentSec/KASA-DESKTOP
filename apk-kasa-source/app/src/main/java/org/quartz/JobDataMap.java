package org.quartz;

import java.util.Map;
import org.quartz.utils.StringKeyDirtyFlagMap;

/* JADX INFO: loaded from: classes8.dex */
public class JobDataMap extends StringKeyDirtyFlagMap {
    private static final long serialVersionUID = -6939901990106713909L;

    public JobDataMap() {
        super(15);
    }

    public Boolean getBooleanFromString(String str) {
        return Boolean.valueOf((String) get(str));
    }

    public boolean getBooleanValue(String str) {
        return get(str) instanceof String ? getBooleanValueFromString(str) : getBoolean(str);
    }

    public boolean getBooleanValueFromString(String str) {
        return Boolean.valueOf((String) get(str)).booleanValue();
    }

    public char getCharFromString(String str) {
        return ((String) get(str)).charAt(0);
    }

    public Character getCharacterFromString(String str) {
        return Character.valueOf(((String) get(str)).charAt(0));
    }

    public Double getDoubleFromString(String str) {
        return new Double((String) get(str));
    }

    public double getDoubleValue(String str) {
        return get(str) instanceof String ? getDoubleValueFromString(str) : getDouble(str);
    }

    public double getDoubleValueFromString(String str) {
        return Double.valueOf((String) get(str)).doubleValue();
    }

    public Float getFloatFromString(String str) {
        return new Float((String) get(str));
    }

    public float getFloatValue(String str) {
        return get(str) instanceof String ? getFloatValueFromString(str) : getFloat(str);
    }

    public float getFloatValueFromString(String str) {
        return new Float((String) get(str)).floatValue();
    }

    public int getIntFromString(String str) {
        return new Integer((String) get(str)).intValue();
    }

    public int getIntValue(String str) {
        return get(str) instanceof String ? getIntFromString(str) : getInt(str);
    }

    public Integer getIntegerFromString(String str) {
        return new Integer((String) get(str));
    }

    public Long getLongFromString(String str) {
        return new Long((String) get(str));
    }

    public long getLongValue(String str) {
        return get(str) instanceof String ? getLongValueFromString(str) : getLong(str);
    }

    public long getLongValueFromString(String str) {
        return new Long((String) get(str)).longValue();
    }

    public void putAsString(String str, boolean z11) {
        super.put(str, Boolean.valueOf(z11).toString());
    }

    public JobDataMap(Map<?, ?> map) {
        this();
        putAll(map);
        clearDirtyFlag();
    }

    public void putAsString(String str, Boolean bool) {
        super.put(str, bool.toString());
    }

    public void putAsString(String str, char c11) {
        super.put(str, Character.valueOf(c11).toString());
    }

    public void putAsString(String str, Character ch2) {
        super.put(str, ch2.toString());
    }

    public void putAsString(String str, double d11) {
        super.put(str, Double.toString(d11));
    }

    public void putAsString(String str, Double d11) {
        super.put(str, d11.toString());
    }

    public void putAsString(String str, float f11) {
        super.put(str, Float.toString(f11));
    }

    public void putAsString(String str, Float f11) {
        super.put(str, f11.toString());
    }

    public void putAsString(String str, int i11) {
        super.put(str, Integer.valueOf(i11).toString());
    }

    public void putAsString(String str, Integer num) {
        super.put(str, num.toString());
    }

    public void putAsString(String str, long j11) {
        super.put(str, Long.valueOf(j11).toString());
    }

    public void putAsString(String str, Long l11) {
        super.put(str, l11.toString());
    }
}
