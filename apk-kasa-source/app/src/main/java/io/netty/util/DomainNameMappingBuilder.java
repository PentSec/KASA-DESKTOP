package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class DomainNameMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    private static final class ImmutableDomainNameMapping<V> extends DomainNameMapping<V> {
        private static final int REPR_CONST_PART_LENGTH = 46;
        private static final String REPR_HEADER = "ImmutableDomainNameMapping(default: ";
        private static final String REPR_MAP_CLOSING = "})";
        private static final String REPR_MAP_OPENING = ", map: {";
        private final String[] domainNamePatterns;
        private final Map<String, V> map;
        private final V[] values;

        private StringBuilder appendMapping(StringBuilder sb2, int i11) {
            return appendMapping(sb2, this.domainNamePatterns[i11], this.values[i11].toString());
        }

        private static int estimateBufferSize(int i11, int i12, int i13) {
            return REPR_CONST_PART_LENGTH + i11 + ((int) (((double) (i13 * i12)) * 1.1d));
        }

        @Override // io.netty.util.DomainNameMapping
        @Deprecated
        public DomainNameMapping<V> add(String str, V v11) {
            throw new UnsupportedOperationException("Immutable DomainNameMapping does not support modification after initial creation");
        }

        @Override // io.netty.util.DomainNameMapping
        public Map<String, V> asMap() {
            return this.map;
        }

        @Override // io.netty.util.DomainNameMapping
        public String toString() {
            String string = this.defaultValue.toString();
            String[] strArr = this.domainNamePatterns;
            int length = strArr.length;
            if (length == 0) {
                return REPR_HEADER + string + REPR_MAP_OPENING + REPR_MAP_CLOSING;
            }
            String str = strArr[0];
            String string2 = this.values[0].toString();
            StringBuilder sb2 = new StringBuilder(estimateBufferSize(string.length(), length, str.length() + string2.length() + 3));
            sb2.append(REPR_HEADER);
            sb2.append(string);
            sb2.append(REPR_MAP_OPENING);
            appendMapping(sb2, str, string2);
            for (int i11 = 1; i11 < length; i11++) {
                sb2.append(", ");
                appendMapping(sb2, i11);
            }
            sb2.append(REPR_MAP_CLOSING);
            return sb2.toString();
        }

        private ImmutableDomainNameMapping(V v11, Map<String, V> map) {
            super((Map) null, v11);
            Set<Map.Entry<String, V>> setEntrySet = map.entrySet();
            int size = setEntrySet.size();
            this.domainNamePatterns = new String[size];
            this.values = (V[]) new Object[size];
            LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
            int i11 = 0;
            for (Map.Entry<String, V> entry : setEntrySet) {
                String strNormalizeHostname = DomainNameMapping.normalizeHostname(entry.getKey());
                V value = entry.getValue();
                this.domainNamePatterns[i11] = strNormalizeHostname;
                this.values[i11] = value;
                linkedHashMap.put(strNormalizeHostname, value);
                i11++;
            }
            this.map = Collections.unmodifiableMap(linkedHashMap);
        }

        private static StringBuilder appendMapping(StringBuilder sb2, String str, String str2) {
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            return sb2;
        }

        @Override // io.netty.util.DomainNameMapping, io.netty.util.Mapping
        public V map(String str) {
            if (str != null) {
                String strNormalizeHostname = DomainNameMapping.normalizeHostname(str);
                int length = this.domainNamePatterns.length;
                for (int i11 = 0; i11 < length; i11++) {
                    if (DomainNameMapping.matches(this.domainNamePatterns[i11], strNormalizeHostname)) {
                        return this.values[i11];
                    }
                }
            }
            return this.defaultValue;
        }
    }

    public DomainNameMappingBuilder(V v11) {
        this(4, v11);
    }

    public DomainNameMappingBuilder<V> add(String str, V v11) {
        this.map.put((String) ObjectUtil.checkNotNull(str, "hostname"), (V) ObjectUtil.checkNotNull(v11, "output"));
        return this;
    }

    public DomainNameMapping<V> build() {
        return new ImmutableDomainNameMapping(this.defaultValue, this.map);
    }

    public DomainNameMappingBuilder(int i11, V v11) {
        this.defaultValue = (V) ObjectUtil.checkNotNull(v11, "defaultValue");
        this.map = new LinkedHashMap(i11);
    }
}
