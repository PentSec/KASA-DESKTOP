package uo;

import android.text.TextUtils;
import f00.EventValuePair;

/* JADX INFO: compiled from: LoginAndSignUpFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {
    public static void a(String str) {
        f00.c.l("account_opt", "agree_privacy_policy", new EventValuePair("user_email", TextUtils.isEmpty(str) ? "" : ac0.a.h(str)));
    }

    public static void b() {
        f00.c.i("account_opt", "change_avatar", new EventValuePair[0]);
    }

    public static void c() {
        f00.c.l("account_opt", "change_location", new EventValuePair[0]);
    }

    public static void d() {
        f00.c.i("account_opt", "change_nickname", new EventValuePair[0]);
    }

    public static void e() {
        f00.c.i("account_opt", "change_pwd", new EventValuePair[0]);
    }

    public static void f(String str) {
        f00.c.l("account_opt", "do_not_set_location_click", new EventValuePair("user_email", str));
    }

    public static void g(String str) {
        f00.c.l("account_opt", "forget_pwd", new EventValuePair("user_email", str));
    }

    public static void h() {
        f00.c.l("account_opt", "location_click", new EventValuePair[0]);
    }

    public static void i() {
        f00.c.l("account_opt", "login_click", new EventValuePair("user_email", ""));
    }

    public static void j(String str) {
        f00.c.l("account_opt", "location_click", new EventValuePair("user_email", str));
    }

    public static void k(Integer num, String str) {
        if (num == null || num.intValue() == 0) {
            return;
        }
        f00.c.l("account_opt", "login_failed", new EventValuePair("user_email", TextUtils.isEmpty(str) ? "" : ac0.a.h(str)), new EventValuePair("error_code", num));
    }

    public static void l() {
        f00.c.l("account_opt", "login_progress", new EventValuePair("screen", "InfoInputPage"));
    }

    public static void m() {
        f00.c.i("account_opt", "login_security", new EventValuePair[0]);
    }

    public static void n() {
        f00.c.l("account_opt", "login_succeed", new EventValuePair("user_email", TextUtils.isEmpty(u10.a.m()) ? "" : u10.a.m()));
    }

    public static void o() {
        f00.c.i("account_opt", "logout", new EventValuePair[0]);
    }

    public static void p(String str) {
        f00.c.l("account_opt", "resend_email_click", new EventValuePair("user_email", str));
    }

    public static void q(String str) {
        f00.c.l("account_opt", "set_location_click", new EventValuePair("user_email", str));
    }

    public static void r() {
        f00.c.l("account_opt", "sign_click", new EventValuePair("user_email", ""));
    }

    public static void s() {
        f00.c.l("account_opt", "sign_progress", new EventValuePair("screen", "ActivePage"));
    }

    public static void t() {
        f00.c.l("account_opt", "sign_progress", new EventValuePair("screen", "SetUpPage"));
    }

    public static void u(String str) {
        f00.c.l("account_opt", "sign_click", new EventValuePair[0]);
    }

    public static void v(String str, Integer num) {
        if (num == null || num.intValue() == 16) {
            return;
        }
        f00.c.l("account_opt", "sign_failed", new EventValuePair("user_email", TextUtils.isEmpty(str) ? "" : ac0.a.h(str)), new EventValuePair("error_code", num));
    }

    public static void w(String str) {
        f00.c.l("account_opt", "sign_succeed", new EventValuePair("user_email", TextUtils.isEmpty(str) ? "" : ac0.a.h(str)));
    }

    public static void x(String str) {
        f00.c.l("account_opt", "verify_email_click", new EventValuePair("user_email", str));
    }

    public static void y() {
        f00.c.l("account_opt", "sign_click", new EventValuePair[0]);
    }
}
