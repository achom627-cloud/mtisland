package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x79 {
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void a(Object obj, lu4 lu4Var, boolean z, int i, final ij1 ij1Var, ra3 ra3Var, int i2, int i3) {
        int i4;
        final boolean z2;
        int i5;
        boolean z3;
        lu4 lu4Var2;
        boolean z4;
        m16 m16VarT;
        int i6;
        final int i7;
        lu4 lu4Var3;
        boolean z5;
        Object objO;
        int i8;
        ra3Var.c0(-1675467143);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        final int i9 = i4 | 48;
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i9 |= ra3Var.g(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    i5 = i;
                    int i11 = ra3Var.d(i5) ? 2048 : 1024;
                    i9 |= i11;
                } else {
                    i5 = i;
                }
                i9 |= i11;
            } else {
                i5 = i;
            }
            if ((i2 & 24576) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i9 |= i8;
            }
            if ((i9 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i9 & 1, z3)) {
                ra3Var.W();
                if ((i2 & 1) != 0 || ra3Var.A()) {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    i6 = i3 & 8;
                    iu4 iu4Var = iu4.b;
                    if (i6 != 0) {
                        vm0.a();
                        i9 &= -7169;
                        i7 = 350;
                    } else {
                        i7 = i5;
                    }
                    lu4Var3 = iu4Var;
                } else {
                    ra3Var.U();
                    if ((i3 & 8) != 0) {
                        i9 &= -7169;
                    }
                    z2 = z2;
                    i7 = i5;
                    lu4Var3 = lu4Var;
                }
                ra3Var.q();
                z5 = (((i9 & 7168) ^ 3072) <= 2048 && ra3Var.d(i7)) || (i9 & 3072) == 2048;
                objO = ra3Var.O();
                if (z5 || objO == wk1.a) {
                    objO = new kc(i7, 3);
                    ra3Var.k0(objO);
                }
                ln4.b(obj, lu4Var3, (z83) objO, null, "animatedContent", null, i29.c(1195918600, new p93() { // from class: ot1
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.p93
                    public final Object s(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int i12;
                        Object objU;
                        lk lkVar = (lk) obj2;
                        ra3 ra3Var2 = (ra3) obj4;
                        int iIntValue = ((Integer) obj5).intValue();
                        lkVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            i12 = ((iIntValue & 8) == 0 ? ra3Var2.f(lkVar) : ra3Var2.h(lkVar) ? 4 : 2) | iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i12 |= (iIntValue & 64) == 0 ? ra3Var2.f(obj3) : ra3Var2.h(obj3) ? 32 : 16;
                        }
                        int i13 = i12;
                        if (ra3Var2.R(i13 & 1, (i13 & 147) != 146)) {
                            fi7 fi7VarA = lkVar.a.a();
                            boolean zH = fi7VarA.h();
                            p00 p00Var = fi7VarA.a;
                            lo8 lo8Var = wk1.a;
                            if (zH) {
                                ra3Var2.a0(1666827533);
                                ra3Var2.p(false);
                                objU = p00Var.u();
                            } else {
                                ra3Var2.a0(1666573488);
                                boolean zF = ra3Var2.f(fi7VarA);
                                objU = ra3Var2.O();
                                if (zF || objU == lo8Var) {
                                    dw6 dw6VarD = x4a.d();
                                    z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                                    dw6 dw6VarE = x4a.e(dw6VarD);
                                    try {
                                        Object objU2 = p00Var.u();
                                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                                        ra3Var2.k0(objU2);
                                        objU = objU2;
                                    } catch (Throwable th) {
                                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                                        throw th;
                                    }
                                }
                                ra3Var2.p(false);
                            }
                            js2 js2Var = (js2) objU;
                            ra3Var2.a0(1589588383);
                            float fC = 0.0f;
                            js2 js2Var2 = js2.V;
                            float f = js2Var == js2Var2 ? 0.0f : 1.0f;
                            ra3Var2.p(false);
                            Float fValueOf = Float.valueOf(f);
                            boolean zF2 = ra3Var2.f(fi7VarA);
                            Object objO2 = ra3Var2.O();
                            if (zF2 || objO2 == lo8Var) {
                                objO2 = a5a.e(new ma1(fi7VarA, 4));
                                ra3Var2.k0(objO2);
                            }
                            js2 js2Var3 = (js2) ((qz6) objO2).getValue();
                            ra3Var2.a0(1589588383);
                            float f2 = js2Var3 == js2Var2 ? 0.0f : 1.0f;
                            ra3Var2.p(false);
                            Float fValueOf2 = Float.valueOf(f2);
                            boolean zF3 = ra3Var2.f(fi7VarA);
                            Object objO3 = ra3Var2.O();
                            if (zF3 || objO3 == lo8Var) {
                                objO3 = a5a.e(new ma1(fi7VarA, 5));
                                ra3Var2.k0(objO3);
                            }
                            ((bi7) ((qz6) objO3).getValue()).getClass();
                            ra3Var2.a0(-1638739471);
                            lj7 lj7VarF = u2a.f(i7, 0, null, 6);
                            ra3Var2.p(false);
                            di7 di7VarL = lu9.l(fi7VarA, fValueOf, fValueOf2, lj7VarF, hv9.a, ra3Var2, 196608);
                            boolean z6 = fi7VarA.d.getValue() == js2Var2;
                            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                            if (z2) {
                                if (z6) {
                                    ns1 ns1Var = mn1.a;
                                    fC = dc2Var.C(q58.e(8.0f, 0.0f, 1.0f - ((Number) di7VarL.d0.getValue()).floatValue()));
                                } else {
                                    ns1 ns1Var2 = mn1.a;
                                    fC = dc2Var.C(q58.e(0.0f, 8.0f, ((Number) di7VarL.d0.getValue()).floatValue()));
                                }
                            }
                            int i14 = 3;
                            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                            boolean zC = ra3Var2.c(fC);
                            Object objO4 = ra3Var2.O();
                            if (zC || objO4 == lo8Var) {
                                objO4 = new r60(i14, fC);
                                ra3Var2.k0(objO4);
                            }
                            lu4 lu4VarB = j89.b(lu4VarP, (z83) objO4);
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(u64.M0);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(m7a.a0, ra3Var2, sn4VarD);
                            t58.e(m7a.Z, ra3Var2, qk5VarL);
                            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                            t58.d(ra3Var2);
                            t58.e(m7a.Y, ra3Var2, lu4VarD);
                            ij1Var.h(obj3, ra3Var2, Integer.valueOf((i9 & 8) | ((i13 >> 3) & 14)));
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 1597440 | (i9 & 8) | (i9 & 14) | (i9 & 112), 40);
                lu4Var2 = lu4Var3;
                z4 = z2;
                i5 = i7;
            } else {
                ra3Var.U();
                lu4Var2 = lu4Var;
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new xn1(obj, lu4Var2, z4, i5, ij1Var, i2, i3);
            }
        }
        i9 = i4 | 432;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                i5 = i;
                if (ra3Var.d(i5)) {
                }
                i9 |= i11;
            } else {
                i5 = i;
            }
            i9 |= i11;
        } else {
            i5 = i;
        }
        if ((i2 & 24576) == 0) {
            if (ra3Var.h(ij1Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i9 |= i8;
        }
        if ((i9 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i9 & 1, z3)) {
            ra3Var.W();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    z2 = true;
                }
                i6 = i3 & 8;
                iu4 iu4Var2 = iu4.b;
                if (i6 != 0) {
                    vm0.a();
                    i9 &= -7169;
                    i7 = 350;
                } else {
                    i7 = i5;
                }
                lu4Var3 = iu4Var2;
            } else {
                if (i10 != 0) {
                    z2 = true;
                }
                i6 = i3 & 8;
                iu4 iu4Var3 = iu4.b;
                if (i6 != 0) {
                    vm0.a();
                    i9 &= -7169;
                    i7 = 350;
                } else {
                    i7 = i5;
                }
                lu4Var3 = iu4Var3;
            }
            ra3Var.q();
            if (((i9 & 7168) ^ 3072) <= 2048) {
            }
            objO = ra3Var.O();
            if (z5) {
                objO = new kc(i7, 3);
                ra3Var.k0(objO);
            } else {
                objO = new kc(i7, 3);
                ra3Var.k0(objO);
            }
            ln4.b(obj, lu4Var3, (z83) objO, null, "animatedContent", null, i29.c(1195918600, new p93() { // from class: ot1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // defpackage.p93
                public final Object s(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int i12;
                    Object objU;
                    lk lkVar = (lk) obj2;
                    ra3 ra3Var2 = (ra3) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    lkVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        i12 = ((iIntValue & 8) == 0 ? ra3Var2.f(lkVar) : ra3Var2.h(lkVar) ? 4 : 2) | iIntValue;
                    } else {
                        i12 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i12 |= (iIntValue & 64) == 0 ? ra3Var2.f(obj3) : ra3Var2.h(obj3) ? 32 : 16;
                    }
                    int i13 = i12;
                    if (ra3Var2.R(i13 & 1, (i13 & 147) != 146)) {
                        fi7 fi7VarA = lkVar.a.a();
                        boolean zH = fi7VarA.h();
                        p00 p00Var = fi7VarA.a;
                        lo8 lo8Var = wk1.a;
                        if (zH) {
                            ra3Var2.a0(1666827533);
                            ra3Var2.p(false);
                            objU = p00Var.u();
                        } else {
                            ra3Var2.a0(1666573488);
                            boolean zF = ra3Var2.f(fi7VarA);
                            objU = ra3Var2.O();
                            if (zF || objU == lo8Var) {
                                dw6 dw6VarD = x4a.d();
                                z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                                dw6 dw6VarE = x4a.e(dw6VarD);
                                try {
                                    Object objU2 = p00Var.u();
                                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                                    ra3Var2.k0(objU2);
                                    objU = objU2;
                                } catch (Throwable th) {
                                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                                    throw th;
                                }
                            }
                            ra3Var2.p(false);
                        }
                        js2 js2Var = (js2) objU;
                        ra3Var2.a0(1589588383);
                        float fC = 0.0f;
                        js2 js2Var2 = js2.V;
                        float f = js2Var == js2Var2 ? 0.0f : 1.0f;
                        ra3Var2.p(false);
                        Float fValueOf = Float.valueOf(f);
                        boolean zF2 = ra3Var2.f(fi7VarA);
                        Object objO2 = ra3Var2.O();
                        if (zF2 || objO2 == lo8Var) {
                            objO2 = a5a.e(new ma1(fi7VarA, 4));
                            ra3Var2.k0(objO2);
                        }
                        js2 js2Var3 = (js2) ((qz6) objO2).getValue();
                        ra3Var2.a0(1589588383);
                        float f2 = js2Var3 == js2Var2 ? 0.0f : 1.0f;
                        ra3Var2.p(false);
                        Float fValueOf2 = Float.valueOf(f2);
                        boolean zF3 = ra3Var2.f(fi7VarA);
                        Object objO3 = ra3Var2.O();
                        if (zF3 || objO3 == lo8Var) {
                            objO3 = a5a.e(new ma1(fi7VarA, 5));
                            ra3Var2.k0(objO3);
                        }
                        ((bi7) ((qz6) objO3).getValue()).getClass();
                        ra3Var2.a0(-1638739471);
                        lj7 lj7VarF = u2a.f(i7, 0, null, 6);
                        ra3Var2.p(false);
                        di7 di7VarL = lu9.l(fi7VarA, fValueOf, fValueOf2, lj7VarF, hv9.a, ra3Var2, 196608);
                        boolean z6 = fi7VarA.d.getValue() == js2Var2;
                        dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                        if (z2) {
                            if (z6) {
                                ns1 ns1Var = mn1.a;
                                fC = dc2Var.C(q58.e(8.0f, 0.0f, 1.0f - ((Number) di7VarL.d0.getValue()).floatValue()));
                            } else {
                                ns1 ns1Var2 = mn1.a;
                                fC = dc2Var.C(q58.e(0.0f, 8.0f, ((Number) di7VarL.d0.getValue()).floatValue()));
                            }
                        }
                        int i14 = 3;
                        lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                        boolean zC = ra3Var2.c(fC);
                        Object objO4 = ra3Var2.O();
                        if (zC || objO4 == lo8Var) {
                            objO4 = new r60(i14, fC);
                            ra3Var2.k0(objO4);
                        }
                        lu4 lu4VarB = j89.b(lu4VarP, (z83) objO4);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, sn4VarD);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        ij1Var.h(obj3, ra3Var2, Integer.valueOf((i9 & 8) | ((i13 >> 3) & 14)));
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1597440 | (i9 & 8) | (i9 & 14) | (i9 & 112), 40);
            lu4Var2 = lu4Var3;
            z4 = z2;
            i5 = i7;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xn1(obj, lu4Var2, z4, i5, ij1Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0148  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void b(Object obj, z83 z83Var, boolean z, final ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        m16 m16VarT;
        boolean z5;
        final int iP;
        Object objO;
        Object obj2;
        final oy4 oy4Var;
        Object obj3;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO2;
        boolean zH;
        Object objO3;
        Object value;
        int i4;
        ra3Var.c0(903848891);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i & 48;
        iu4 iu4Var = iu4.b;
        if (i5 == 0) {
            i3 |= ra3Var.f(iu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= ra3Var.g(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (ra3Var.h(ij1Var)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i3 & 1, z3)) {
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
                final boolean z9 = !ed0Var.Q;
                iP = ed0Var.p();
                objO = ra3Var.O();
                obj2 = wk1.a;
                if (objO == obj2) {
                    objO = a5a.k(null);
                    ra3Var.k0(objO);
                }
                oy4Var = (oy4) objO;
                if (obj == null) {
                    value = oy4Var.getValue();
                    if (z5) {
                        obj3 = value;
                    } else {
                        obj3 = null;
                    }
                } else {
                    obj3 = obj;
                }
                if ((i3 & 14) != 4 || ((i3 & 8) != 0 && ra3Var.h(obj))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z6 | z7;
                objO2 = ra3Var.O();
                if (z8 || objO2 == obj2) {
                    objO2 = new lq0(obj, z5, oy4Var);
                    ra3Var.k0(objO2);
                }
                f79.g((x83) objO2, ra3Var);
                b30 b30Var = ro3.V;
                zH = ra3Var.h(obj3) | ra3Var.d(iP);
                objO3 = ra3Var.O();
                if (zH || objO3 == obj2) {
                    objO3 = new lt1(obj3, iP, 0);
                    ra3Var.k0(objO3);
                }
                final int i7 = i3;
                ln4.b(obj3, iu4Var, (z83) objO3, b30Var, "miniCapsuleCrossfade", z83Var, i29.c(244721036, new p93() { // from class: mt1
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.p93
                    public final Object s(Object obj4, Object obj5, Object obj6, Object obj7) {
                        int i8;
                        Object objU;
                        lk lkVar = (lk) obj4;
                        ra3 ra3Var2 = (ra3) obj6;
                        int iIntValue = ((Integer) obj7).intValue();
                        lkVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            i8 = ((iIntValue & 8) == 0 ? ra3Var2.f(lkVar) : ra3Var2.h(lkVar) ? 4 : 2) | iIntValue;
                        } else {
                            i8 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i8 |= (iIntValue & 64) == 0 ? ra3Var2.f(obj5) : ra3Var2.h(obj5) ? 32 : 16;
                        }
                        int i9 = i8;
                        if (ra3Var2.R(i9 & 1, (i9 & 147) != 146)) {
                            fi7 fi7VarA = lkVar.a.a();
                            boolean zG = fi7VarA.g();
                            p00 p00Var = fi7VarA.a;
                            boolean z10 = zG || p00Var.u() != fi7VarA.d.getValue();
                            boolean zH2 = fi7VarA.h();
                            lo8 lo8Var = wk1.a;
                            if (zH2) {
                                ra3Var2.a0(1666827533);
                                ra3Var2.p(false);
                                objU = p00Var.u();
                            } else {
                                ra3Var2.a0(1666573488);
                                boolean zF = ra3Var2.f(fi7VarA);
                                objU = ra3Var2.O();
                                if (zF || objU == lo8Var) {
                                    dw6 dw6VarD = x4a.d();
                                    z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                                    dw6 dw6VarE = x4a.e(dw6VarD);
                                    try {
                                        Object objU2 = p00Var.u();
                                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                                        ra3Var2.k0(objU2);
                                        objU = objU2;
                                    } catch (Throwable th) {
                                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                                        throw th;
                                    }
                                }
                                ra3Var2.p(false);
                            }
                            js2 js2Var = (js2) objU;
                            ra3Var2.a0(-158292395);
                            js2 js2Var2 = js2.V;
                            float f = js2Var == js2Var2 ? 0.0f : 1.0f;
                            ra3Var2.p(false);
                            Float fValueOf = Float.valueOf(f);
                            boolean zF2 = ra3Var2.f(fi7VarA);
                            Object objO4 = ra3Var2.O();
                            if (zF2 || objO4 == lo8Var) {
                                objO4 = a5a.e(new ma1(fi7VarA, 6));
                                ra3Var2.k0(objO4);
                            }
                            js2 js2Var3 = (js2) ((qz6) objO4).getValue();
                            ra3Var2.a0(-158292395);
                            float f2 = js2Var3 == js2Var2 ? 0.0f : 1.0f;
                            ra3Var2.p(false);
                            Float fValueOf2 = Float.valueOf(f2);
                            boolean zF3 = ra3Var2.f(fi7VarA);
                            Object objO5 = ra3Var2.O();
                            if (zF3 || objO5 == lo8Var) {
                                objO5 = a5a.e(new ma1(fi7VarA, 7));
                                ra3Var2.k0(objO5);
                            }
                            ((bi7) ((qz6) objO5).getValue()).getClass();
                            ra3Var2.a0(-722756797);
                            lj7 lj7VarF = u2a.f(iP, 0, null, 6);
                            ra3Var2.p(false);
                            di7 di7VarL = lu9.l(fi7VarA, fValueOf, fValueOf2, lj7VarF, hv9.a, ra3Var2, 196608);
                            dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                            ns1 ns1Var = mn1.a;
                            float fC = dc2Var.C(8.0f);
                            boolean z11 = z9 && obj5 != null;
                            Object objO6 = ra3Var2.O();
                            Object obj8 = objO6;
                            if (objO6 == lo8Var) {
                                ls1 ls1Var = new ls1();
                                ls1Var.a = -1.0f;
                                ra3Var2.k0(ls1Var);
                                obj8 = ls1Var;
                            }
                            ls1 ls1Var2 = (ls1) obj8;
                            xz2 xz2Var = nt6.c;
                            boolean zG2 = ra3Var2.g(z11) | ra3Var2.c(fC) | ra3Var2.f(di7VarL) | ra3Var2.h(ls1Var2);
                            Object objO7 = ra3Var2.O();
                            if (zG2 || objO7 == lo8Var) {
                                nt1 nt1Var = new nt1(z11, fC, di7VarL, ls1Var2, oy4Var);
                                ra3Var2.k0(nt1Var);
                                objO7 = nt1Var;
                            }
                            lu4 lu4VarB = j89.b(xz2Var, (z83) objO7);
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(u64.M0);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(m7a.a0, ra3Var2, sn4VarD);
                            t58.e(m7a.Z, ra3Var2, qk5VarL);
                            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                            t58.d(ra3Var2);
                            t58.e(m7a.Y, ra3Var2, lu4VarD);
                            ij1Var.s(obj5, Boolean.valueOf(z10), ra3Var2, Integer.valueOf((i7 & 8) | ((i9 >> 3) & 14)));
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 1600512 | (i7 & 8) | (i7 & 112) | ((i7 << 9) & 458752), 0);
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new q31(obj, z83Var, z4, ij1Var, i, i2);
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if (ra3Var.h(ij1Var)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i3 & 1, z3)) {
            if (i6 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            ed0 ed0Var2 = (ed0) ra3Var.j(xq7.c);
            final boolean z10 = !ed0Var2.Q;
            iP = ed0Var2.p();
            objO = ra3Var.O();
            obj2 = wk1.a;
            if (objO == obj2) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4Var = (oy4) objO;
            if (obj == null) {
                value = oy4Var.getValue();
                if (z5) {
                    obj3 = value;
                } else {
                    obj3 = null;
                }
            } else {
                obj3 = obj;
            }
            if ((i3 & 14) != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            if ((i3 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z6 | z7;
            objO2 = ra3Var.O();
            if (z8) {
                objO2 = new lq0(obj, z5, oy4Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = new lq0(obj, z5, oy4Var);
                ra3Var.k0(objO2);
            }
            f79.g((x83) objO2, ra3Var);
            b30 b30Var2 = ro3.V;
            zH = ra3Var.h(obj3) | ra3Var.d(iP);
            objO3 = ra3Var.O();
            if (zH) {
                objO3 = new lt1(obj3, iP, 0);
                ra3Var.k0(objO3);
            } else {
                objO3 = new lt1(obj3, iP, 0);
                ra3Var.k0(objO3);
            }
            final int i8 = i3;
            ln4.b(obj3, iu4Var, (z83) objO3, b30Var2, "miniCapsuleCrossfade", z83Var, i29.c(244721036, new p93() { // from class: mt1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // defpackage.p93
                public final Object s(Object obj4, Object obj5, Object obj6, Object obj7) {
                    int i9;
                    Object objU;
                    lk lkVar = (lk) obj4;
                    ra3 ra3Var2 = (ra3) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    lkVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        i9 = ((iIntValue & 8) == 0 ? ra3Var2.f(lkVar) : ra3Var2.h(lkVar) ? 4 : 2) | iIntValue;
                    } else {
                        i9 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i9 |= (iIntValue & 64) == 0 ? ra3Var2.f(obj5) : ra3Var2.h(obj5) ? 32 : 16;
                    }
                    int i10 = i9;
                    if (ra3Var2.R(i10 & 1, (i10 & 147) != 146)) {
                        fi7 fi7VarA = lkVar.a.a();
                        boolean zG = fi7VarA.g();
                        p00 p00Var = fi7VarA.a;
                        boolean z11 = zG || p00Var.u() != fi7VarA.d.getValue();
                        boolean zH2 = fi7VarA.h();
                        lo8 lo8Var = wk1.a;
                        if (zH2) {
                            ra3Var2.a0(1666827533);
                            ra3Var2.p(false);
                            objU = p00Var.u();
                        } else {
                            ra3Var2.a0(1666573488);
                            boolean zF = ra3Var2.f(fi7VarA);
                            objU = ra3Var2.O();
                            if (zF || objU == lo8Var) {
                                dw6 dw6VarD = x4a.d();
                                z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                                dw6 dw6VarE = x4a.e(dw6VarD);
                                try {
                                    Object objU2 = p00Var.u();
                                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                                    ra3Var2.k0(objU2);
                                    objU = objU2;
                                } catch (Throwable th) {
                                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                                    throw th;
                                }
                            }
                            ra3Var2.p(false);
                        }
                        js2 js2Var = (js2) objU;
                        ra3Var2.a0(-158292395);
                        js2 js2Var2 = js2.V;
                        float f = js2Var == js2Var2 ? 0.0f : 1.0f;
                        ra3Var2.p(false);
                        Float fValueOf = Float.valueOf(f);
                        boolean zF2 = ra3Var2.f(fi7VarA);
                        Object objO4 = ra3Var2.O();
                        if (zF2 || objO4 == lo8Var) {
                            objO4 = a5a.e(new ma1(fi7VarA, 6));
                            ra3Var2.k0(objO4);
                        }
                        js2 js2Var3 = (js2) ((qz6) objO4).getValue();
                        ra3Var2.a0(-158292395);
                        float f2 = js2Var3 == js2Var2 ? 0.0f : 1.0f;
                        ra3Var2.p(false);
                        Float fValueOf2 = Float.valueOf(f2);
                        boolean zF3 = ra3Var2.f(fi7VarA);
                        Object objO5 = ra3Var2.O();
                        if (zF3 || objO5 == lo8Var) {
                            objO5 = a5a.e(new ma1(fi7VarA, 7));
                            ra3Var2.k0(objO5);
                        }
                        ((bi7) ((qz6) objO5).getValue()).getClass();
                        ra3Var2.a0(-722756797);
                        lj7 lj7VarF = u2a.f(iP, 0, null, 6);
                        ra3Var2.p(false);
                        di7 di7VarL = lu9.l(fi7VarA, fValueOf, fValueOf2, lj7VarF, hv9.a, ra3Var2, 196608);
                        dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                        ns1 ns1Var = mn1.a;
                        float fC = dc2Var.C(8.0f);
                        boolean z12 = z10 && obj5 != null;
                        Object objO6 = ra3Var2.O();
                        Object obj8 = objO6;
                        if (objO6 == lo8Var) {
                            ls1 ls1Var = new ls1();
                            ls1Var.a = -1.0f;
                            ra3Var2.k0(ls1Var);
                            obj8 = ls1Var;
                        }
                        ls1 ls1Var2 = (ls1) obj8;
                        xz2 xz2Var = nt6.c;
                        boolean zG2 = ra3Var2.g(z12) | ra3Var2.c(fC) | ra3Var2.f(di7VarL) | ra3Var2.h(ls1Var2);
                        Object objO7 = ra3Var2.O();
                        if (zG2 || objO7 == lo8Var) {
                            nt1 nt1Var = new nt1(z12, fC, di7VarL, ls1Var2, oy4Var);
                            ra3Var2.k0(nt1Var);
                            objO7 = nt1Var;
                        }
                        lu4 lu4VarB = j89.b(xz2Var, (z83) objO7);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, sn4VarD);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        ij1Var.s(obj5, Boolean.valueOf(z11), ra3Var2, Integer.valueOf((i8 & 8) | ((i10 >> 3) & 14)));
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1600512 | (i8 & 8) | (i8 & 112) | ((i8 << 9) & 458752), 0);
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new q31(obj, z83Var, z4, ij1Var, i, i2);
        }
    }

    public static void c(long j, c90 c90Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            ev2.o("Failed requirement.");
            return;
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((ic0) arrayList4.get(i8)).d() < i7) {
                ev2.o("Failed requirement.");
                return;
            }
        }
        ic0 ic0Var = (ic0) arrayList.get(i2);
        ic0 ic0Var2 = (ic0) arrayList4.get(i3 - 1);
        if (i7 == ic0Var.d()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            ic0 ic0Var3 = (ic0) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            ic0Var = ic0Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (ic0Var.i(i7) == ic0Var2.i(i7)) {
            int iMin = Math.min(ic0Var.d(), ic0Var2.d());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && ic0Var.i(i11) == ic0Var2.i(i11); i11++) {
                i10++;
            }
            long j3 = (c90Var.V / 4) + j + 2 + ((long) i10) + 1;
            c90Var.o0(-i10);
            c90Var.o0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                c90Var.o0(ic0Var.i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 == ((ic0) arrayList4.get(i4)).d()) {
                    c90Var.o0(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    ev2.r("Check failed.");
                    return;
                }
            }
            c90 c90Var2 = new c90();
            c90Var.o0(((int) ((c90Var2.V / 4) + j3)) * (-1));
            c(j3, c90Var2, i12, arrayList4, i4, i3, arrayList5);
            c90Var.Z(c90Var2);
            return;
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((ic0) arrayList4.get(i14 - 1)).i(i7) != ((ic0) arrayList4.get(i14)).i(i7)) {
                i13++;
            }
        }
        long j4 = (c90Var.V / 4) + j + 2 + ((long) (i13 * 2));
        c90Var.o0(i13);
        c90Var.o0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int i16 = ((ic0) arrayList4.get(i15)).i(i7);
            if (i15 == i4 || i16 != ((ic0) arrayList4.get(i15 - 1)).i(i7)) {
                c90Var.o0(i16 & 255);
            }
        }
        c90 c90Var3 = new c90();
        int i17 = i4;
        while (i17 < i3) {
            byte bI = ((ic0) arrayList4.get(i17)).i(i7);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i3) {
                    i19 = i3;
                    break;
                } else if (bI != ((ic0) arrayList4.get(i19)).i(i7)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i7 + 1 == ((ic0) arrayList4.get(i17)).d()) {
                c90Var.o0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
            } else {
                c90Var.o0(((int) ((c90Var3.V / 4) + j4)) * (-1));
                arrayList3 = arrayList5;
                j2 = j4;
                i6 = i19;
                c(j2, c90Var3, i7 + 1, arrayList, i17, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j4 = j2;
            i17 = i6;
            arrayList5 = arrayList3;
        }
        c90Var.Z(c90Var3);
    }

    public static final lu4 d(lu4 lu4Var) {
        lu4Var.getClass();
        return x29.a(lu4Var, new wj1(7));
    }

    public static final lu4 e(lu4 lu4Var, float f, float f2, float f3, ra3 ra3Var, int i) {
        lu4Var.getClass();
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i & 8) != 0) {
            f3 = 0.0f;
        }
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        float fC = dc2Var.C(f);
        float fC2 = dc2Var.C(0.0f);
        float fC3 = dc2Var.C(f2);
        float fC4 = dc2Var.C(f3);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new ta1(19);
            ra3Var.k0(objO);
        }
        lu4 lu4VarB = j89.b(lu4Var, (z83) objO);
        boolean zC = ra3Var.c(fC) | ra3Var.c(fC2) | ra3Var.c(fC3) | ra3Var.c(fC4);
        Object objO2 = ra3Var.O();
        if (zC || objO2 == lo8Var) {
            kt1 kt1Var = new kt1(fC, fC2, fC3, fC4, 0);
            ra3Var.k0(kt1Var);
            objO2 = kt1Var;
        }
        return d79.c(lu4VarB, (z83) objO2);
    }

    public static lu4 f(lu4 lu4Var, float f, float f2, float f3, int i) {
        float f4 = 0.0f;
        float f5 = (i & 1) != 0 ? 0.0f : f;
        float f6 = (i & 2) != 0 ? 0.0f : f2;
        float f7 = (i & 8) != 0 ? 0.0f : f3;
        lu4Var.getClass();
        return d79.c(j89.b(lu4Var, new ta1(20)), new kt1(f5, f6, f4, f7, 1));
    }

    public static final lu4 g(lu4 lu4Var) {
        lu4Var.getClass();
        return x29.a(lu4Var, new wj1(9));
    }

    public static final float h(ra3 ra3Var) {
        WeakHashMap weakHashMap = cz7.w;
        xi xiVar = g68.f(ra3Var).e;
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        return dc2Var.A0(xiVar.a(dc2Var));
    }

    public static rd5 i(ic0... ic0VarArr) {
        if (ic0VarArr.length == 0) {
            return new rd5(new ic0[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(new ns(ic0VarArr, false));
        bf1.s(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int length = ic0VarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList2.set(qz8.e(arrayList, ic0VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((ic0) arrayList.get(0)).d() <= 0) {
            ev2.o("the empty byte string is not a supported option");
            return null;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            ic0 ic0Var = (ic0) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                ic0 ic0Var2 = (ic0) arrayList.get(i6);
                ic0Var2.getClass();
                ic0Var.getClass();
                if (!ic0Var2.l(0, ic0Var, ic0Var.d())) {
                    break;
                }
                if (ic0Var2.d() == ic0Var.d()) {
                    e83.v(ic0Var2, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    ((Number) arrayList2.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        c90 c90Var = new c90();
        c(0L, c90Var, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (c90Var.V / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = c90Var.readInt();
        }
        return new rd5((ic0[]) Arrays.copyOf(ic0VarArr, ic0VarArr.length), iArr);
    }

    public static final lu4 j(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new t33(z83Var));
    }

    public static final lu4 k(lu4 lu4Var, x83 x83Var) {
        lu4Var.getClass();
        x83Var.getClass();
        return lu4Var.c(h67.a(iu4.b, mm7.a, new un1(1, x83Var)));
    }

    public static lu4 l(x83 x83Var) {
        return x29.a(iu4.b, new kq0(3, x83Var));
    }

    public static final xy6 m(boolean z) {
        return z ? u2a.e(1.0f, 200.0f, null, 4) : u2a.e(0.8f, 120.0f, null, 4);
    }

    public static lu4 n(lu4 lu4Var) {
        lu4Var.getClass();
        return x29.a(lu4Var, new wj1(8));
    }

    public static lu4 o(lu4 lu4Var, float f) {
        lu4Var.getClass();
        return ln8.e(lu4Var, new ah7(f, false));
    }

    public abstract void p(qk9 qk9Var, qk9 qk9Var2);

    public abstract void q(qk9 qk9Var, Thread thread);

    public abstract boolean r(np9 np9Var, u39 u39Var, u39 u39Var2);

    public abstract boolean s(np9 np9Var, Object obj, Object obj2);

    public abstract boolean t(np9 np9Var, qk9 qk9Var, qk9 qk9Var2);
}
