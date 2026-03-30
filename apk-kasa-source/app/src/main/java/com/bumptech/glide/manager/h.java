package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RequestManagerFragment.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class h extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.i f3123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<h> f3124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.bumptech.glide.i f3125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private h f3126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Fragment f3127f;

    /* JADX INFO: compiled from: RequestManagerFragment.java */
    private class a implements l0.i {
        a() {
        }

        @Override // l0.i
        @NonNull
        public Set<com.bumptech.glide.i> a() {
            Set<h> setB = h.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (h hVar : setB) {
                if (hVar.e() != null) {
                    hashSet.add(hVar.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + h.this + "}";
        }
    }

    public h() {
        this(new com.bumptech.glide.manager.a());
    }

    private void a(h hVar) {
        this.f3124c.add(hVar);
    }

    @Nullable
    @TargetApi(17)
    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f3127f;
    }

    @TargetApi(17)
    private boolean g(@NonNull Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(@NonNull Activity activity) {
        l();
        h hVarQ = com.bumptech.glide.c.c(activity).k().q(activity);
        this.f3126e = hVarQ;
        if (equals(hVarQ)) {
            return;
        }
        this.f3126e.a(this);
    }

    private void i(h hVar) {
        this.f3124c.remove(hVar);
    }

    private void l() {
        h hVar = this.f3126e;
        if (hVar != null) {
            hVar.i(this);
            this.f3126e = null;
        }
    }

    @NonNull
    @TargetApi(17)
    Set<h> b() {
        if (equals(this.f3126e)) {
            return Collections.unmodifiableSet(this.f3124c);
        }
        if (this.f3126e == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (h hVar : this.f3126e.b()) {
            if (g(hVar.getParentFragment())) {
                hashSet.add(hVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    com.bumptech.glide.manager.a c() {
        return this.f3122a;
    }

    @Nullable
    public com.bumptech.glide.i e() {
        return this.f3125d;
    }

    @NonNull
    public l0.i f() {
        return this.f3123b;
    }

    void j(@Nullable Fragment fragment) {
        this.f3127f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        h(fragment.getActivity());
    }

    public void k(@Nullable com.bumptech.glide.i iVar) {
        this.f3125d = iVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e11) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e11);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f3122a.c();
        l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f3122a.d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f3122a.e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    h(@NonNull com.bumptech.glide.manager.a aVar) {
        this.f3123b = new a();
        this.f3124c = new HashSet();
        this.f3122a = aVar;
    }
}
