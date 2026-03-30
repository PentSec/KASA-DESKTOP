package org.joda.time.field;

/* JADX INFO: loaded from: classes8.dex */
public class StrictDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = 3154803964207950910L;

    protected StrictDateTimeField(org.joda.time.b bVar) {
        super(bVar);
    }

    public static org.joda.time.b getInstance(org.joda.time.b bVar) {
        if (bVar == null) {
            return null;
        }
        if (bVar instanceof LenientDateTimeField) {
            bVar = ((LenientDateTimeField) bVar).getWrappedField();
        }
        return !bVar.isLenient() ? bVar : new StrictDateTimeField(bVar);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public final boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public long set(long j11, int i11) {
        e.n(this, i11, getMinimumValue(j11), getMaximumValue(j11));
        return super.set(j11, i11);
    }
}
