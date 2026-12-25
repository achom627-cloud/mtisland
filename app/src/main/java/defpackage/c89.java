package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c89 {
    public static final void a(final long j, final long j2, final long j3, final float f, final float f2, final int i, final float f3, final z83 z83Var, final z83 z83Var2, final float f4, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        float f5;
        int i5;
        zg5 zg5Var;
        Object obj;
        be1 be1Var;
        final oy4 oy4Var;
        final oy4 oy4Var2;
        int i6;
        ra3 ra3Var2;
        oy4 oy4Var3;
        final zg5 zg5Var2;
        float f6;
        oy4 oy4Var4;
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var.c0(-1782522208);
        int i7 = i2 & 6;
        iu4 iu4Var = iu4.b;
        if (i7 == 0) {
            i4 = (ra3Var.f(iu4Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.e(j3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var.c(f2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i4 |= ra3Var.d(i) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= ra3Var.c(0.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= ra3Var.c(1.0f) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            f5 = f3;
            i4 |= ra3Var.c(f5) ? 536870912 : 268435456;
        } else {
            f5 = f3;
        }
        if ((i3 & 6) == 0) {
            i5 = (ra3Var.h(z83Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ra3Var.h(z83Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ra3Var.c(f4) ? 256 : 128;
        }
        if (ra3Var.R(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            final dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var5 = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var6 = (oy4) objO2;
            bv6 bv6Var = (bv6) oy4Var6.getValue();
            int i8 = i4;
            qz6 qz6VarB = wj.b(f5, u2a.e(1.0f, bv6Var != null ? bv6Var.d() : false ? 10000.0f : 1500.0f, null, 4), null, ra3Var, (i8 >> 27) & 14, 28);
            if (i == -1) {
                ra3Var.a0(-142532067);
                ra3Var.p(false);
                zg5Var = null;
            } else {
                ra3Var.a0(688139197);
                zg5 zg5VarB = r89.b(i, ra3Var, (i8 >> 18) & 14);
                ra3Var.p(false);
                zg5Var = zg5VarB;
            }
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(0);
                ra3Var.k0(objO3);
            }
            final oy4 oy4Var7 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var8 = (oy4) objO4;
            boolean zF = ra3Var.f(dc2Var);
            Object objO5 = ra3Var.O();
            if (zF || objO5 == lo8Var) {
                objO5 = Float.valueOf(dc2Var.C(48.0f));
                ra3Var.k0(objO5);
            }
            final float fFloatValue = ((Number) objO5).floatValue();
            final zg5 zg5Var3 = zg5Var;
            final qz6 qz6VarB2 = wj.b(((Boolean) oy4Var8.getValue()).booleanValue() ? 1.0f : 0.0f, u2a.f(300, 0, null, 6), null, ra3Var, 48, 28);
            bv6 bv6Var2 = (bv6) oy4Var6.getValue();
            final long jA = ee9.a(bv6Var2 != null ? bv6Var2.d() : false ? 2.0f : 4.0f, (2.0f * f2) + f);
            lu4 lu4VarK = ze9.k(iu4Var, 8.0f, 0.0f, 2);
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = new sh(oy4Var7, 10);
                ra3Var.k0(objO6);
            }
            lu4 lu4VarC = ld9.c(lu4VarK, (z83) objO6);
            float fFloatValue2 = ((Number) qz6VarB.getValue()).floatValue();
            be1 be1Var2 = new be1(0.0f, 1.0f);
            int i9 = i5 & 112;
            boolean zH = ra3Var.h(zg5Var3) | (i9 == 32) | ra3Var.c(fFloatValue) | ((i5 & 14) == 4);
            Object objO7 = ra3Var.O();
            if (zH || objO7 == lo8Var) {
                be1Var = be1Var2;
                oy4Var = oy4Var8;
                oy4Var2 = oy4Var6;
                i6 = i9;
                ra3Var2 = ra3Var;
                obj = new z83() { // from class: fu1
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        Float f7 = (Float) obj2;
                        f7.getClass();
                        Boolean bool = Boolean.TRUE;
                        oy4Var5.setValue(bool);
                        z83Var2.n(bool);
                        c89.b(oy4Var7, zg5Var3, oy4Var2, fFloatValue, oy4Var);
                        z83Var.n(f7);
                        return mm7.a;
                    }
                };
                oy4Var3 = oy4Var7;
                zg5Var2 = zg5Var3;
                f6 = fFloatValue;
                oy4Var4 = oy4Var5;
                ra3Var2.k0(obj);
            } else {
                oy4Var3 = oy4Var7;
                ra3Var2 = ra3Var;
                zg5Var2 = zg5Var3;
                i6 = i9;
                be1Var = be1Var2;
                obj = objO7;
                oy4Var4 = oy4Var5;
                oy4Var = oy4Var8;
                oy4Var2 = oy4Var6;
                f6 = fFloatValue;
            }
            z83 z83Var3 = (z83) obj;
            boolean z = i6 == 32;
            Object objO8 = ra3Var2.O();
            if (z || objO8 == lo8Var) {
                objO8 = new up0(15, oy4Var4, z83Var2);
                ra3Var2.k0(objO8);
            }
            final zg5 zg5Var4 = zg5Var2;
            ij1 ij1VarC = i29.c(-769586787, new o93() { // from class: gu1
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((bv6) obj2).getClass();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        long j4 = j;
                        long j5 = jA;
                        cba.a(j5, i29.c(1949118904, new ju1(j4, j5, 0, (byte) 0), ra3Var3), i29.c(-1475026793, new ku1(zg5Var4, qz6VarB2, dc2Var, f4, j2), ra3Var3), ra3Var3, 432);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var2);
            ra3 ra3Var3 = ra3Var2;
            final oy4 oy4Var9 = oy4Var3;
            final oy4 oy4Var10 = oy4Var2;
            final oy4 oy4Var11 = oy4Var;
            final float f7 = f6;
            ru6.b(fFloatValue2, z83Var3, lu4VarC, false, (x83) objO8, null, null, be1Var, 0, ij1VarC, i29.c(1799079583, new o93() { // from class: hu1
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
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    bv6 bv6Var3 = (bv6) obj2;
                    ra3 ra3Var4 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    bv6Var3.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ra3Var4.f(bv6Var3) : ra3Var4.h(bv6Var3) ? 4 : 2;
                    }
                    int i10 = iIntValue;
                    if (ra3Var4.R(i10 & 1, (i10 & 19) != 18)) {
                        oy4 oy4Var12 = oy4Var10;
                        oy4Var12.setValue(bv6Var3);
                        oy4 oy4Var13 = oy4Var9;
                        zg5 zg5Var5 = zg5Var2;
                        float f8 = f7;
                        oy4 oy4Var14 = oy4Var11;
                        c89.b(oy4Var13, zg5Var5, oy4Var12, f8, oy4Var14);
                        hu6 hu6Var = hu6.a;
                        lu4 lu4VarE = nt6.e(iu4.b, f);
                        long j4 = j;
                        long j5 = j3;
                        xt6 xt6VarG = hu6.g(j4, j4, j5, j5, ra3Var4, 1008);
                        boolean zH2 = ra3Var4.h(zg5Var5);
                        float f9 = f4;
                        boolean zC = zH2 | ra3Var4.c(f9) | ra3Var4.e(j4);
                        qz6 qz6Var = qz6VarB2;
                        boolean zF2 = zC | ra3Var4.f(qz6Var);
                        Object objO9 = ra3Var4.O();
                        if (zF2 || objO9 == wk1.a) {
                            ku1 ku1Var = new ku1(oy4Var14, zg5Var5, f9, j4, qz6Var);
                            ra3Var4.k0(ku1Var);
                            objO9 = ku1Var;
                        }
                        hu6Var.d(bv6Var3, 12.0f, lu4VarE, xt6VarG, (n93) objO9, null, 6.0f, ra3Var4, 918555704 | (i10 & 14));
                    } else {
                        ra3Var4.U();
                    }
                    return mm7.a;
                }
            }, ra3Var3), ra3Var3, 805306368, 360);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: iu1
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i2 | 1);
                    int iJ2 = hv9.j(i3);
                    c89.a(j, j2, j3, f, f2, i, f3, z83Var, z83Var2, f4, (ra3) obj2, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(oy4 oy4Var, zg5 zg5Var, oy4 oy4Var2, float f, oy4 oy4Var3) {
        int iIntValue = ((Number) oy4Var.getValue()).intValue();
        if (iIntValue <= 0 || zg5Var == null) {
            return;
        }
        bv6 bv6Var = (bv6) oy4Var2.getValue();
        float f2 = iIntValue;
        if (f2 - ((bv6Var != null ? bv6Var.c() : 0.0f) * f2) < f) {
            oy4Var3.setValue(Boolean.TRUE);
        } else {
            oy4Var3.setValue(Boolean.FALSE);
        }
    }

    public static final lu4 c(lu4 lu4Var, boolean z, nx4 nx4Var) {
        return lu4Var.c(z ? new f53(nx4Var) : iu4.b);
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        ev2.o(str);
    }

    public static void f(int i, String str, boolean z) {
        if (z) {
            return;
        }
        ev2.o(d89.j(str, Integer.valueOf(i)));
    }

    public static void g(boolean z, String str, long j) {
        if (z) {
            return;
        }
        ev2.o(d89.j(str, Long.valueOf(j)));
    }

    public static void h(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        ev2.o(d89.j(str, obj));
    }

    public static void i(boolean z, String str, Object obj, Serializable serializable) {
        if (z) {
            return;
        }
        ev2.o(d89.j(str, obj, serializable));
    }

    public static void j(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void k(String str, boolean z) {
        if (z) {
            return;
        }
        ev2.r(str);
    }

    public static void l(Object obj, String str, boolean z) {
        if (z) {
            return;
        }
        ev2.r(d89.j(str, obj));
    }

    public static void m(boolean z, Object obj, yf8 yf8Var) {
        if (z) {
            return;
        }
        ev2.r(d89.j("%s -> %s", obj, yf8Var));
    }

    public static void n(Object obj, String str) {
        if (obj != null) {
            return;
        }
        b66.d(str);
    }

    public static void o(int i, int i2) {
        String strJ;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strJ = d89.j("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                strJ = d89.j("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strJ);
        }
    }

    public static void p(int i, int i2) {
        if (i < 0 || i > i2) {
            ev2.j(r(i, i2, "index"));
        }
    }

    public static void q(int i, int i2, int i3) {
        String strR;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strR = r(i, i3, "start index");
            } else {
                strR = (i2 < 0 || i2 > i3) ? r(i2, i3, "end index") : d89.j("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strR);
        }
    }

    public static String r(int i, int i2, String str) {
        if (i < 0) {
            return d89.j("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return d89.j("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }

    public abstract x16 d();
}
