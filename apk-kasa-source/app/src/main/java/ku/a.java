package ku;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;
import io.reactivex.disposables.b;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KotlinExpland.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007\u001a\u001f\u0010\u0006\u001a\u00020\u0003*\u00020\u00052\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0012\u0010\u000b\u001a\u00020\b*\u00020\b2\u0006\u0010\n\u001a\u00020\t\u001a\u0012\u0010\u000e\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u0001¨\u0006\u000f"}, d2 = {"Landroid/widget/ImageView;", "", "resId", "Lpf0/j;", "b", "Landroid/view/View;", "d", "(Landroid/view/View;Ljava/lang/Integer;)V", "Lio/reactivex/disposables/b;", "Lio/reactivex/disposables/a;", "compositeDisposable", "a", "", "scale", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final b a(b bVar, io.reactivex.disposables.a compositeDisposable) {
        j.h(bVar, "<this>");
        j.h(compositeDisposable, "compositeDisposable");
        compositeDisposable.c(bVar);
        return bVar;
    }

    @BindingAdapter({"imgResId"})
    public static final void b(ImageView imageView, @DrawableRes int i11) {
        j.h(imageView, "<this>");
        imageView.setImageResource(i11);
    }

    public static final double c(double d11, int i11) {
        return new BigDecimal(d11).setScale(i11, 4).doubleValue();
    }

    @BindingAdapter({"bgRes"})
    public static final void d(View view, @DrawableRes Integer num) {
        pf0.j jVar;
        j.h(view, "<this>");
        if (num != null) {
            view.setBackgroundResource(num.intValue());
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.transparent));
        }
    }
}
