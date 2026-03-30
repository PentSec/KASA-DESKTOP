package com.cronutils.model.field.constraint;

import com.cronutils.model.field.value.SpecialChar;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import k1.a;

/* JADX INFO: loaded from: classes.dex */
public class FieldConstraints implements Serializable {
    private final Integer endRange;
    private final Map<Integer, Integer> intMapping;
    private final Set<SpecialChar> specialChars;
    private final Integer startRange;
    private final Map<String, Integer> stringMapping;

    public FieldConstraints(Map<String, Integer> map, Map<Integer, Integer> map2, Set<SpecialChar> set, int i11, int i12) {
        this.stringMapping = Collections.unmodifiableMap((Map) a.b(map, "String mapping must not be null"));
        this.intMapping = Collections.unmodifiableMap((Map) a.b(map2, "Integer mapping must not be null"));
        this.specialChars = Collections.unmodifiableSet((Set) a.b(set, "Special (non-standard) chars set must not be null"));
        this.startRange = Integer.valueOf(i11);
        this.endRange = Integer.valueOf(i12);
    }

    public int getEndRange() {
        return this.endRange.intValue();
    }

    public Integer getIntMappingValue(Integer num) {
        return this.intMapping.get(num);
    }

    public Set<SpecialChar> getSpecialChars() {
        return this.specialChars;
    }

    public int getStartRange() {
        return this.startRange.intValue();
    }

    public Set<String> getStringMappingKeySet() {
        return this.stringMapping.keySet();
    }

    public Integer getStringMappingValue(String str) {
        return this.stringMapping.get(str);
    }

    public boolean isInRange(int i11) {
        return i11 >= getStartRange() && i11 <= getEndRange();
    }

    public boolean isPeriodInRange(int i11) {
        return i11 > 0 && i11 <= getEndRange() - getStartRange();
    }
}
