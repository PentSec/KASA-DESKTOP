package dr;

import com.samskivert.mustache.d;
import com.samskivert.mustache.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TemplateProcessor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J$\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\u0016R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010¨\u0006\u0017"}, d2 = {"Ldr/b;", "Ldr/a;", "", "template", "Lcom/samskivert/mustache/e;", "b", "", "", "input", "c", "a", "Lcom/samskivert/mustache/d$f;", "Lcom/samskivert/mustache/d$f;", "mustache", "", "Lfr/a;", "Ljava/util/List;", "templateLambdas", "Ler/a;", "templateFilters", "<init>", "(Lcom/samskivert/mustache/d$f;Ljava/util/List;Ljava/util/List;)V", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d.f mustache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<fr.a> templateLambdas;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<er.a> templateFilters;

    /* JADX INFO: renamed from: dr.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TemplateProcessor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Ldr/b$a;", "", "Ldr/b;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final b a() {
            d.f fVarB = d.b();
            j.g(fVarB, "compiler()");
            return new b(fVarB, new ArrayList(fr.b.INSTANCE.a().values()), new ArrayList(er.b.INSTANCE.a().values()));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(d.f mustache, List<? extends fr.a> templateLambdas, List<? extends er.a> templateFilters) {
        j.h(mustache, "mustache");
        j.h(templateLambdas, "templateLambdas");
        j.h(templateFilters, "templateFilters");
        this.mustache = mustache;
        this.templateLambdas = templateLambdas;
        this.templateFilters = templateFilters;
    }

    private final e b(String template) {
        e eVarB = this.mustache.b(template);
        j.g(eVarB, "mustache.compile(template)");
        return eVarB;
    }

    private final String c(e template, Map<String, Object> input) {
        for (fr.a aVar : this.templateLambdas) {
            input.put(aVar.getId(), aVar);
        }
        for (er.a aVar2 : this.templateFilters) {
            input.put(aVar2.getId(), aVar2);
        }
        String strC = template.c(input);
        j.g(strC, "template.execute(input)");
        return strC;
    }

    @Override // dr.a
    public String a(String template, Map<String, Object> input) {
        j.h(template, "template");
        j.h(input, "input");
        return c(b(template), input);
    }
}
