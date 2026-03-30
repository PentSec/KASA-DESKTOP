package org.quartz.utils;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class StringKeyDirtyFlagMap extends DirtyFlagMap<String, Object> {
    static final long serialVersionUID = -9076749120524952280L;
    private boolean allowsTransientData;

    public StringKeyDirtyFlagMap() {
        this.allowsTransientData = false;
    }

    public boolean containsTransientData() {
        if (!getAllowsTransientData()) {
            return false;
        }
        for (String str : getKeys()) {
            if (!(super.get(str) instanceof Serializable)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.quartz.utils.DirtyFlagMap, java.util.Map
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public boolean getAllowsTransientData() {
        return this.allowsTransientData;
    }

    public boolean getBoolean(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean((String) obj);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a Boolean.");
        }
    }

    public char getChar(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Character ? ((Character) obj).charValue() : ((String) obj).charAt(0);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a Character.");
        }
    }

    public double getDouble(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Double ? ((Double) obj).doubleValue() : Double.parseDouble((String) obj);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a Double.");
        }
    }

    public float getFloat(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat((String) obj);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a Float.");
        }
    }

    public int getInt(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt((String) obj);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not an Integer.");
        }
    }

    public String[] getKeys() {
        return (String[]) keySet().toArray(new String[size()]);
    }

    public long getLong(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Long ? ((Long) obj).longValue() : Long.parseLong((String) obj);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a Long.");
        }
    }

    public String getString(String str) {
        try {
            return (String) get(str);
        } catch (Exception unused) {
            throw new ClassCastException("Identified object is not a String.");
        }
    }

    @Override // org.quartz.utils.DirtyFlagMap, java.util.Map
    public int hashCode() {
        return getWrappedMap().hashCode();
    }

    public void removeTransientData() {
        if (getAllowsTransientData()) {
            String[] keys = getKeys();
            for (int i11 = 0; i11 < keys.length; i11++) {
                if (!(super.get(keys[i11]) instanceof Serializable)) {
                    remove(keys[i11]);
                }
            }
        }
    }

    public void setAllowsTransientData(boolean z11) {
        if (containsTransientData() && !z11) {
            throw new IllegalStateException("Cannot set property 'allowsTransientData' to 'false' when data map contains non-serializable objects.");
        }
        this.allowsTransientData = z11;
    }

    public void put(String str, int i11) {
        super.put(str, Integer.valueOf(i11));
    }

    public StringKeyDirtyFlagMap(int i11) {
        super(i11);
        this.allowsTransientData = false;
    }

    public void put(String str, long j11) {
        super.put(str, Long.valueOf(j11));
    }

    public void put(String str, float f11) {
        super.put(str, Float.valueOf(f11));
    }

    public StringKeyDirtyFlagMap(int i11, float f11) {
        super(i11, f11);
        this.allowsTransientData = false;
    }

    public void put(String str, double d11) {
        super.put(str, Double.valueOf(d11));
    }

    public void put(String str, boolean z11) {
        super.put(str, Boolean.valueOf(z11));
    }

    public void put(String str, char c11) {
        super.put(str, Character.valueOf(c11));
    }

    public void put(String str, String str2) {
        super.put(str, str2);
    }

    @Override // org.quartz.utils.DirtyFlagMap, java.util.Map
    public Object put(String str, Object obj) {
        return super.put(str, obj);
    }
}
