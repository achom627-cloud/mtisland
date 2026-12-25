package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l58 {
    public static final /* synthetic */ int a = 0;

    public static final void a(n6 n6Var, ra3 ra3Var, int i) {
        boolean z;
        n6 n6Var2 = n6Var;
        ra3Var.c0(-331955100);
        int i2 = 2;
        int i3 = (ra3Var.h(n6Var2) ? 4 : 2) | i;
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(n6Var2.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(n6Var2.o, ra3Var);
            Object objC = a5a.c(n6Var2.p, ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean z2 = ((n31) oy4VarC2.getValue()).e;
            Object obj = wk1.a;
            if (z2) {
                ra3Var.a0(-1181258898);
                int i6 = (i3 & 14) ^ 6;
                boolean z3 = (i6 > 4 && ra3Var.h(n6Var2)) || (i3 & 6) == 4;
                Object objO = ra3Var.O();
                if (z3 || objO == obj) {
                    objO = new q11(n6Var2, i4);
                    ra3Var.k0(objO);
                }
                x83 x83Var = (x83) objO;
                boolean z4 = (i6 > 4 && ra3Var.h(n6Var2)) || (i3 & 6) == 4;
                Object objO2 = ra3Var.O();
                if (z4 || objO2 == obj) {
                    objO2 = new q11(n6Var2, i5);
                    ra3Var.k0(objO2);
                }
                n04 n04VarC = lb9.c(x83Var, (x83) objO2);
                boolean z5 = (i6 > 4 && ra3Var.h(n6Var2)) || (i3 & 6) == 4;
                Object objO3 = ra3Var.O();
                if (z5 || objO3 == obj) {
                    objO3 = new q11(n6Var2, i2);
                    ra3Var.k0(objO3);
                }
                z = false;
                s6a.b(n04VarC, (x83) objO3, ra3Var, 0);
                ra3Var.p(false);
            } else {
                z = false;
                ra3Var.a0(2035904702);
                ra3Var.p(false);
            }
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(-705676290, new e8(10, (Object) oy4VarC2, (Object) n6Var2, objC), ra3Var);
            boolean zF = ra3Var.f(oy4VarC) | ra3Var.f(objC) | ra3Var.h(pg1Var);
            if ((((i3 & 14) ^ 6) > 4 && ra3Var.h(n6Var2)) || (i3 & 6) == 4) {
                z = true;
            }
            boolean z6 = zF | z;
            Object objO4 = ra3Var.O();
            if (z6 || objO4 == obj) {
                Object n7Var = new n7(oy4VarC, objC, pg1Var, (u10) n6Var2, 5);
                ra3Var.k0(n7Var);
                objO4 = n7Var;
            }
            gf5.c(xz2Var, um8.c, ij1VarC, (z83) objO4, false, null, null, null, ra3Var, 3462, 480);
        } else {
            n6Var2 = n6Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k6(n6Var2, i, 5);
        }
    }

    public static final void b(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        x83Var.getClass();
        k21Var.getClass();
        ra3Var.c0(1859967748);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16) | (ra3Var.h(k21Var) ? 256 : 128);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new c60(27);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA = pk6.a(iu4.b, (z83) objO);
            int i4 = st6.a;
            int i5 = i2 << 9;
            e49.a(lu4VarA, 124.0f, z, x83Var, i29.c(1730908381, new z91(z, k21Var, i3), ra3Var), ra3Var, (i5 & 7168) | 196656 | (i5 & 57344));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(z, x83Var, k21Var, i, 2);
        }
    }

    public static ColorStateList c(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListC = a3a.c(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListC;
    }
}
