package skin.support.app;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.LayoutInflaterCompat;
import fl0.d;
import fl0.e;
import il0.b;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SkinCompatActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SkinCompatDelegate f89273a;

    @NonNull
    public SkinCompatDelegate eh() {
        if (this.f89273a == null) {
            this.f89273a = SkinCompatDelegate.a(this);
        }
        return this.f89273a;
    }

    protected boolean fh() {
        return true;
    }

    protected void gh() {
        if (fh()) {
            int iD = e.d(this);
            int iA = e.a(this);
            if (b.a(iD) != 0) {
                getWindow().setStatusBarColor(d.a(this, iD));
            } else if (b.a(iA) != 0) {
                getWindow().setStatusBarColor(d.a(this, iA));
            }
        }
    }

    protected void hh() {
        Drawable drawableD;
        int i11 = e.i(this);
        if (b.a(i11) == 0 || (drawableD = d.d(this, i11)) == null) {
            return;
        }
        getWindow().setBackgroundDrawable(drawableD);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        LayoutInflaterCompat.setFactory(getLayoutInflater(), eh());
        super.onCreate(bundle);
        gh();
        hh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        dl0.e.a();
        throw null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        dl0.e.a();
        throw null;
    }
}
