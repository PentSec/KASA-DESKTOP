package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.i f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<SupportRequestManagerFragment> f3114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private SupportRequestManagerFragment f3115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private com.bumptech.glide.i f3116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Fragment f3117f;

    private class a implements l0.i {
        a() {
        }

        @Override // l0.i
        @NonNull
        public Set<com.bumptech.glide.i> a() {
            Set<SupportRequestManagerFragment> setLc = SupportRequestManagerFragment.this.Lc();
            HashSet hashSet = new HashSet(setLc.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : setLc) {
                if (supportRequestManagerFragment.Tc() != null) {
                    hashSet.add(supportRequestManagerFragment.Tc());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new com.bumptech.glide.manager.a());
    }

    private void Jc(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f3114c.add(supportRequestManagerFragment);
    }

    @Nullable
    private Fragment Rc() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f3117f;
    }

    @Nullable
    private static FragmentManager Vc(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean Wc(@NonNull Fragment fragment) {
        Fragment fragmentRc = Rc();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentRc)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void Yc(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        jd();
        SupportRequestManagerFragment supportRequestManagerFragmentS = com.bumptech.glide.c.c(context).k().s(fragmentManager);
        this.f3115d = supportRequestManagerFragmentS;
        if (equals(supportRequestManagerFragmentS)) {
            return;
        }
        this.f3115d.Jc(this);
    }

    private void Zc(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f3114c.remove(supportRequestManagerFragment);
    }

    private void jd() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f3115d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.Zc(this);
            this.f3115d = null;
        }
    }

    @NonNull
    Set<SupportRequestManagerFragment> Lc() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f3115d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f3114c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f3115d.Lc()) {
            if (Wc(supportRequestManagerFragment2.Rc())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    com.bumptech.glide.manager.a Pc() {
        return this.f3112a;
    }

    @Nullable
    public com.bumptech.glide.i Tc() {
        return this.f3116e;
    }

    @NonNull
    public l0.i Uc() {
        return this.f3113b;
    }

    void cd(@Nullable Fragment fragment) {
        FragmentManager fragmentManagerVc;
        this.f3117f = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerVc = Vc(fragment)) == null) {
            return;
        }
        Yc(fragment.getContext(), fragmentManagerVc);
    }

    public void gd(@Nullable com.bumptech.glide.i iVar) {
        this.f3116e = iVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerVc = Vc(this);
        if (fragmentManagerVc == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                Yc(getContext(), fragmentManagerVc);
            } catch (IllegalStateException e11) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e11);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f3112a.c();
        jd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f3117f = null;
        jd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f3112a.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f3112a.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + Rc() + "}";
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public SupportRequestManagerFragment(@NonNull com.bumptech.glide.manager.a aVar) {
        this.f3113b = new a();
        this.f3114c = new HashSet();
        this.f3112a = aVar;
    }
}
