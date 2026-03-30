package an;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import u7.p;

/* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f645a;

        a(g gVar) {
            this.f645a = gVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f645a.a();
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f646a;

        b(g gVar) {
            this.f646a = gVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f646a.b();
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    class c implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f647a;

        c(g gVar) {
            this.f647a = gVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f647a.a();
        }
    }

    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f648a;

        e(Activity activity) {
            this.f648a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            f.b(this.f648a);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: an.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
    public static class C0012f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String[] f649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f652d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private an.c f653e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Activity f654f;

        /* JADX INFO: renamed from: an.f$f$a */
        /* JADX INFO: compiled from: AppPermissionRequestPrompter.java */
        class a extends an.c {
            a() {
            }

            @Override // an.c
            public void a(an.a aVar) {
                super.a(aVar);
                if (C0012f.this.f653e != null) {
                    C0012f.this.f653e.a(aVar);
                }
                if (aVar.a() && C0012f.this.f652d) {
                    f.d(C0012f.this.f654f, "TAG_LOCATION_PERMISSION_DIALOG", C0012f.this.f650b, C0012f.this.f651c);
                }
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                if (C0012f.this.f653e != null) {
                    C0012f.this.f653e.b(bVar);
                }
            }

            @Override // an.c
            public void c(an.e eVar, g gVar) {
                super.c(eVar, gVar);
                if (C0012f.this.f653e != null) {
                    C0012f.this.f653e.c(eVar, gVar);
                }
                if (C0012f.this.f652d) {
                    f.e(C0012f.this.f654f, "TAG_LOCATION_PERMISSION_DIALOG", C0012f.this.f650b, C0012f.this.f651c, gVar);
                }
            }

            @Override // an.c
            public void d(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
                super.d(i11, strArr, iArr);
                if (C0012f.this.f653e != null) {
                    C0012f.this.f653e.d(i11, strArr, iArr);
                }
            }
        }

        C0012f(String... strArr) {
            this.f649a = strArr;
        }

        public void f() {
            i.e().m(this.f654f, new a(), this.f649a);
        }

        public C0012f g(boolean z11) {
            this.f652d = z11;
            return this;
        }

        public C0012f h(Activity activity) {
            this.f654f = activity;
            return this;
        }

        public C0012f i(an.c cVar) {
            this.f653e = cVar;
            return this;
        }

        public C0012f j(String str) {
            this.f651c = str;
            return this;
        }

        public C0012f k(String str) {
            this.f650b = str;
            return this;
        }
    }

    public static void b(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static C0012f c(String... strArr) {
        return new C0012f(strArr);
    }

    public static void d(Activity activity, String str, String str2, String str3) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setNegativeButton(p.button_cancel_uppercase, new d());
        builderLc.setPositiveButton(p.button_go_to_settings_uppercase, new e(activity));
        AlertStyleDialogFragment.gd(str2, str3, builderLc).sd((FragmentActivity) activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Activity activity, String str, String str2, String str3, g gVar) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setNegativeButton(p.button_dont_allow, new a(gVar));
        builderLc.setPositiveButton(p.button_allow, new b(gVar));
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(str2, str3, builderLc);
        alertStyleDialogFragmentGd.rd(new c(gVar));
        alertStyleDialogFragmentGd.sd((FragmentActivity) activity, str);
    }
}
