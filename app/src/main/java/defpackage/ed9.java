package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed9 {
    public static kt3 a;

    public static final void a(lu4 lu4Var, final k21 k21Var, final an5 an5Var, final long j, ra3 ra3Var, int i) {
        int i2;
        k21Var.getClass();
        ra3Var.c0(-1012942173);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(an5Var) : ra3Var.h(an5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.e(j) ? 2048 : 1024;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            ln4.b(an5Var, lu4Var, null, null, "player_action", null, i29.c(-1675155601, new p93() { // from class: rm5
                @Override // defpackage.p93
                public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
                    Object sj2Var;
                    an5 an5Var2 = (an5) obj2;
                    ra3 ra3Var2 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((lk) obj).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= (iIntValue & 64) == 0 ? ra3Var2.f(an5Var2) : ra3Var2.h(an5Var2) ? 32 : 16;
                    }
                    int i4 = 0;
                    if (!ra3Var2.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                        ra3Var2.U();
                    } else if (an5Var2 == null) {
                        ra3Var2.a0(-1335442916);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-1335442915);
                        Drawable drawable = an5Var2.c;
                        m74 m74Var = uj2.a;
                        ra3Var2.a0(1756822313);
                        ra3Var2.a0(289266787);
                        boolean zF = ra3Var2.f(drawable);
                        Object objO = ra3Var2.O();
                        lo8 lo8Var = wk1.a;
                        if (zF || objO == lo8Var) {
                            if (drawable instanceof ColorDrawable) {
                                sj2Var = new mf1(hw4.b(((ColorDrawable) drawable).getColor()));
                            } else {
                                Drawable drawableMutate = drawable.mutate();
                                drawableMutate.getClass();
                                sj2Var = new sj2(drawableMutate);
                            }
                            objO = sj2Var;
                            ra3Var2.k0(objO);
                        }
                        zg5 zg5Var = (zg5) objO;
                        ra3Var2.p(false);
                        ra3Var2.p(false);
                        k21 k21Var2 = k21Var;
                        lu4 lu4VarI = nt6.i(qq3.a(k21Var2.m0, iu4.b, 0), 30.0f);
                        Object objO2 = ra3Var2.O();
                        if (objO2 == lo8Var) {
                            objO2 = hi0.e(ra3Var2);
                        }
                        nx4 nx4Var = (nx4) objO2;
                        boolean zH = ra3Var2.h(k21Var2);
                        dt7 dt7Var2 = dt7Var;
                        boolean zH2 = zH | ra3Var2.h(dt7Var2);
                        an5 an5Var3 = an5Var;
                        boolean zH3 = zH2 | ra3Var2.h(an5Var3);
                        Object objO3 = ra3Var2.O();
                        if (zH3 || objO3 == lo8Var) {
                            objO3 = new sm5(i4, k21Var2, dt7Var2, an5Var3);
                            ra3Var2.k0(objO3);
                        }
                        uq3.b(zg5Var, null, u58.a(lu4VarI, nx4Var, null, false, null, (x83) objO3, 28), j, ra3Var2, 56, 0);
                        ra3Var2.p(false);
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, ((i3 >> 6) & 14) | 1597448 | ((i3 << 3) & 112), 44);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fu4(lu4Var, k21Var, an5Var, j, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DoNotDisturbOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 13.0f);
        bj5VarI.f(8.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(8.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.d(17.0f, 12.55f, 16.55f, 13.0f, 16.0f, 13.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final lu4 c(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new kb5(z83Var));
    }
}
