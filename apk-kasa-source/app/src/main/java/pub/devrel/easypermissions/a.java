package pub.devrel.easypermissions;

import android.content.DialogInterface;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: compiled from: RationaleDialogClickListener.java */
/* JADX INFO: loaded from: classes8.dex */
class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    private Object f86775a;

    /* JADX INFO: renamed from: b */
    private b f86776b;

    /* JADX INFO: renamed from: c */
    private EasyPermissions.PermissionCallbacks f86777c;

    a(RationaleDialogFragmentCompat rationaleDialogFragmentCompat, b bVar, EasyPermissions.PermissionCallbacks permissionCallbacks) {
        this.f86775a = rationaleDialogFragmentCompat.getParentFragment() != null ? rationaleDialogFragmentCompat.getParentFragment() : rationaleDialogFragmentCompat.getActivity();
        this.f86776b = bVar;
        this.f86777c = permissionCallbacks;
    }

    private void a() {
        EasyPermissions.PermissionCallbacks permissionCallbacks = this.f86777c;
        if (permissionCallbacks != null) {
            b bVar = this.f86776b;
            permissionCallbacks.pa(bVar.f86780c, Arrays.asList(bVar.f86782e));
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        if (i11 != -1) {
            a();
            return;
        }
        Object obj = this.f86775a;
        if (obj instanceof Fragment) {
            b bVar = this.f86776b;
            ((Fragment) obj).requestPermissions(bVar.f86782e, bVar.f86780c);
        } else if (obj instanceof android.app.Fragment) {
            b bVar2 = this.f86776b;
            ((android.app.Fragment) obj).requestPermissions(bVar2.f86782e, bVar2.f86780c);
        } else if (obj instanceof FragmentActivity) {
            b bVar3 = this.f86776b;
            ActivityCompat.requestPermissions((FragmentActivity) obj, bVar3.f86782e, bVar3.f86780c);
        }
    }

    @RequiresApi(api = 11)
    a(c cVar, b bVar, EasyPermissions.PermissionCallbacks permissionCallbacks) {
        Object activity;
        if (cVar.getParentFragment() != null) {
            activity = cVar.getParentFragment();
        } else {
            activity = cVar.getActivity();
        }
        this.f86775a = activity;
        this.f86776b = bVar;
        this.f86777c = permissionCallbacks;
    }
}
