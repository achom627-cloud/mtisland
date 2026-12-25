package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a45 {
    public static final ux4 a;

    static {
        ux4 ux4Var = z85.a;
        a = new ux4();
    }

    public static final void a(ku4 ku4Var, int i, int i2) {
        if (!(ku4Var instanceof qb2)) {
            b(ku4Var, i & ku4Var.W, i2);
            return;
        }
        qb2 qb2Var = (qb2) ku4Var;
        int i3 = qb2Var.i0;
        b(ku4Var, i3 & i, i2);
        int i4 = (~i3) & i;
        for (ku4 ku4Var2 = qb2Var.j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
            a(ku4Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(ku4 ku4Var, int i, int i2) {
        if (i2 != 0 || ku4Var.M0()) {
            if ((i & 2) != 0 && (ku4Var instanceof m64)) {
                k8a.b((m64) ku4Var);
                if (i2 == 2) {
                    x99.f(ku4Var, 2).s1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                x99.h(ku4Var).F();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                x99.h(ku4Var).V(false);
            }
            if ((i & 256) != 0 && (ku4Var instanceof ke3)) {
                if (i2 == 1) {
                    u64 u64VarH = x99.h(ku4Var);
                    u64VarH.b0(u64VarH.J0 + 1);
                } else if (i2 == 2) {
                    u64 u64VarH2 = x99.h(ku4Var);
                    u64VarH2.b0(u64VarH2.J0 - 1);
                }
                if (i2 != 2) {
                    u64 u64VarH3 = x99.h(ku4Var);
                    if (u64VarH3.J0 != 0 && !u64VarH3.p() && !u64VarH3.q() && !u64VarH3.I0) {
                        uc ucVar = (uc) x64.a(u64VarH3);
                        ds1 ds1Var = ucVar.M0.e;
                        ds1Var.getClass();
                        if (u64VarH3.J0 > 0) {
                            ((ty4) ds1Var.V).c(u64VarH3);
                            u64VarH3.I0 = true;
                        }
                        ucVar.E(null);
                    }
                }
            }
            if ((i & 4) != 0 && (ku4Var instanceof kj2)) {
                df9.h((kj2) ku4Var);
            }
            if ((i & 8) != 0 && (ku4Var instanceof qk6)) {
                x99.h(ku4Var).l0 = true;
            }
            if ((i & 64) != 0 && (ku4Var instanceof ki5)) {
                y64 y64Var = x99.h((ki5) ku4Var).A0;
                y64Var.p.l0 = true;
                gh4 gh4Var = y64Var.q;
                if (gh4Var != null) {
                    gh4Var.r0 = true;
                }
            }
            if ((i & 2048) != 0 && (ku4Var instanceof q43)) {
                q43 q43Var = (q43) ku4Var;
                pl0.b = null;
                q43Var.Z(pl0.a);
                if (pl0.b != null) {
                    ku4 ku4Var2 = (ku4) q43Var;
                    if (!ku4Var2.U.h0) {
                        vv3.b("visitChildren called on an unattached node");
                    }
                    ty4 ty4Var = new ty4(new ku4[16]);
                    ku4 ku4Var3 = ku4Var2.U;
                    ku4 ku4Var4 = ku4Var3.Z;
                    if (ku4Var4 == null) {
                        x99.a(ty4Var, ku4Var3);
                    } else {
                        ty4Var.c(ku4Var4);
                    }
                    while (true) {
                        int i3 = ty4Var.W;
                        if (i3 == 0) {
                            break;
                        }
                        ku4 ku4VarB = (ku4) ty4Var.n(i3 - 1);
                        if ((ku4VarB.X & 1024) == 0) {
                            x99.a(ty4Var, ku4VarB);
                        } else {
                            while (ku4VarB != null) {
                                if ((ku4VarB.W & 1024) != 0) {
                                    ty4 ty4Var2 = null;
                                    while (ku4VarB != null) {
                                        if (ku4VarB instanceof b53) {
                                            b53 b53Var = (b53) ku4VarB;
                                            i43 i43Var = ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).d;
                                            if (i43Var.c.a(b53Var)) {
                                                i43Var.a();
                                            }
                                        } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                            int i4 = 0;
                                            for (ku4 ku4Var5 = ((qb2) ku4VarB).j0; ku4Var5 != null; ku4Var5 = ku4Var5.Z) {
                                                if ((ku4Var5.W & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        ku4VarB = ku4Var5;
                                                    } else {
                                                        if (ty4Var2 == null) {
                                                            ty4Var2 = new ty4(new ku4[16]);
                                                        }
                                                        if (ku4VarB != null) {
                                                            ty4Var2.c(ku4VarB);
                                                            ku4VarB = null;
                                                        }
                                                        ty4Var2.c(ku4Var5);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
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
            }
            if ((i & 4096) != 0 && (ku4Var instanceof x33)) {
                x33 x33Var = (x33) ku4Var;
                i43 i43Var2 = ((n43) ((uc) x99.i(x33Var)).getFocusOwner()).d;
                if (i43Var2.d.a(x33Var)) {
                    i43Var2.a();
                }
            }
            if ((i & 2097152) != 0 && (ku4Var instanceof ev3) && i2 == 2) {
                ((ev3) ku4Var).F();
            }
        }
    }

    public static final void c(ku4 ku4Var) {
        if (!ku4Var.h0) {
            vv3.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(ku4Var, -1, 0);
    }

    public static final int d(ju4 ju4Var) {
        int i = ju4Var instanceof k64 ? 3 : 1;
        if (ju4Var instanceof ou3) {
            i |= 4;
        }
        if (ju4Var instanceof ok6) {
            i |= 8;
        }
        if (ju4Var instanceof rq5) {
            i |= 16;
        }
        if (ju4Var instanceof ou4) {
            i |= 32;
        }
        if (ju4Var instanceof nk) {
            i |= 64;
        }
        return ju4Var instanceof b80 ? 524288 | i : i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0055  */
    /* JADX WARN: Code duplicated, block: B:43:0x005b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067  */
    /* JADX WARN: Code duplicated, block: B:52:0x006d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0073  */
    /* JADX WARN: Code duplicated, block: B:58:0x0079  */
    /* JADX WARN: Code duplicated, block: B:61:0x0081  */
    /* JADX WARN: Code duplicated, block: B:64:0x0088  */
    /* JADX WARN: Code duplicated, block: B:67:0x008f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0096  */
    /* JADX WARN: Code duplicated, block: B:73:0x009d  */
    public static final int e(ku4 ku4Var) {
        int i;
        int i2 = ku4Var.W;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = ku4Var.getClass();
        ux4 ux4Var = a;
        int iD = ux4Var.d(cls);
        if (iD >= 0) {
            return ux4Var.c[iD];
        }
        int i3 = ku4Var instanceof m64 ? 3 : 1;
        if (ku4Var instanceof kj2) {
            i3 |= 4;
        }
        if (ku4Var instanceof qk6) {
            i3 |= 8;
        }
        if (ku4Var instanceof oq5) {
            i3 |= 16;
        }
        if (ku4Var instanceof nu4) {
            i3 |= 32;
        }
        if (ku4Var instanceof ki5) {
            i3 |= 64;
        }
        if (!(ku4Var instanceof qb5)) {
            if (ku4Var instanceof a64) {
                i = 4194432;
            } else if (ku4Var instanceof zn4) {
                i3 |= 128;
            }
            if (ku4Var instanceof ke3) {
                i3 |= 256;
            }
            if (ku4Var instanceof b53) {
                i3 |= 1024;
            }
            if (ku4Var instanceof q43) {
                i3 |= 2048;
            }
            if (ku4Var instanceof x33) {
                i3 |= 4096;
            }
            if (ku4Var instanceof b44) {
                i3 |= 8192;
            }
            if (ku4Var instanceof nc) {
                i3 |= 16384;
            }
            if (ku4Var instanceof kl1) {
                i3 |= 32768;
            }
            if (ku4Var instanceof oi7) {
                i3 |= 262144;
            }
            if (ku4Var instanceof b80) {
                i3 |= 524288;
            }
            if (ku4Var instanceof b53) {
                i3 |= 1048576;
            }
            if (ku4Var instanceof ev3) {
                i3 |= 2097152;
            }
            if (ku4Var instanceof x74) {
                i3 |= 8388608;
            }
            ux4Var.g(i3, cls);
            return i3;
        }
        i = 4194304;
        i3 |= i;
        if (ku4Var instanceof ke3) {
            i3 |= 256;
        }
        if (ku4Var instanceof b53) {
            i3 |= 1024;
        }
        if (ku4Var instanceof q43) {
            i3 |= 2048;
        }
        if (ku4Var instanceof x33) {
            i3 |= 4096;
        }
        if (ku4Var instanceof b44) {
            i3 |= 8192;
        }
        if (ku4Var instanceof nc) {
            i3 |= 16384;
        }
        if (ku4Var instanceof kl1) {
            i3 |= 32768;
        }
        if (ku4Var instanceof oi7) {
            i3 |= 262144;
        }
        if (ku4Var instanceof b80) {
            i3 |= 524288;
        }
        if (ku4Var instanceof b53) {
            i3 |= 1048576;
        }
        if (ku4Var instanceof ev3) {
            i3 |= 2097152;
        }
        if (ku4Var instanceof x74) {
            i3 |= 8388608;
        }
        ux4Var.g(i3, cls);
        return i3;
    }

    public static final int f(ku4 ku4Var) {
        if (!(ku4Var instanceof qb2)) {
            return e(ku4Var);
        }
        qb2 qb2Var = (qb2) ku4Var;
        int iF = qb2Var.i0;
        for (ku4 ku4Var2 = qb2Var.j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
            iF |= f(ku4Var2);
        }
        return iF;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
