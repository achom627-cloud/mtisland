package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iw6 {
    public static final ri6 a = new ri6(14);
    public static final uu4 b = new uu4(11);
    public static final Object c = new Object();
    public static hw6 d;
    public static long e;
    public static final ii f;
    public static final cf g;
    public static List h;
    public static List i;
    public static final oe3 j;
    public static final mu k;

    static {
        hw6 hw6Var = hw6.Y;
        d = hw6Var;
        e = 2L;
        ii iiVar = new ii();
        iiVar.d = new long[16];
        iiVar.b = new int[16];
        int[] iArr = new int[16];
        boolean z = false;
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        iiVar.e = iArr;
        f = iiVar;
        cf cfVar = new cf(10, z);
        cfVar.W = new int[16];
        cfVar.X = new ax7[16];
        g = cfVar;
        kr2 kr2Var = kr2.U;
        h = kr2Var;
        i = kr2Var;
        long j2 = e;
        e = 1 + j2;
        oe3 oe3Var = new oe3(j2, hw6Var, null, new sd2(27));
        d = d.i(oe3Var.b);
        j = oe3Var;
        k = new mu(0);
    }

    public static final void a() {
        e(a);
    }

    public static final HashMap b(long j2, my4 my4Var, hw6 hw6Var) {
        long[] jArr;
        hw6 hw6Var2;
        long[] jArr2;
        int i2;
        int i3;
        c07 c07VarS;
        iy4 iy4VarX = my4Var.x();
        if (iy4VarX != null) {
            long jG = my4Var.g();
            hw6 hw6VarH = my4Var.d().i(jG).h(my4Var.j);
            Object[] objArr = iy4VarX.b;
            long[] jArr3 = iy4VarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                zz6 zz6Var = (zz6) objArr[(i4 << 3) + i7];
                                c07 c07VarB = zz6Var.b();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                c07 c07VarS2 = s(c07VarB, j2, hw6Var);
                                if (c07VarS2 != null && (c07VarS = s(c07VarB, jG, hw6VarH)) != null && !c07VarS2.equals(c07VarS)) {
                                    c07 c07VarS3 = s(c07VarB, jG, my4Var.d());
                                    if (c07VarS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    c07 c07VarC = zz6Var.c(c07VarS, c07VarS2, c07VarS3);
                                    if (c07VarC == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(c07VarS2, c07VarC);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            hw6VarH = hw6VarH;
                        }
                        jArr = jArr3;
                        hw6Var2 = hw6VarH;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        hw6Var2 = hw6VarH;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    hw6VarH = hw6Var2;
                }
            }
        }
        return null;
    }

    public static final void c(dw6 dw6Var) {
        Long lValueOf;
        if (d.e(dw6Var.g())) {
            return;
        }
        long jG = dw6Var.g();
        boolean z = dw6Var.c;
        my4 my4Var = dw6Var instanceof my4 ? (my4) dw6Var : null;
        Object objValueOf = my4Var != null ? Boolean.valueOf(my4Var.m) : "read-only";
        synchronized (c) {
            ii iiVar = f;
            lValueOf = Long.valueOf(iiVar.a > 0 ? ((long[]) iiVar.d)[0] : -1L);
        }
        throw new IllegalStateException(("Snapshot is not open: snapshotId=" + jG + ", disposed=" + z + ", applied=" + objValueOf + ", lowestPin=" + lValueOf).toString());
    }

    public static final hw6 d(hw6 hw6Var, long j2, long j3) {
        while (oz3.f(j2, j3) < 0) {
            hw6Var = hw6Var.i(j2);
            j2++;
        }
        return hw6Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[LOOP:1: B:30:0x0056->B:43:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0093 A[EDGE_INSN: B:58:0x0093->B:44:0x0093 BREAK  A[LOOP:1: B:30:0x0056->B:43:0x0090], SYNTHETIC] */
    public static final Object e(z83 z83Var) {
        iy4 iy4Var;
        Object objV;
        oe3 oe3Var = j;
        synchronized (c) {
            try {
                iy4Var = oe3Var.h;
                if (iy4Var != null) {
                    k.addAndGet(1);
                }
                objV = v(oe3Var, z83Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iy4Var != null) {
            try {
                List list = h;
                tb6 tb6Var = new tb6(iy4Var);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((n93) list.get(i2)).k(tb6Var, oe3Var);
                }
                k.addAndGet(-1);
            } catch (Throwable th2) {
                k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (c) {
            f();
            if (iy4Var != null) {
                Object[] objArr = iy4Var.b;
                long[] jArr = iy4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((zz6) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void f() {
        cf cfVar = g;
        int i2 = cfVar.V;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            ax7 ax7Var = ((ax7[]) cfVar.X)[i3];
            Object obj = ax7Var != null ? ax7Var.get() : null;
            if (obj != null && p((zz6) obj)) {
                if (i4 != i3) {
                    ((ax7[]) cfVar.X)[i4] = ax7Var;
                    int[] iArr = (int[]) cfVar.W;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((ax7[]) cfVar.X)[i5] = null;
            ((int[]) cfVar.W)[i5] = 0;
        }
        if (i4 != i2) {
            cfVar.V = i4;
        }
    }

    public static final dw6 g(dw6 dw6Var, z83 z83Var, boolean z) {
        boolean z2 = dw6Var instanceof my4;
        if (z2 || dw6Var == null) {
            return new ii7(z2 ? (my4) dw6Var : null, z83Var, null, false, z);
        }
        return new ji7(dw6Var, z83Var, false, z);
    }

    public static final c07 h(c07 c07Var) {
        c07 c07VarS;
        dw6 dw6VarJ = j();
        c07 c07VarS2 = s(c07Var, dw6VarJ.g(), dw6VarJ.d());
        if (c07VarS2 != null) {
            return c07VarS2;
        }
        synchronized (c) {
            dw6 dw6VarJ2 = j();
            c07VarS = s(c07Var, dw6VarJ2.g(), dw6VarJ2.d());
        }
        if (c07VarS != null) {
            return c07VarS;
        }
        r();
        throw null;
    }

    public static final c07 i(c07 c07Var, dw6 dw6Var) {
        c07 c07VarS;
        c07 c07VarS2 = s(c07Var, dw6Var.g(), dw6Var.d());
        if (c07VarS2 != null) {
            return c07VarS2;
        }
        synchronized (c) {
            c07VarS = s(c07Var, dw6Var.g(), dw6Var.d());
        }
        if (c07VarS != null) {
            return c07VarS;
        }
        r();
        throw null;
    }

    public static final dw6 j() {
        dw6 dw6Var = (dw6) b.A();
        return dw6Var == null ? j : dw6Var;
    }

    public static final z83 k(z83 z83Var, z83 z83Var2, boolean z) {
        if (!z) {
            z83Var2 = null;
        }
        if (z83Var == null || z83Var2 == null || z83Var == z83Var2) {
            return z83Var == null ? z83Var2 : z83Var;
        }
        return new xt1(z83Var, z83Var2, 2);
    }

    public static final z83 l(z83 z83Var, z83 z83Var2) {
        if (z83Var == null || z83Var2 == null || z83Var == z83Var2) {
            return z83Var == null ? z83Var2 : z83Var;
        }
        return new xt1(z83Var, z83Var2, 3);
    }

    public static final c07 m(c07 c07Var, zz6 zz6Var) {
        long j2 = e;
        ii iiVar = f;
        if (iiVar.a > 0) {
            j2 = ((long[]) iiVar.d)[0];
        }
        long j3 = j2 - 1;
        c07 c07Var2 = null;
        c07 c07Var3 = null;
        for (c07 c07VarB = zz6Var.b(); c07VarB != null; c07VarB = c07VarB.b) {
            long j4 = c07VarB.a;
            if (j4 != 0) {
                if (j4 != 0 && oz3.f(j4, j3) <= 0 && !hw6.Y.e(j4)) {
                    if (c07Var3 != null) {
                        if (oz3.f(c07VarB.a, c07Var3.a) >= 0) {
                            c07Var2 = c07Var3;
                            break;
                        }
                        break;
                    }
                    c07Var3 = c07VarB;
                }
            }
            c07Var2 = c07VarB;
            break;
        }
        if (c07Var2 != null) {
            c07Var2.a = Long.MAX_VALUE;
            return c07Var2;
        }
        c07 c07VarB2 = c07Var.b(Long.MAX_VALUE);
        c07VarB2.b = zz6Var.b();
        zz6Var.e(c07VarB2);
        return c07VarB2;
    }

    public static final void n(dw6 dw6Var, zz6 zz6Var) {
        dw6Var.t(dw6Var.h() + 1);
        z83 z83VarI = dw6Var.i();
        if (z83VarI != null) {
            z83VarI.n(zz6Var);
        }
    }

    public static final c07 o(c07 c07Var, a07 a07Var, dw6 dw6Var, c07 c07Var2) {
        c07 c07VarM;
        if (dw6Var.f()) {
            dw6Var.n(a07Var);
        }
        long jG = dw6Var.g();
        if (c07Var2.a == jG) {
            return c07Var2;
        }
        synchronized (c) {
            c07VarM = m(c07Var, a07Var);
        }
        c07VarM.a = jG;
        dw6Var.n(a07Var);
        return c07VarM;
    }

    public static final boolean p(zz6 zz6Var) {
        c07 c07Var;
        long j2 = e;
        ii iiVar = f;
        if (iiVar.a > 0) {
            j2 = ((long[]) iiVar.d)[0];
        }
        c07 c07Var2 = null;
        c07 c07VarB = null;
        int i2 = 0;
        for (c07 c07VarB2 = zz6Var.b(); c07VarB2 != null; c07VarB2 = c07VarB2.b) {
            long j3 = c07VarB2.a;
            if (j3 != 0) {
                if (oz3.f(j3, j2) >= 0) {
                    i2++;
                } else if (c07Var2 == null) {
                    i2++;
                    c07Var2 = c07VarB2;
                } else {
                    if (oz3.f(c07VarB2.a, c07Var2.a) < 0) {
                        c07Var = c07Var2;
                        c07Var2 = c07VarB2;
                    } else {
                        c07Var = c07VarB2;
                    }
                    if (c07VarB == null) {
                        c07VarB = zz6Var.b();
                        c07 c07Var3 = c07VarB;
                        while (true) {
                            if (c07VarB == null) {
                                c07VarB = c07Var3;
                                break;
                            }
                            if (oz3.f(c07VarB.a, j2) >= 0) {
                                break;
                            }
                            if (oz3.f(c07Var3.a, c07VarB.a) < 0) {
                                c07Var3 = c07VarB;
                            }
                            c07VarB = c07VarB.b;
                        }
                    }
                    c07Var2.a = 0L;
                    c07Var2.a(c07VarB);
                    c07Var2 = c07Var;
                }
            }
        }
        return i2 > 1;
    }

    public static final void q(zz6 zz6Var) {
        if (p(zz6Var)) {
            cf cfVar = g;
            int i2 = cfVar.V;
            int iIdentityHashCode = System.identityHashCode(zz6Var);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = cfVar.V - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) cfVar.W)[i6];
                    if (i7 < iIdentityHashCode) {
                        i5 = i6 + 1;
                    } else if (i7 > iIdentityHashCode) {
                        i4 = i6 - 1;
                    } else {
                        ax7 ax7Var = ((ax7[]) cfVar.X)[i6];
                        if (zz6Var == (ax7Var != null ? ax7Var.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) cfVar.W)[i8] != iIdentityHashCode) {
                                i6++;
                                int i9 = cfVar.V;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(cfVar.V + 1);
                                        break;
                                    }
                                    if (((int[]) cfVar.W)[i6] != iIdentityHashCode) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    ax7 ax7Var2 = ((ax7[]) cfVar.X)[i6];
                                    if ((ax7Var2 != null ? ax7Var2.get() : null) == zz6Var) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                ax7 ax7Var3 = ((ax7[]) cfVar.X)[i8];
                                if ((ax7Var3 != null ? ax7Var3.get() : null) == zz6Var) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            ax7[] ax7VarArr = (ax7[]) cfVar.X;
            int length = ax7VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                ax7[] ax7VarArr2 = new ax7[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(ax7VarArr, i10, ax7VarArr2, i12, i2 - i10);
                System.arraycopy((ax7[]) cfVar.X, 0, ax7VarArr2, 0, i10);
                bt.j(i12, i10, i2, (int[]) cfVar.W, iArr);
                bt.n(0, i10, 6, (int[]) cfVar.W, iArr);
                cfVar.X = ax7VarArr2;
                cfVar.W = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(ax7VarArr, i10, ax7VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) cfVar.W;
                bt.j(i13, i10, i2, iArr2, iArr2);
            }
            ((ax7[]) cfVar.X)[i10] = new ax7(zz6Var);
            ((int[]) cfVar.W)[i10] = iIdentityHashCode;
            cfVar.V++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final c07 s(c07 c07Var, long j2, hw6 hw6Var) {
        c07 c07Var2 = null;
        while (c07Var != null) {
            long j3 = c07Var.a;
            if (j3 != 0 && oz3.f(j3, j2) <= 0 && !hw6Var.e(j3) && (c07Var2 == null || oz3.f(c07Var2.a, c07Var.a) < 0)) {
                c07Var2 = c07Var;
            }
            c07Var = c07Var.b;
        }
        if (c07Var2 != null) {
            return c07Var2;
        }
        return null;
    }

    public static final c07 t(c07 c07Var, zz6 zz6Var) {
        c07 c07VarS;
        dw6 dw6VarJ = j();
        z83 z83VarE = dw6VarJ.e();
        if (z83VarE != null) {
            z83VarE.n(zz6Var);
        }
        c07 c07VarS2 = s(c07Var, dw6VarJ.g(), dw6VarJ.d());
        if (c07VarS2 != null) {
            return c07VarS2;
        }
        synchronized (c) {
            dw6 dw6VarJ2 = j();
            c07 c07VarB = zz6Var.b();
            c07VarB.getClass();
            c07VarS = s(c07VarB, dw6VarJ2.g(), dw6VarJ2.d());
            if (c07VarS == null) {
                r();
                throw null;
            }
        }
        return c07VarS;
    }

    public static final void u(int i2) {
        ii iiVar = f;
        int i3 = ((int[]) iiVar.e)[i2];
        iiVar.c(i3, iiVar.a - 1);
        iiVar.a--;
        long[] jArr = (long[]) iiVar.d;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (oz3.f(jArr[i5], j2) <= 0) {
                break;
            }
            iiVar.c(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) iiVar.d;
        int i6 = iiVar.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < iiVar.a && oz3.f(jArr2[i7], jArr2[i8]) < 0) {
                if (oz3.f(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                iiVar.c(i7, i3);
                i3 = i7;
            } else {
                if (oz3.f(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                iiVar.c(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) iiVar.e)[i2] = iiVar.c;
        iiVar.c = i2;
    }

    public static final Object v(oe3 oe3Var, z83 z83Var) {
        long j2 = oe3Var.b;
        Object objN = z83Var.n(d.c(j2));
        long j3 = e;
        e = 1 + j3;
        hw6 hw6VarC = d.c(j2);
        d = hw6VarC;
        oe3Var.b = j3;
        oe3Var.a = hw6VarC;
        oe3Var.g = 0;
        oe3Var.h = null;
        oe3Var.o();
        d = d.i(j3);
        return objN;
    }

    public static final c07 w(c07 c07Var, zz6 zz6Var, dw6 dw6Var) {
        c07 c07VarS;
        c07 c07VarS2;
        if (dw6Var.f()) {
            dw6Var.n(zz6Var);
        }
        long jG = dw6Var.g();
        c07 c07VarS3 = s(c07Var, jG, dw6Var.d());
        if (c07VarS3 == null) {
            synchronized (c) {
                dw6 dw6VarJ = j();
                c07 c07VarB = zz6Var.b();
                c07VarB.getClass();
                c07VarS2 = s(c07VarB, dw6VarJ.g(), dw6VarJ.d());
                if (c07VarS2 == null) {
                    r();
                    throw null;
                }
            }
            c07VarS3 = c07VarS2;
        }
        if (c07VarS3.a == dw6Var.g()) {
            return c07VarS3;
        }
        synchronized (c) {
            c07VarS = s(zz6Var.b(), jG, dw6Var.d());
            if (c07VarS == null) {
                r();
                throw null;
            }
            if (c07VarS.a != jG) {
                c07 c07VarM = m(c07VarS, zz6Var);
                c07VarM.a(c07VarS);
                c07VarM.a = dw6Var.g();
                c07VarS = c07VarM;
            }
        }
        dw6Var.n(zz6Var);
        return c07VarS;
    }
}
