package com.tplink.hellotp.util;

import android.text.ParcelableSpan;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.google.gson.JsonParseException;
import com.tplink.common.RuntimeTypeAdapterFactory;
import com.tplink.hellotp.ui.AppForegroundColorSpan;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplinkra.common.json.JsonUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class SpannableStringBuilderSerialization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f22959a = "SpannableStringBuilderSerialization";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static RuntimeTypeAdapterFactory<ParcelableSpan> f22960b;

    public static class SpannableDeserializer implements com.google.gson.g<SpannableStringBuilder> {
        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpannableStringBuilder deserialize(com.google.gson.h hVar, Type type, com.google.gson.f fVar) throws JsonParseException {
            com.google.gson.j jVarF = hVar.f();
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jVarF.s("SpannableStringBuilder:string").j());
                ParcelableSpan[] parcelableSpanArr = (ParcelableSpan[]) JsonUtils.c(jVarF.s("SpannableStringBuilder:spanObjects").j(), ParcelableSpan[].class);
                int[] iArr = (int[]) JsonUtils.c(jVarF.s("SpannableStringBuilder:spanStart").j(), int[].class);
                int[] iArr2 = (int[]) JsonUtils.c(jVarF.s("SpannableStringBuilder:spanEnd").j(), int[].class);
                int[] iArr3 = (int[]) JsonUtils.c(jVarF.s("SpannableStringBuilder:spanFlags").j(), int[].class);
                for (int i11 = 0; i11 < parcelableSpanArr.length; i11++) {
                    spannableStringBuilder.setSpan(parcelableSpanArr[i11], iArr[i11], iArr2[i11], iArr3[i11]);
                }
                return spannableStringBuilder;
            } catch (Exception e11) {
                r.b(SpannableStringBuilderSerialization.f22959a, r.d(e11));
                return null;
            }
        }
    }

    public static class SpannableSerializer implements com.google.gson.n<SpannableStringBuilder> {
        @Override // com.google.gson.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.gson.h serialize(SpannableStringBuilder spannableStringBuilder, Type type, com.google.gson.m mVar) {
            ParcelableSpan[] parcelableSpanArrC = SpannableStringBuilderSerialization.c(spannableStringBuilder, (ParcelableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ParcelableSpan.class));
            int[] iArr = new int[parcelableSpanArrC.length];
            int[] iArr2 = new int[parcelableSpanArrC.length];
            int[] iArr3 = new int[parcelableSpanArrC.length];
            for (int i11 = 0; i11 < parcelableSpanArrC.length; i11++) {
                iArr[i11] = spannableStringBuilder.getSpanStart(parcelableSpanArrC[i11]);
                iArr2[i11] = spannableStringBuilder.getSpanEnd(parcelableSpanArrC[i11]);
                iArr3[i11] = spannableStringBuilder.getSpanFlags(parcelableSpanArrC[i11]);
            }
            com.google.gson.j jVar = new com.google.gson.j();
            jVar.r("SpannableStringBuilder:string", spannableStringBuilder.toString());
            jVar.r("SpannableStringBuilder:spanObjects", JsonUtils.p(parcelableSpanArrC));
            jVar.r("SpannableStringBuilder:spanStart", JsonUtils.p(iArr));
            jVar.r("SpannableStringBuilder:spanEnd", JsonUtils.p(iArr2));
            jVar.r("SpannableStringBuilder:spanFlags", JsonUtils.p(iArr3));
            return jVar;
        }
    }

    class a implements Comparator<ParcelableSpan> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SpannableStringBuilder f22961a;

        a(SpannableStringBuilder spannableStringBuilder) {
            this.f22961a = spannableStringBuilder;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ParcelableSpan parcelableSpan, ParcelableSpan parcelableSpan2) {
            return this.f22961a.getSpanStart(parcelableSpan) - this.f22961a.getSpanStart(parcelableSpan2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ParcelableSpan[] c(SpannableStringBuilder spannableStringBuilder, ParcelableSpan[] parcelableSpanArr) {
        Arrays.sort(parcelableSpanArr, new a(spannableStringBuilder));
        return parcelableSpanArr;
    }

    public static RuntimeTypeAdapterFactory<ParcelableSpan> d() {
        if (f22960b == null) {
            f22960b = RuntimeTypeAdapterFactory.e(ParcelableSpan.class).f(CustomTypefaceSpan.class).f(StyleSpan.class).f(AppForegroundColorSpan.class);
        }
        return f22960b;
    }
}
