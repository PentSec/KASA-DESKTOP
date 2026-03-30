package com.tplink.libtpcontrols;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TPPulesTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f68505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f68506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.b f68507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f68508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TimeUnit f68509f;

    public TPPulesTextView(Context context) {
        super(context);
        this.f68504a = false;
        this.f68505b = "";
        this.f68506c = new ArrayList();
        this.f68508e = 500L;
        this.f68509f = TimeUnit.MILLISECONDS;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        io.reactivex.disposables.b bVar = this.f68507d;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f68507d.dispose();
    }

    public void setDefaultText(CharSequence charSequence) {
        this.f68505b = charSequence;
    }

    public void setTime(long j11, TimeUnit timeUnit) {
        this.f68508e = j11;
        this.f68509f = timeUnit;
    }

    public TPPulesTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68504a = false;
        this.f68505b = "";
        this.f68506c = new ArrayList();
        this.f68508e = 500L;
        this.f68509f = TimeUnit.MILLISECONDS;
    }

    public TPPulesTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68504a = false;
        this.f68505b = "";
        this.f68506c = new ArrayList();
        this.f68508e = 500L;
        this.f68509f = TimeUnit.MILLISECONDS;
    }
}
