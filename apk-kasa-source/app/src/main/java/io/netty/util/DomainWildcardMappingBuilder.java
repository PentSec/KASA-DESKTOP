package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DomainWildcardMappingBuilder<V> {
    private final V defaultValue;
    private final Map<String, V> map;

    private static final class ImmutableDomainWildcardMapping<V> implements Mapping<String, V> {
        private static final String REPR_HEADER = "ImmutableDomainWildcardMapping(default: ";
        private static final String REPR_MAP_CLOSING = ")";
        private static final String REPR_MAP_OPENING = ", map: ";
        private final V defaultValue;
        private final Map<String, V> map;

        ImmutableDomainWildcardMapping(V v11, Map<String, V> map) {
            this.defaultValue = v11;
            this.map = new LinkedHashMap(map);
        }

        static String normalize(String str) {
            return DomainNameMapping.normalizeHostname(str);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(REPR_HEADER);
            sb2.append(this.defaultValue);
            sb2.append(REPR_MAP_OPENING);
            sb2.append('{');
            for (Map.Entry<String, V> entry : this.map.entrySet()) {
                String key = entry.getKey();
                if (key.charAt(0) == '.') {
                    key = '*' + key;
                }
                sb2.append(key);
                sb2.append('=');
                sb2.append(entry.getValue());
                sb2.append(", ");
            }
            sb2.setLength(sb2.length() - 2);
            sb2.append('}');
            sb2.append(REPR_MAP_CLOSING);
            return sb2.toString();
        }

        @Override // io.netty.util.Mapping
        public V map(String str) {
            V v11;
            if (str != null) {
                String strNormalize = normalize(str);
                V v12 = this.map.get(strNormalize);
                if (v12 != null) {
                    return v12;
                }
                int iIndexOf = strNormalize.indexOf(46);
                if (iIndexOf != -1 && (v11 = this.map.get(strNormalize.substring(iIndexOf))) != null) {
                    return v11;
                }
            }
            return this.defaultValue;
        }
    }

    public DomainWildcardMappingBuilder(V v11) {
        this(4, v11);
    }

    private String normalizeHostName(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        if (str.isEmpty() || str.charAt(0) == '.') {
            throw new IllegalArgumentException("Hostname '" + str + "' not valid");
        }
        String strNormalize = ImmutableDomainWildcardMapping.normalize((String) ObjectUtil.checkNotNull(str, "hostname"));
        if (strNormalize.charAt(0) != '*') {
            return strNormalize;
        }
        if (strNormalize.length() >= 3 && strNormalize.charAt(1) == '.') {
            return strNormalize.substring(1);
        }
        throw new IllegalArgumentException("Wildcard Hostname '" + strNormalize + "'not valid");
    }

    public DomainWildcardMappingBuilder<V> add(String str, V v11) {
        this.map.put(normalizeHostName(str), (V) ObjectUtil.checkNotNull(v11, "output"));
        return this;
    }

    public Mapping<String, V> build() {
        return new ImmutableDomainWildcardMapping(this.defaultValue, this.map);
    }

    public DomainWildcardMappingBuilder(int i11, V v11) {
        this.defaultValue = (V) ObjectUtil.checkNotNull(v11, "defaultValue");
        this.map = new LinkedHashMap(i11);
    }
}
