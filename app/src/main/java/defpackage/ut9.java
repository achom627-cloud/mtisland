package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ut9 {
    public static final int[] a = {R.attr.colorPrimary};
    public static final int[] b = {R.attr.colorPrimaryVariant};
    public static kt3 c;
    public static kt3 d;

    public static void a(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.q, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context, b, "Theme.MaterialComponents");
            }
        }
        c(context, a, "Theme.AppCompat");
    }

    public static void b(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.q, i, i2);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i3], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i3++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        ev2.o("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void c(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                ev2.o(kq5.o("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Event", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(16.0f, 13.0f, -3.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(3.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(3.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-3.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        kq5.u(bj5VarV, 16.0f, 3.0f, 1.0f);
        bj5VarV.h(8.0f, 4.0f);
        bj5VarV.h(8.0f, 3.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(1.0f);
        bj5VarV.h(5.0f, 4.0f);
        bj5VarV.e(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarV.h(3.0f, 20.0f);
        bj5VarV.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(14.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.h(21.0f, 6.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.g(-1.0f);
        bj5VarV.h(18.0f, 3.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        hi0.y(bj5VarV, 18.0f, 20.0f, 6.0f, 20.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        uq1.B(bj5VarV, 5.0f, 9.0f, 14.0f, 10.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(14.0f, 6.0f, 4.0f, 6.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        hi0.y(bj5VarK, 14.0f, 10.0f, 4.0f, 10.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        hi0.t(bj5VarK, 4.0f, 16.0f, 6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.h(4.0f, 14.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 6.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(6.18f);
        bj5VarK.e(-0.31f, -0.11f, -0.65f, -0.18f, -1.0f, -0.18f);
        bj5VarK.e(-1.84f, 0.0f, -3.28f, 1.64f, -2.95f, 3.54f);
        bj5VarK.e(0.21f, 1.21f, 1.2f, 2.2f, 2.41f, 2.41f);
        bj5VarK.e(1.9f, 0.33f, 3.54f, -1.11f, 3.54f, -2.95f);
        bj5VarK.h(19.0f, 8.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
