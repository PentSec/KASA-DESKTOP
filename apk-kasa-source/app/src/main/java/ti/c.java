package ti;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;

/* JADX INFO: compiled from: PagerPageViewModelImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements ti.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private xk.b f90131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f90132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PageNavigation f90133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f90134d;

    /* JADX INFO: compiled from: PagerPageViewModelImpl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private xk.b f90135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f90136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PageNavigation f90137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f90138d;

        public c e() {
            return new c(this);
        }

        public b f(String str) {
            this.f90138d = str;
            return this;
        }

        public b g(Integer num) {
            this.f90136b = num;
            return this;
        }

        public b h(PageNavigation pageNavigation) {
            this.f90137c = pageNavigation;
            return this;
        }

        public b i(xk.b bVar) {
            this.f90135a = bVar;
            return this;
        }
    }

    @Override // ti.b
    public Integer a() {
        return this.f90132b;
    }

    @Override // ti.b
    public xk.b b() {
        return this.f90131a;
    }

    @Override // ti.b
    @Nullable
    public String c() {
        return this.f90134d;
    }

    @Override // ti.b
    public PageNavigation d() {
        return this.f90133c;
    }

    private c(b bVar) {
        this.f90131a = bVar.f90135a;
        this.f90132b = bVar.f90136b;
        this.f90133c = bVar.f90137c;
        this.f90134d = bVar.f90138d;
    }
}
