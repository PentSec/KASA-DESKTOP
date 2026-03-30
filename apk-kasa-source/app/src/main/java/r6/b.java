package r6;

/* JADX INFO: compiled from: FloatEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements j<Number> {
    @Override // r6.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float evaluate(float f11, Number number, Number number2) {
        float fFloatValue = number.floatValue();
        return Float.valueOf(fFloatValue + (f11 * (number2.floatValue() - fFloatValue)));
    }
}
