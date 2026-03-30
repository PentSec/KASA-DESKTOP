package zn;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.AppForegroundColorSpan;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.o;
import com.tplink.hellotp.util.r;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import zn.b;

/* JADX INFO: compiled from: SpannableStringUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f93966a = "c";

    /* JADX INFO: compiled from: SpannableStringUtil.java */
    class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f93967a;

        a(e eVar) {
            this.f93967a = eVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            e eVar = this.f93967a;
            if (eVar != null) {
                eVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpannableStringUtil.java */
    class b implements b.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f93968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f93969b;

        b(e eVar, d dVar) {
            this.f93968a = eVar;
            this.f93969b = dVar;
        }

        @Override // zn.b.d
        public void a(View view) {
            e eVar = this.f93968a;
            if (eVar != null) {
                eVar.d();
            }
        }

        @Override // zn.b.d
        public void b(View view) {
            d dVar = this.f93969b;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    /* JADX INFO: renamed from: zn.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpannableStringUtil.java */
    class C0830c extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f93970a;

        C0830c(e eVar) {
            this.f93970a = eVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            e eVar = this.f93970a;
            if (eVar != null) {
                eVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpannableStringUtil.java */
    public interface d {
        void a();
    }

    /* JADX INFO: compiled from: SpannableStringUtil.java */
    public interface e {
        void d();
    }

    public static SpannableStringBuilder a(Context context, @NonNull zn.d dVar, @NonNull String str, int[] iArr, String... strArr) {
        if (iArr == null) {
            return b(context, dVar, str, strArr);
        }
        if (TextUtils.isEmpty(str) || strArr.length == 0 || iArr.length != strArr.length) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iEnd = 0;
        for (int i11 : iArr) {
            String str2 = strArr[i11];
            if (str2 != null) {
                try {
                    Matcher matcher = Pattern.compile(("\\b" + str2 + "\\b").replaceAll("\\(", "\\\\(").replaceAll("\\)", "\\\\)")).matcher(str);
                    if (matcher.find(iEnd)) {
                        int iStart = matcher.start();
                        iEnd = matcher.end();
                        if (dVar.a() != null) {
                            spannableStringBuilder.setSpan(new AppForegroundColorSpan(Integer.valueOf(context.getResources().getColor(dVar.a().intValue())).intValue()), iStart, iEnd, 33);
                        }
                        if (dVar.b() != null) {
                            String strB = dVar.b();
                            CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, strB));
                            customTypefaceSpan.c(strB);
                            spannableStringBuilder.setSpan(customTypefaceSpan, iStart, iEnd, 33);
                        }
                    }
                } catch (RuntimeException e11) {
                    r.c(f93966a, e11.getMessage(), e11);
                }
            }
        }
        return spannableStringBuilder;
    }

    @Nullable
    public static SpannableStringBuilder b(Context context, @NonNull zn.d dVar, @NonNull String str, String... strArr) {
        if (TextUtils.isEmpty(str) || strArr.length == 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iEnd = 0;
        for (String str2 : strArr) {
            try {
                Matcher matcher = Pattern.compile(("\\b" + str2 + "\\b").replaceAll("\\(", "\\\\(").replaceAll("\\)", "\\\\)")).matcher(str);
                if (matcher.find(iEnd)) {
                    int iStart = matcher.start();
                    iEnd = matcher.end();
                    if (dVar.a() != null) {
                        spannableStringBuilder.setSpan(new AppForegroundColorSpan(Integer.valueOf(context.getResources().getColor(dVar.a().intValue())).intValue()), iStart, iEnd, 33);
                    }
                    if (dVar.b() != null) {
                        String strB = dVar.b();
                        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, strB));
                        customTypefaceSpan.c(strB);
                        spannableStringBuilder.setSpan(customTypefaceSpan, iStart, iEnd, 33);
                    }
                }
            } catch (RuntimeException e11) {
                r.c(f93966a, e11.getMessage(), e11);
            }
        }
        return spannableStringBuilder;
    }

    @Nullable
    public static SpannableStringBuilder c(Context context, @NonNull zn.d dVar, @NonNull String str, zn.a... aVarArr) {
        if (TextUtils.isEmpty(str) || aVarArr.length == 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iEnd = 0;
        for (zn.a aVar : aVarArr) {
            try {
                Matcher matcher = Pattern.compile(("\\b" + aVar.f93953a + "\\b").replaceAll("\\(", "\\\\(").replaceAll("\\)", "\\\\)")).matcher(str);
                if (matcher.find(iEnd)) {
                    int iStart = matcher.start();
                    iEnd = matcher.end();
                    if (dVar.b() != null) {
                        String strB = dVar.b();
                        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, strB));
                        customTypefaceSpan.c(strB);
                        spannableStringBuilder.setSpan(customTypefaceSpan, iStart, iEnd, 33);
                    }
                    if (aVar.f93954b != null) {
                        com.tplink.hellotp.ui.a aVar2 = new com.tplink.hellotp.ui.a();
                        aVar2.a(aVar.f93954b);
                        if (dVar.a() != null) {
                            aVar2.b(Integer.valueOf(context.getResources().getColor(dVar.a().intValue())));
                        }
                        spannableStringBuilder.setSpan(aVar2, iStart, iEnd, 33);
                    }
                }
            } catch (RuntimeException e11) {
                r.c(f93966a, e11.getMessage(), e11);
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder d(Context context, @NonNull zn.d dVar, @NonNull String str, String... strArr) {
        if (TextUtils.isEmpty(str) || strArr.length == 0) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        for (String str2 : strArr) {
            try {
                int iIndexOf = str.indexOf(str2);
                int length = str2.length() + iIndexOf;
                if (dVar.a() != null) {
                    spannableStringBuilder.setSpan(new AppForegroundColorSpan(Integer.valueOf(context.getResources().getColor(dVar.a().intValue())).intValue()), iIndexOf, length, 33);
                }
                if (dVar.b() != null) {
                    String strB = dVar.b();
                    CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, strB));
                    customTypefaceSpan.c(strB);
                    spannableStringBuilder.setSpan(customTypefaceSpan, iIndexOf, length, 33);
                }
            } catch (RuntimeException e11) {
                r.c(f93966a, e11.getMessage(), e11);
            }
        }
        return spannableStringBuilder;
    }

    @Nullable
    public static SpannableStringBuilder e(Context context, @NonNull zn.d dVar, @NonNull String str, String... strArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        for (String str2 : strArr) {
            if (str2 != null) {
                int iIndexOf = str.indexOf(str2);
                if (iIndexOf == -1) {
                    return null;
                }
                int length = str2.length() + iIndexOf;
                if (dVar.a() != null) {
                    spannableStringBuilder.setSpan(new AppForegroundColorSpan(Integer.valueOf(context.getResources().getColor(dVar.a().intValue())).intValue()), iIndexOf, length, 33);
                }
                if (dVar.b() != null) {
                    String strB = dVar.b();
                    CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, strB));
                    customTypefaceSpan.c(strB);
                    spannableStringBuilder.setSpan(customTypefaceSpan, iIndexOf, length, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void f(TextView textView, String str, String str2, int i11, e eVar) {
        if (textView != null) {
            int i12 = 0;
            String str3 = String.format(str, str2);
            SpannableString spannableString = new SpannableString(str3);
            int iIndexOf = str3.indexOf(str2);
            int iIndexOf2 = str3.indexOf(str2) + str2.length();
            if (iIndexOf == -1) {
                iIndexOf2 = str3.length();
            } else {
                i12 = iIndexOf;
            }
            spannableString.setSpan(new C0830c(eVar), i12, iIndexOf2, 33);
            spannableString.setSpan(new UnderlineSpan(), i12, iIndexOf2, 33);
            spannableString.setSpan(new ForegroundColorSpan(i11), i12, iIndexOf2, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void g(Context context, TextView textView, String str, String str2, int i11, e eVar, String str3, int i12) {
        if (textView != null) {
            int i13 = 0;
            String str4 = String.format(str, str3, str2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str4);
            int iIndexOf = str4.indexOf(str3);
            int iIndexOf2 = str4.indexOf(str3) + str3.length();
            if (iIndexOf >= 0 && iIndexOf < iIndexOf2) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), iIndexOf, iIndexOf2, 33);
            }
            CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(context, "Roboto/Roboto-Medium.ttf"));
            customTypefaceSpan.c("Roboto/Roboto-Medium.ttf");
            spannableStringBuilder.setSpan(customTypefaceSpan, iIndexOf, iIndexOf2, 33);
            int iIndexOf3 = str4.indexOf(str2);
            int iIndexOf4 = str4.indexOf(str2) + str2.length();
            if (iIndexOf3 == -1) {
                iIndexOf4 = str4.length();
            } else {
                i13 = iIndexOf3;
            }
            spannableStringBuilder.setSpan(new a(eVar), i13, iIndexOf4, 33);
            spannableStringBuilder.setSpan(new UnderlineSpan(), i13, iIndexOf4, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i13, iIndexOf4, 33);
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void h(Context context, TextView textView, int i11, String str, String str2, int i12, int i13, e eVar, d dVar) {
        if (textView != null) {
            textView.setText(zn.b.b().a(context, i11, str, str2, true, i12, i13, new b(eVar, dVar)));
            textView.setClickable(true);
            textView.setMovementMethod(zn.b.b().c());
        }
    }

    public static void i(Context context, TextView textView, int i11, String str, String str2, int i12, e eVar, d dVar) {
        if (context == null || textView == null) {
            return;
        }
        h(context, textView, i11, str, str2, ContextCompat.getColor(context, i12), ContextCompat.getColor(context, i12), eVar, dVar);
    }
}
