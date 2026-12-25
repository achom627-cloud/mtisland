package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tx7 {
    public final Context a;
    public final AppWidgetManager b;
    public final g77 c = new g77(new gc7(9, this));
    public final tz6 d;
    public final tz6 e;

    public tx7(Context context, h72 h72Var, AppWidgetManager appWidgetManager) {
        this.a = context;
        this.b = appWidgetManager;
        tz6 tz6VarA = ws9.a(kr2.U);
        this.d = tz6VarA;
        this.e = tz6VarA;
    }

    public final PackageManager a() {
        return (PackageManager) this.c.getValue();
    }

    public final ex7 b(int i) {
        Object g66Var;
        Object g66Var2;
        Object g66Var3;
        Object g66Var4;
        Drawable drawableLoadIcon;
        AppWidgetProviderInfo appWidgetInfo = this.b.getAppWidgetInfo(i);
        if (appWidgetInfo == null) {
            return null;
        }
        String packageName = appWidgetInfo.provider.getPackageName();
        packageName.getClass();
        try {
            g66Var = a().getApplicationIcon(packageName);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        Drawable drawable = (Drawable) g66Var;
        try {
            g66Var2 = a().getApplicationLabel(a().getApplicationInfo(packageName, 0)).toString();
        } catch (Throwable th2) {
            g66Var2 = new g66(th2);
        }
        if (g66Var2 instanceof g66) {
            g66Var2 = packageName;
        }
        String str = (String) g66Var2;
        Context context = this.a;
        ch5 ch5VarE = ki9.e(appWidgetInfo, context);
        int iIntValue = ((Number) ch5VarE.U).intValue();
        int iIntValue2 = ((Number) ch5VarE.V).intValue();
        ch5 ch5VarG = ki9.g(appWidgetInfo, context);
        int iIntValue3 = ((Number) ch5VarG.U).intValue();
        int iIntValue4 = ((Number) ch5VarG.V).intValue();
        ch5 ch5VarF = ki9.f(appWidgetInfo, context);
        int iIntValue5 = ((Number) ch5VarF.U).intValue();
        int iIntValue6 = ((Number) ch5VarF.V).intValue();
        try {
            if (appWidgetInfo.previewImage != 0) {
                drawableLoadIcon = appWidgetInfo.loadPreviewImage(context, 0);
                if (drawableLoadIcon == null) {
                    drawableLoadIcon = a().getDrawable(packageName, appWidgetInfo.previewImage, null);
                }
            } else {
                drawableLoadIcon = appWidgetInfo.loadIcon(context, context.getResources().getDisplayMetrics().densityDpi);
            }
            if (drawableLoadIcon == null) {
                drawableLoadIcon = a().getApplicationIcon(packageName);
                drawableLoadIcon.getClass();
            }
            Drawable drawableMutate = drawableLoadIcon.mutate();
            int intrinsicWidth = drawableMutate.getIntrinsicWidth();
            Integer numValueOf = Integer.valueOf(intrinsicWidth);
            if (intrinsicWidth <= 0) {
                numValueOf = null;
            }
            int iIntValue7 = numValueOf != null ? numValueOf.intValue() : 400;
            int intrinsicHeight = drawableMutate.getIntrinsicHeight();
            Integer numValueOf2 = Integer.valueOf(intrinsicHeight);
            if (intrinsicHeight <= 0) {
                numValueOf2 = null;
            }
            drawableMutate.setBounds(0, 0, iIntValue7, numValueOf2 != null ? numValueOf2.intValue() : 240);
            g66Var3 = drawableMutate;
        } catch (Throwable th3) {
            g66Var3 = new g66(th3);
        }
        boolean z = g66Var3 instanceof g66;
        Object obj = g66Var3;
        if (z) {
            obj = null;
        }
        Drawable drawable2 = (Drawable) obj;
        try {
            g66Var4 = appWidgetInfo.loadLabel(a()).toString();
        } catch (Throwable th4) {
            g66Var4 = new g66(th4);
        }
        String str2 = (String) (g66Var4 instanceof g66 ? null : g66Var4);
        boolean z2 = (appWidgetInfo.resizeMode & 1) != 0;
        boolean zB = ki9.b(appWidgetInfo);
        boolean z3 = appWidgetInfo.configure != null;
        ComponentName componentName = appWidgetInfo.provider;
        componentName.getClass();
        return new ex7(str, str2, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, z2, zB, drawable, drawable2, z3, componentName, appWidgetInfo.configure);
    }
}
