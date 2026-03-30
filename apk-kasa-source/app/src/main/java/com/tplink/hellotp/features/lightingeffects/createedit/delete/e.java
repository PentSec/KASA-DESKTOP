package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: DeleteEffectResultPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/e;", "", "Landroid/content/Context;", "context", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "deleteEffectResult", "Lmn/a;", "e", "", "d", "c", "b", "", "deviceNames", "a", "Landroid/app/Activity;", "activity", "Lpf0/j;", "f", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {
    private final String a(List<String> deviceNames) {
        Iterator<String> it = deviceNames.iterator();
        String str = "";
        while (it.hasNext()) {
            str = (str + it.next()) + ", ";
        }
        return str;
    }

    private final String b(Context context, DeleteEffectResult deleteEffectResult) {
        List<String> listC = deleteEffectResult.c();
        if (listC == null || listC.isEmpty()) {
            return null;
        }
        return context.getString(p.customized_effects_remove_effect_alert_error_text, a(deleteEffectResult.c()));
    }

    private final String c(Context context, DeleteEffectResult deleteEffectResult) {
        List<String> listA = deleteEffectResult.a();
        if (listA == null || listA.isEmpty()) {
            return null;
        }
        return context.getString(p.customized_effects_remove_effect_alert_success_text, deleteEffectResult.getDeletedEffect(), deleteEffectResult.getReplacementEffect(), a(deleteEffectResult.a()));
    }

    private final String d(Context context, DeleteEffectResult deleteEffectResult) {
        return context.getString(p.customized_effects_remove_effect_alert_title);
    }

    private final mn.a e(Context context, DeleteEffectResult deleteEffectResult) {
        String strD = d(context, deleteEffectResult);
        String strC = c(context, deleteEffectResult);
        String strB = b(context, deleteEffectResult);
        String str = strC == null || strC.length() == 0 ? strB : strC;
        if (strC == null || strC.length() == 0) {
            strB = "";
        }
        mn.a aVarA = new com.tplink.hellotp.ui.dialog.appstyle.a().c(strD).b(context.getString(p.button_ok_uppercase)).f(j.dialog_custom_effect_action_result).g(str).h(strB).d(-2).a();
        kotlin.jvm.internal.j.g(aVarA, "AppStyleDialogViewModelB…\n                .build()");
        return aVarA;
    }

    public final void f(Activity activity, DeleteEffectResult deleteEffectResult) {
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(deleteEffectResult, "deleteEffectResult");
        Context applicationContext = activity.getApplicationContext();
        kotlin.jvm.internal.j.g(applicationContext, "activity.applicationContext");
        AppStyleDialogFragment appStyleDialogFragmentTc = AppStyleDialogFragment.Tc(e(applicationContext, deleteEffectResult));
        if (appStyleDialogFragmentTc != null) {
            appStyleDialogFragmentTc.kd((AppCompatActivity) activity);
        }
    }
}
