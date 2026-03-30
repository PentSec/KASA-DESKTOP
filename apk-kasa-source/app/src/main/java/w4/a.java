package w4;

import com.jayway.jsonpath.EvaluationListener;
import com.jayway.jsonpath.Option;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import x4.g;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f91988e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f5.c f91989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g5.c f91990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Option> f91991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection<EvaluationListener> f91992d;

    /* JADX INFO: compiled from: Configuration.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f5.c f91993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g5.c f91994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EnumSet<Option> f91995c = EnumSet.noneOf(Option.class);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Collection<EvaluationListener> f91996d = new ArrayList();

        public a a() {
            if (this.f91993a == null || this.f91994b == null) {
                c cVarE = a.e();
                if (this.f91993a == null) {
                    this.f91993a = cVarE.c();
                }
                if (this.f91994b == null) {
                    this.f91994b = cVarE.b();
                }
            }
            return new a(this.f91993a, this.f91994b, this.f91995c, this.f91996d);
        }

        public b b(f5.c cVar) {
            this.f91993a = cVar;
            return this;
        }

        public b c(Set<Option> set) {
            this.f91995c.addAll(set);
            return this;
        }

        public b d(Option... optionArr) {
            if (optionArr.length > 0) {
                this.f91995c.addAll(Arrays.asList(optionArr));
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: Configuration.java */
    public interface c {
        Set<Option> a();

        g5.c b();

        f5.c c();
    }

    public static b b() {
        return new b();
    }

    public static a d() {
        c cVarE = e();
        return b().b(cVarE.c()).c(cVarE.a()).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c e() {
        c cVar = f91988e;
        return cVar == null ? x4.b.f92460b : cVar;
    }

    public static synchronized void i(c cVar) {
        f91988e = cVar;
    }

    public boolean c(Option option) {
        return this.f91991c.contains(option);
    }

    public Collection<EvaluationListener> f() {
        return this.f91992d;
    }

    public Set<Option> g() {
        return this.f91991c;
    }

    public f5.c h() {
        return this.f91989a;
    }

    private a(f5.c cVar, g5.c cVar2, EnumSet<Option> enumSet, Collection<EvaluationListener> collection) {
        g.g(cVar, "jsonProvider can not be null", new Object[0]);
        g.g(cVar2, "mappingProvider can not be null", new Object[0]);
        g.g(enumSet, "setOptions can not be null", new Object[0]);
        g.g(collection, "evaluationListeners can not be null", new Object[0]);
        this.f91989a = cVar;
        this.f91990b = cVar2;
        this.f91991c = Collections.unmodifiableSet(enumSet);
        this.f91992d = Collections.unmodifiableCollection(collection);
    }
}
