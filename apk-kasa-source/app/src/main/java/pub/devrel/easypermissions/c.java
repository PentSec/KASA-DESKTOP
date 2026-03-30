package pub.devrel.easypermissions;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: compiled from: RationaleDialogFragment.java */
/* JADX INFO: loaded from: classes8.dex */
@RequiresApi(11)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class c extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EasyPermissions.PermissionCallbacks f86783a;

    public static c a(@StringRes int i11, @StringRes int i12, @NonNull String str, int i13, @NonNull String[] strArr) {
        c cVar = new c();
        cVar.setArguments(new b(i11, i12, str, i13, strArr).b());
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.DialogFragment, android.app.Fragment
    @SuppressLint({"NewApi"})
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null && (getParentFragment() instanceof EasyPermissions.PermissionCallbacks)) {
            this.f86783a = (EasyPermissions.PermissionCallbacks) getParentFragment();
        } else if (context instanceof EasyPermissions.PermissionCallbacks) {
            this.f86783a = (EasyPermissions.PermissionCallbacks) context;
        }
    }

    @Override // android.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        b bVar = new b(getArguments());
        return bVar.a(getActivity(), new a(this, bVar, this.f86783a));
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f86783a = null;
    }
}
