package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class DomainMappingBuilder<V> {
    private final DomainNameMappingBuilder<V> builder;

    public DomainMappingBuilder(V v11) {
        this.builder = new DomainNameMappingBuilder<>(v11);
    }

    public DomainMappingBuilder<V> add(String str, V v11) {
        this.builder.add(str, v11);
        return this;
    }

    public DomainNameMapping<V> build() {
        return this.builder.build();
    }

    public DomainMappingBuilder(int i11, V v11) {
        this.builder = new DomainNameMappingBuilder<>(i11, v11);
    }
}
