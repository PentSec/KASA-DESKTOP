package f5;

import com.jayway.jsonpath.InvalidJsonException;
import net.minidev.json.g;
import net.minidev.json.parser.ParseException;
import wg0.f;

/* JADX INFO: compiled from: JsonSmartJsonProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f<?> f75674c;

    public d() {
        this(-1, g.f83446c.f92109c);
    }

    private ug0.a m() {
        return new ug0.a(this.f75673b);
    }

    @Override // f5.c
    public Object b() {
        return this.f75674c.c();
    }

    @Override // f5.c
    public Object l() {
        return this.f75674c.d();
    }

    @Override // f5.c
    public Object parse(String str) {
        try {
            return m().b(str, this.f75674c);
        } catch (ParseException e11) {
            throw new InvalidJsonException(e11);
        }
    }

    public d(int i11, f<?> fVar) {
        this.f75673b = i11;
        this.f75674c = fVar;
    }
}
