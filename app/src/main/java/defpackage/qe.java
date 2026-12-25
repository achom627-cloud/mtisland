package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.TypedValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe implements nv8 {
    public final Context a;

    public qe(Context context) {
        this.a = context.getApplicationContext();
    }

    public Typeface a(m56 m56Var) {
        String strA;
        if (!(m56Var instanceof m56)) {
            return null;
        }
        int i = m56Var.a;
        ThreadLocal threadLocal = t56.a;
        Context context = this.a;
        Typeface typefaceA = context.isRestricted() ? null : t56.a(context, i, new TypedValue(), 0, null, false);
        typefaceA.getClass();
        List list = m56Var.d.a;
        ThreadLocal threadLocal2 = uj7.a;
        if (typefaceA == null) {
            return null;
        }
        if (list.isEmpty()) {
            return typefaceA;
        }
        ThreadLocal threadLocal3 = uj7.a;
        Paint paint = (Paint) threadLocal3.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal3.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typefaceA);
        gc2 gc2VarA = e2a.a(context);
        int i2 = context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        if (i2 == 0) {
            strA = je4.a(list, null, new p75(gc2VarA), 31);
        } else {
            if (list.size() > 0) {
                list.get(0).getClass();
                e83.s();
                return null;
            }
            strA = ((Object) (!list.isEmpty() ? "," : "")) + "'wght' " + xu9.b(i2 + 400.0f, 1.0f, 1000.0f);
        }
        paint.setFontVariationSettings(strA);
        return paint.getTypeface();
    }

    @Override // defpackage.nv8
    public /* synthetic */ Object zza() {
        return hf3.a(this.a);
    }
}
