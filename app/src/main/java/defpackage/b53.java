package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b53 extends ku4 implements kl1, l95, nu4, ob2 {
    public final boolean i0;
    public final n93 j0;
    public boolean k0;
    public boolean l0;
    public final int m0;
    public ja6 n0;

    public b53(int i, n93 n93Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        n93Var = (i2 & 4) != 0 ? null : n93Var;
        this.i0 = z;
        this.j0 = n93Var;
        this.m0 = i;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.l95
    public final void Q() {
        d1();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    @Override // defpackage.ku4
    public final void Q0() {
        n43 n43Var;
        int iOrdinal = c1().ordinal();
        if (iOrdinal == 0) {
            n43Var = (n43) ((uc) x99.i(this)).getFocusOwner();
            n43Var.b(8, true, false);
            if (this.i0) {
                n43Var.a.C();
            }
            n43Var.d.a();
        } else if (iOrdinal == 1) {
            l43 focusOwner = ((uc) x99.i(this)).getFocusOwner();
            b53 b53VarA = l0a.a(this);
            if (b53VarA != null && b53VarA.i0) {
                n43 n43Var2 = (n43) focusOwner;
                n43Var2.a.C();
                n43Var2.d.a();
            }
        } else if (iOrdinal == 2) {
            n43Var = (n43) ((uc) x99.i(this)).getFocusOwner();
            n43Var.b(8, true, false);
            if (this.i0) {
                n43Var.a.C();
            }
            n43Var.d.a();
        } else if (iOrdinal != 3) {
            ev2.m();
            return;
        }
        ja6 ja6Var = this.n0;
        if (ja6Var != null) {
            ((uu4) ja6Var).X();
        }
        this.n0 = null;
    }

    @Override // defpackage.ku4
    public final void R0() {
        if (c1().b()) {
            ((n43) ((uc) x99.i(this)).getFocusOwner()).b(8, true, true);
        }
    }

    public final boolean X0(int i) {
        int iOrdinal = k0a.f(this, i).ordinal();
        if (iOrdinal == 0) {
            return k0a.g(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        ev2.m();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ku4] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [ty4] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void Y0(x43 x43Var, x43 x43Var2) {
        gb gbVar;
        n93 n93Var;
        n43 n43Var = (n43) ((uc) x99.i(this)).getFocusOwner();
        b53 b53VarF = n43Var.f();
        if (!x43Var.equals(x43Var2) && (n93Var = this.j0) != null) {
            n93Var.k(x43Var, x43Var2);
        }
        ku4 ku4Var = this.U;
        if (!ku4Var.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var2 = this.U;
        u64 u64VarH = x99.h(this);
        while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 5120) != 0) {
                while (ku4Var2 != null) {
                    int i = ku4Var2.W;
                    if ((i & 5120) != 0) {
                        if (ku4Var2 != ku4Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? B = ku4Var2;
                            ?? ty4Var = 0;
                            while (B != 0) {
                                if (B instanceof x33) {
                                    x33 x33Var = (x33) B;
                                    if (b53VarF == n43Var.f()) {
                                        x33Var.c0(x43Var2);
                                    }
                                } else if ((B.W & 4096) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var3 = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var3 != null) {
                                        if ((ku4Var3.W & 4096) != 0) {
                                            i2++;
                                            ty4Var = ty4Var;
                                            if (i2 == 1) {
                                                B = ku4Var3;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var3);
                                            }
                                        }
                                        ku4Var3 = ku4Var3.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                    }
                    ku4Var2 = ku4Var2.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var2 = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [ku4] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ty4] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final p43 Z0() {
        boolean z;
        gb gbVar;
        p43 p43Var = new p43();
        p43Var.a = true;
        r43 r43Var = r43.b;
        p43Var.b = r43Var;
        p43Var.c = r43Var;
        p43Var.d = r43Var;
        p43Var.e = r43Var;
        p43Var.f = r43Var;
        p43Var.g = r43Var;
        p43Var.h = r43Var;
        p43Var.i = r43Var;
        int i = 24;
        p43Var.j = new sd2(i);
        p43Var.k = new sd2(i);
        p43Var.l = lo8.Y;
        int i2 = this.m0;
        if (i2 == 1) {
            z = true;
        } else if (i2 == 0) {
            z = !(((hw3) ((jw3) ((iw3) d39.b(this, ol1.m))).a.getValue()).a == 1);
        } else {
            if (i2 != 2) {
                ev2.r("Unknown Focusability");
                return null;
            }
            z = false;
        }
        p43Var.a = z;
        ku4 ku4Var = this.U;
        if (!ku4Var.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var2 = this.U;
        u64 u64VarH = x99.h(this);
        loop0: while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 3072) != 0) {
                while (ku4Var2 != null) {
                    int i3 = ku4Var2.W;
                    if ((i3 & 3072) != 0) {
                        if (ku4Var2 != ku4Var && (i3 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i3 & 2048) != 0) {
                            ?? ty4Var = 0;
                            ?? B = ku4Var2;
                            while (B != 0) {
                                if (B instanceof q43) {
                                    ((q43) B).Z(p43Var);
                                } else if ((B.W & 2048) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var3 = ((qb2) B).j0;
                                    int i4 = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var3 != null) {
                                        if ((ku4Var3.W & 2048) != 0) {
                                            i4++;
                                            ty4Var = ty4Var;
                                            if (i4 == 1) {
                                                B = ku4Var3;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var3);
                                            }
                                        }
                                        ku4Var3 = ku4Var3.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                    }
                    ku4Var2 = ku4Var2.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var2 = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
        return p43Var;
    }

    public final x16 a1(c64 c64Var) {
        x16 x16Var = Z0().l;
        if (x16Var != lo8.Y) {
            return c64Var == null ? x16Var : x16Var.j(c64Var.L(x99.g(this), 0L));
        }
        return c64Var != null ? c64Var.Q(x99.g(this), false) : nv9.c(0L, m6a.f(x99.g(this).W));
    }

    public final x74 b1() {
        gb gbVar;
        Object obj;
        if (!this.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var = this.U.Y;
        u64 u64VarH = x99.h(this);
        loop0: while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 8388640) != 0) {
                while (ku4Var != null) {
                    int i = ku4Var.W;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(ku4Var instanceof x74)) {
                                if (ku4Var instanceof qb2) {
                                    ku4Var = null;
                                    for (ku4 ku4Var2 = ((qb2) ku4Var).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                        if (ku4Var2 instanceof x74) {
                                            ku4Var = ku4Var2;
                                        }
                                    }
                                } else {
                                    ku4Var = null;
                                }
                            }
                            x74 x74Var = (x74) ku4Var;
                            if (x74Var != null) {
                                return x74Var;
                            }
                        } else if ((i & 32) == 0) {
                            continue;
                        } else {
                            if (ku4Var instanceof nu4) {
                                obj = ku4Var;
                            } else if (ku4Var instanceof qb2) {
                                obj = null;
                                for (ku4 ku4Var3 = ((qb2) ku4Var).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                    if (ku4Var3 instanceof nu4) {
                                        obj = ku4Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            nu4 nu4Var = (nu4) obj;
                            if (nu4Var != null && nu4Var.k().a(x48.a)) {
                                return (x74) nu4Var.k().b();
                            }
                        }
                    }
                    ku4Var = ku4Var.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
        return null;
    }

    public final x43 c1() {
        b53 b53VarF;
        gb gbVar;
        boolean z = this.h0;
        x43 x43Var = x43.W;
        if (!z || (b53VarF = ((n43) ((uc) x99.i(this)).getFocusOwner()).f()) == null) {
            return x43Var;
        }
        if (this == b53VarF) {
            return x43.U;
        }
        if (b53VarF.h0) {
            if (!b53VarF.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4 ku4Var = b53VarF.U.Y;
            u64 u64VarH = x99.h(b53VarF);
            while (u64VarH != null) {
                if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                    while (ku4Var != null) {
                        if ((ku4Var.W & 1024) != 0) {
                            ku4 ku4VarB = ku4Var;
                            ty4 ty4Var = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b53) {
                                    if (this == ((b53) ku4VarB)) {
                                        return x43.V;
                                    }
                                } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                    int i = 0;
                                    for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                        if ((ku4Var2.W & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ku4VarB = ku4Var2;
                                            } else {
                                                if (ty4Var == null) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var);
                            }
                        }
                        ku4Var = ku4Var.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
            }
        }
        return x43Var;
    }

    public final void d1() {
        int iOrdinal = c1().ordinal();
        int i = 3;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                ev2.m();
                return;
            }
        }
        j26 j26Var = new j26();
        b79.a(this, new zy2(i, j26Var, this));
        Object obj = j26Var.U;
        if (obj == null) {
            oz3.i("focusProperties");
            throw null;
        }
        if (((o43) obj).b()) {
            return;
        }
        ((n43) ((uc) x99.i(this)).getFocusOwner()).b(8, true, true);
    }

    public final boolean f1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return Z0().a ? X0(i) : y48.h(this, i, new kc(i, 7));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.ku4
    public final void P0() {
    }

    public final void e1() {
    }
}
