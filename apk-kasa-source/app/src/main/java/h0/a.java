package h0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: compiled from: DrawableDecoderCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f76811a = true;

    public static Drawable a(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        return c(context, context, i11, theme);
    }

    public static Drawable b(Context context, Context context2, @DrawableRes int i11) {
        return c(context, context2, i11, null);
    }

    private static Drawable c(Context context, Context context2, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        try {
            if (f76811a) {
                return e(context2, i11, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e11) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e11;
            }
            return ContextCompat.getDrawable(context2, i11);
        } catch (NoClassDefFoundError unused2) {
            f76811a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i11, theme);
    }

    private static Drawable d(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i11, theme);
    }

    private static Drawable e(Context context, @DrawableRes int i11, @Nullable Resources.Theme theme) {
        if (theme != null) {
            context = new ContextThemeWrapper(context, theme);
        }
        return AppCompatResources.getDrawable(context, i11);
    }
}
