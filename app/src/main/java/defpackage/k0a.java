package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0a {
    public static final void a(n6 n6Var, q05 q05Var, ra3 ra3Var, int i) {
        n6 n6Var2;
        int i2;
        ra3Var.c0(1896436744);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    n6Var2 = (n6) fz8.c(m26.a(n6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                n6Var2 = n6Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(59263300, new k6(n6Var2, i4), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(-1597844957, new k6(n6Var2, i5), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(1040014082, new k6(n6Var2, 2), ra3Var))), n6Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            n6Var2 = n6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, n6Var2, q05Var, 9);
        }
    }

    public static final void b(hy4 hy4Var, Object obj, Object obj2) {
        int iF = hy4Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : hy4Var.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof iy4) {
                ((iy4) obj3).a(obj2);
            } else if (obj3 != obj2) {
                iy4 iy4Var = new iy4();
                iy4Var.a(obj3);
                iy4Var.a(obj2);
                obj2 = iy4Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            hy4Var.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        hy4Var.b[i] = obj;
        hy4Var.c[i] = obj2;
    }

    public static hy4 c() {
        long[] jArr = rb6.a;
        return new hy4();
    }

    public static final dt1 d(b53 b53Var, int i) {
        int iOrdinal = b53Var.c1().ordinal();
        dt1 dt1Var = dt1.U;
        if (iOrdinal != 0) {
            dt1 dt1Var2 = dt1.V;
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (b53VarC == null) {
                    ev2.o("ActiveParent with no focused child");
                    return null;
                }
                dt1 dt1VarD = d(b53VarC, i);
                dt1 dt1Var3 = dt1VarD != dt1Var ? dt1VarD : null;
                if (dt1Var3 != null) {
                    return dt1Var3;
                }
                if (b53Var.k0) {
                    return dt1Var;
                }
                b53Var.k0 = true;
                try {
                    p43 p43VarZ0 = b53Var.Z0();
                    sl0 sl0Var = new sl0(i);
                    n43 n43Var = (n43) ((uc) x99.i(b53Var)).getFocusOwner();
                    b53 b53VarF = n43Var.f();
                    p43VarZ0.k.n(sl0Var);
                    b53 b53VarF2 = n43Var.f();
                    if (sl0Var.b) {
                        r43 r43Var = r43.b;
                        return dt1Var2;
                    }
                    if (b53VarF == b53VarF2 || b53VarF2 == null) {
                        return dt1Var;
                    }
                    return r43.d == r43.c ? dt1Var2 : dt1.W;
                } finally {
                    b53Var.k0 = false;
                }
            }
            if (iOrdinal == 2) {
                return dt1Var2;
            }
            if (iOrdinal != 3) {
                ev2.m();
                return null;
            }
        }
        return dt1Var;
    }

    public static final dt1 e(b53 b53Var, int i) {
        if (!b53Var.l0) {
            b53Var.l0 = true;
            try {
                p43 p43VarZ0 = b53Var.Z0();
                sl0 sl0Var = new sl0(i);
                n43 n43Var = (n43) ((uc) x99.i(b53Var)).getFocusOwner();
                b53 b53VarF = n43Var.f();
                p43VarZ0.j.n(sl0Var);
                b53 b53VarF2 = n43Var.f();
                boolean z = sl0Var.b;
                dt1 dt1Var = dt1.V;
                if (z) {
                    r43 r43Var = r43.b;
                    return dt1Var;
                }
                if (b53VarF != b53VarF2 && b53VarF2 != null) {
                    return r43.d == r43.c ? dt1Var : dt1.W;
                }
            } finally {
                b53Var.l0 = false;
            }
        }
        return dt1.U;
    }

    public static final dt1 f(b53 b53Var, int i) {
        ku4 ku4VarB;
        gb gbVar;
        int iOrdinal = b53Var.c1().ordinal();
        dt1 dt1Var = dt1.U;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (b53VarC != null) {
                    return d(b53VarC, i);
                }
                ev2.o("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ev2.m();
                    return null;
                }
                if (!b53Var.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4 ku4Var = b53Var.U.Y;
                u64 u64VarH = x99.h(b53Var);
                loop0: while (true) {
                    if (u64VarH == null) {
                        ku4VarB = null;
                        break;
                    }
                    if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                        while (ku4Var != null) {
                            if ((ku4Var.W & 1024) != 0) {
                                ku4VarB = ku4Var;
                                ty4 ty4Var = null;
                                while (ku4VarB != null) {
                                    if (ku4VarB instanceof b53) {
                                        break loop0;
                                    }
                                    if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                        int i2 = 0;
                                        for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                            if ((ku4Var2.W & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    ku4VarB = ku4Var2;
                                                } else {
                                                    if (ty4Var == null) {
                                                        ty4Var = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB != null) {
                                                        ty4Var.c(ku4VarB);
                                                        ku4VarB = null;
                                                    }
                                                    ty4Var.c(ku4Var2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    ku4VarB = x99.b(ty4Var);
                                }
                            }
                            ku4Var = ku4Var.Y;
                        }
                    }
                    u64VarH = u64VarH.u();
                    ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
                }
                b53 b53Var2 = (b53) ku4VarB;
                if (b53Var2 == null) {
                    return dt1Var;
                }
                int iOrdinal2 = b53Var2.c1().ordinal();
                if (iOrdinal2 == 0) {
                    return e(b53Var2, i);
                }
                if (iOrdinal2 == 1) {
                    return f(b53Var2, i);
                }
                if (iOrdinal2 == 2) {
                    return dt1.V;
                }
                if (iOrdinal2 != 3) {
                    ev2.m();
                    return null;
                }
                dt1 dt1VarF = f(b53Var2, i);
                dt1 dt1Var2 = dt1VarF != dt1Var ? dt1VarF : null;
                return dt1Var2 == null ? e(b53Var2, i) : dt1Var2;
            }
        }
        return dt1Var;
    }

    public static final boolean g(b53 b53Var) {
        ty4 ty4Var;
        gb gbVar;
        boolean z;
        gb gbVar2;
        n43 n43Var = (n43) ((uc) x99.i(b53Var)).getFocusOwner();
        b53 b53VarF = n43Var.f();
        x43 x43VarC1 = b53Var.c1();
        if (b53VarF == b53Var) {
            b53Var.Y0(x43VarC1, x43VarC1);
            return true;
        }
        if ((b53VarF == null || b53VarF.i0) && !b53Var.i0 && !((n43) ((uc) x99.i(b53Var)).getFocusOwner()).a.C()) {
            return false;
        }
        if (b53VarF != null) {
            ty4Var = new ty4(new b53[16]);
            if (!b53VarF.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4 ku4Var = b53VarF.U.Y;
            u64 u64VarH = x99.h(b53VarF);
            while (u64VarH != null) {
                if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                    while (ku4Var != null) {
                        if ((ku4Var.W & 1024) != 0) {
                            ku4 ku4VarB = ku4Var;
                            ty4 ty4Var2 = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b53) {
                                    ty4Var.c((b53) ku4VarB);
                                } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                    int i = 0;
                                    for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                        if ((ku4Var2.W & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                ku4VarB = ku4Var2;
                                            } else {
                                                if (ty4Var2 == null) {
                                                    ty4Var2 = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var2.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var2.c(ku4Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var2);
                            }
                        }
                        ku4Var = ku4Var.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var = (u64VarH == null || (gbVar2 = u64VarH.z0) == null) ? null : (w77) gbVar2.f;
            }
        } else {
            ty4Var = null;
        }
        Object[] objArr = new b53[16];
        Object[] objArr2 = new b53[16];
        if (!b53Var.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var3 = b53Var.U.Y;
        u64 u64VarH2 = x99.h(b53Var);
        boolean z2 = true;
        int i2 = 0;
        int i3 = 0;
        while (u64VarH2 != null) {
            if ((((ku4) u64VarH2.z0.g).X & 1024) != 0) {
                while (ku4Var3 != null) {
                    if ((ku4Var3.W & 1024) != 0) {
                        ku4 ku4VarB2 = ku4Var3;
                        ty4 ty4Var3 = null;
                        while (ku4VarB2 != null) {
                            if (ku4VarB2 instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB2;
                                if (oz3.d(ty4Var != null ? Boolean.valueOf(ty4Var.m(b53Var2)) : null, Boolean.TRUE)) {
                                    int i4 = i2 + 1;
                                    if (objArr.length < i4) {
                                        int length = objArr.length;
                                        Object[] objArr3 = new Object[Math.max(i4, length * 2)];
                                        System.arraycopy(objArr, 0, objArr3, 0, length);
                                        objArr = objArr3;
                                    }
                                    objArr[i2] = b53Var2;
                                    i2 = i4;
                                } else {
                                    n43Var = n43Var;
                                    int i5 = i3 + 1;
                                    if (objArr2.length < i5) {
                                        int length2 = objArr2.length;
                                        Object[] objArr4 = new Object[Math.max(i5, length2 * 2)];
                                        System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                        objArr2 = objArr4;
                                    }
                                    objArr2[i3] = b53Var2;
                                    i3 = i5;
                                }
                                if (b53Var2 == b53VarF) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                n43Var = n43Var;
                                z = true;
                            }
                            if (z && (ku4VarB2.W & 1024) != 0 && (ku4VarB2 instanceof qb2)) {
                                int i6 = 0;
                                for (ku4 ku4Var4 = ((qb2) ku4VarB2).j0; ku4Var4 != null; ku4Var4 = ku4Var4.Z) {
                                    if ((ku4Var4.W & 1024) != 0) {
                                        int i7 = i6 + 1;
                                        if (i7 == 1) {
                                            ku4VarB2 = ku4Var4;
                                            i7 = i7;
                                        } else {
                                            ty4 ty4Var4 = ty4Var3 == null ? new ty4(new ku4[16]) : ty4Var3;
                                            if (ku4VarB2 != null) {
                                                ty4Var4.c(ku4VarB2);
                                                ku4VarB2 = null;
                                            }
                                            ty4Var4.c(ku4Var4);
                                            ty4Var3 = ty4Var4;
                                        }
                                        i6 = i7;
                                    }
                                }
                                if (i6 != 1) {
                                    ku4VarB2 = x99.b(ty4Var3);
                                }
                            } else {
                                ku4VarB2 = x99.b(ty4Var3);
                            }
                        }
                    }
                    ku4Var3 = ku4Var3.Y;
                    n43Var = n43Var;
                }
            }
            n43 n43Var2 = n43Var;
            u64VarH2 = u64VarH2.u();
            ku4Var3 = (u64VarH2 == null || (gbVar = u64VarH2.z0) == null) ? null : (w77) gbVar.f;
            n43Var = n43Var2;
        }
        n43 n43Var3 = n43Var;
        if (z2 && b53VarF != null && !h(b53VarF, false)) {
            return false;
        }
        b79.a(b53Var, new nz2(1, b53Var));
        int iOrdinal = b53Var.c1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).i(b53Var);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ev2.m();
                    return false;
                }
                ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).i(b53Var);
            }
        }
        x43 x43Var = x43.W;
        x43 x43Var2 = x43.U;
        if (z2 && b53VarF != null) {
            b53VarF.Y0(x43Var2, x43Var);
        }
        x43 x43Var3 = x43.V;
        if (ty4Var != null) {
            int i8 = ty4Var.W - 1;
            Object[] objArr5 = ty4Var.U;
            if (i8 < objArr5.length) {
                while (i8 >= 0) {
                    b53 b53Var3 = (b53) objArr5[i8];
                    if (n43Var3.f() != b53Var) {
                        return false;
                    }
                    b53Var3.Y0(x43Var3, x43Var);
                    i8--;
                }
            }
        }
        int i9 = i3 - 1;
        if (i9 < objArr2.length) {
            while (i9 >= 0) {
                b53 b53Var4 = (b53) objArr2[i9];
                if (n43Var3.f() != b53Var) {
                    return false;
                }
                b53Var4.Y0(b53Var4 == b53VarF ? x43Var2 : x43Var, x43Var3);
                i9--;
            }
        }
        if (n43Var3.f() != b53Var) {
            return false;
        }
        b53Var.Y0(x43VarC1, x43Var2);
        return n43Var3.f() == b53Var;
    }

    public static final boolean h(b53 b53Var, boolean z) {
        int iOrdinal = b53Var.c1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (!(b53VarC != null ? h(b53VarC, z) : true)) {
                    return false;
                }
                b53Var.Y0(x43.V, x43.W);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                ev2.m();
                return false;
            }
        }
        return true;
    }

    public static final boolean i(hy4 hy4Var, Object obj, Object obj2) {
        Object objG = hy4Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof iy4)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            hy4Var.k(obj);
            return true;
        }
        iy4 iy4Var = (iy4) objG;
        boolean zL = iy4Var.l(obj2);
        if (zL && iy4Var.g()) {
            hy4Var.k(obj);
        }
        return zL;
    }

    public static final void j(hy4 hy4Var, Object obj) {
        boolean zG;
        long[] jArr = hy4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = hy4Var.b[i4];
                        Object obj3 = hy4Var.c[i4];
                        if (obj3 instanceof iy4) {
                            iy4 iy4Var = (iy4) obj3;
                            iy4Var.l(obj);
                            zG = iy4Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            hy4Var.l(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
