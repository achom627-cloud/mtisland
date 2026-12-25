package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x99 {
    public static final cn2 a = new cn2(18);
    public static kt3 b;

    public static final void a(ty4 ty4Var, ku4 ku4Var) {
        ty4 ty4VarZ = h(ku4Var).z();
        int i = ty4VarZ.W - 1;
        Object[] objArr = ty4VarZ.U;
        if (i < objArr.length) {
            while (i >= 0) {
                ty4Var.c((ku4) ((u64) objArr[i]).z0.g);
                i--;
            }
        }
    }

    public static final ku4 b(ty4 ty4Var) {
        int i;
        if (ty4Var == null || (i = ty4Var.W) == 0) {
            return null;
        }
        return (ku4) ty4Var.n(i - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final m64 c(ku4 ku4Var) {
        if ((ku4Var.W & 2) != 0) {
            if (ku4Var instanceof m64) {
                return (m64) ku4Var;
            }
            if (ku4Var instanceof qb2) {
                ku4 ku4Var2 = ((qb2) ku4Var).j0;
                while (ku4Var2 != 0) {
                    if (ku4Var2 instanceof m64) {
                        return (m64) ku4Var2;
                    }
                    ku4Var2 = (!(ku4Var2 instanceof qb2) || (ku4Var2.W & 2) == 0) ? ku4Var2.Z : ((qb2) ku4Var2).j0;
                }
            }
        }
        return null;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.People", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(9.0f, 13.75f);
        bj5VarI.e(-2.34f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        uq1.B(bj5VarI, 2.0f, 19.0f, 14.0f, -1.75f);
        bj5VarI.e(0.0f, -2.33f, -4.66f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        bj5VarI.j(4.34f, 17.0f);
        bj5VarI.e(0.84f, -0.58f, 2.87f, -1.25f, 4.66f, -1.25f);
        bj5VarI.m(3.82f, 0.67f, 4.66f, 1.25f);
        hi0.z(bj5VarI, 4.34f, 17.0f, 9.0f, 12.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.l(10.93f, 5.0f, 9.0f, 5.0f);
        bj5VarI.l(5.5f, 6.57f, 5.5f, 8.5f);
        bj5VarI.l(7.07f, 12.0f, 9.0f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(9.0f, 7.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.l(9.83f, 10.0f, 9.0f, 10.0f);
        bj5VarI.m(-1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(8.17f, 7.0f, 9.0f, 7.0f);
        bj5VarI.c();
        bj5VarI.j(16.04f, 13.81f);
        bj5VarI.e(1.16f, 0.84f, 1.96f, 1.96f, 1.96f, 3.44f);
        uq1.B(bj5VarI, 18.0f, 19.0f, 4.0f, -1.75f);
        bj5VarI.e(0.0f, -2.02f, -3.5f, -3.17f, -5.96f, -3.44f);
        bj5VarI.c();
        bj5VarI.j(15.0f, 12.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.l(16.93f, 5.0f, 15.0f, 5.0f);
        bj5VarI.e(-0.54f, 0.0f, -1.04f, 0.13f, -1.5f, 0.35f);
        bj5VarI.e(0.63f, 0.89f, 1.0f, 1.98f, 1.0f, 3.15f);
        bj5VarI.m(-0.37f, 2.26f, -1.0f, 3.15f);
        bj5VarI.e(0.46f, 0.22f, 0.96f, 0.35f, 1.5f, 0.35f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void e(ob2 ob2Var) {
        qb autofillManager;
        u64 u64VarH = h(ob2Var);
        if (u64VarH.n0 || (autofillManager = ((uc) x64.a(u64VarH)).m19getAutofillManager()) == null) {
            return;
        }
        Rect rect = autofillManager.Z;
        z16 z16Var = autofillManager.X;
        u64 u64Var = (u64) z16Var.a.b(u64VarH.V);
        if (u64Var == null || u64Var.a0 == -4) {
            return;
        }
        cf cfVar = z16Var.c;
        int iE = z16Var.e(u64Var);
        long[] jArr = (long[]) cfVar.W;
        long j = jArr[iE];
        long j2 = jArr[iE + 1];
        rect.set((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
        autofillManager.U.O().requestAutofill(autofillManager.W, u64VarH.V, rect);
    }

    public static final z35 f(ob2 ob2Var, int i) {
        z35 z35Var = ((ku4) ob2Var).U.b0;
        z35Var.getClass();
        if (z35Var.f1() != ob2Var || !a45.g(i)) {
            return z35Var;
        }
        z35 z35Var2 = z35Var.p0;
        z35Var2.getClass();
        return z35Var2;
    }

    public static final z35 g(ob2 ob2Var) {
        if (!((ku4) ob2Var).U.h0) {
            vv3.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        z35 z35VarF = f(ob2Var, 2);
        if (!z35VarF.f1().h0) {
            vv3.b("LayoutCoordinates is not attached.");
        }
        return z35VarF;
    }

    public static final u64 h(ob2 ob2Var) {
        z35 z35Var = ((ku4) ob2Var).U.b0;
        if (z35Var != null) {
            return z35Var.o0;
        }
        throw uq1.f("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final of5 i(ob2 ob2Var) {
        of5 of5Var = h(ob2Var).h0;
        if (of5Var != null) {
            return of5Var;
        }
        throw uq1.f("This node does not have an owner.");
    }

    public static int j(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }
}
