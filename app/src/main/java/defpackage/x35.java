package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x35 implements y35 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.y35
    public final boolean a(ku4 ku4Var) {
        ?? ty4Var = 0;
        while (true) {
            int i = 0;
            if (ku4Var == 0) {
                return false;
            }
            if (ku4Var instanceof oq5) {
                ((oq5) ku4Var).y0();
            } else if ((ku4Var.W & 16) != 0 && (ku4Var instanceof qb2)) {
                ku4 ku4Var2 = ((qb2) ku4Var).j0;
                ty4Var = ty4Var;
                ku4Var = ku4Var;
                while (ku4Var2 != null) {
                    if ((ku4Var2.W & 16) != 0) {
                        i++;
                        ty4Var = ty4Var;
                        if (i == 1) {
                            ku4Var = ku4Var2;
                        } else {
                            if (ty4Var == 0) {
                                ty4Var = new ty4(new ku4[16]);
                            }
                            if (ku4Var != 0) {
                                ty4Var.c(ku4Var);
                                ku4Var = 0;
                            }
                            ty4Var.c(ku4Var2);
                        }
                    }
                    ku4Var2 = ku4Var2.Z;
                    ty4Var = ty4Var;
                    ku4Var = ku4Var;
                }
                if (i == 1) {
                }
            }
            ku4Var = x99.b(ty4Var);
        }
    }

    @Override // defpackage.y35
    public final int c() {
        return 16;
    }

    @Override // defpackage.y35
    public final void f(u64 u64Var, long j, jk3 jk3Var, int i, boolean z) {
        u64Var.A(j, jk3Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [ku4] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // defpackage.y35
    public final boolean h(jk3 jk3Var, u64 u64Var) {
        z35 z35Var = (z35) u64Var.z0.e;
        z35Var.getClass();
        ku4 ku4VarI1 = z35Var.i1(a45.g(16));
        if (ku4VarI1 != null && ku4VarI1.h0) {
            if (!ku4VarI1.U.h0) {
                vv3.b("visitLocalDescendants called on an unattached node");
            }
            ku4 ku4Var = ku4VarI1.U;
            if ((ku4Var.X & 16) != 0) {
                while (ku4Var != null) {
                    if ((ku4Var.W & 16) != 0) {
                        ?? B = ku4Var;
                        ?? ty4Var = 0;
                        while (B != 0) {
                            if (B instanceof oq5) {
                                if (((oq5) B).e0()) {
                                    jk3Var.W = jk3Var.U.b - 1;
                                    return true;
                                }
                            } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                                ku4 ku4Var2 = ((qb2) B).j0;
                                int i = 0;
                                B = B;
                                ty4Var = ty4Var;
                                while (ku4Var2 != null) {
                                    if ((ku4Var2.W & 16) != 0) {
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
                    ku4Var = ku4Var.Z;
                }
            }
        }
        return false;
    }

    @Override // defpackage.y35
    public final boolean i(u64 u64Var) {
        return true;
    }
}
