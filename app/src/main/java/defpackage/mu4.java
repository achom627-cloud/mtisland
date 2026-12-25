package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mu4 {
    public final uc a;
    public yx4 b;
    public yx4 c;
    public yx4 d;
    public yx4 e;
    public boolean f;

    public mu4(uc ucVar) {
        this.a = ucVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    /* JADX WARN: Type inference failed for: r6v4 */
    public static void b(ku4 ku4Var, ex5 ex5Var) {
        if (!ku4Var.U.h0) {
            vv3.b("visitSubtreeIf called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var2 = ku4Var.U;
        ku4 ku4Var3 = ku4Var2.Z;
        if (ku4Var3 == null) {
            x99.a(ty4Var, ku4Var2);
        } else {
            ty4Var.c(ku4Var3);
        }
        while (true) {
            int i = ty4Var.W;
            if (i == 0) {
                return;
            }
            ku4 ku4Var4 = (ku4) ty4Var.n(i - 1);
            if ((ku4Var4.X & 32) != 0) {
                ku4 ku4Var5 = ku4Var4;
                while (true) {
                    if (ku4Var5 != null && ku4Var5.h0) {
                        if ((ku4Var5.W & 32) != 0) {
                            ?? B = ku4Var5;
                            ?? ty4Var2 = 0;
                            while (B != 0) {
                                if (B instanceof nu4) {
                                    if (((nu4) B).k().a(ex5Var)) {
                                        break;
                                    }
                                } else if ((B.W & 32) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var6 = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var2 = ty4Var2;
                                    while (ku4Var6 != null) {
                                        if ((ku4Var6.W & 32) != 0) {
                                            i2++;
                                            ty4Var2 = ty4Var2;
                                            if (i2 == 1) {
                                                B = ku4Var6;
                                            } else {
                                                if (ty4Var2 == 0) {
                                                    ty4Var2 = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var2.c(B);
                                                    B = 0;
                                                }
                                                ty4Var2.c(ku4Var6);
                                            }
                                        }
                                        ku4Var6 = ku4Var6.Z;
                                        B = B;
                                        ty4Var2 = ty4Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var2);
                            }
                        }
                        ku4Var5 = ku4Var5.Z;
                    }
                }
            }
            x99.a(ty4Var, ku4Var4);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        nz2 nz2Var = new nz2(22, this);
        yx4 yx4Var = this.a.j1;
        if (yx4Var.e(nz2Var)) {
            return;
        }
        yx4Var.a(nz2Var);
    }
}
