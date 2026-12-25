package defpackage;

import android.content.Context;
import android.hardware.SensorManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sd6 {
    public final Context a;
    public final String b;
    public final qd6 c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final int l;
    public final float m;
    public final de6 n;

    public sd6(Context context) {
        context.getClass();
        this.a = context;
        this.b = "";
        qd6 qd6Var = qd6.U;
        this.c = qd6Var;
        this.h = 0.0f;
        this.j = 0.0f;
        this.m = 0.0f;
        de6 de6Var = de6.U;
        this.n = de6Var;
        i07 i07Var = xq7.a;
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        this.e = windowManager == null ? context.getResources().getDisplayMetrics().heightPixels : windowManager.getMaximumWindowMetrics().getBounds().width();
        WindowManager windowManager2 = (WindowManager) context.getSystemService(WindowManager.class);
        this.f = windowManager2 == null ? context.getResources().getDisplayMetrics().heightPixels : windowManager2.getMaximumWindowMetrics().getBounds().height();
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        WindowManager windowManager3 = (WindowManager) systemService;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager3.getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        windowManager3.getDefaultDisplay().getRealMetrics(displayMetrics);
        int iZ = displayMetrics.heightPixels - (xq7.z(context) + i);
        if (iZ <= 0) {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            iZ = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        }
        this.g = iZ;
        this.i = xq7.z(context);
        this.l = xq7.D(context);
        this.k = xq7.D(context);
        int iT = xq7.t(context);
        if (iT != 0 && (iT == 1 || (iT != 2 && iT == 3))) {
            qd6Var = qd6.V;
        }
        this.c = qd6Var;
        this.d = xq7.t(context);
        Object systemService2 = context.getSystemService("sensor");
        systemService2.getClass();
        boolean z = ((SensorManager) systemService2).getDefaultSensor(36) != null;
        boolean z2 = context.getResources().getConfiguration().smallestScreenWidthDp >= 600;
        if (z) {
            de6Var = de6.V;
        } else if (z2) {
            de6Var = de6.W;
        }
        this.n = de6Var;
        this.b = this.e + "|" + this.f + "|" + this.l + "|" + this.c;
        this.m = xq7.O(context, this.l);
        this.h = xq7.O(context, this.g);
        this.j = xq7.O(context, this.i);
    }

    public final boolean a(String str) {
        str.getClass();
        List listR = r27.R(str, new String[]{"|"});
        List listR2 = r27.R(this.b, new String[]{"|"});
        return oz3.d(df1.I(0, listR), df1.I(0, listR2)) && oz3.d(df1.I(1, listR), df1.I(1, listR2)) && oz3.d(df1.I(3, listR), df1.I(3, listR2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd6)) {
            return false;
        }
        sd6 sd6Var = (sd6) obj;
        return a(sd6Var.b) && this.d == sd6Var.d;
    }

    public final int hashCode() {
        List listR = r27.R(this.b, new String[]{"|"});
        return qz8.l(df1.I(0, listR), df1.I(1, listR), df1.I(3, listR), Integer.valueOf(this.d)).hashCode();
    }

    public final String toString() {
        return "ScreenParameters(context=" + this.a + ")";
    }
}
