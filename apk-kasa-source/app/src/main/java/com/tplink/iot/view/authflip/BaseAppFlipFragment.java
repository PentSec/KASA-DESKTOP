package com.tplink.iot.view.authflip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseAppFlipFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected View f49359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h2 f49360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AppFlipAuthViewModel f49361c;

    protected void Jc() {
        View viewPeekDecorView;
        InputMethodManager inputMethodManager;
        FragmentActivity activity = getActivity();
        if (activity == null || (viewPeekDecorView = activity.getWindow().peekDecorView()) == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
    }

    @LayoutRes
    public abstract int getLayoutId();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f49360b = (h2) getActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f49359a = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        this.f49361c = (AppFlipAuthViewModel) ViewModelProviders.of(activity).get(AppFlipAuthViewModel.class);
        return this.f49359a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Jc();
    }
}
