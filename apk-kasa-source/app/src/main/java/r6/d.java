package r6;

/* JADX INFO: compiled from: IntEvaluator.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements j<Integer> {
    @Override // r6.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer evaluate(float f11, Integer num, Integer num2) {
        return Integer.valueOf((int) (num.intValue() + (f11 * (num2.intValue() - r3))));
    }
}
