package com.hannesdorfmann.mosby.mvp.lce;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import com.hannesdorfmann.mosby.mvp.MvpActivity;
import p4.a;
import p4.c;
import r4.a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MvpLceActivity<CV extends View, M, V extends r4.a<M>, P extends p4.a<V>> extends MvpActivity<V, P> implements r4.a<M> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected View f9584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected CV f9585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected TextView f9586f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MvpLceActivity.this.fh();
        }
    }

    protected void fh() {
        S3(false);
    }

    @Override // com.hannesdorfmann.mosby.mvp.MvpActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    @CallSuper
    public void onContentChanged() {
        super.onContentChanged();
        this.f9584d = findViewById(c.loadingView);
        this.f9585e = (CV) findViewById(c.contentView);
        TextView textView = (TextView) findViewById(c.errorView);
        this.f9586f = textView;
        if (this.f9584d == null) {
            throw new NullPointerException("Loading view is null! Have you specified a loading view in your layout xml file? You have to give your loading View the id R.id.loadingView");
        }
        if (this.f9585e == null) {
            throw new NullPointerException("Content view is null! Have you specified a content view in your layout xml file? You have to give your content View the id R.id.contentView");
        }
        if (textView == null) {
            throw new NullPointerException("Error view is null! Have you specified a content view in your layout xml file? You have to give your error View the id R.id.contentView");
        }
        textView.setOnClickListener(new a());
    }
}
