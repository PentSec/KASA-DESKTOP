package cm;

import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.RuleTypeImageResolver;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.router.iotrouter.xml.Rule;

/* JADX INFO: compiled from: RuleItemViewModelImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rule f2075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RouterRuleType f2076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2077c = false;

    public c(Rule rule) {
        this.f2075a = rule;
        this.f2076b = RouterRuleType.getRuleTypeFrom(rule);
    }

    private int i(RouterRuleType routerRuleType) {
        return RuleTypeImageResolver.b(routerRuleType);
    }

    @Override // cm.b
    public boolean a() {
        return this.f2077c;
    }

    @Override // cm.b
    public RouterRuleType b() {
        return this.f2076b;
    }

    @Override // cm.b
    public void c(boolean z11) {
        this.f2077c = z11;
    }

    @Override // cm.b
    public boolean d() {
        return !Utils.O(this.f2075a.getSuspend(), false);
    }

    @Override // cm.b
    public int e() {
        return i(this.f2076b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2075a.getCloudRuleId() != null ? this.f2075a.getCloudRuleId().equals(Long.valueOf(cVar.f())) : cVar.f() == 0;
    }

    @Override // cm.b
    public long f() {
        return this.f2075a.getCloudRuleId().longValue();
    }

    @Override // cm.b
    public String g() {
        return this.f2075a.getRuleName();
    }

    public Rule h() {
        return this.f2075a;
    }

    public int hashCode() {
        if (this.f2075a.getRuleId() != null) {
            return this.f2075a.getRuleId().hashCode();
        }
        return 0;
    }
}
