package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ln8 {
    public static final ij1 a = new ij1(1656977043, false, new lj1(7));

    public static final void a(int i, ra3 ra3Var, boolean z) {
        ra3 ra3Var2;
        boolean z2;
        ra3Var.c0(171419718);
        int i2 = (ra3Var.g(z) ? 32 : 16) | i;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var2 = ra3Var;
            z2 = z;
            o58.a(ih1.a, z2, null, x19.b, ra3Var2, 3078 | (i2 & 112));
        } else {
            ra3Var2 = ra3Var;
            z2 = z;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new io2(i, 5, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void b(final u10 u10Var, boolean z, o93 o93Var, ra3 ra3Var, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        boolean z4;
        o93 o93Var2;
        m16 m16VarT;
        final boolean z5;
        final pg1 pg1Var;
        final Context context;
        oy4 oy4VarC;
        final oy4 oy4VarC2;
        final boolean z6;
        final k21 k21Var;
        boolean zF;
        Object objO;
        final List list;
        boolean zF2;
        Object objO2;
        final List list2;
        Integer num;
        int i4;
        u10Var.getClass();
        ra3Var.c0(-1426302152);
        int i5 = i | (ra3Var.h(u10Var) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i5 |= ra3Var.g(z2) ? 32 : 16;
            }
            i3 = i5 | 384;
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i3 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                pg1Var = (pg1) ra3Var.j(xq7.a);
                context = (Context) ra3Var.j(id.b);
                oy4VarC = a5a.c(u10Var.o, ra3Var);
                oy4 oy4VarC3 = a5a.c(u10Var.p, ra3Var);
                oy4VarC2 = a5a.c(u10Var.l, ra3Var);
                z6 = ((n31) oy4VarC.getValue()).b;
                k21Var = ((y31) oy4VarC3.getValue()).a;
                zF = ra3Var.f(k21Var);
                objO = ra3Var.O();
                Object obj = wk1.a;
                if (zF || objO == obj) {
                    objO = ym1.f(k21Var);
                    ra3Var.k0(objO);
                }
                list = (List) objO;
                zF2 = ra3Var.f(k21Var);
                objO2 = ra3Var.O();
                if (zF2 || objO2 == obj) {
                    objO2 = ym1.g(k21Var);
                    ra3Var.k0(objO2);
                }
                list2 = (List) objO2;
                num = ((n31) oy4VarC.getValue()).i;
                if (num == null && num.intValue() == 1) {
                    i4 = 100;
                } else {
                    i4 = (((n31) oy4VarC.getValue()).g * 10) + ((n31) oy4VarC.getValue()).h;
                }
                if (((n31) oy4VarC.getValue()).f) {
                    ra3Var.a0(-581758567);
                    ln4.b(Integer.valueOf(i4), nt6.p(nt6.c(iu4.b, 1.0f), 3), new g1(27), null, null, null, i29.c(-1683296205, new p93() { // from class: ts4
                        /* JADX WARN: Code duplicated, block: B:110:0x0259 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:111:0x025b  */
                        /* JADX WARN: Code duplicated, block: B:120:0x0271  */
                        /* JADX WARN: Code duplicated, block: B:123:0x0281  */
                        /* JADX WARN: Code duplicated, block: B:125:0x0285  */
                        /* JADX WARN: Code duplicated, block: B:252:0x04dc  */
                        /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
                        /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
                        /* JADX WARN: Code duplicated, block: B:86:0x01e9  */
                        /* JADX WARN: Multi-variable type inference failed */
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
                            int i7;
                            boolean z7;
                            boolean z8;
                            boolean zH;
                            ra3 ra3Var2;
                            final int i8;
                            Object obj6;
                            boolean z9;
                            pg1 pg1Var2;
                            long j;
                            boolean z10;
                            Object obj7;
                            Object obj8;
                            boolean zH2;
                            int i9;
                            Object obj9;
                            boolean zH3;
                            Object obj10;
                            Object obj11;
                            ra3 ra3Var3;
                            k21 k21VarA;
                            boolean z11;
                            boolean zH4;
                            Object objO3;
                            Object obj12;
                            boolean z12;
                            boolean z13;
                            ra3 ra3Var4;
                            int iIntValue = ((Integer) obj3).intValue();
                            ra3 ra3Var5 = (ra3) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            ((lk) obj2).getClass();
                            if ((iIntValue2 & 48) == 0) {
                                iIntValue2 |= ra3Var5.d(iIntValue) ? 32 : 16;
                            }
                            if (ra3Var5.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                int i10 = 3;
                                lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var5, 0);
                                int iHashCode = Long.hashCode(ra3Var5.T);
                                qk5 qk5VarL = ra3Var5.l();
                                lu4 lu4VarD = x29.d(ra3Var5, lu4VarP);
                                qk1.h.getClass();
                                ra3Var5.e0();
                                if (ra3Var5.S) {
                                    ra3Var5.k(u64.M0);
                                } else {
                                    ra3Var5.n0();
                                }
                                t58.e(m7a.a0, ra3Var5, hh1VarA);
                                t58.e(m7a.Z, ra3Var5, qk5VarL);
                                t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                                t58.d(ra3Var5);
                                t58.e(m7a.Y, ra3Var5, lu4VarD);
                                ra3Var5.a0(-260420464);
                                int i11 = 6;
                                if (iIntValue == 100) {
                                    ra3Var5.a0(-260624724);
                                    x19.a.h(ih1.a, ra3Var5, 6);
                                    ra3Var5.p(false);
                                    ra3Var5.p(false);
                                    z13 = 1;
                                    ra3Var4 = ra3Var5;
                                } else {
                                    ra3Var5.a0(-260550727);
                                    ra3Var5.p(false);
                                    final boolean z14 = iIntValue / 10 == 0;
                                    int i12 = iIntValue % 10;
                                    k21 k21Var2 = k21Var;
                                    final u10 u10Var2 = u10Var;
                                    lo8 lo8Var = wk1.a;
                                    if (i12 == 0) {
                                        i7 = 1;
                                        z7 = false;
                                        ra3Var5.a0(-260374647);
                                        List list3 = z14 ? list : list2;
                                        boolean z15 = list3 != null && list3.size() > 1;
                                        if (z15) {
                                            ra3Var5.a0(-839677880);
                                            k21Var2.getClass();
                                            long jL = z14 ? k21Var2.J0 : k21Var2.K0;
                                            List listF = z14 ? ym1.f(k21Var2) : ym1.g(k21Var2);
                                            if (listF != null) {
                                                jL = q39.l(jL, listF);
                                            }
                                            int i13 = (int) jL;
                                            boolean zG = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                            Object objO4 = ra3Var5.O();
                                            Object obj13 = objO4;
                                            if (zG || objO4 == lo8Var) {
                                                Object rs4Var = new rs4(z14, u10Var2, 5);
                                                ra3Var5.k0(rs4Var);
                                                obj13 = rs4Var;
                                            }
                                            tr0.b(list3, i13, (z83) obj13, 0, k21Var2.g1, ra3Var5, 0, 8);
                                            ra3Var5.p(false);
                                        } else {
                                            ra3Var5.a0(-259627175);
                                            ra3Var5.p(false);
                                        }
                                        dm1 dm1VarA = dm1.a(z14 ? ym1.h(k21Var2) : ym1.k(k21Var2), 0L, null, Boolean.FALSE, null, null, null, false, 4031);
                                        jq3 jq3Var = z14 ? k21Var2.Z0 : k21Var2.a1;
                                        boolean zH5 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                        Object objO5 = ra3Var5.O();
                                        Object obj14 = objO5;
                                        if (zH5 || objO5 == lo8Var) {
                                            Object rs4Var2 = new rs4(u10Var2, z14, i11);
                                            ra3Var5.k0(rs4Var2);
                                            obj14 = rs4Var2;
                                        }
                                        h79.b(dm1VarA, jq3Var, (z83) obj14, ra3Var5, 6);
                                        if (q39.k(dm1VarA, jq3Var) != jq3.V) {
                                            iu0 iu0Var = dm1VarA.c;
                                            iu0Var.getClass();
                                            if (!taa.g(iu0Var) || iu0Var == iu0.d0 || iu0Var == iu0.e0) {
                                                z8 = false;
                                            } else {
                                                z8 = true;
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        float f = z14 ? k21Var2.X0 : k21Var2.Y0;
                                        boolean zH6 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                        Object objO6 = ra3Var5.O();
                                        Object obj15 = objO6;
                                        if (zH6 || objO6 == lo8Var) {
                                            Object rs4Var3 = new rs4(u10Var2, z14, false ? 1 : 0);
                                            ra3Var5.k0(rs4Var3);
                                            obj15 = rs4Var3;
                                        }
                                        q2a.a(z8, f, (z83) obj15, ra3Var5, 6);
                                        g77 g77Var = k21.h1;
                                        k21 k21VarA2 = v90.a();
                                        k21Var2.getClass();
                                        long j2 = z14 ? k21Var2.J0 : k21Var2.K0;
                                        List listF2 = z14 ? ym1.f(k21Var2) : ym1.g(k21Var2);
                                        if (listF2 != null) {
                                            zH = q39.h(j2, listF2);
                                        } else {
                                            zH = j2 == 0 || j2 == -1;
                                        }
                                        boolean z16 = !zH || (!z14 ? k21Var2.a1 == k21VarA2.a1 && k21Var2.Y0 == k21VarA2.Y0 : k21Var2.Z0 == k21VarA2.Z0 && k21Var2.X0 == k21VarA2.X0);
                                        boolean zH7 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                        Object objO7 = ra3Var5.O();
                                        Object obj16 = objO7;
                                        if (zH7 || objO7 == lo8Var) {
                                            final int i14 = false ? 1 : 0;
                                            Object obj17 = new x83() { // from class: ss4
                                                @Override // defpackage.x83
                                                public final Object c() {
                                                    int i15 = i14;
                                                    rp1 rp1Var = null;
                                                    boolean z17 = z14;
                                                    u10 u10Var3 = u10Var2;
                                                    mm7 mm7Var = mm7.a;
                                                    switch (i15) {
                                                        case 0:
                                                            u10 u10Var4 = u10Var2;
                                                            u10Var4.getClass();
                                                            xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                            break;
                                                        case 1:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z17, rp1Var, 1));
                                                            break;
                                                        default:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z17, rp1Var, 0));
                                                            break;
                                                    }
                                                    return mm7Var;
                                                }
                                            };
                                            ra3Var5.k0(obj17);
                                            obj16 = obj17;
                                        }
                                        ln8.c(R.string.event_reset_content, z16, (x83) obj16, ra3Var5, 6);
                                        ln8.a(6, ra3Var5, (z15 || q39.a(dm1VarA).b() > 1 || z16) ? false : true);
                                        ra3Var5.p(false);
                                        ra3Var2 = ra3Var5;
                                    } else if (i12 != 1) {
                                        ra3Var5.a0(-255900355);
                                        boolean z17 = z5;
                                        if (z17) {
                                            if (z14 ? k21Var2.M0 : k21Var2.N0) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                        } else {
                                            z9 = false;
                                        }
                                        int i15 = 4;
                                        pg1 pg1Var3 = pg1Var;
                                        boolean z18 = z6;
                                        if (z17) {
                                            ra3Var5.a0(-839530742);
                                            if (z14) {
                                                g77 g77Var2 = k21.h1;
                                                z12 = v90.a().M0;
                                            } else {
                                                g77 g77Var3 = k21.h1;
                                                z12 = v90.a().N0;
                                            }
                                            long jB = hw4.b(-7354470);
                                            Context context2 = context;
                                            long jI = z14 ? ym1.i(k21Var2, context2, pg1Var3, z18) : ym1.j(k21Var2, context2, pg1Var3, z18);
                                            boolean zH8 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                            Object objO8 = ra3Var5.O();
                                            Object obj18 = objO8;
                                            if (zH8 || objO8 == lo8Var) {
                                                Object rs4Var4 = new rs4(u10Var2, z14, i15);
                                                ra3Var5.k0(rs4Var4);
                                                obj18 = rs4Var4;
                                            }
                                            pg1Var2 = pg1Var3;
                                            mt9.h(z9, z12, jB, jI, R.string.player_background_cover, (z83) obj18, ra3Var5, 384, 0);
                                            ra3Var5.p(false);
                                        } else {
                                            pg1Var2 = pg1Var3;
                                            ra3Var5.a0(-255094727);
                                            ra3Var5.p(false);
                                        }
                                        boolean zBooleanValue = ((Boolean) oy4VarC2.getValue()).booleanValue();
                                        if (z14) {
                                            j = z18 != 0 ? k21Var2.z0 : k21Var2.x0;
                                        } else {
                                            j = z18 != 0 ? k21Var2.D0 : k21Var2.B0;
                                        }
                                        long j3 = j;
                                        if (z14) {
                                            z10 = z18 != 0 ? k21Var2.A0 : k21Var2.y0;
                                        } else {
                                            z10 = z18 != 0 ? k21Var2.E0 : k21Var2.C0;
                                        }
                                        boolean z19 = z10;
                                        boolean zG2 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                        Object objO9 = ra3Var5.O();
                                        if (zG2) {
                                            obj7 = lo8Var;
                                        } else {
                                            obj7 = lo8Var;
                                            obj8 = objO9;
                                            if (objO9 == obj7) {
                                            }
                                            n93 n93Var = (n93) obj8;
                                            zH2 = ra3Var5.h(u10Var2);
                                            Object objO10 = ra3Var5.O();
                                            if (!zH2 || objO10 == obj7) {
                                                i9 = 1;
                                                Object ls4Var = new ls4(u10Var2, i9);
                                                ra3Var5.k0(ls4Var);
                                                obj9 = ls4Var;
                                            } else {
                                                i9 = 1;
                                                obj9 = objO10;
                                            }
                                            x83 x83Var = (x83) obj9;
                                            zH3 = ra3Var5.h(u10Var2);
                                            Object objO11 = ra3Var5.O();
                                            obj10 = objO11;
                                            if (zH3 || objO11 == obj7) {
                                                Object ks4Var = new ks4(u10Var2, 4);
                                                ra3Var5.k0(ks4Var);
                                                obj10 = ks4Var;
                                            }
                                            obj11 = obj7;
                                            f1a.a(zBooleanValue, z18, pg1Var2, j3, z19, 1L, n93Var, x83Var, (z83) obj10, z9, ra3Var5, 1572864, 0);
                                            ra3Var3 = ra3Var5;
                                            g77 g77Var4 = k21.h1;
                                            k21VarA = v90.a();
                                            if (z14 ? !(k21Var2.B0 == k21VarA.B0 && k21Var2.C0 == k21VarA.C0 && k21Var2.D0 == k21VarA.D0 && k21Var2.E0 == k21VarA.E0) : !(k21Var2.x0 == k21VarA.x0 && k21Var2.y0 == k21VarA.y0 && k21Var2.z0 == k21VarA.z0 && k21Var2.A0 == k21VarA.A0)) {
                                                z11 = true;
                                            } else {
                                                if (z17) {
                                                    k21 k21VarA3 = v90.a();
                                                    if (z14 ? k21Var2.N0 != k21VarA3.N0 : k21Var2.M0 != k21VarA3.M0) {
                                                        z11 = true;
                                                    }
                                                }
                                                z11 = false;
                                            }
                                            zH4 = ra3Var3.h(u10Var2) | ra3Var3.g(z14);
                                            objO3 = ra3Var3.O();
                                            if (zH4) {
                                                final int i16 = 2;
                                                Object obj19 = new x83() { // from class: ss4
                                                    @Override // defpackage.x83
                                                    public final Object c() {
                                                        int i17 = i16;
                                                        rp1 rp1Var = null;
                                                        boolean z110 = z14;
                                                        u10 u10Var3 = u10Var2;
                                                        mm7 mm7Var = mm7.a;
                                                        switch (i17) {
                                                            case 0:
                                                                u10 u10Var4 = u10Var2;
                                                                u10Var4.getClass();
                                                                xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                                break;
                                                            case 1:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                                break;
                                                            default:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                                break;
                                                        }
                                                        return mm7Var;
                                                    }
                                                };
                                                ra3Var3.k0(obj19);
                                                obj12 = obj19;
                                            } else {
                                                obj12 = objO3;
                                                if (objO3 == obj11) {
                                                    final int i17 = 2;
                                                    Object obj110 = new x83() { // from class: ss4
                                                        @Override // defpackage.x83
                                                        public final Object c() {
                                                            int i18 = i17;
                                                            rp1 rp1Var = null;
                                                            boolean z110 = z14;
                                                            u10 u10Var3 = u10Var2;
                                                            mm7 mm7Var = mm7.a;
                                                            switch (i18) {
                                                                case 0:
                                                                    u10 u10Var4 = u10Var2;
                                                                    u10Var4.getClass();
                                                                    xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                                    break;
                                                                case 1:
                                                                    u10Var3.getClass();
                                                                    xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                                    break;
                                                                default:
                                                                    u10Var3.getClass();
                                                                    xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                                    break;
                                                            }
                                                            return mm7Var;
                                                        }
                                                    };
                                                    ra3Var3.k0(obj110);
                                                    obj12 = obj110;
                                                }
                                            }
                                            ln8.c(R.string.player_reset_colors, z11, (x83) obj12, ra3Var3, 6);
                                            z7 = false;
                                            ra3Var3.p(false);
                                            i7 = 1;
                                            ra3Var2 = ra3Var3;
                                        }
                                        Object fnVar = new fn(z14, u10Var2, 5);
                                        ra3Var5.k0(fnVar);
                                        obj8 = fnVar;
                                        n93 n93Var2 = (n93) obj8;
                                        zH2 = ra3Var5.h(u10Var2);
                                        Object objO12 = ra3Var5.O();
                                        if (zH2) {
                                            i9 = 1;
                                            Object ls4Var2 = new ls4(u10Var2, i9);
                                            ra3Var5.k0(ls4Var2);
                                            obj9 = ls4Var2;
                                        } else {
                                            i9 = 1;
                                            Object ls4Var3 = new ls4(u10Var2, i9);
                                            ra3Var5.k0(ls4Var3);
                                            obj9 = ls4Var3;
                                        }
                                        x83 x83Var2 = (x83) obj9;
                                        zH3 = ra3Var5.h(u10Var2);
                                        Object objO13 = ra3Var5.O();
                                        obj10 = objO13;
                                        if (zH3) {
                                            Object ks4Var2 = new ks4(u10Var2, 4);
                                            ra3Var5.k0(ks4Var2);
                                            obj10 = ks4Var2;
                                        } else {
                                            Object ks4Var3 = new ks4(u10Var2, 4);
                                            ra3Var5.k0(ks4Var3);
                                            obj10 = ks4Var3;
                                        }
                                        obj11 = obj7;
                                        f1a.a(zBooleanValue, z18, pg1Var2, j3, z19, 1L, n93Var2, x83Var2, (z83) obj10, z9, ra3Var5, 1572864, 0);
                                        ra3Var3 = ra3Var5;
                                        g77 g77Var5 = k21.h1;
                                        k21VarA = v90.a();
                                        if (z14 ? !(k21Var2.B0 == k21VarA.B0 && k21Var2.C0 == k21VarA.C0 && k21Var2.D0 == k21VarA.D0 && k21Var2.E0 == k21VarA.E0) : !(k21Var2.x0 == k21VarA.x0 && k21Var2.y0 == k21VarA.y0 && k21Var2.z0 == k21VarA.z0 && k21Var2.A0 == k21VarA.A0)) {
                                            z11 = true;
                                        } else {
                                            if (z17) {
                                                k21 k21VarA4 = v90.a();
                                                if (z14) {
                                                }
                                            }
                                            z11 = false;
                                        }
                                        zH4 = ra3Var3.h(u10Var2) | ra3Var3.g(z14);
                                        objO3 = ra3Var3.O();
                                        if (zH4) {
                                            obj12 = objO3;
                                            if (objO3 == obj11) {
                                                final int i18 = 2;
                                                Object obj111 = new x83() { // from class: ss4
                                                    @Override // defpackage.x83
                                                    public final Object c() {
                                                        int i19 = i18;
                                                        rp1 rp1Var = null;
                                                        boolean z110 = z14;
                                                        u10 u10Var3 = u10Var2;
                                                        mm7 mm7Var = mm7.a;
                                                        switch (i19) {
                                                            case 0:
                                                                u10 u10Var4 = u10Var2;
                                                                u10Var4.getClass();
                                                                xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                                break;
                                                            case 1:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                                break;
                                                            default:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                                break;
                                                        }
                                                        return mm7Var;
                                                    }
                                                };
                                                ra3Var3.k0(obj111);
                                                obj12 = obj111;
                                            }
                                        } else {
                                            final int i19 = 2;
                                            Object obj112 = new x83() { // from class: ss4
                                                @Override // defpackage.x83
                                                public final Object c() {
                                                    int i110 = i19;
                                                    rp1 rp1Var = null;
                                                    boolean z110 = z14;
                                                    u10 u10Var3 = u10Var2;
                                                    mm7 mm7Var = mm7.a;
                                                    switch (i110) {
                                                        case 0:
                                                            u10 u10Var4 = u10Var2;
                                                            u10Var4.getClass();
                                                            xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                            break;
                                                        case 1:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                            break;
                                                        default:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                            break;
                                                    }
                                                    return mm7Var;
                                                }
                                            };
                                            ra3Var3.k0(obj112);
                                            obj12 = obj112;
                                        }
                                        ln8.c(R.string.player_reset_colors, z11, (x83) obj12, ra3Var3, 6);
                                        z7 = false;
                                        ra3Var3.p(false);
                                        i7 = 1;
                                        ra3Var2 = ra3Var3;
                                    } else {
                                        z7 = false;
                                        int i20 = 2;
                                        ra3Var5.a0(-258214784);
                                        gr3 gr3Var = z14 ? k21Var2.H0 : k21Var2.I0;
                                        er3 er3Var = z14 ? k21Var2.F0 : k21Var2.G0;
                                        boolean zG3 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                        Object objO14 = ra3Var5.O();
                                        Object obj20 = objO14;
                                        if (zG3 || objO14 == lo8Var) {
                                            Object rs4Var5 = new rs4(z14, u10Var2, 1);
                                            ra3Var5.k0(rs4Var5);
                                            obj20 = rs4Var5;
                                        }
                                        z83 z83Var = (z83) obj20;
                                        boolean zG4 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                        Object objO15 = ra3Var5.O();
                                        Object obj21 = objO15;
                                        if (zG4 || objO15 == lo8Var) {
                                            Object rs4Var6 = new rs4(z14, u10Var2, i20);
                                            ra3Var5.k0(rs4Var6);
                                            obj21 = rs4Var6;
                                        }
                                        z83 z83Var2 = (z83) obj21;
                                        boolean zH9 = taa.h((z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c);
                                        iu0 iu0Var2 = (z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c;
                                        x4a.a(gr3Var, er3Var, null, z83Var, z83Var2, zH9, taa.h(iu0Var2) || taa.i(iu0Var2), ra3Var5, 384, 8);
                                        ra3 ra3Var6 = ra3Var5;
                                        int i21 = Build.VERSION.SDK_INT;
                                        if (i21 >= 33) {
                                            ra3Var6.a0(-257072589);
                                            boolean zH10 = taa.h((z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c);
                                            boolean zG5 = ra3Var6.g(zH10);
                                            Object objO16 = ra3Var6.O();
                                            Object obj22 = objO16;
                                            if (zG5 || objO16 == lo8Var) {
                                                Object objG = ro3.g(zH10);
                                                ra3Var6.k0(objG);
                                                obj22 = objG;
                                            }
                                            eh6 eh6Var = (eh6) obj22;
                                            int iOrdinal = (z14 ? k21Var2.U0 : k21Var2.V0).ordinal();
                                            boolean zG6 = ra3Var6.g(z14) | ra3Var6.h(u10Var2);
                                            Object objO17 = ra3Var6.O();
                                            Object obj23 = objO17;
                                            if (zG6 || objO17 == lo8Var) {
                                                Object rs4Var7 = new rs4(z14, u10Var2, i10);
                                                ra3Var6.k0(rs4Var7);
                                                obj23 = rs4Var7;
                                            }
                                            g58.b(eh6Var, iOrdinal, (z83) obj23, ra3Var6, 8);
                                            ra3Var6.p(false);
                                        } else {
                                            ra3Var6.a0(-256390279);
                                            ra3Var6.p(false);
                                        }
                                        int i22 = i21 >= 33 ? R.string.event_reset_style_effect : R.string.event_reset_style;
                                        g77 g77Var6 = k21.h1;
                                        k21 k21VarA5 = v90.a();
                                        boolean z20 = !z14 ? k21Var2.I0 == k21VarA5.I0 && k21Var2.G0 == k21VarA5.G0 && k21Var2.V0 == k21VarA5.V0 : k21Var2.H0 == k21VarA5.H0 && k21Var2.F0 == k21VarA5.F0 && k21Var2.U0 == k21VarA5.U0;
                                        boolean zH11 = ra3Var6.h(u10Var2) | ra3Var6.g(z14);
                                        Object objO18 = ra3Var6.O();
                                        if (zH11 || objO18 == lo8Var) {
                                            i8 = 1;
                                            Object obj24 = new x83() { // from class: ss4
                                                @Override // defpackage.x83
                                                public final Object c() {
                                                    int i110 = i8;
                                                    rp1 rp1Var = null;
                                                    boolean z110 = z14;
                                                    u10 u10Var3 = u10Var2;
                                                    mm7 mm7Var = mm7.a;
                                                    switch (i110) {
                                                        case 0:
                                                            u10 u10Var4 = u10Var2;
                                                            u10Var4.getClass();
                                                            xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                            break;
                                                        case 1:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                            break;
                                                        default:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                            break;
                                                    }
                                                    return mm7Var;
                                                }
                                            };
                                            ra3Var6.k0(obj24);
                                            obj6 = obj24;
                                        } else {
                                            i8 = 1;
                                            obj6 = objO18;
                                        }
                                        ln8.c(i22, z20, (x83) obj6, ra3Var6, 6);
                                        ra3Var6.p(false);
                                        i7 = i8;
                                        ra3Var2 = ra3Var6;
                                    }
                                    ra3Var2.p(z7);
                                    ra3Var4 = ra3Var2;
                                    z13 = i7;
                                }
                                ra3Var4.p(z13);
                            } else {
                                ra3Var5.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1572912, 56);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-847295702);
                    ra3Var.p(false);
                }
                o93Var2 = x19.a;
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
                o93Var2 = o93Var;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new lr0(u10Var, z4, o93Var2, i, i2);
            }
        }
        i5 |= 48;
        z2 = z;
        i3 = i5 | 384;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i3 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            pg1Var = (pg1) ra3Var.j(xq7.a);
            context = (Context) ra3Var.j(id.b);
            oy4VarC = a5a.c(u10Var.o, ra3Var);
            oy4 oy4VarC4 = a5a.c(u10Var.p, ra3Var);
            oy4VarC2 = a5a.c(u10Var.l, ra3Var);
            z6 = ((n31) oy4VarC.getValue()).b;
            k21Var = ((y31) oy4VarC4.getValue()).a;
            zF = ra3Var.f(k21Var);
            objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (zF) {
                objO = ym1.f(k21Var);
                ra3Var.k0(objO);
            } else {
                objO = ym1.f(k21Var);
                ra3Var.k0(objO);
            }
            list = (List) objO;
            zF2 = ra3Var.f(k21Var);
            objO2 = ra3Var.O();
            if (zF2) {
                objO2 = ym1.g(k21Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = ym1.g(k21Var);
                ra3Var.k0(objO2);
            }
            list2 = (List) objO2;
            num = ((n31) oy4VarC.getValue()).i;
            if (num == null) {
                i4 = (((n31) oy4VarC.getValue()).g * 10) + ((n31) oy4VarC.getValue()).h;
            } else {
                i4 = 100;
            }
            if (((n31) oy4VarC.getValue()).f) {
                ra3Var.a0(-581758567);
                ln4.b(Integer.valueOf(i4), nt6.p(nt6.c(iu4.b, 1.0f), 3), new g1(27), null, null, null, i29.c(-1683296205, new p93() { // from class: ts4
                    /* JADX WARN: Code duplicated, block: B:110:0x0259 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:111:0x025b  */
                    /* JADX WARN: Code duplicated, block: B:120:0x0271  */
                    /* JADX WARN: Code duplicated, block: B:123:0x0281  */
                    /* JADX WARN: Code duplicated, block: B:125:0x0285  */
                    /* JADX WARN: Code duplicated, block: B:252:0x04dc  */
                    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
                    /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
                    /* JADX WARN: Code duplicated, block: B:86:0x01e9  */
                    /* JADX WARN: Multi-variable type inference failed */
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
                    public final Object s(Object obj3, Object obj4, Object obj5, Object obj6) {
                        int i7;
                        boolean z7;
                        boolean z8;
                        boolean zH;
                        ra3 ra3Var2;
                        final int i8;
                        Object obj7;
                        boolean z9;
                        pg1 pg1Var2;
                        long j;
                        boolean z10;
                        Object obj8;
                        Object obj9;
                        boolean zH2;
                        int i9;
                        Object obj10;
                        boolean zH3;
                        Object obj11;
                        Object obj12;
                        ra3 ra3Var3;
                        k21 k21VarA;
                        boolean z11;
                        boolean zH4;
                        Object objO3;
                        Object obj13;
                        boolean z12;
                        boolean z13;
                        ra3 ra3Var4;
                        int iIntValue = ((Integer) obj4).intValue();
                        ra3 ra3Var5 = (ra3) obj5;
                        int iIntValue2 = ((Integer) obj6).intValue();
                        ((lk) obj3).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ra3Var5.d(iIntValue) ? 32 : 16;
                        }
                        if (ra3Var5.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            int i10 = 3;
                            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var5, 0);
                            int iHashCode = Long.hashCode(ra3Var5.T);
                            qk5 qk5VarL = ra3Var5.l();
                            lu4 lu4VarD = x29.d(ra3Var5, lu4VarP);
                            qk1.h.getClass();
                            ra3Var5.e0();
                            if (ra3Var5.S) {
                                ra3Var5.k(u64.M0);
                            } else {
                                ra3Var5.n0();
                            }
                            t58.e(m7a.a0, ra3Var5, hh1VarA);
                            t58.e(m7a.Z, ra3Var5, qk5VarL);
                            t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                            t58.d(ra3Var5);
                            t58.e(m7a.Y, ra3Var5, lu4VarD);
                            ra3Var5.a0(-260420464);
                            int i11 = 6;
                            if (iIntValue == 100) {
                                ra3Var5.a0(-260624724);
                                x19.a.h(ih1.a, ra3Var5, 6);
                                ra3Var5.p(false);
                                ra3Var5.p(false);
                                z13 = 1;
                                ra3Var4 = ra3Var5;
                            } else {
                                ra3Var5.a0(-260550727);
                                ra3Var5.p(false);
                                final boolean z14 = iIntValue / 10 == 0;
                                int i12 = iIntValue % 10;
                                k21 k21Var2 = k21Var;
                                final u10 u10Var2 = u10Var;
                                lo8 lo8Var = wk1.a;
                                if (i12 == 0) {
                                    i7 = 1;
                                    z7 = false;
                                    ra3Var5.a0(-260374647);
                                    List list3 = z14 ? list : list2;
                                    boolean z15 = list3 != null && list3.size() > 1;
                                    if (z15) {
                                        ra3Var5.a0(-839677880);
                                        k21Var2.getClass();
                                        long jL = z14 ? k21Var2.J0 : k21Var2.K0;
                                        List listF = z14 ? ym1.f(k21Var2) : ym1.g(k21Var2);
                                        if (listF != null) {
                                            jL = q39.l(jL, listF);
                                        }
                                        int i13 = (int) jL;
                                        boolean zG = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                        Object objO4 = ra3Var5.O();
                                        Object obj14 = objO4;
                                        if (zG || objO4 == lo8Var) {
                                            Object rs4Var = new rs4(z14, u10Var2, 5);
                                            ra3Var5.k0(rs4Var);
                                            obj14 = rs4Var;
                                        }
                                        tr0.b(list3, i13, (z83) obj14, 0, k21Var2.g1, ra3Var5, 0, 8);
                                        ra3Var5.p(false);
                                    } else {
                                        ra3Var5.a0(-259627175);
                                        ra3Var5.p(false);
                                    }
                                    dm1 dm1VarA = dm1.a(z14 ? ym1.h(k21Var2) : ym1.k(k21Var2), 0L, null, Boolean.FALSE, null, null, null, false, 4031);
                                    jq3 jq3Var = z14 ? k21Var2.Z0 : k21Var2.a1;
                                    boolean zH5 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                    Object objO5 = ra3Var5.O();
                                    Object obj15 = objO5;
                                    if (zH5 || objO5 == lo8Var) {
                                        Object rs4Var2 = new rs4(u10Var2, z14, i11);
                                        ra3Var5.k0(rs4Var2);
                                        obj15 = rs4Var2;
                                    }
                                    h79.b(dm1VarA, jq3Var, (z83) obj15, ra3Var5, 6);
                                    if (q39.k(dm1VarA, jq3Var) != jq3.V) {
                                        iu0 iu0Var = dm1VarA.c;
                                        iu0Var.getClass();
                                        if (!taa.g(iu0Var) || iu0Var == iu0.d0 || iu0Var == iu0.e0) {
                                            z8 = false;
                                        } else {
                                            z8 = true;
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                    float f = z14 ? k21Var2.X0 : k21Var2.Y0;
                                    boolean zH6 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                    Object objO6 = ra3Var5.O();
                                    Object obj16 = objO6;
                                    if (zH6 || objO6 == lo8Var) {
                                        Object rs4Var3 = new rs4(u10Var2, z14, false ? 1 : 0);
                                        ra3Var5.k0(rs4Var3);
                                        obj16 = rs4Var3;
                                    }
                                    q2a.a(z8, f, (z83) obj16, ra3Var5, 6);
                                    g77 g77Var = k21.h1;
                                    k21 k21VarA2 = v90.a();
                                    k21Var2.getClass();
                                    long j2 = z14 ? k21Var2.J0 : k21Var2.K0;
                                    List listF2 = z14 ? ym1.f(k21Var2) : ym1.g(k21Var2);
                                    if (listF2 != null) {
                                        zH = q39.h(j2, listF2);
                                    } else {
                                        zH = j2 == 0 || j2 == -1;
                                    }
                                    boolean z16 = !zH || (!z14 ? k21Var2.a1 == k21VarA2.a1 && k21Var2.Y0 == k21VarA2.Y0 : k21Var2.Z0 == k21VarA2.Z0 && k21Var2.X0 == k21VarA2.X0);
                                    boolean zH7 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                    Object objO7 = ra3Var5.O();
                                    Object obj17 = objO7;
                                    if (zH7 || objO7 == lo8Var) {
                                        final int i14 = false ? 1 : 0;
                                        Object obj18 = new x83() { // from class: ss4
                                            @Override // defpackage.x83
                                            public final Object c() {
                                                int i110 = i14;
                                                rp1 rp1Var = null;
                                                boolean z110 = z14;
                                                u10 u10Var3 = u10Var2;
                                                mm7 mm7Var = mm7.a;
                                                switch (i110) {
                                                    case 0:
                                                        u10 u10Var4 = u10Var2;
                                                        u10Var4.getClass();
                                                        xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                        break;
                                                    case 1:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                        break;
                                                    default:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        };
                                        ra3Var5.k0(obj18);
                                        obj17 = obj18;
                                    }
                                    ln8.c(R.string.event_reset_content, z16, (x83) obj17, ra3Var5, 6);
                                    ln8.a(6, ra3Var5, (z15 || q39.a(dm1VarA).b() > 1 || z16) ? false : true);
                                    ra3Var5.p(false);
                                    ra3Var2 = ra3Var5;
                                } else if (i12 != 1) {
                                    ra3Var5.a0(-255900355);
                                    boolean z17 = z5;
                                    if (z17) {
                                        if (z14 ? k21Var2.M0 : k21Var2.N0) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                    } else {
                                        z9 = false;
                                    }
                                    int i15 = 4;
                                    pg1 pg1Var3 = pg1Var;
                                    boolean z18 = z6;
                                    if (z17) {
                                        ra3Var5.a0(-839530742);
                                        if (z14) {
                                            g77 g77Var2 = k21.h1;
                                            z12 = v90.a().M0;
                                        } else {
                                            g77 g77Var3 = k21.h1;
                                            z12 = v90.a().N0;
                                        }
                                        long jB = hw4.b(-7354470);
                                        Context context2 = context;
                                        long jI = z14 ? ym1.i(k21Var2, context2, pg1Var3, z18) : ym1.j(k21Var2, context2, pg1Var3, z18);
                                        boolean zH8 = ra3Var5.h(u10Var2) | ra3Var5.g(z14);
                                        Object objO8 = ra3Var5.O();
                                        Object obj19 = objO8;
                                        if (zH8 || objO8 == lo8Var) {
                                            Object rs4Var4 = new rs4(u10Var2, z14, i15);
                                            ra3Var5.k0(rs4Var4);
                                            obj19 = rs4Var4;
                                        }
                                        pg1Var2 = pg1Var3;
                                        mt9.h(z9, z12, jB, jI, R.string.player_background_cover, (z83) obj19, ra3Var5, 384, 0);
                                        ra3Var5.p(false);
                                    } else {
                                        pg1Var2 = pg1Var3;
                                        ra3Var5.a0(-255094727);
                                        ra3Var5.p(false);
                                    }
                                    boolean zBooleanValue = ((Boolean) oy4VarC2.getValue()).booleanValue();
                                    if (z14) {
                                        j = z18 != 0 ? k21Var2.z0 : k21Var2.x0;
                                    } else {
                                        j = z18 != 0 ? k21Var2.D0 : k21Var2.B0;
                                    }
                                    long j3 = j;
                                    if (z14) {
                                        z10 = z18 != 0 ? k21Var2.A0 : k21Var2.y0;
                                    } else {
                                        z10 = z18 != 0 ? k21Var2.E0 : k21Var2.C0;
                                    }
                                    boolean z19 = z10;
                                    boolean zG2 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                    Object objO9 = ra3Var5.O();
                                    if (zG2) {
                                        obj8 = lo8Var;
                                    } else {
                                        obj8 = lo8Var;
                                        obj9 = objO9;
                                        if (objO9 == obj8) {
                                        }
                                        n93 n93Var2 = (n93) obj9;
                                        zH2 = ra3Var5.h(u10Var2);
                                        Object objO12 = ra3Var5.O();
                                        if (!zH2 || objO12 == obj8) {
                                            i9 = 1;
                                            Object ls4Var3 = new ls4(u10Var2, i9);
                                            ra3Var5.k0(ls4Var3);
                                            obj10 = ls4Var3;
                                        } else {
                                            i9 = 1;
                                            obj10 = objO12;
                                        }
                                        x83 x83Var2 = (x83) obj10;
                                        zH3 = ra3Var5.h(u10Var2);
                                        Object objO13 = ra3Var5.O();
                                        obj11 = objO13;
                                        if (zH3 || objO13 == obj8) {
                                            Object ks4Var3 = new ks4(u10Var2, 4);
                                            ra3Var5.k0(ks4Var3);
                                            obj11 = ks4Var3;
                                        }
                                        obj12 = obj8;
                                        f1a.a(zBooleanValue, z18, pg1Var2, j3, z19, 1L, n93Var2, x83Var2, (z83) obj11, z9, ra3Var5, 1572864, 0);
                                        ra3Var3 = ra3Var5;
                                        g77 g77Var5 = k21.h1;
                                        k21VarA = v90.a();
                                        if (z14 ? !(k21Var2.B0 == k21VarA.B0 && k21Var2.C0 == k21VarA.C0 && k21Var2.D0 == k21VarA.D0 && k21Var2.E0 == k21VarA.E0) : !(k21Var2.x0 == k21VarA.x0 && k21Var2.y0 == k21VarA.y0 && k21Var2.z0 == k21VarA.z0 && k21Var2.A0 == k21VarA.A0)) {
                                            z11 = true;
                                        } else {
                                            if (z17) {
                                                k21 k21VarA4 = v90.a();
                                                if (z14 ? k21Var2.N0 != k21VarA4.N0 : k21Var2.M0 != k21VarA4.M0) {
                                                    z11 = true;
                                                }
                                            }
                                            z11 = false;
                                        }
                                        zH4 = ra3Var3.h(u10Var2) | ra3Var3.g(z14);
                                        objO3 = ra3Var3.O();
                                        if (zH4) {
                                            final int i19 = 2;
                                            Object obj112 = new x83() { // from class: ss4
                                                @Override // defpackage.x83
                                                public final Object c() {
                                                    int i110 = i19;
                                                    rp1 rp1Var = null;
                                                    boolean z110 = z14;
                                                    u10 u10Var3 = u10Var2;
                                                    mm7 mm7Var = mm7.a;
                                                    switch (i110) {
                                                        case 0:
                                                            u10 u10Var4 = u10Var2;
                                                            u10Var4.getClass();
                                                            xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                            break;
                                                        case 1:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                            break;
                                                        default:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                            break;
                                                    }
                                                    return mm7Var;
                                                }
                                            };
                                            ra3Var3.k0(obj112);
                                            obj13 = obj112;
                                        } else {
                                            obj13 = objO3;
                                            if (objO3 == obj12) {
                                                final int i110 = 2;
                                                Object obj113 = new x83() { // from class: ss4
                                                    @Override // defpackage.x83
                                                    public final Object c() {
                                                        int i111 = i110;
                                                        rp1 rp1Var = null;
                                                        boolean z110 = z14;
                                                        u10 u10Var3 = u10Var2;
                                                        mm7 mm7Var = mm7.a;
                                                        switch (i111) {
                                                            case 0:
                                                                u10 u10Var4 = u10Var2;
                                                                u10Var4.getClass();
                                                                xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                                break;
                                                            case 1:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                                break;
                                                            default:
                                                                u10Var3.getClass();
                                                                xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                                break;
                                                        }
                                                        return mm7Var;
                                                    }
                                                };
                                                ra3Var3.k0(obj113);
                                                obj13 = obj113;
                                            }
                                        }
                                        ln8.c(R.string.player_reset_colors, z11, (x83) obj13, ra3Var3, 6);
                                        z7 = false;
                                        ra3Var3.p(false);
                                        i7 = 1;
                                        ra3Var2 = ra3Var3;
                                    }
                                    Object fnVar = new fn(z14, u10Var2, 5);
                                    ra3Var5.k0(fnVar);
                                    obj9 = fnVar;
                                    n93 n93Var3 = (n93) obj9;
                                    zH2 = ra3Var5.h(u10Var2);
                                    Object objO14 = ra3Var5.O();
                                    if (zH2) {
                                        i9 = 1;
                                        Object ls4Var4 = new ls4(u10Var2, i9);
                                        ra3Var5.k0(ls4Var4);
                                        obj10 = ls4Var4;
                                    } else {
                                        i9 = 1;
                                        Object ls4Var5 = new ls4(u10Var2, i9);
                                        ra3Var5.k0(ls4Var5);
                                        obj10 = ls4Var5;
                                    }
                                    x83 x83Var3 = (x83) obj10;
                                    zH3 = ra3Var5.h(u10Var2);
                                    Object objO15 = ra3Var5.O();
                                    obj11 = objO15;
                                    if (zH3) {
                                        Object ks4Var4 = new ks4(u10Var2, 4);
                                        ra3Var5.k0(ks4Var4);
                                        obj11 = ks4Var4;
                                    } else {
                                        Object ks4Var5 = new ks4(u10Var2, 4);
                                        ra3Var5.k0(ks4Var5);
                                        obj11 = ks4Var5;
                                    }
                                    obj12 = obj8;
                                    f1a.a(zBooleanValue, z18, pg1Var2, j3, z19, 1L, n93Var3, x83Var3, (z83) obj11, z9, ra3Var5, 1572864, 0);
                                    ra3Var3 = ra3Var5;
                                    g77 g77Var6 = k21.h1;
                                    k21VarA = v90.a();
                                    if (z14 ? !(k21Var2.B0 == k21VarA.B0 && k21Var2.C0 == k21VarA.C0 && k21Var2.D0 == k21VarA.D0 && k21Var2.E0 == k21VarA.E0) : !(k21Var2.x0 == k21VarA.x0 && k21Var2.y0 == k21VarA.y0 && k21Var2.z0 == k21VarA.z0 && k21Var2.A0 == k21VarA.A0)) {
                                        z11 = true;
                                    } else {
                                        if (z17) {
                                            k21 k21VarA5 = v90.a();
                                            if (z14) {
                                            }
                                        }
                                        z11 = false;
                                    }
                                    zH4 = ra3Var3.h(u10Var2) | ra3Var3.g(z14);
                                    objO3 = ra3Var3.O();
                                    if (zH4) {
                                        obj13 = objO3;
                                        if (objO3 == obj12) {
                                            final int i111 = 2;
                                            Object obj114 = new x83() { // from class: ss4
                                                @Override // defpackage.x83
                                                public final Object c() {
                                                    int i112 = i111;
                                                    rp1 rp1Var = null;
                                                    boolean z110 = z14;
                                                    u10 u10Var3 = u10Var2;
                                                    mm7 mm7Var = mm7.a;
                                                    switch (i112) {
                                                        case 0:
                                                            u10 u10Var4 = u10Var2;
                                                            u10Var4.getClass();
                                                            xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                            break;
                                                        case 1:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                            break;
                                                        default:
                                                            u10Var3.getClass();
                                                            xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                            break;
                                                    }
                                                    return mm7Var;
                                                }
                                            };
                                            ra3Var3.k0(obj114);
                                            obj13 = obj114;
                                        }
                                    } else {
                                        final int i112 = 2;
                                        Object obj115 = new x83() { // from class: ss4
                                            @Override // defpackage.x83
                                            public final Object c() {
                                                int i113 = i112;
                                                rp1 rp1Var = null;
                                                boolean z110 = z14;
                                                u10 u10Var3 = u10Var2;
                                                mm7 mm7Var = mm7.a;
                                                switch (i113) {
                                                    case 0:
                                                        u10 u10Var4 = u10Var2;
                                                        u10Var4.getClass();
                                                        xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                        break;
                                                    case 1:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                        break;
                                                    default:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        };
                                        ra3Var3.k0(obj115);
                                        obj13 = obj115;
                                    }
                                    ln8.c(R.string.player_reset_colors, z11, (x83) obj13, ra3Var3, 6);
                                    z7 = false;
                                    ra3Var3.p(false);
                                    i7 = 1;
                                    ra3Var2 = ra3Var3;
                                } else {
                                    z7 = false;
                                    int i20 = 2;
                                    ra3Var5.a0(-258214784);
                                    gr3 gr3Var = z14 ? k21Var2.H0 : k21Var2.I0;
                                    er3 er3Var = z14 ? k21Var2.F0 : k21Var2.G0;
                                    boolean zG3 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                    Object objO16 = ra3Var5.O();
                                    Object obj20 = objO16;
                                    if (zG3 || objO16 == lo8Var) {
                                        Object rs4Var5 = new rs4(z14, u10Var2, 1);
                                        ra3Var5.k0(rs4Var5);
                                        obj20 = rs4Var5;
                                    }
                                    z83 z83Var = (z83) obj20;
                                    boolean zG4 = ra3Var5.g(z14) | ra3Var5.h(u10Var2);
                                    Object objO17 = ra3Var5.O();
                                    Object obj21 = objO17;
                                    if (zG4 || objO17 == lo8Var) {
                                        Object rs4Var6 = new rs4(z14, u10Var2, i20);
                                        ra3Var5.k0(rs4Var6);
                                        obj21 = rs4Var6;
                                    }
                                    z83 z83Var2 = (z83) obj21;
                                    boolean zH9 = taa.h((z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c);
                                    iu0 iu0Var2 = (z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c;
                                    x4a.a(gr3Var, er3Var, null, z83Var, z83Var2, zH9, taa.h(iu0Var2) || taa.i(iu0Var2), ra3Var5, 384, 8);
                                    ra3 ra3Var6 = ra3Var5;
                                    int i21 = Build.VERSION.SDK_INT;
                                    if (i21 >= 33) {
                                        ra3Var6.a0(-257072589);
                                        boolean zH10 = taa.h((z14 ? ym1.h(k21Var2) : ym1.k(k21Var2)).c);
                                        boolean zG5 = ra3Var6.g(zH10);
                                        Object objO18 = ra3Var6.O();
                                        Object obj22 = objO18;
                                        if (zG5 || objO18 == lo8Var) {
                                            Object objG = ro3.g(zH10);
                                            ra3Var6.k0(objG);
                                            obj22 = objG;
                                        }
                                        eh6 eh6Var = (eh6) obj22;
                                        int iOrdinal = (z14 ? k21Var2.U0 : k21Var2.V0).ordinal();
                                        boolean zG6 = ra3Var6.g(z14) | ra3Var6.h(u10Var2);
                                        Object objO19 = ra3Var6.O();
                                        Object obj23 = objO19;
                                        if (zG6 || objO19 == lo8Var) {
                                            Object rs4Var7 = new rs4(z14, u10Var2, i10);
                                            ra3Var6.k0(rs4Var7);
                                            obj23 = rs4Var7;
                                        }
                                        g58.b(eh6Var, iOrdinal, (z83) obj23, ra3Var6, 8);
                                        ra3Var6.p(false);
                                    } else {
                                        ra3Var6.a0(-256390279);
                                        ra3Var6.p(false);
                                    }
                                    int i22 = i21 >= 33 ? R.string.event_reset_style_effect : R.string.event_reset_style;
                                    g77 g77Var7 = k21.h1;
                                    k21 k21VarA6 = v90.a();
                                    boolean z20 = !z14 ? k21Var2.I0 == k21VarA6.I0 && k21Var2.G0 == k21VarA6.G0 && k21Var2.V0 == k21VarA6.V0 : k21Var2.H0 == k21VarA6.H0 && k21Var2.F0 == k21VarA6.F0 && k21Var2.U0 == k21VarA6.U0;
                                    boolean zH11 = ra3Var6.h(u10Var2) | ra3Var6.g(z14);
                                    Object objO110 = ra3Var6.O();
                                    if (zH11 || objO110 == lo8Var) {
                                        i8 = 1;
                                        Object obj24 = new x83() { // from class: ss4
                                            @Override // defpackage.x83
                                            public final Object c() {
                                                int i113 = i8;
                                                rp1 rp1Var = null;
                                                boolean z110 = z14;
                                                u10 u10Var3 = u10Var2;
                                                mm7 mm7Var = mm7.a;
                                                switch (i113) {
                                                    case 0:
                                                        u10 u10Var4 = u10Var2;
                                                        u10Var4.getClass();
                                                        xq7.I(u10Var4, new o10(u10Var4, z14, -1L, null));
                                                        break;
                                                    case 1:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 1));
                                                        break;
                                                    default:
                                                        u10Var3.getClass();
                                                        xq7.I(u10Var3, new n10(u10Var3, z110, rp1Var, 0));
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        };
                                        ra3Var6.k0(obj24);
                                        obj7 = obj24;
                                    } else {
                                        i8 = 1;
                                        obj7 = objO110;
                                    }
                                    ln8.c(i22, z20, (x83) obj7, ra3Var6, 6);
                                    ra3Var6.p(false);
                                    i7 = i8;
                                    ra3Var2 = ra3Var6;
                                }
                                ra3Var2.p(z7);
                                ra3Var4 = ra3Var2;
                                z13 = i7;
                            }
                            ra3Var4.p(z13);
                        } else {
                            ra3Var5.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 1572912, 56);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-847295702);
                ra3Var.p(false);
            }
            o93Var2 = x19.a;
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
            o93Var2 = o93Var;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new lr0(u10Var, z4, o93Var2, i, i2);
        }
    }

    public static final void c(int i, boolean z, x83 x83Var, ra3 ra3Var, int i2) {
        x83Var.getClass();
        ra3Var.c0(-429152570);
        int i3 = (ra3Var.d(i) ? 32 : 16) | i2 | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            o58.a(ih1.a, z, null, i29.c(179043074, new t71(i, 3, x83Var), ra3Var), ra3Var, 3078 | ((i3 >> 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ky(i, i2, 3, x83Var, z);
        }
    }

    public static final void d(u10 u10Var, ra3 ra3Var, int i) {
        u10Var.getClass();
        ra3Var.c0(1677827347);
        int i2 = 2;
        int i3 = (ra3Var.h(u10Var) ? 4 : 2) | i | 48;
        boolean z = true;
        int i4 = 3;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            oy4 oy4VarC = a5a.c(u10Var.o, ra3Var);
            int i5 = ((n31) oy4VarC.getValue()).h;
            Integer num = ((n31) oy4VarC.getValue()).i;
            pd4 pd4VarB = pv2.b(false, false);
            int i6 = i3 & 14;
            boolean z2 = i6 == 4 || ra3Var.h(u10Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new ks4(u10Var, i2);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            if (i6 != 4 && !ra3Var.h(u10Var)) {
                z = false;
            }
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new ks4(u10Var, i4);
                ra3Var.k0(objO2);
            }
            pv2.a(i5, num, pd4VarB, z83Var, (z83) objO2, null, ra3Var, 0, 32);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new js4(u10Var, i, i4);
        }
    }

    public static final lu4 e(lu4 lu4Var, mo6 mo6Var) {
        return j89.c(lu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mo6Var, true, null, 1042431);
    }

    public static final lu4 f(lu4 lu4Var) {
        return j89.c(lu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, null, 1044479);
    }

    public static final boolean g(long j, long j2) {
        return j == j2;
    }
}
