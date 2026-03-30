package pub.devrel.easypermissions;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: compiled from: RationaleDialogConfig.java */
/* JADX INFO: loaded from: classes8.dex */
class b {

    /* JADX INFO: renamed from: a */
    int f86778a;

    /* JADX INFO: renamed from: b */
    int f86779b;

    /* JADX INFO: renamed from: c */
    int f86780c;

    /* JADX INFO: renamed from: d */
    String f86781d;

    /* JADX INFO: renamed from: e */
    String[] f86782e;

    b(@StringRes int i11, @StringRes int i12, @NonNull String str, int i13, @NonNull String[] strArr) {
        this.f86778a = i11;
        this.f86779b = i12;
        this.f86781d = str;
        this.f86780c = i13;
        this.f86782e = strArr;
    }

    AlertDialog a(Context context, DialogInterface.OnClickListener onClickListener) {
        return new AlertDialog.Builder(context).setCancelable(false).setPositiveButton(this.f86778a, onClickListener).setNegativeButton(this.f86779b, onClickListener).setMessage(this.f86781d).create();
    }

    Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt("positiveButton", this.f86778a);
        bundle.putInt("negativeButton", this.f86779b);
        bundle.putString("rationaleMsg", this.f86781d);
        bundle.putInt("requestCode", this.f86780c);
        bundle.putStringArray("permissions", this.f86782e);
        return bundle;
    }

    b(Bundle bundle) {
        this.f86778a = bundle.getInt("positiveButton");
        this.f86779b = bundle.getInt("negativeButton");
        this.f86781d = bundle.getString("rationaleMsg");
        this.f86780c = bundle.getInt("requestCode");
        this.f86782e = bundle.getStringArray("permissions");
    }
}
