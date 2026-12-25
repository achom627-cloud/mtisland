package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s5a {
    public static kt3 a;

    public static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            wv3.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            wv3.a("invalid end value");
        }
        if (i3 < 0) {
            wv3.a("invalid maxLines value");
        }
        if (i < 0) {
            wv3.a("invalid width value");
        }
        if (i4 < 0) {
            wv3.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        builderObtain.setUseLineSpacingFromFallbacks(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            builderObtain.setLineBreakConfig(ux6.a().setLineBreakStyle(i7).setLineBreakWordStyle(i8).build());
        }
        if (i10 >= 35) {
            builderObtain.setUseBoundsForWidth(false);
        }
        return builderObtain.build();
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(11.0f, 7.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        hi0.B(bj5Var, 11.0f, 11.0f, 2.0f, 6.0f);
        bj5Var.g(-2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 2.0f);
        bj5Var.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5Var.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5Var.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5Var.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 20.0f);
        bj5Var.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5Var.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5Var.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5Var.m(-3.59f, 8.0f, -8.0f, 8.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final boolean c(Context context) {
        context.getClass();
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        return powerManager != null && powerManager.isPowerSaveMode();
    }
}
