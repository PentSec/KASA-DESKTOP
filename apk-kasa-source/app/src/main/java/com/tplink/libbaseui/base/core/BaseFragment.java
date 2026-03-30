package com.tplink.libbaseui.base.core;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libtapocameranetwork.model.NotificationEvent;

/* JADX INFO: loaded from: classes6.dex */
public class BaseFragment extends Fragment implements r.a, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected r f64105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f64106b = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseFragment.this.getFragmentManager() == null || !BaseFragment.this.f64106b) {
                return;
            }
            BaseFragment.this.getFragmentManager().popBackStack();
        }
    }

    public void Lc() {
        this.f64105a.post(new a());
    }

    public void Pc(Class<?> cls) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(new Intent(activity, cls));
        }
    }

    public boolean Rc(String str, NotificationEvent notificationEvent) {
        return false;
    }

    public boolean Tc(Intent intent) {
        return false;
    }

    public boolean onBackPressed() {
        return o.a.a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64105a = new r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f64105a.f64169b = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            Lc();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f64106b = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f64106b = false;
    }

    @Override // com.tplink.libbaseui.base.core.r.a
    public void handleMessage(Message message) {
    }
}
