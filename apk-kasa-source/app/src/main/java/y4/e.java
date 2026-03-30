package y4;

import com.jayway.jsonpath.internal.filter.LogicalOperator;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import w4.e;

/* JADX INFO: compiled from: LogicalExpressionNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<c> f93043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LogicalOperator f93044b;

    private e(LogicalOperator logicalOperator, Collection<c> collection) {
        ArrayList arrayList = new ArrayList();
        this.f93043a = arrayList;
        arrayList.addAll(collection);
        this.f93044b = logicalOperator;
    }

    public static e b(Collection<c> collection) {
        return new e(LogicalOperator.AND, collection);
    }

    public static e c(Collection<c> collection) {
        return new e(LogicalOperator.OR, collection);
    }

    @Override // w4.e
    public boolean a(e.a aVar) {
        if (this.f93044b == LogicalOperator.OR) {
            Iterator<c> it = this.f93043a.iterator();
            while (it.hasNext()) {
                if (it.next().a(aVar)) {
                    return true;
                }
            }
            return false;
        }
        Iterator<c> it2 = this.f93043a.iterator();
        while (it2.hasNext()) {
            if (!it2.next().a(aVar)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "(" + x4.g.d(SSLClient.WHITE_SPACE + this.f93044b.getOperatorString() + SSLClient.WHITE_SPACE, this.f93043a) + ")";
    }
}
