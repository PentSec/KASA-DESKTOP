package y4;

import com.jayway.jsonpath.internal.filter.RelationalOperator;
import com.tplink.libtpmediastatistics.SSLClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import w4.e;

/* JADX INFO: compiled from: RelationalExpressionNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f93045d = LoggerFactory.getLogger((Class<?>) f.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f93046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RelationalOperator f93047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f93048c;

    public f(g gVar, RelationalOperator relationalOperator, g gVar2) {
        this.f93046a = gVar;
        this.f93047b = relationalOperator;
        this.f93048c = gVar2;
        f93045d.trace("ExpressionNode {}", toString());
    }

    @Override // w4.e
    public boolean a(e.a aVar) {
        g gVarJ = this.f93046a;
        g gVarJ2 = this.f93048c;
        if (gVarJ.A()) {
            gVarJ = this.f93046a.f().J(aVar);
        }
        if (this.f93048c.A()) {
            gVarJ2 = this.f93048c.f().J(aVar);
        }
        a aVarB = b.b(this.f93047b);
        if (aVarB != null) {
            return aVarB.a(gVarJ, gVarJ2, aVar);
        }
        return false;
    }

    public String toString() {
        if (this.f93047b == RelationalOperator.EXISTS) {
            return this.f93046a.toString();
        }
        return this.f93046a.toString() + SSLClient.WHITE_SPACE + this.f93047b.toString() + SSLClient.WHITE_SPACE + this.f93048c.toString();
    }
}
