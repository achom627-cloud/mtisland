package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0a {
    public static final /* synthetic */ int a = 0;

    public static final b53 a(b53 b53Var) {
        b53 b53VarF = ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).f();
        if (b53VarF == null || !b53VarF.h0) {
            return null;
        }
        return b53VarF;
    }

    public static final x16 b(b53 b53Var) {
        z35 z35Var;
        if (b53Var.h0 && (z35Var = b53Var.b0) != null) {
            c64 c64VarD = g8a.d(z35Var);
            if (!c64VarD.F()) {
                c64VarD = null;
            }
            if (c64VarD != null) {
                return b53Var.a1(c64VarD);
            }
        }
        return x16.e;
    }

    public static final b53 c(b53 b53Var) {
        boolean z = b53Var.U.h0;
        if (z) {
            if (!z) {
                vv3.b("visitChildren called on an unattached node");
            }
            ty4 ty4Var = new ty4(new ku4[16]);
            ku4 ku4Var = b53Var.U;
            ku4 ku4Var2 = ku4Var.Z;
            if (ku4Var2 == null) {
                x99.a(ty4Var, ku4Var);
            } else {
                ty4Var.c(ku4Var2);
            }
            while (true) {
                int i = ty4Var.W;
                if (i == 0) {
                    break;
                }
                ku4 ku4VarB = (ku4) ty4Var.n(i - 1);
                if ((ku4VarB.X & 1024) == 0) {
                    x99.a(ty4Var, ku4VarB);
                } else {
                    while (ku4VarB != null) {
                        if ((ku4VarB.W & 1024) != 0) {
                            ty4 ty4Var2 = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b53) {
                                    b53 b53Var2 = (b53) ku4VarB;
                                    if (b53Var2.U.h0) {
                                        int iOrdinal = b53Var2.c1().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return b53Var2;
                                        }
                                        if (iOrdinal != 3) {
                                            ev2.m();
                                            return null;
                                        }
                                    }
                                } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                    int i2 = 0;
                                    for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                        if ((ku4Var3.W & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                ku4VarB = ku4Var3;
                                            } else {
                                                if (ty4Var2 == null) {
                                                    ty4Var2 = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var2.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var2.c(ku4Var3);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var2);
                            }
                            break;
                        }
                        ku4VarB = ku4VarB.Z;
                    }
                }
            }
        }
        return null;
    }

    public static final boolean d(b53 b53Var) {
        u64 u64Var;
        z35 z35Var;
        u64 u64Var2;
        z35 z35Var2 = b53Var.b0;
        return (z35Var2 == null || (u64Var = z35Var2.o0) == null || !u64Var.J() || (z35Var = b53Var.b0) == null || (u64Var2 = z35Var.o0) == null || !u64Var2.I()) ? false : true;
    }
}
