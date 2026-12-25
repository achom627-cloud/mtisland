package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o59 {
    public static final ij1 a = new ij1(-2005522288, false, new yj1(14));

    public static final void a(x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        x83 x83Var3;
        ra3 ra3Var2;
        ra3Var.c0(14122564);
        int i2 = (ra3Var.h(x83Var2) ? 32 : 16) | i;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            x83Var3 = x83Var;
            ra3Var2 = ra3Var;
            gb9.a(x83Var3, 0.0f, false, i29.c(1947975321, new xb2(x83Var, x83Var2, 4), ra3Var), ra3Var2, 3078, 6);
        } else {
            x83Var3 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xb2(x83Var3, x83Var2, i, 5);
        }
    }

    public static final void b(lu4 lu4Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1627887791);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            zg5 zg5VarB = r89.b(R.drawable.img_samsung_notification_access, ra3Var, 0);
            lu4 lu4VarC = nt6.c(nt6.o(lu4Var, 0.0f, 360.0f, 1), 1.0f);
            sq1 sq1Var = sq1.Y;
            e5a.b(zg5VarB, null, s27.d(ln8.e(lu4VarC, sq1Var.U), 1.0f, ((hn4) ra3Var.j(jn4.a)).a.B, sq1Var.U), null, yo1.c, 0.0f, null, ra3Var, 24632, 104);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new w65(i, i3, lu4Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o59.c(int, int, int, boolean):int");
    }

    public static final rl6 d(rl6 rl6Var, sv4 sv4Var) {
        rl6Var.getClass();
        sv4Var.getClass();
        if (!oz3.d(rl6Var.c(), ul6.b)) {
            return rl6Var.f() ? d(rl6Var.j(0), sv4Var) : rl6Var;
        }
        l59.c(rl6Var);
        return rl6Var;
    }

    public static final l08 e(i14 i14Var, rl6 rl6Var) {
        rl6Var.getClass();
        c2a c2aVarC = rl6Var.c();
        if (c2aVarC instanceof vq5) {
            return l08.POLY_OBJ;
        }
        boolean zD = oz3.d(c2aVarC, c37.c);
        l08 l08Var = l08.LIST;
        if (zD) {
            return l08Var;
        }
        if (!oz3.d(c2aVarC, c37.d)) {
            return l08.OBJ;
        }
        rl6 rl6VarD = d(rl6Var.j(0), i14Var.b);
        c2a c2aVarC2 = rl6VarD.c();
        if ((c2aVarC2 instanceof hu5) || oz3.d(c2aVarC2, vl6.b)) {
            return l08.MAP;
        }
        if (i14Var.a.d) {
            return l08Var;
        }
        String str = "Value of type '" + rl6VarD.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + rl6VarD.c() + '\'';
        rl6VarD.b();
        throw new x14(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
