package org.simpleframework.xml.transform;

/* JADX INFO: loaded from: classes8.dex */
class LongTransform implements Transform<Long> {
    LongTransform() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.simpleframework.xml.transform.Transform
    public Long read(String str) {
        return Long.valueOf(str);
    }

    @Override // org.simpleframework.xml.transform.Transform
    public String write(Long l11) {
        return l11.toString();
    }
}
