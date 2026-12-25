package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z6a {
    public static kt3 a;

    public static final void a(final lu4 lu4Var, final sq6 sq6Var, final x83 x83Var, final float f, final boolean z, final boolean z2, final n93 n93Var, final n93 n93Var2, final mo6 mo6Var, final long j, final long j2, final float f2, final ij1 ij1Var, ra3 ra3Var, final int i) {
        Object e5Var;
        Object obj;
        Object obj2;
        ra3Var.c0(57000307);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(sq6Var) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128) | (ra3Var.c(f) ? 2048 : 1024) | (ra3Var.g(z) ? 16384 : 8192) | (ra3Var.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(n93Var) ? 1048576 : 524288) | (ra3Var.h(n93Var2) ? 8388608 : 4194304) | (ra3Var.f(mo6Var) ? 67108864 : 33554432) | (ra3Var.e(j) ? 536870912 : 268435456);
        int i3 = (ra3Var.e(j2) ? 4 : 2) | (ra3Var.c(f2) ? 32 : 16) | 384 | (ra3Var.h(ij1Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 1171) == 1170) ? false : true)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            dx5 dx5Var = jn4.a;
            Object objF = ((hn4) ra3Var.j(dx5Var)).d.f();
            Object objE = ((hn4) ra3Var.j(dx5Var)).d.e();
            Object objF2 = ((hn4) ra3Var.j(dx5Var)).d.f();
            int i4 = (i2 & 112) ^ 48;
            boolean zH = ((i4 > 32 && ra3Var.f(sq6Var)) || (i2 & 48) == 32) | ra3Var.h(objF) | ra3Var.h(objE) | ra3Var.h(objF2);
            Object objO = ra3Var.O();
            Object obj3 = wk1.a;
            if (zH || objO == obj3) {
                obj = obj3;
                obj2 = sq6Var;
                e5Var = new e5(obj2, objF, objE, objF2, 3);
                ra3Var.k0(e5Var);
            } else {
                e5Var = objO;
                obj = obj3;
                obj2 = sq6Var;
            }
            f79.g((x83) e5Var, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = pk4.a(0.0f);
                ra3Var.k0(objO2);
            }
            lj ljVar = (lj) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = f79.j(ra3Var);
                ra3Var.k0(objO3);
            }
            Object obj4 = (gr1) objO3;
            boolean zH2 = ra3Var.h(obj4) | ((i4 > 32 && ra3Var.f(obj2)) || (r17 & 48) == 32) | ra3Var.h(ljVar) | ((r17 & 896) == 256);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == obj) {
                Object xdVar = new xd(obj2, obj4, (Object) ljVar, x83Var, 2);
                ra3Var.k0(xdVar);
                objO4 = xdVar;
            }
            Object obj5 = (x83) objO4;
            boolean z3 = z2 && sq6Var.e();
            boolean zH3 = ra3Var.h(ljVar) | ra3Var.f(obj5);
            Object objO5 = ra3Var.O();
            if (zH3 || objO5 == obj) {
                objO5 = new q(obj5, ljVar, null, 13);
                ra3Var.k0(objO5);
            }
            a5a.a(z3, (n93) objO5, ra3Var, 0);
            int i5 = r17 >> 6;
            int i6 = ((r17 << 3) & 524272) | (3670016 & i5) | (i5 & 29360128);
            int i7 = i3 << 24;
            int i8 = i6 | (234881024 & i7) | (i7 & 1879048192);
            int i9 = i2 >> 15;
            b(((Number) ljVar.e()).floatValue(), lu4Var, sq6Var, x83Var, f, z, mo6Var, j, j2, f2, n93Var, n93Var2, ij1Var, ra3Var, i8, (i9 & 896) | (i9 & 112) | 6 | (i3 & 7168));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(sq6Var, x83Var, f, z, z2, n93Var, n93Var2, mo6Var, j, j2, f2, ij1Var, i) { // from class: s60
                public final /* synthetic */ sq6 V;
                public final /* synthetic */ x83 W;
                public final /* synthetic */ float X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ n93 a0;
                public final /* synthetic */ n93 b0;
                public final /* synthetic */ mo6 c0;
                public final /* synthetic */ long d0;
                public final /* synthetic */ long e0;
                public final /* synthetic */ float f0;
                public final /* synthetic */ ij1 g0;

                @Override // defpackage.n93
                public final Object k(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iJ = hv9.j(1);
                    z6a.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, (ra3) obj6, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final float f, final lu4 lu4Var, final sq6 sq6Var, final x83 x83Var, final float f2, final boolean z, final mo6 mo6Var, final long j, final long j2, final float f3, final n93 n93Var, final n93 n93Var2, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        x83 x83Var2;
        int i6;
        final sq6 sq6Var2 = sq6Var;
        ra3Var.c0(-780255289);
        if ((i & 6) == 0) {
            i3 = (ra3Var.c(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.f(sq6Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.c(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= ra3Var.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= ra3Var.f(mo6Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.e(j) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.e(j2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.c(f3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (ra3Var.c(0.0f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.h(n93Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.h(n93Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            String strB = w6a.b(R.string.m3c_bottom_sheet_pane_title, ra3Var);
            yt7 yt7Var = (yt7) ra3Var.j(ol1.t);
            xy6 xy6VarF = ((hn4) ra3Var.j(jn4.a)).d.f();
            int i7 = i4;
            dx5 dx5Var = ol1.h;
            dc2 dc2Var = (dc2) ra3Var.j(dx5Var);
            lj7 lj7Var = ca.a;
            Object obj = sq6Var2.e;
            gb gbVar = sq6Var2.e;
            int i8 = (i3 & 896) ^ 384;
            boolean z2 = (i8 > 256 && ra3Var.f(sq6Var2)) || (i3 & 384) == 256;
            Object objO = ra3Var.O();
            boolean z3 = z2;
            Object obj2 = wk1.a;
            if (z3 || objO == obj2) {
                objO = new t60(sq6Var2, 0);
                ra3Var.k0(objO);
            }
            Object obj3 = (z83) objO;
            lj7 lj7Var2 = ca.a;
            dc2 dc2Var2 = (dc2) ra3Var.j(dx5Var);
            boolean zF = ra3Var.f(dc2Var2) | ra3Var.f(obj) | ra3Var.f(obj3) | ra3Var.f(xy6VarF);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj2) {
                objO2 = new xv6(new ic1(4, obj, obj3, new ea(dc2Var2, 0)), o82.b, xy6VarF);
                ra3Var.k0(objO2);
            }
            xv6 xv6Var = (xv6) objO2;
            boolean zF2 = ra3Var.f(xv6Var) | ((i8 > 256 && ra3Var.f(sq6Var2)) || (i3 & 384) == 256) | ra3Var.f(yt7Var) | ra3Var.f(dc2Var);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == obj2) {
                i5 = i3;
                Object y60Var = new y60(yt7Var, sq6Var2, dc2Var, xv6Var, x83Var);
                sq6Var2 = sq6Var2;
                x83Var2 = x83Var;
                ra3Var.k0(y60Var);
                objO3 = y60Var;
            } else {
                x83Var2 = x83Var;
                i5 = i3;
            }
            y60 y60Var2 = (y60) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj2) {
                objO4 = f79.j(ra3Var);
                ra3Var.k0(objO4);
            }
            final gr1 gr1Var = (gr1) objO4;
            boolean zH = ((i8 > 256 && ra3Var.f(sq6Var2)) || (i5 & 384) == 256) | ra3Var.h(gr1Var) | ((i5 & 7168) == 2048);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == obj2) {
                i6 = 1;
                objO5 = new n60(sq6Var2, gr1Var, x83Var2, i6);
                ra3Var.k0(objO5);
            } else {
                i6 = 1;
            }
            final x83 x83Var3 = (x83) objO5;
            lu4 lu4VarC = nt6.c(nt6.o(lu4Var, 0.0f, f2, i6), 1.0f);
            lu4 lu4VarG = iu4.b;
            if (z) {
                ra3Var.a0(1794078218);
                boolean z4 = (i8 > 256 && ra3Var.f(sq6Var2)) || (i5 & 384) == 256;
                Object objO6 = ra3Var.O();
                if (z4 || objO6 == obj2) {
                    int i9 = pq6.a;
                    objO6 = new oq6(sq6Var2, y60Var2);
                    ra3Var.k0(objO6);
                }
                lu4VarG = kc9.g(lu4VarG, (y15) objO6, null);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1794093039);
                ra3Var.p(false);
            }
            lu4 lu4VarC2 = lu4VarC.c(lu4VarG);
            boolean z5 = (i8 > 256 && ra3Var.f(sq6Var2)) || (i5 & 384) == 256;
            Object objO7 = ra3Var.O();
            int i10 = 5;
            if (z5 || objO7 == obj2) {
                objO7 = new a0(i10, sq6Var2);
                ra3Var.k0(objO7);
            }
            lu4 lu4VarC3 = lu4VarC2.c(new ri2(gbVar, (n93) objO7)).c(new da(gbVar, z && sq6Var2.c() != tq6.U, y60Var2));
            boolean zF3 = ra3Var.f(strB);
            Object objO8 = ra3Var.O();
            if (zF3 || objO8 == obj2) {
                objO8 = new m5(strB, i10);
                ra3Var.k0(objO8);
            }
            lu4 lu4VarB = j89.b(pk6.b(lu4VarC3, false, (z83) objO8), new q60(sq6Var2, f, 0));
            int i11 = pq6.a;
            int i12 = i5 >> 15;
            l57.a(j89.b(lu4VarB, new t60(sq6Var2, 1)), mo6Var, j, j2, f3, 0.0f, null, i29.c(1483196812, new n93() { // from class: u60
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
                public final Object k(Object obj4, Object obj5) {
                    ra3 ra3Var2 = (ra3) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarB2 = j89.b(hw9.c(nt6.c(iu4Var, 1.0f), (fy7) n93Var2.k(ra3Var2, 0)), new r60(0, f));
                        int i13 = pq6.a;
                        sq6 sq6Var3 = sq6Var2;
                        lu4 lu4VarB3 = j89.b(lu4VarB2, new t60(sq6Var3, 2));
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarB3);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, hh1VarA);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        n93 n93Var3 = n93Var;
                        if (n93Var3 != null) {
                            ra3Var2.a0(-444181086);
                            String strB2 = w6a.b(R.string.m3c_bottom_sheet_collapse_description, ra3Var2);
                            String strB3 = w6a.b(R.string.m3c_bottom_sheet_dismiss_description, ra3Var2);
                            String strB4 = w6a.b(R.string.m3c_bottom_sheet_expand_description, ra3Var2);
                            boolean zF4 = ra3Var2.f(sq6Var3);
                            x83 x83Var4 = x83Var3;
                            boolean zF5 = zF4 | ra3Var2.f(x83Var4);
                            gr1 gr1Var2 = gr1Var;
                            boolean zH2 = zF5 | ra3Var2.h(gr1Var2);
                            Object objO9 = ra3Var2.O();
                            lo8 lo8Var = wk1.a;
                            if (zH2 || objO9 == lo8Var) {
                                objO9 = new n60(sq6Var3, x83Var4, gr1Var2);
                                ra3Var2.k0(objO9);
                            }
                            lu4 lu4VarB4 = u58.b(iu4Var, false, null, null, (x83) objO9, 15);
                            boolean z6 = z;
                            boolean zG = ra3Var2.g(z6) | ra3Var2.f(sq6Var3) | ra3Var2.f(strB3) | ra3Var2.f(x83Var4) | ra3Var2.f(strB4) | ra3Var2.h(gr1Var2) | ra3Var2.f(strB2);
                            Object objO10 = ra3Var2.O();
                            if (zG || objO10 == lo8Var) {
                                o60 o60Var = new o60(z6, sq6Var3, strB3, strB4, strB2, x83Var4, gr1Var2);
                                ra3Var2.k0(o60Var);
                                objO10 = o60Var;
                            }
                            pq6.a(pk6.b(lu4VarB4, true, (z83) objO10), n93Var3, ra3Var2, 0);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(-441815104);
                            ra3Var2.p(false);
                        }
                        ij1Var.h(ih1.a, ra3Var2, 6);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, (i12 & 57344) | (i12 & 112) | 12582912 | (i12 & 896) | (i12 & 7168) | (458752 & (i7 << 15)), 64);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: v60
                @Override // defpackage.n93
                public final Object k(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iJ = hv9.j(i | 1);
                    int iJ2 = hv9.j(i2);
                    z6a.b(f, lu4Var, sq6Var, x83Var, f2, z, mo6Var, j, j2, f3, n93Var, n93Var2, ij1Var, (ra3) obj4, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final float c(v66 v66Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (v66Var.l0 >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (q58.e(0.0f, Math.min(v66Var.n0.b() * 48.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final float d(v66 v66Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (q58.e(0.0f, Math.min(v66Var.n0.b() * 24.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SubdirectoryArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(11.0f, 9.0f, 1.42f, 1.42f);
        bj5VarW.h(8.83f, 14.0f);
        bj5VarW.f(18.0f);
        bj5VarW.n(4.0f);
        bj5VarW.g(2.0f);
        bj5VarW.o(12.0f);
        bj5VarW.f(8.83f);
        bj5VarW.i(3.59f, 3.58f);
        bj5VarW.h(11.0f, 21.0f);
        j33.t(bj5VarW, -6.0f, -6.0f, 6.0f, -6.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final String f(Object obj) {
        return hi0.l(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), "@", String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
    }
}
