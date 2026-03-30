package org.quartz.utils;

import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public class Key<T> implements Serializable, Comparable<Key<T>> {
    public static final String DEFAULT_GROUP = "DEFAULT";
    private static final long serialVersionUID = -7141167957642391350L;
    private final String group;
    private final String name;

    public Key(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name cannot be null.");
        }
        this.name = str;
        if (str2 != null) {
            this.group = str2;
        } else {
            this.group = DEFAULT_GROUP;
        }
    }

    public static String createUniqueName(String str) {
        if (str == null) {
            str = DEFAULT_GROUP;
        }
        return String.format("%s-%s", UUID.nameUUIDFromBytes(str.getBytes()).toString().substring(24), UUID.randomUUID().toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Key key = (Key) obj;
        String str = this.group;
        if (str == null) {
            if (key.group != null) {
                return false;
            }
        } else if (!str.equals(key.group)) {
            return false;
        }
        String str2 = this.name;
        if (str2 == null) {
            if (key.name != null) {
                return false;
            }
        } else if (!str2.equals(key.name)) {
            return false;
        }
        return true;
    }

    public String getGroup() {
        return this.group;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.group;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return getGroup() + '.' + getName();
    }

    @Override // java.lang.Comparable
    public int compareTo(Key<T> key) {
        if (this.group.equals(DEFAULT_GROUP) && !key.group.equals(DEFAULT_GROUP)) {
            return -1;
        }
        if (!this.group.equals(DEFAULT_GROUP) && key.group.equals(DEFAULT_GROUP)) {
            return 1;
        }
        int iCompareTo = this.group.compareTo(key.getGroup());
        return iCompareTo != 0 ? iCompareTo : this.name.compareTo(key.getName());
    }
}
