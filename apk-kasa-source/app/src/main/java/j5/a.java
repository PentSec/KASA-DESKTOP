package j5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BottomSheetMenu.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements Menu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f79885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<b> f79887c = new ArrayList<>();

    public a(Context context) {
        this.f79885a = context;
    }

    private int a(int i11) {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (arrayList.get(i12).getItemId() == i11) {
                return i12;
            }
        }
        return -1;
    }

    private b b(int i11, KeyEvent keyEvent) {
        boolean z11 = this.f79886b;
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = arrayList.get(i12);
            if (i11 == (z11 ? bVar.getAlphabeticShortcut() : bVar.getNumericShortcut())) {
                return bVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return add(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        int i15;
        PackageManager packageManager = this.f79885a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i14 & 1) == 0) {
            removeGroup(i11);
        }
        for (int i16 = 0; i16 < size; i16++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i17 < 0 ? intent : intentArr[i17]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i11, i12, i13, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11) {
        return null;
    }

    public Context c() {
        return this.f79885a;
    }

    @Override // android.view.Menu
    public void clear() {
        this.f79887c.clear();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i11) {
        return this.f79887c.get(a(i11));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i11) {
        return this.f79887c.get(i11);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (arrayList.get(i11).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return b(i11, keyEvent) != null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i11, int i12) {
        int iA = a(i11);
        if (iA < 0) {
            return false;
        }
        return this.f79887c.get(iA).a();
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        b bVarB = b(i11, keyEvent);
        if (bVarB == null) {
            return false;
        }
        return bVarB.a();
    }

    @Override // android.view.Menu
    public void removeGroup(int i11) {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            if (arrayList.get(i12).getGroupId() == i11) {
                arrayList.remove(i12);
                size--;
            } else {
                i12++;
            }
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i11) {
        this.f79887c.remove(a(i11));
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i11, boolean z11, boolean z12) {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = arrayList.get(i12);
            if (bVar.getGroupId() == i11) {
                bVar.setCheckable(z11);
                bVar.b(z12);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i11, boolean z11) {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = arrayList.get(i12);
            if (bVar.getGroupId() == i11) {
                bVar.setEnabled(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i11, boolean z11) {
        ArrayList<b> arrayList = this.f79887c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = arrayList.get(i12);
            if (bVar.getGroupId() == i11) {
                bVar.setVisible(z11);
            }
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z11) {
        this.f79886b = z11;
    }

    @Override // android.view.Menu
    public int size() {
        return this.f79887c.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i11) {
        return add(0, 0, 0, i11);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return null;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, int i14) {
        return add(i11, i12, i13, this.f79885a.getResources().getString(i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        b bVar = new b(c(), i11, i12, 0, i13, charSequence);
        this.f79887c.add(bVar);
        return bVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return null;
    }

    @Override // android.view.Menu
    public void close() {
    }
}
