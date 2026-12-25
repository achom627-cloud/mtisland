package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e49 {
    public static final ij1 a = new ij1(84709210, false, new uj1(19));
    public static final ij1 b = new ij1(-1315362014, false, new uj1(20));
    public static kt3 c;
    public static final /* synthetic */ int d = 0;

    public static final void a(lu4 lu4Var, float f, boolean z, x83 x83Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ij1 ij1Var2;
        x83 x83Var2;
        boolean z2;
        float f2;
        lu4 lu4Var2;
        x83Var.getClass();
        ra3Var.c0(1904853695);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(true) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(x83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            ij1Var2 = ij1Var;
            rn1 rn1Var = new rn1(lu4Var, z, x83Var, f, ij1Var2);
            lu4Var2 = lu4Var;
            z2 = z;
            x83Var2 = x83Var;
            f2 = f;
            vaa.a(i29.c(794659659, rn1Var, ra3Var), ra3Var, 6);
        } else {
            ij1Var2 = ij1Var;
            x83Var2 = x83Var;
            z2 = z;
            f2 = f;
            lu4Var2 = lu4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new sn1(lu4Var2, f2, z2, x83Var2, ij1Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void b(final lu4 lu4Var, final boolean z, final x83 x83Var, boolean z2, boolean z3, boolean z4, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        boolean z5;
        int i4;
        final boolean z6;
        int i5;
        int i6;
        boolean z7;
        int i7;
        boolean z8;
        final boolean z9;
        final boolean z10;
        m16 m16VarT;
        final boolean z11;
        final boolean z12;
        int i8;
        x83Var.getClass();
        ra3Var.c0(-420284613);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z5 = z2;
                i3 |= ra3Var.g(z5) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z6 = z3;
                    if (ra3Var.g(z6)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        z7 = z4;
                        if (ra3Var.g(z7)) {
                            i7 = 131072;
                        } else {
                            i7 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i7;
                    }
                    if ((1572864 & i) != 0) {
                        if (ra3Var.h(ij1Var)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i3 |= i8;
                    }
                    if ((599187 & i3) != 599186) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (ra3Var.R(i3 & 1, z8)) {
                        if (i9 != 0) {
                            z11 = true;
                        } else {
                            z11 = z5;
                        }
                        if (i4 != 0) {
                            z12 = true;
                        } else {
                            z12 = z6;
                        }
                        final boolean z13 = i6 == 0 ? z7 : false;
                        vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                lu4 lu4VarA;
                                ra3 ra3Var2 = (ra3) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                                    int iHashCode = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL = ra3Var2.l();
                                    lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                                    qk1.h.getClass();
                                    ra3Var2.e0();
                                    boolean z14 = ra3Var2.S;
                                    e04 e04Var = u64.M0;
                                    if (z14) {
                                        ra3Var2.k(e04Var);
                                    } else {
                                        ra3Var2.n0();
                                    }
                                    xj1 xj1Var = m7a.a0;
                                    t58.e(xj1Var, ra3Var2, hh1VarA);
                                    xj1 xj1Var2 = m7a.Z;
                                    t58.e(xj1Var2, ra3Var2, qk5VarL);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    xj1 xj1Var3 = m7a.b0;
                                    t58.e(xj1Var3, ra3Var2, numValueOf);
                                    t58.d(ra3Var2);
                                    xj1 xj1Var4 = m7a.Y;
                                    t58.e(xj1Var4, ra3Var2, lu4VarD);
                                    if (z11) {
                                        ra3Var2.a0(-1084037175);
                                        x83 x83Var2 = x83Var;
                                        boolean zF = ra3Var2.f(x83Var2);
                                        Object objO = ra3Var2.O();
                                        if (zF || objO == wk1.a) {
                                            objO = new s1(17, x83Var2);
                                            ra3Var2.k0(objO);
                                        }
                                        vt5.b(z, (x83) objO, ra3Var2, 0);
                                    } else {
                                        ra3Var2.a0(754639761);
                                    }
                                    ra3Var2.p(false);
                                    mo6 mo6Var = sq1.b0.U;
                                    iu4 iu4Var = iu4.b;
                                    if (!z12) {
                                        lu4VarA = iu4Var;
                                    } else if (z13) {
                                        Map map = dv7.a;
                                        lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                                    } else {
                                        Map map2 = dv7.a;
                                        lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                                    }
                                    lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                                    long j = ef1.b;
                                    lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                                    float f = st6.t;
                                    i07 i07Var = jn4.a;
                                    lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                    lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                    if (ie6.e(ra3Var2)) {
                                        lu4VarC = lu4VarC2;
                                    }
                                    sn4 sn4VarD = o70.d(ro3.V, false);
                                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL2 = ra3Var2.l();
                                    lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                                    ra3Var2.e0();
                                    if (ra3Var2.S) {
                                        ra3Var2.k(e04Var);
                                    } else {
                                        ra3Var2.n0();
                                    }
                                    t58.e(xj1Var, ra3Var2, sn4VarD);
                                    t58.e(xj1Var2, ra3Var2, qk5VarL2);
                                    hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                                    t58.e(xj1Var4, ra3Var2, lu4VarD2);
                                    ij1Var.k(ra3Var2, 0);
                                    ra3Var2.p(true);
                                    ra3Var2.p(true);
                                } else {
                                    ra3Var2.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var), ra3Var, 6);
                        z9 = z11;
                        z6 = z12;
                        z10 = z13;
                    } else {
                        ra3Var.U();
                        z9 = z5;
                        z10 = z7;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: qn1
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                                return mm7.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                z7 = z4;
                if ((1572864 & i) != 0) {
                    if (ra3Var.h(ij1Var)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ra3Var.R(i3 & 1, z8)) {
                    if (i9 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i4 != 0) {
                        z12 = true;
                    } else {
                        z12 = z6;
                    }
                    if (i6 == 0) {
                    }
                    vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            lu4 lu4VarA;
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                boolean z14 = ra3Var2.S;
                                e04 e04Var = u64.M0;
                                if (z14) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                xj1 xj1Var = m7a.a0;
                                t58.e(xj1Var, ra3Var2, hh1VarA);
                                xj1 xj1Var2 = m7a.Z;
                                t58.e(xj1Var2, ra3Var2, qk5VarL);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                xj1 xj1Var3 = m7a.b0;
                                t58.e(xj1Var3, ra3Var2, numValueOf);
                                t58.d(ra3Var2);
                                xj1 xj1Var4 = m7a.Y;
                                t58.e(xj1Var4, ra3Var2, lu4VarD);
                                if (z11) {
                                    ra3Var2.a0(-1084037175);
                                    x83 x83Var2 = x83Var;
                                    boolean zF = ra3Var2.f(x83Var2);
                                    Object objO = ra3Var2.O();
                                    if (zF || objO == wk1.a) {
                                        objO = new s1(17, x83Var2);
                                        ra3Var2.k0(objO);
                                    }
                                    vt5.b(z, (x83) objO, ra3Var2, 0);
                                } else {
                                    ra3Var2.a0(754639761);
                                }
                                ra3Var2.p(false);
                                mo6 mo6Var = sq1.b0.U;
                                iu4 iu4Var = iu4.b;
                                if (!z12) {
                                    lu4VarA = iu4Var;
                                } else if (z13) {
                                    Map map = dv7.a;
                                    lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                                } else {
                                    Map map2 = dv7.a;
                                    lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                                }
                                lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                                long j = ef1.b;
                                lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                                float f = st6.t;
                                i07 i07Var = jn4.a;
                                lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                if (ie6.e(ra3Var2)) {
                                    lu4VarC = lu4VarC2;
                                }
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode2 = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL2 = ra3Var2.l();
                                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(xj1Var, ra3Var2, sn4VarD);
                                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                                ij1Var.k(ra3Var2, 0);
                                ra3Var2.p(true);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 6);
                    z9 = z11;
                    z6 = z12;
                    z10 = z13;
                } else {
                    ra3Var.U();
                    z9 = z5;
                    z10 = z7;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: qn1
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            z6 = z3;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z7 = z4;
                    if (ra3Var.g(z7)) {
                        i7 = 131072;
                    } else {
                        i7 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) != 0) {
                    if (ra3Var.h(ij1Var)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ra3Var.R(i3 & 1, z8)) {
                    if (i9 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i4 != 0) {
                        z12 = true;
                    } else {
                        z12 = z6;
                    }
                    if (i6 == 0) {
                    }
                    vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            lu4 lu4VarA;
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                boolean z14 = ra3Var2.S;
                                e04 e04Var = u64.M0;
                                if (z14) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                xj1 xj1Var = m7a.a0;
                                t58.e(xj1Var, ra3Var2, hh1VarA);
                                xj1 xj1Var2 = m7a.Z;
                                t58.e(xj1Var2, ra3Var2, qk5VarL);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                xj1 xj1Var3 = m7a.b0;
                                t58.e(xj1Var3, ra3Var2, numValueOf);
                                t58.d(ra3Var2);
                                xj1 xj1Var4 = m7a.Y;
                                t58.e(xj1Var4, ra3Var2, lu4VarD);
                                if (z11) {
                                    ra3Var2.a0(-1084037175);
                                    x83 x83Var2 = x83Var;
                                    boolean zF = ra3Var2.f(x83Var2);
                                    Object objO = ra3Var2.O();
                                    if (zF || objO == wk1.a) {
                                        objO = new s1(17, x83Var2);
                                        ra3Var2.k0(objO);
                                    }
                                    vt5.b(z, (x83) objO, ra3Var2, 0);
                                } else {
                                    ra3Var2.a0(754639761);
                                }
                                ra3Var2.p(false);
                                mo6 mo6Var = sq1.b0.U;
                                iu4 iu4Var = iu4.b;
                                if (!z12) {
                                    lu4VarA = iu4Var;
                                } else if (z13) {
                                    Map map = dv7.a;
                                    lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                                } else {
                                    Map map2 = dv7.a;
                                    lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                                }
                                lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                                long j = ef1.b;
                                lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                                float f = st6.t;
                                i07 i07Var = jn4.a;
                                lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                if (ie6.e(ra3Var2)) {
                                    lu4VarC = lu4VarC2;
                                }
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode2 = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL2 = ra3Var2.l();
                                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(xj1Var, ra3Var2, sn4VarD);
                                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                                ij1Var.k(ra3Var2, 0);
                                ra3Var2.p(true);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 6);
                    z9 = z11;
                    z6 = z12;
                    z10 = z13;
                } else {
                    ra3Var.U();
                    z9 = z5;
                    z10 = z7;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: qn1
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            z7 = z4;
            if ((1572864 & i) != 0) {
                if (ra3Var.h(ij1Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (ra3Var.R(i3 & 1, z8)) {
                if (i9 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i4 != 0) {
                    z12 = true;
                } else {
                    z12 = z6;
                }
                if (i6 == 0) {
                }
                vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        lu4 lu4VarA;
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            boolean z14 = ra3Var2.S;
                            e04 e04Var = u64.M0;
                            if (z14) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            xj1 xj1Var = m7a.a0;
                            t58.e(xj1Var, ra3Var2, hh1VarA);
                            xj1 xj1Var2 = m7a.Z;
                            t58.e(xj1Var2, ra3Var2, qk5VarL);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            xj1 xj1Var3 = m7a.b0;
                            t58.e(xj1Var3, ra3Var2, numValueOf);
                            t58.d(ra3Var2);
                            xj1 xj1Var4 = m7a.Y;
                            t58.e(xj1Var4, ra3Var2, lu4VarD);
                            if (z11) {
                                ra3Var2.a0(-1084037175);
                                x83 x83Var2 = x83Var;
                                boolean zF = ra3Var2.f(x83Var2);
                                Object objO = ra3Var2.O();
                                if (zF || objO == wk1.a) {
                                    objO = new s1(17, x83Var2);
                                    ra3Var2.k0(objO);
                                }
                                vt5.b(z, (x83) objO, ra3Var2, 0);
                            } else {
                                ra3Var2.a0(754639761);
                            }
                            ra3Var2.p(false);
                            mo6 mo6Var = sq1.b0.U;
                            iu4 iu4Var = iu4.b;
                            if (!z12) {
                                lu4VarA = iu4Var;
                            } else if (z13) {
                                Map map = dv7.a;
                                lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                            } else {
                                Map map2 = dv7.a;
                                lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                            }
                            lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                            long j = ef1.b;
                            lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                            float f = st6.t;
                            i07 i07Var = jn4.a;
                            lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            if (ie6.e(ra3Var2)) {
                                lu4VarC = lu4VarC2;
                            }
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode2 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL2 = ra3Var2.l();
                            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var, ra3Var2, sn4VarD);
                            t58.e(xj1Var2, ra3Var2, qk5VarL2);
                            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                            t58.e(xj1Var4, ra3Var2, lu4VarD2);
                            ij1Var.k(ra3Var2, 0);
                            ra3Var2.p(true);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 6);
                z9 = z11;
                z6 = z12;
                z10 = z13;
            } else {
                ra3Var.U();
                z9 = z5;
                z10 = z7;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: qn1
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z5 = z2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z6 = z3;
                if (ra3Var.g(z6)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z7 = z4;
                    if (ra3Var.g(z7)) {
                        i7 = 131072;
                    } else {
                        i7 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) != 0) {
                    if (ra3Var.h(ij1Var)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) != 599186) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (ra3Var.R(i3 & 1, z8)) {
                    if (i9 != 0) {
                        z11 = true;
                    } else {
                        z11 = z5;
                    }
                    if (i4 != 0) {
                        z12 = true;
                    } else {
                        z12 = z6;
                    }
                    if (i6 == 0) {
                    }
                    vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            lu4 lu4VarA;
                            ra3 ra3Var2 = (ra3) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                boolean z14 = ra3Var2.S;
                                e04 e04Var = u64.M0;
                                if (z14) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                xj1 xj1Var = m7a.a0;
                                t58.e(xj1Var, ra3Var2, hh1VarA);
                                xj1 xj1Var2 = m7a.Z;
                                t58.e(xj1Var2, ra3Var2, qk5VarL);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                xj1 xj1Var3 = m7a.b0;
                                t58.e(xj1Var3, ra3Var2, numValueOf);
                                t58.d(ra3Var2);
                                xj1 xj1Var4 = m7a.Y;
                                t58.e(xj1Var4, ra3Var2, lu4VarD);
                                if (z11) {
                                    ra3Var2.a0(-1084037175);
                                    x83 x83Var2 = x83Var;
                                    boolean zF = ra3Var2.f(x83Var2);
                                    Object objO = ra3Var2.O();
                                    if (zF || objO == wk1.a) {
                                        objO = new s1(17, x83Var2);
                                        ra3Var2.k0(objO);
                                    }
                                    vt5.b(z, (x83) objO, ra3Var2, 0);
                                } else {
                                    ra3Var2.a0(754639761);
                                }
                                ra3Var2.p(false);
                                mo6 mo6Var = sq1.b0.U;
                                iu4 iu4Var = iu4.b;
                                if (!z12) {
                                    lu4VarA = iu4Var;
                                } else if (z13) {
                                    Map map = dv7.a;
                                    lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                                } else {
                                    Map map2 = dv7.a;
                                    lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                                }
                                lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                                long j = ef1.b;
                                lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                                float f = st6.t;
                                i07 i07Var = jn4.a;
                                lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                                if (ie6.e(ra3Var2)) {
                                    lu4VarC = lu4VarC2;
                                }
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode2 = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL2 = ra3Var2.l();
                                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(e04Var);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(xj1Var, ra3Var2, sn4VarD);
                                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                                ij1Var.k(ra3Var2, 0);
                                ra3Var2.p(true);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 6);
                    z9 = z11;
                    z6 = z12;
                    z10 = z13;
                } else {
                    ra3Var.U();
                    z9 = z5;
                    z10 = z7;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: qn1
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                            return mm7.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            z7 = z4;
            if ((1572864 & i) != 0) {
                if (ra3Var.h(ij1Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (ra3Var.R(i3 & 1, z8)) {
                if (i9 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i4 != 0) {
                    z12 = true;
                } else {
                    z12 = z6;
                }
                if (i6 == 0) {
                }
                vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        lu4 lu4VarA;
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            boolean z14 = ra3Var2.S;
                            e04 e04Var = u64.M0;
                            if (z14) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            xj1 xj1Var = m7a.a0;
                            t58.e(xj1Var, ra3Var2, hh1VarA);
                            xj1 xj1Var2 = m7a.Z;
                            t58.e(xj1Var2, ra3Var2, qk5VarL);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            xj1 xj1Var3 = m7a.b0;
                            t58.e(xj1Var3, ra3Var2, numValueOf);
                            t58.d(ra3Var2);
                            xj1 xj1Var4 = m7a.Y;
                            t58.e(xj1Var4, ra3Var2, lu4VarD);
                            if (z11) {
                                ra3Var2.a0(-1084037175);
                                x83 x83Var2 = x83Var;
                                boolean zF = ra3Var2.f(x83Var2);
                                Object objO = ra3Var2.O();
                                if (zF || objO == wk1.a) {
                                    objO = new s1(17, x83Var2);
                                    ra3Var2.k0(objO);
                                }
                                vt5.b(z, (x83) objO, ra3Var2, 0);
                            } else {
                                ra3Var2.a0(754639761);
                            }
                            ra3Var2.p(false);
                            mo6 mo6Var = sq1.b0.U;
                            iu4 iu4Var = iu4.b;
                            if (!z12) {
                                lu4VarA = iu4Var;
                            } else if (z13) {
                                Map map = dv7.a;
                                lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                            } else {
                                Map map2 = dv7.a;
                                lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                            }
                            lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                            long j = ef1.b;
                            lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                            float f = st6.t;
                            i07 i07Var = jn4.a;
                            lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            if (ie6.e(ra3Var2)) {
                                lu4VarC = lu4VarC2;
                            }
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode2 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL2 = ra3Var2.l();
                            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var, ra3Var2, sn4VarD);
                            t58.e(xj1Var2, ra3Var2, qk5VarL2);
                            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                            t58.e(xj1Var4, ra3Var2, lu4VarD2);
                            ij1Var.k(ra3Var2, 0);
                            ra3Var2.p(true);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 6);
                z9 = z11;
                z6 = z12;
                z10 = z13;
            } else {
                ra3Var.U();
                z9 = z5;
                z10 = z7;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: qn1
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z6 = z3;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z7 = z4;
                if (ra3Var.g(z7)) {
                    i7 = 131072;
                } else {
                    i7 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i3 |= i7;
            }
            if ((1572864 & i) != 0) {
                if (ra3Var.h(ij1Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) != 599186) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (ra3Var.R(i3 & 1, z8)) {
                if (i9 != 0) {
                    z11 = true;
                } else {
                    z11 = z5;
                }
                if (i4 != 0) {
                    z12 = true;
                } else {
                    z12 = z6;
                }
                if (i6 == 0) {
                }
                vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        lu4 lu4VarA;
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                            int iHashCode = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL = ra3Var2.l();
                            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                            qk1.h.getClass();
                            ra3Var2.e0();
                            boolean z14 = ra3Var2.S;
                            e04 e04Var = u64.M0;
                            if (z14) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            xj1 xj1Var = m7a.a0;
                            t58.e(xj1Var, ra3Var2, hh1VarA);
                            xj1 xj1Var2 = m7a.Z;
                            t58.e(xj1Var2, ra3Var2, qk5VarL);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            xj1 xj1Var3 = m7a.b0;
                            t58.e(xj1Var3, ra3Var2, numValueOf);
                            t58.d(ra3Var2);
                            xj1 xj1Var4 = m7a.Y;
                            t58.e(xj1Var4, ra3Var2, lu4VarD);
                            if (z11) {
                                ra3Var2.a0(-1084037175);
                                x83 x83Var2 = x83Var;
                                boolean zF = ra3Var2.f(x83Var2);
                                Object objO = ra3Var2.O();
                                if (zF || objO == wk1.a) {
                                    objO = new s1(17, x83Var2);
                                    ra3Var2.k0(objO);
                                }
                                vt5.b(z, (x83) objO, ra3Var2, 0);
                            } else {
                                ra3Var2.a0(754639761);
                            }
                            ra3Var2.p(false);
                            mo6 mo6Var = sq1.b0.U;
                            iu4 iu4Var = iu4.b;
                            if (!z12) {
                                lu4VarA = iu4Var;
                            } else if (z13) {
                                Map map = dv7.a;
                                lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                            } else {
                                Map map2 = dv7.a;
                                lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                            }
                            lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                            long j = ef1.b;
                            lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                            float f = st6.t;
                            i07 i07Var = jn4.a;
                            lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                            if (ie6.e(ra3Var2)) {
                                lu4VarC = lu4VarC2;
                            }
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode2 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL2 = ra3Var2.l();
                            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var, ra3Var2, sn4VarD);
                            t58.e(xj1Var2, ra3Var2, qk5VarL2);
                            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                            t58.e(xj1Var4, ra3Var2, lu4VarD2);
                            ij1Var.k(ra3Var2, 0);
                            ra3Var2.p(true);
                            ra3Var2.p(true);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 6);
                z9 = z11;
                z6 = z12;
                z10 = z13;
            } else {
                ra3Var.U();
                z9 = z5;
                z10 = z7;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: qn1
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 196608;
        z7 = z4;
        if ((1572864 & i) != 0) {
            if (ra3Var.h(ij1Var)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((599187 & i3) != 599186) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (ra3Var.R(i3 & 1, z8)) {
            if (i9 != 0) {
                z11 = true;
            } else {
                z11 = z5;
            }
            if (i4 != 0) {
                z12 = true;
            } else {
                z12 = z6;
            }
            if (i6 == 0) {
            }
            vaa.a(i29.c(109501127, new n93() { // from class: pn1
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
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    lu4 lu4VarA;
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        boolean z14 = ra3Var2.S;
                        e04 e04Var = u64.M0;
                        if (z14) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        xj1 xj1Var = m7a.a0;
                        t58.e(xj1Var, ra3Var2, hh1VarA);
                        xj1 xj1Var2 = m7a.Z;
                        t58.e(xj1Var2, ra3Var2, qk5VarL);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        xj1 xj1Var3 = m7a.b0;
                        t58.e(xj1Var3, ra3Var2, numValueOf);
                        t58.d(ra3Var2);
                        xj1 xj1Var4 = m7a.Y;
                        t58.e(xj1Var4, ra3Var2, lu4VarD);
                        if (z11) {
                            ra3Var2.a0(-1084037175);
                            x83 x83Var2 = x83Var;
                            boolean zF = ra3Var2.f(x83Var2);
                            Object objO = ra3Var2.O();
                            if (zF || objO == wk1.a) {
                                objO = new s1(17, x83Var2);
                                ra3Var2.k0(objO);
                            }
                            vt5.b(z, (x83) objO, ra3Var2, 0);
                        } else {
                            ra3Var2.a0(754639761);
                        }
                        ra3Var2.p(false);
                        mo6 mo6Var = sq1.b0.U;
                        iu4 iu4Var = iu4.b;
                        if (!z12) {
                            lu4VarA = iu4Var;
                        } else if (z13) {
                            Map map = dv7.a;
                            lu4VarA = ln8.f(iu4Var).c(new it6(new xy6(0.7f, 400.0f, new tx3(4294967297L)), ro3.Z));
                        } else {
                            Map map2 = dv7.a;
                            lu4VarA = rv4.a(iu4Var, new xy6(1.0f, 200.0f, new tx3(4294967297L)), 2);
                        }
                        lu4 lu4VarL = ze9.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f);
                        long j = ef1.b;
                        lu4 lu4VarE = ln8.e(r48.d(lu4VarL, j, mo6Var), mo6Var);
                        float f = st6.t;
                        i07 i07Var = jn4.a;
                        lu4 lu4VarC = s27.d(lu4VarE, f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                        lu4 lu4VarC2 = s27.d(ln8.e(r48.d(ze9.l(nt6.p(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 3), 16.0f, 14.0f, 16.0f, 0.0f), j, mo6Var), mo6Var), f, ((hn4) ra3Var2.j(i07Var)).a.B, mo6Var).c(lu4VarA);
                        if (ie6.e(ra3Var2)) {
                            lu4VarC = lu4VarC2;
                        }
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var, ra3Var2, sn4VarD);
                        t58.e(xj1Var2, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var4, ra3Var2, lu4VarD2);
                        ij1Var.k(ra3Var2, 0);
                        ra3Var2.p(true);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
            z9 = z11;
            z6 = z12;
            z10 = z13;
        } else {
            ra3Var.U();
            z9 = z5;
            z10 = z7;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: qn1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e49.b(lu4Var, z, x83Var, z9, z6, z10, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.NetworkCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(15.9f, 5.0f);
        bj5VarI.e(-0.17f, 0.0f, -0.32f, 0.09f, -0.41f, 0.23f);
        bj5VarI.i(-0.07f, 0.15f);
        bj5VarI.i(-5.18f, 11.65f);
        bj5VarI.e(-0.16f, 0.29f, -0.26f, 0.61f, -0.26f, 0.96f);
        bj5VarI.e(0.0f, 1.11f, 0.9f, 2.01f, 2.01f, 2.01f);
        bj5VarI.e(0.96f, 0.0f, 1.77f, -0.68f, 1.96f, -1.59f);
        bj5VarI.i(0.01f, -0.03f);
        bj5VarI.h(16.4f, 5.5f);
        bj5VarI.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        bj5VarI.c();
        bj5VarI.j(2.06f, 10.06f);
        bj5VarI.e(0.51f, 0.51f, 1.33f, 0.55f, 1.89f, 0.09f);
        bj5VarI.e(2.76f, -2.26f, 6.24f, -3.18f, 9.58f, -2.76f);
        bj5VarI.i(1.19f, -2.68f);
        bj5VarI.e(-4.35f, -0.78f, -8.96f, 0.3f, -12.57f, 3.25f);
        bj5VarI.e(-0.64f, 0.53f, -0.68f, 1.51f, -0.09f, 2.1f);
        bj5VarI.c();
        bj5VarI.j(21.94f, 10.06f);
        bj5VarI.e(0.59f, -0.59f, 0.55f, -1.57f, -0.1f, -2.1f);
        bj5VarI.e(-1.36f, -1.11f, -2.86f, -1.95f, -4.44f, -2.53f);
        bj5VarI.i(-0.53f, 2.82f);
        bj5VarI.e(1.13f, 0.47f, 2.19f, 1.09f, 3.17f, 1.89f);
        bj5VarI.e(0.58f, 0.46f, 1.39f, 0.43f, 1.9f, -0.08f);
        bj5VarI.c();
        bj5VarI.j(17.91f, 14.09f);
        bj5VarI.e(0.6f, -0.6f, 0.56f, -1.63f, -0.14f, -2.12f);
        bj5VarI.e(-0.46f, -0.33f, -0.94f, -0.61f, -1.44f, -0.86f);
        bj5VarI.i(-0.55f, 2.92f);
        bj5VarI.e(0.11f, 0.07f, 0.22f, 0.14f, 0.32f, 0.22f);
        bj5VarI.e(0.57f, 0.4f, 1.33f, 0.32f, 1.81f, -0.16f);
        bj5VarI.c();
        bj5VarI.j(6.08f, 14.08f);
        bj5VarI.e(0.5f, 0.5f, 1.27f, 0.54f, 1.85f, 0.13f);
        bj5VarI.e(0.94f, -0.66f, 2.01f, -1.06f, 3.1f, -1.22f);
        bj5VarI.i(1.28f, -2.88f);
        bj5VarI.e(-2.13f, -0.06f, -4.28f, 0.54f, -6.09f, 1.84f);
        bj5VarI.e(-0.69f, 0.51f, -0.74f, 1.53f, -0.14f, 2.13f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
