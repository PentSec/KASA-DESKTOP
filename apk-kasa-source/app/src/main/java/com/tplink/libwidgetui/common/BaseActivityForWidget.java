package com.tplink.libwidgetui.common;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.core.r;
import java.util.List;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseActivityForWidget extends AppCompatActivity implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected r f71452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Toolbar f71453b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f71454c = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseActivityForWidget.this.f71453b == null) {
                BaseActivityForWidget baseActivityForWidget = BaseActivityForWidget.this;
                baseActivityForWidget.f71453b = baseActivityForWidget.getToolBar();
            }
            if (BaseActivityForWidget.this.f71453b != null) {
                BaseActivityForWidget baseActivityForWidget2 = BaseActivityForWidget.this;
                baseActivityForWidget2.setSupportActionBar(baseActivityForWidget2.f71453b);
            }
            if (BaseActivityForWidget.this.f71454c == null) {
                BaseActivityForWidget baseActivityForWidget3 = BaseActivityForWidget.this;
                baseActivityForWidget3.f71454c = baseActivityForWidget3.getToolbarTitle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Toolbar getToolBar() {
        View viewFindViewById = findViewById(f.toolbar);
        if (viewFindViewById instanceof Toolbar) {
            return (Toolbar) viewFindViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TextView getToolbarTitle() {
        View viewFindViewById = findViewById(f.toolbar_title);
        if (viewFindViewById instanceof TextView) {
            return (TextView) viewFindViewById;
        }
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (o.a.b(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        qb0.a.e("Activity Action:" + getClass().getSimpleName() + " Created!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        r rVar = new r(this);
        this.f71452a = rVar;
        rVar.post(new a());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        qb0.a.e("Activity Action:" + getClass().getSimpleName() + " destroyed!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments != null && fragments.size() > 0) {
            for (int size = fragments.size() - 1; size >= 0; size--) {
                Fragment fragment = fragments.get(size);
                if (fragment != null && (fragment instanceof BaseFragment) && ((BaseFragment) fragment).Tc(intent)) {
                    break;
                }
            }
        }
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void setToolbarTitle(int i11) {
        if (this.f71454c == null) {
            this.f71454c = getToolbarTitle();
        }
        TextView textView = this.f71454c;
        if (textView != null) {
            textView.setText(i11);
        }
    }

    @Override // com.tplink.libbaseui.base.core.r.a
    public void handleMessage(Message message) {
    }
}
