package com.hannesdorfmann.mosby.mvp.lce;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.hannesdorfmann.mosby.mvp.MvpFragment;
import p4.a;
import p4.c;
import r4.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MvpLceFragment<CV extends View, M, V extends r4.a<M>, P extends p4.a<V>> extends MvpFragment<V, P> implements r4.a<M> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected View f9588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected CV f9589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextView f9590e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MvpLceFragment.this.Lc();
        }
    }

    protected void Lc() {
        S3(false);
    }

    @Override // com.hannesdorfmann.mosby.mvp.MvpFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f9588c = null;
        this.f9589d = null;
        this.f9590e = null;
    }

    @Override // com.hannesdorfmann.mosby.mvp.MvpFragment, androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f9588c = view.findViewById(c.loadingView);
        this.f9589d = (CV) view.findViewById(c.contentView);
        TextView textView = (TextView) view.findViewById(c.errorView);
        this.f9590e = textView;
        if (this.f9588c == null) {
            throw new NullPointerException("Loading view is null! Have you specified a loading view in your layout xml file? You have to give your loading View the id R.id.loadingView");
        }
        if (this.f9589d == null) {
            throw new NullPointerException("Content view is null! Have you specified a content view in your layout xml file? You have to give your content View the id R.id.contentView");
        }
        if (textView == null) {
            throw new NullPointerException("Error view is null! Have you specified a content view in your layout xml file? You have to give your error View the id R.id.errorView");
        }
        textView.setOnClickListener(new a());
    }
}
