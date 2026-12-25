package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sk6 {
    public final ku4 a;
    public final boolean b;
    public final u64 c;
    public final nk6 d;
    public sk6 e;
    public final int f;

    public sk6(ku4 ku4Var, boolean z, u64 u64Var, nk6 nk6Var) {
        this.a = ku4Var;
        this.b = z;
        this.c = u64Var;
        this.d = nk6Var;
        this.f = u64Var.V;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final x16 a(z35 z35Var) {
        ?? B;
        sk6 sk6VarL = l();
        if (sk6VarL == null) {
            return x16.e;
        }
        ku4 ku4Var = (ku4) sk6VarL.c.z0.g;
        if ((ku4Var.X & 8) == 0) {
            B = 0;
            break;
        }
        loop0: while (true) {
            if (ku4Var != null) {
                if ((ku4Var.W & 8) != 0) {
                    B = ku4Var;
                    ?? ty4Var = 0;
                    while (B != 0) {
                        if (B instanceof qk6) {
                            if (((qk6) B).j()) {
                                break loop0;
                            }
                        } else if ((B.W & 8) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var2 = ((qb2) B).j0;
                            int i = 0;
                            B = B;
                            ty4Var = ty4Var;
                            while (ku4Var2 != null) {
                                if ((ku4Var2.W & 8) != 0) {
                                    i++;
                                    ty4Var = ty4Var;
                                    if (i == 1) {
                                        B = ku4Var2;
                                    } else {
                                        if (ty4Var == 0) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var.c(B);
                                            B = 0;
                                        }
                                        ty4Var.c(ku4Var2);
                                    }
                                }
                                ku4Var2 = ku4Var2.Z;
                                B = B;
                                ty4Var = ty4Var;
                            }
                            if (i == 1) {
                            }
                        }
                        B = x99.b(ty4Var);
                    }
                }
                if ((ku4Var.X & 8) != 0) {
                    ku4Var = ku4Var.Z;
                }
            }
            B = 0;
            break;
        }
        qk6 qk6Var = (qk6) B;
        z35 z35VarF = qk6Var != null ? x99.f(qk6Var, 8) : null;
        return z35VarF == null ? sk6VarL.a(z35Var) : z35VarF.Q(z35Var, true);
    }

    public final sk6 b(y76 y76Var, z83 z83Var) {
        nk6 nk6Var = new nk6();
        nk6Var.W = false;
        nk6Var.X = false;
        z83Var.n(nk6Var);
        sk6 sk6Var = new sk6(new rk6(z83Var), false, new u64(this.f + (y76Var != null ? 1000000000 : 2000000000), true), nk6Var);
        sk6Var.e = this;
        return sk6Var;
    }

    public final void c(u64 u64Var, ArrayList arrayList) {
        ty4 ty4VarY = u64Var.y();
        Object[] objArr = ty4VarY.U;
        int i = ty4VarY.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (u64Var2.I() && !u64Var2.K0) {
                if (u64Var2.z0.j(8)) {
                    arrayList.add(p1a.b(u64Var2, this.b));
                } else {
                    c(u64Var2, arrayList);
                }
            }
        }
    }

    public final z35 d() {
        if (!o()) {
            qk6 qk6VarF = f();
            return qk6VarF != null ? x99.f(qk6VarF, 8) : (bw3) this.c.z0.d;
        }
        sk6 sk6VarL = l();
        if (sk6VarL != null) {
            return sk6VarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            sk6 sk6Var = (sk6) arrayList.get(size2);
            if (sk6Var.p()) {
                arrayList2.add(sk6Var);
            } else if (!sk6Var.d.X) {
                sk6Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [ku4] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final qk6 f() {
        ?? B;
        boolean z;
        boolean z2 = this.d.W;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        u64 u64Var = this.c;
        if (!z2) {
            ku4 ku4Var = (ku4) u64Var.z0.g;
            if ((ku4Var.X & 8) != 0) {
                loop3: while (ku4Var != null) {
                    if ((ku4Var.W & 8) != 0) {
                        B = ku4Var;
                        ?? ty4Var = 0;
                        while (true) {
                            if (B != 0) {
                                if (B instanceof qk6) {
                                    if (((qk6) B).j()) {
                                        r4 = B;
                                    }
                                } else if ((B.W & 8) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var2 = ((qb2) B).j0;
                                    int i = 0;
                                    B = B;
                                    ty4Var = ty4Var;
                                    while (ku4Var2 != null) {
                                        if ((ku4Var2.W & 8) != 0) {
                                            i++;
                                            ty4Var = ty4Var;
                                            if (i == 1) {
                                                B = ku4Var2;
                                            } else {
                                                if (ty4Var == 0) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var.c(B);
                                                    B = 0;
                                                }
                                                ty4Var.c(ku4Var2);
                                            }
                                        }
                                        ku4Var2 = ku4Var2.Z;
                                        B = B;
                                        ty4Var = ty4Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                B = x99.b(ty4Var);
                            }
                        }
                    }
                    if ((ku4Var.X & 8) == 0) {
                        break;
                    }
                    ku4Var = ku4Var.Z;
                }
            }
        } else {
            ku4 ku4Var3 = (ku4) u64Var.z0.g;
            if ((ku4Var3.X & 8) != 0) {
                B = 0;
                while (ku4Var3 != null) {
                    if ((ku4Var3.W & 8) != 0) {
                        ku4 ku4VarB = ku4Var3;
                        ty4 ty4Var2 = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof qk6) {
                                qk6 qk6Var = (qk6) ku4VarB;
                                ?? r0 = B;
                                if (qk6Var.j()) {
                                    r0 = B;
                                    if (qk6Var.q0()) {
                                        return qk6Var;
                                    }
                                    if (B == 0) {
                                        r0 = qk6Var;
                                    }
                                }
                                z = false;
                                B = r0;
                            } else {
                                z = true;
                                B = B;
                            }
                            if (z && (ku4VarB.W & 8) != 0 && (ku4VarB instanceof qb2)) {
                                int i2 = 0;
                                for (ku4 ku4Var4 = ((qb2) ku4VarB).j0; ku4Var4 != null; ku4Var4 = ku4Var4.Z) {
                                    if ((ku4Var4.W & 8) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            ku4VarB = ku4Var4;
                                        } else {
                                            if (ty4Var2 == null) {
                                                ty4Var2 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var2.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var2.c(ku4Var4);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var2);
                        }
                    }
                    if ((ku4Var3.X & 8) == 0) {
                        break;
                    }
                    ku4Var3 = ku4Var3.Z;
                    B = B;
                }
                r4 = B;
            }
        }
        return (qk6) r4;
    }

    public final x16 g() {
        z35 z35VarD = d();
        if (z35VarD != null) {
            if (!z35VarD.f1().h0) {
                z35VarD = null;
            }
            if (z35VarD != null) {
                return g8a.d(z35VarD).Q(z35VarD, true);
            }
        }
        return x16.e;
    }

    public final x16 h() {
        z35 z35VarD = d();
        if (z35VarD != null) {
            if (!z35VarD.f1().h0) {
                z35VarD = null;
            }
            if (z35VarD != null) {
                return g8a.b(z35VarD, true);
            }
        }
        return x16.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.X) {
            return kr2.U;
        }
        ArrayList arrayList = new ArrayList();
        if (!p()) {
            return r(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final nk6 k() {
        boolean zP = p();
        nk6 nk6Var = this.d;
        if (!zP) {
            return nk6Var;
        }
        nk6 nk6VarC = nk6Var.c();
        q(new ArrayList(), nk6VarC);
        return nk6VarC;
    }

    public final sk6 l() {
        u64 u64VarU;
        sk6 sk6Var = this.e;
        if (sk6Var != null) {
            return sk6Var;
        }
        u64 u64Var = this.c;
        boolean z = this.b;
        if (!z) {
            u64VarU = null;
            break;
        }
        u64VarU = u64Var.u();
        while (true) {
            if (u64VarU == null) {
                u64VarU = null;
                break;
            }
            nk6 nk6VarW = u64VarU.w();
            if (nk6VarW != null && nk6VarW.W) {
                break;
            }
            u64VarU = u64VarU.u();
        }
        if (u64VarU == null) {
            for (u64 u64VarU2 = u64Var.u(); u64VarU2 != null; u64VarU2 = u64VarU2.u()) {
                if (u64VarU2.z0.j(8)) {
                    u64VarU = u64VarU2;
                }
            }
            u64VarU = null;
        }
        if (u64VarU == null) {
            return null;
        }
        return p1a.b(u64VarU, z);
    }

    public final x16 m() {
        Object objF = f();
        if (objF == null) {
            return ((bw3) this.c.z0.d).C1();
        }
        ku4 ku4Var = ((ku4) objF).U;
        Object objG = this.d.U.g(mk6.b);
        if (objG == null) {
            objG = null;
        }
        return o1a.a(ku4Var, objG != null, true);
    }

    public final nk6 n() {
        return this.d;
    }

    public final boolean o() {
        return this.e != null;
    }

    public final boolean p() {
        return this.b && this.d.W;
    }

    public final void q(ArrayList arrayList, nk6 nk6Var) {
        if (this.d.X) {
            return;
        }
        r(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            sk6 sk6Var = (sk6) arrayList.get(size2);
            if (!sk6Var.p()) {
                nk6Var.h(sk6Var.d);
                sk6Var.q(arrayList, nk6Var);
            }
        }
    }

    public final List r(ArrayList arrayList, boolean z) {
        if (o()) {
            return kr2.U;
        }
        c(this.c, arrayList);
        if (z) {
            nk6 nk6Var = this.d;
            hy4 hy4Var = nk6Var.U;
            Object objG = hy4Var.g(wk6.z);
            if (objG == null) {
                objG = null;
            }
            y76 y76Var = (y76) objG;
            if (y76Var != null && nk6Var.W && !arrayList.isEmpty()) {
                arrayList.add(b(y76Var, new wv5(20, y76Var)));
            }
            yk6 yk6Var = wk6.a;
            if (hy4Var.c(yk6Var) && !arrayList.isEmpty() && nk6Var.W) {
                Object objG2 = hy4Var.g(yk6Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) df1.H(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new bq5(str, 2)));
                }
            }
        }
        return arrayList;
    }
}
