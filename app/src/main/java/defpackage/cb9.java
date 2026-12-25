package defpackage;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cb9 {
    public static final int[] a = {R.attr.theme, com.pryshedko.mtisland.R.attr.theme};
    public static final int[] b = {com.pryshedko.mtisland.R.attr.materialThemeOverlay};
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;
    public static Boolean f;
    public static kt3 g;

    public static final kt3 a() {
        kt3 kt3Var = g;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PersonPin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 2.0f, 5.0f, 2.0f);
        bj5VarK.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(4.0f);
        bj5VarK.i(3.0f, 3.0f);
        bj5VarK.i(3.0f, -3.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 4.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.t(bj5VarK, 19.0f, 18.0f, -4.83f);
        bj5VarK.i(-0.59f, 0.59f);
        bj5VarK.h(12.0f, 20.17f);
        bj5VarK.i(-1.59f, -1.59f);
        bj5VarK.i(-0.58f, -0.58f);
        bj5VarK.h(5.0f, 18.0f);
        uq1.A(bj5VarK, 5.0f, 4.0f, 14.0f, 14.0f);
        bj5VarK.j(12.0f, 11.0f);
        bj5VarK.e(1.65f, 0.0f, 3.0f, -1.35f, 3.0f, -3.0f);
        bj5VarK.m(-1.35f, -3.0f, -3.0f, -3.0f);
        bj5VarK.m(-3.0f, 1.35f, -3.0f, 3.0f);
        bj5VarK.m(1.35f, 3.0f, 3.0f, 3.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 7.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.c();
        bj5VarK.j(18.0f, 15.58f);
        bj5VarK.e(0.0f, -2.5f, -3.97f, -3.58f, -6.0f, -3.58f);
        bj5VarK.m(-6.0f, 1.08f, -6.0f, 3.58f);
        uq1.A(bj5VarK, 6.0f, 17.0f, 12.0f, -1.42f);
        bj5VarK.j(8.48f, 15.0f);
        bj5VarK.e(0.74f, -0.51f, 2.23f, -1.0f, 3.52f, -1.0f);
        bj5VarK.m(2.78f, 0.49f, 3.52f, 1.0f);
        bj5VarK.h(8.48f, 15.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        g = kt3VarB;
        return kt3VarB;
    }

    public static boolean b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (c == null) {
            c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        c.booleanValue();
        if (d == null) {
            d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return d.booleanValue();
    }

    public static Context c(Context context, AttributeSet attributeSet, int i, int i2, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b, i, i2);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i3 = iArr2[0];
        boolean z = (context instanceof pp1) && ((pp1) context).a == i3;
        if (i3 == 0 || z) {
            return context;
        }
        pp1 pp1Var = new pp1(context, i3);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr3[i4] = typedArrayObtainStyledAttributes2.getResourceId(i4, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr3[i5];
            if (i6 != 0) {
                pp1Var.getTheme().applyStyle(i6, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, a);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            pp1Var.getTheme().applyStyle(resourceId, true);
        }
        return pp1Var;
    }
}
