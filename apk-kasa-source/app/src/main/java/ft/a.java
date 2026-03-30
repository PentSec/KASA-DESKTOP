package ft;

import com.tplink.iot.mfa.login.view.CodeMethod;
import f00.e;
import java.util.HashMap;
import java.util.Map;
import xc0.b;

/* JADX INFO: compiled from: MFAFireBaseUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: ft.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MFAFireBaseUtils.java */
    public static class C0490a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f76159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f76160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Map<String, String> f76161c;

        public C0490a() {
            if (this.f76161c == null) {
                this.f76161c = new HashMap();
            }
        }

        public C0490a a(String str) {
            this.f76160b = str;
            return this;
        }

        public C0490a b(String str) {
            this.f76159a = str;
            return this;
        }

        public C0490a c(String str, String str2) {
            this.f76161c.put(str, str2);
            return this;
        }
    }

    public static void a() {
        q(new C0490a().b("change_mfa_email").a("enter_page").c("page_name", "page_verify_password"));
    }

    public static void b() {
        q(new C0490a().b("change_mfa_email").a("enter_page").c("page_name", "page_check_change_mfa_email_new_vc"));
    }

    public static void c() {
        q(new C0490a().b("change_mfa_email").a("enter_page").c("page_name", "page_check_change_mfa_email_old_vc"));
    }

    public static void d(String str, String str2) {
        q(new C0490a().b("check_mfa_login_code").a("check_failed").c("user_email", ac0.a.h(str)).c("error_code", str2));
    }

    public static void e(String str) {
        q(new C0490a().b("check_mfa_login_code").a("check_succeed").c("new_email", ac0.a.h(str)));
    }

    public static void f(boolean z11) {
        q(new C0490a().b("login_security").a("enter_page").c("mfa_status", z11 ? "on" : "off"));
    }

    public static void g() {
        q(new C0490a().b("change_mfa_email").a("enter_page").c("page_name", "page_enter_new_email"));
    }

    public static void h() {
        q(new C0490a().b("turn_off_mfa").a("enter_page").c("page_name", "page_login_security_mfa_turn_off_guide"));
    }

    public static void i() {
        q(new C0490a().b("turn_off_mfa").a("enter_page").c("page_name", "page_verify_password"));
    }

    public static void j() {
        q(new C0490a().b("turn_off_mfa").a("enter_page").c("page_name", "page_check_switch_mfa_email_vc"));
    }

    public static void k() {
        q(new C0490a().b("turn_on_mfa").a("enter_page").c("page_name", "page_verify_password"));
    }

    public static void l() {
        q(new C0490a().b("turn_on_mfa").a("enter_page").c("page_name", "page_check_switch_mfa_email_vc"));
    }

    public static void m() {
        q(new C0490a().b("mfa_guide").a("enter_page").c("page_name", "page_home_mfa_guide"));
    }

    public static void n() {
        q(new C0490a().b("mfa_guide").a("enter_page").c("page_name", "page_login_activity_mfa_turn_on_guide"));
    }

    public static void o() {
        q(new C0490a().b("turn_on_mfa").a("turn_on_click").c("page_name", "page_login_security"));
    }

    public static void p(String str) {
        q(new C0490a().b("change_mfa_email").a("change_email").c("new_email", ac0.a.h(str)));
    }

    public static void q(C0490a c0490a) {
        e.a().e(c0490a.f76159a, c0490a.f76160b, b.g(c0490a.f76161c));
    }

    public static void r() {
        q(new C0490a().b("turn_on_mfa").a("turn_on_click").c("page_name", "page_mfa_guide"));
    }

    public static void s(CodeMethod codeMethod) {
        if (codeMethod == null || codeMethod == CodeMethod.UNKNOWN) {
            return;
        }
        q(new C0490a().b("check_mfa_login_code").a("request_vc").c("code_method", codeMethod == CodeMethod.PUSH ? "email" : codeMethod == CodeMethod.EMAIL ? "push" : null));
    }

    public static void t() {
        q(new C0490a().b("turn_off_mfa").a("switch_mfa_status").c("mfa_status", "off"));
    }

    public static void u() {
        q(new C0490a().b("turn_on_mfa").a("switch_mfa_status").c("page_name", "on"));
    }

    public static void v(String str) {
        q(new C0490a().b("turn_on_mfa").a("switch_mfa_status_failed").c("error_code", str));
    }
}
