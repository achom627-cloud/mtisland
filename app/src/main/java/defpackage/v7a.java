package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v7a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    public static final vd6 a(vd6 vd6Var, vd6 vd6Var2, int i) {
        ij7 ij7Var;
        os4 os4Var;
        os4 os4Var2;
        vd6Var.getClass();
        if (vd6Var.x && vd6Var.e == qd6.V && vd6Var2 != null) {
            int i2 = vd6Var2.h;
            int i3 = vd6Var2.i;
            int i4 = vd6Var2.f;
            int i5 = vd6Var2.g;
            yj0 yj0Var = yj0.V;
            if (i == 1) {
                ij7Var = new ij7(yj0Var, Integer.valueOf(i5), Integer.valueOf(vd6Var.d - (i4 + i2)));
            } else if (i == 3) {
                ij7Var = new ij7(yj0.W, Integer.valueOf(vd6Var.c - (i5 + i3)), Integer.valueOf(i4));
            }
            yj0 yj0Var2 = (yj0) ij7Var.U;
            int iIntValue = ((Number) ij7Var.V).intValue();
            int iIntValue2 = ((Number) ij7Var.W).intValue();
            vr4 vr4Var = yj0Var2 == yj0Var ? vr4.V : vr4.W;
            int iOrdinal = vd6Var2.n.ordinal();
            if (iOrdinal != 0) {
                os4Var = os4.V;
                os4 os4Var3 = os4.W;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    if (i == 1) {
                        os4Var2 = os4Var3;
                    }
                } else if (i != 1) {
                    os4Var2 = os4Var3;
                }
                return vd6.b(vd6Var, null, false, 0, 0, null, iIntValue, iIntValue2, i3, i2, 0.0f, 0.0f, false, 0, vr4Var, 0.0f, null, false, mt0.V, bx2.V, false, null, null, false, false, false, yj0Var2, os4Var2, 33152543);
            }
            os4Var = os4.U;
            os4Var2 = os4Var;
            return vd6.b(vd6Var, null, false, 0, 0, null, iIntValue, iIntValue2, i3, i2, 0.0f, 0.0f, false, 0, vr4Var, 0.0f, null, false, mt0.V, bx2.V, false, null, null, false, false, false, yj0Var2, os4Var2, 33152543);
        }
        return vd6Var;
    }

    public static Object b(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return f2.c(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (z3.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(12.0f, 4.0f, 12.0f, 2.21f);
        bj5VarK.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        bj5VarK.i(-2.8f, 2.79f);
        bj5VarK.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        bj5VarK.i(2.79f, 2.79f);
        bj5VarK.e(0.32f, 0.31f, 0.86f, 0.09f, 0.86f, -0.36f);
        bj5VarK.h(12.0f, 6.0f);
        bj5VarK.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        bj5VarK.e(0.0f, 0.79f, -0.15f, 1.56f, -0.44f, 2.25f);
        bj5VarK.e(-0.15f, 0.36f, -0.04f, 0.77f, 0.23f, 1.04f);
        bj5VarK.e(0.51f, 0.51f, 1.37f, 0.33f, 1.64f, -0.34f);
        bj5VarK.e(0.37f, -0.91f, 0.57f, -1.91f, 0.57f, -2.95f);
        bj5VarK.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 18.0f);
        bj5VarK.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarK.e(0.0f, -0.79f, 0.15f, -1.56f, 0.44f, -2.25f);
        bj5VarK.e(0.15f, -0.36f, 0.04f, -0.77f, -0.23f, -1.04f);
        bj5VarK.e(-0.51f, -0.51f, -1.37f, -0.33f, -1.64f, 0.34f);
        bj5VarK.d(4.2f, 9.96f, 4.0f, 10.96f, 4.0f, 12.0f);
        bj5VarK.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        bj5VarK.o(1.79f);
        bj5VarK.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        bj5VarK.i(2.79f, -2.79f);
        bj5VarK.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        bj5VarK.i(-2.79f, -2.79f);
        bj5VarK.e(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
        bj5VarK.h(12.0f, 18.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    public static final vd6 d(List list, vd6 vd6Var) {
        Object obj;
        list.getClass();
        vd6Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            vd6 vd6Var2 = (vd6) obj2;
            if (vd6Var2.e == qd6.U && vd6Var2.c == vd6Var.d && vd6Var2.d == vd6Var.c && vd6Var2.h > 0 && vd6Var2.i > 0) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                ?? r0 = ((vd6) next).b;
                do {
                    Object next2 = it.next();
                    ?? r2 = ((vd6) next2).b;
                    r0 = r0;
                    if (r0 < r2) {
                        next = next2;
                        r0 = r2 == true ? 1 : 0;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (vd6) obj;
    }
}
