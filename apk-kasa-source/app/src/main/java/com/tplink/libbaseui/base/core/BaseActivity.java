package com.tplink.libbaseui.base.core;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseActivity extends AppCompatActivity implements r.a {
    protected r mHandler;
    private Toolbar mToolbar = null;
    private TextView mToolbarTitle = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseActivity.this.mToolbar == null) {
                BaseActivity baseActivity = BaseActivity.this;
                baseActivity.mToolbar = baseActivity.getToolBar();
            }
            if (BaseActivity.this.mToolbar != null && BaseActivity.this.needSupportActionBar()) {
                BaseActivity baseActivity2 = BaseActivity.this;
                baseActivity2.setSupportActionBar(baseActivity2.mToolbar);
            }
            if (BaseActivity.this.mToolbarTitle == null) {
                BaseActivity baseActivity3 = BaseActivity.this;
                baseActivity3.mToolbarTitle = baseActivity3.getToolbarTitle();
            }
        }
    }

    private void checkAppStatus() {
        if (k.a() != 0) {
            return;
        }
        if (this instanceof q) {
            k.b(1);
            return;
        }
        uz.a aVar = new uz.a(this, "/welcome/startup");
        aVar.a(268468224);
        aVar.b(0, 0);
        aVar.j();
        finish();
    }

    public void clearFragmentBackStack() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
        for (int i11 = 0; i11 < backStackEntryCount; i11++) {
            supportFragmentManager.popBackStackImmediate();
        }
    }

    public <T extends Fragment> T findOrCreateFragment(@NonNull Class<T> cls, String str) {
        T t11 = (T) getSupportFragmentManager().findFragmentByTag(str);
        if (t11 != null) {
            return t11;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return t11;
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            return t11;
        }
    }

    public Toolbar getToolBar() {
        View viewFindViewById = findViewById(rz.f.toolbar);
        if (viewFindViewById instanceof Toolbar) {
            return (Toolbar) viewFindViewById;
        }
        return null;
    }

    protected TextView getToolbarTitle() {
        View viewFindViewById = findViewById(rz.f.toolbar_title);
        if (viewFindViewById instanceof TextView) {
            return (TextView) viewFindViewById;
        }
        return null;
    }

    public void gotoActivity(Class<?> cls) {
        startActivity(new Intent(this, cls));
    }

    public void gotoActivityByDeviceId(Class<?> cls, String str) {
        Intent intent = new Intent(this, cls);
        intent.putExtra("device_id", str);
        startActivity(intent);
    }

    public void gotoActivityByDeviceIdMD5(Class<?> cls, String str) {
        Intent intent = new Intent(this, cls);
        intent.putExtra("device_id_md5", str);
        startActivity(intent);
    }

    public void gotoActivityWithoutAnimation(Class<?> cls) {
        startActivity(new Intent(this, cls));
        overridePendingTransition(0, 0);
    }

    public void gotoMainActivity() {
        uz.a aVar = new uz.a(this, "/main/main");
        aVar.a(67108864);
        aVar.b(rz.b.translate_between_interface_bottom_in, rz.b.translate_between_interface_bottom_out);
        aVar.j();
    }

    public boolean handleRingEvent(String str, NotificationEvent notificationEvent) {
        boolean zRc = false;
        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof BaseFragment) {
                zRc |= ((BaseFragment) fragment).Rc(str, notificationEvent);
            }
        }
        return zRc;
    }

    protected boolean needSupportActionBar() {
        return true;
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
        this.mHandler = rVar;
        rVar.post(new a());
        checkAppStatus();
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

    public void setNavigationEnabled(boolean z11) {
        if (this.mToolbarTitle == null) {
            this.mToolbar = (Toolbar) findViewById(rz.f.toolbar);
            this.mToolbarTitle = (TextView) findViewById(rz.f.toolbar_title);
        }
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.getChildAt(0).setEnabled(z11);
        }
    }

    public void setNavigationIcon(int i11) {
        if (this.mToolbar == null) {
            this.mToolbar = getToolBar();
        }
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.setNavigationIcon(i11);
        }
    }

    public void setToolbarTitle(CharSequence charSequence) {
        if (this.mToolbar == null) {
            this.mToolbar = getToolBar();
        }
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.setTitle("");
        }
        if (this.mToolbarTitle == null) {
            this.mToolbarTitle = getToolbarTitle();
        }
        TextView textView = this.mToolbarTitle;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void switchToFragment(int i11, Fragment fragment, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments.size() != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(rz.b.push_in_from_right, rz.b.push_out_to_left, rz.b.push_in_from_left, rz.b.push_out_to_right);
            Fragment fragment2 = fragments.get(fragments.size() - 1);
            fragmentTransactionBeginTransaction.hide(fragment2).addToBackStack(fragment2.getTag());
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.add(i11, fragment, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    public void setNavigationIcon(Drawable drawable) {
        if (this.mToolbar == null) {
            this.mToolbar = getToolBar();
        }
        Toolbar toolbar = this.mToolbar;
        if (toolbar != null) {
            toolbar.setNavigationIcon(drawable);
        }
    }

    public void setToolbarTitle(int i11) {
        if (this.mToolbarTitle == null) {
            this.mToolbarTitle = getToolbarTitle();
        }
        TextView textView = this.mToolbarTitle;
        if (textView != null) {
            textView.setText(i11);
        }
    }

    @Override // com.tplink.libbaseui.base.core.r.a
    public void handleMessage(Message message) {
    }
}
