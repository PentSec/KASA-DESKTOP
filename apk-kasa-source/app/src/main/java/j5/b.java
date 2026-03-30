package j5;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.DrawableRes;

/* JADX INFO: compiled from: BottomSheetMenuItem.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements MenuItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f79891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f79892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f79893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f79894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f79895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f79896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f79897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f79899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f79900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f79901n;

    public b(Context context, int i11, int i12, int i13, int i14, CharSequence charSequence) {
        this.f79898k = 0;
        this.f79901n = 16;
        this.f79899l = context;
        this.f79888a = i12;
        this.f79889b = i11;
        this.f79890c = i13;
        this.f79891d = i14;
        this.f79892e = charSequence;
    }

    public boolean a() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f79900m;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f79894g;
        if (intent == null) {
            return false;
        }
        this.f79899l.startActivity(intent);
        return true;
    }

    public b b(boolean z11) {
        this.f79901n = (z11 ? 4 : 0) | (this.f79901n & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f79896i;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f79889b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f79897j;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f79894g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f79888a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f79895h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f79891d;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f79892e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f79893f;
        return charSequence != null ? charSequence : this.f79892e;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f79901n & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f79901n & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f79901n & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f79901n & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c11) {
        this.f79896i = c11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z11) {
        this.f79901n = (z11 ? 1 : 0) | (this.f79901n & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z11) {
        this.f79901n = (z11 ? 2 : 0) | (this.f79901n & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z11) {
        this.f79901n = (z11 ? 16 : 0) | (this.f79901n & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f79897j = drawable;
        this.f79898k = 0;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f79894g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c11) {
        this.f79895h = c11;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f79900m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c11, char c12) {
        this.f79895h = c11;
        this.f79896i = c12;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f79892e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f79893f = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z11) {
        this.f79901n = (this.f79901n & 8) | (z11 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i11) {
        this.f79892e = this.f79899l.getResources().getString(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i11) {
        if (i11 != 0) {
            this.f79898k = i11;
            this.f79897j = this.f79899l.getResources().getDrawable(i11);
        }
        return this;
    }

    public b(Context context, int i11, CharSequence charSequence, @DrawableRes int i12) {
        this(context, 0, i11, 0, 0, charSequence);
        setIcon(i12);
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i11) {
    }
}
