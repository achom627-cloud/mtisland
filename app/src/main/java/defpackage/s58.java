package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s58 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(final int i, final int i2, final boolean z, final pg1 pg1Var, final long j, final boolean z2, final long j2, final n93 n93Var, final x83 x83Var, final z83 z83Var, final x83 x83Var2, ra3 ra3Var, final int i3) {
        int i4;
        int i5;
        Boolean bool;
        v94 v94Var;
        ra3 ra3Var2;
        int i6;
        ra3 ra3Var3 = ra3Var;
        pg1Var.getClass();
        List list = pg1Var.g;
        n93Var.getClass();
        x83Var.getClass();
        z83Var.getClass();
        x83Var2.getClass();
        ra3Var3.c0(1663698638);
        int i7 = i3 | (ra3Var3.d(i) ? 32 : 16) | (ra3Var3.d(i2) ? 256 : 128) | (ra3Var3.g(z) ? 2048 : 1024) | (ra3Var3.f(pg1Var) ? 16384 : 8192) | (ra3Var3.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var3.g(z2) ? 1048576 : 524288) | (ra3Var3.e(j2) ? 8388608 : 4194304) | (ra3Var3.h(n93Var) ? 67108864 : 33554432) | (ra3Var3.h(x83Var) ? 536870912 : 268435456);
        int i8 = (ra3Var3.h(z83Var) ? (char) 4 : (char) 2) | (ra3Var3.h(x83Var2) ? ' ' : (char) 16);
        if (ra3Var3.R(i7 & 1, ((306783379 & i7) == 306783378 && (i8 & 19) == 18) ? false : true)) {
            Context context = (Context) ra3Var3.j(id.b);
            final dt7 dt7Var = (dt7) ra3Var3.j(xq7.f);
            final fg1 fg1VarM = xq7.m(context, z);
            long j3 = fg1VarM.D;
            ns1 ns1Var = mn1.a;
            qz6 qz6VarB = at6.b(j3, u2a.f(i, 0, ns1Var, 2), null, ra3Var3, 0, 12);
            final qz6 qz6VarB2 = at6.b(fg1VarM.A, u2a.f(i, 0, ns1Var, 2), null, ra3Var, 0, 12);
            int iW = ((dc2) ra3Var.j(ol1.h)).W(-16.0f);
            if (z2) {
                Iterator it = list.iterator();
                int i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    } else {
                        if (((ff1) it.next()).a == j) {
                            i4 = i9;
                            break;
                        }
                        i9++;
                    }
                }
            } else {
                int size = list.size();
                Iterator it2 = pg1Var.h.iterator();
                int i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i6 = size;
                        i10 = -1;
                        break;
                    } else {
                        i6 = size;
                        if (((ff1) it2.next()).a == j) {
                            break;
                        }
                        i10++;
                        size = i6;
                    }
                }
                i4 = i6 + i10;
            }
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Iterator it3 = list.iterator();
                int i11 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i5 = iW;
                        i11 = -1;
                        break;
                    } else {
                        i5 = iW;
                        if (((ff1) it3.next()).a == j2) {
                            break;
                        }
                        i11++;
                        iW = i5;
                    }
                }
                objO = Integer.valueOf(i11);
                ra3Var.k0(objO);
            } else {
                i5 = iW;
            }
            final int iIntValue = ((Number) objO).intValue();
            final int i12 = i5;
            final v94 v94VarA = y94.a(i4, i12, 0, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            final gr1 gr1Var = (gr1) objO2;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, 22.0f, 0.0f, 0.0f, 13);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            int i13 = i4;
            d99.a(nt6.r(ze9.m(iu4Var, 20.0f, 0.0f, 0.0f, 0.0f, 14)), hi0.k(" ", p6a.c(i2, ra3Var)), String.valueOf(p6a.c(z ? R.string.capsule_color_night : R.string.capsule_color_day, ra3Var)), false, ra3Var, 0);
            wf7.b(Integer.valueOf(a99.b(j, z2).U), ra3Var, 0);
            h5a.b(ra3Var, g96.b(nt6.e(iu4Var, 1.0f), 1.0f));
            do4.e((j == j2 && z2) ? false : true, null, mn1.s, mn1.t, null, i29.c(821746432, new o93() { // from class: w71
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var4 = (ra3) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    ((nl) obj).getClass();
                    if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2);
                        x83 x83Var3 = x83Var2;
                        boolean zF = ra3Var4.f(x83Var3);
                        gr1 gr1Var2 = gr1Var;
                        boolean zH = zF | ra3Var4.h(gr1Var2);
                        v94 v94Var2 = v94VarA;
                        boolean zF2 = zH | ra3Var4.f(v94Var2);
                        int i14 = i12;
                        boolean zD = zF2 | ra3Var4.d(i14);
                        Object objO3 = ra3Var4.O();
                        if (zD || objO3 == wk1.a) {
                            z71 z71Var = new z71(x83Var3, gr1Var2, v94Var2, iIntValue, i14);
                            ra3Var4.k0(z71Var);
                            objO3 = z71Var;
                        }
                        lu4 lu4VarK = ze9.k(w2a.c(lu4VarP, (x83) objO3, ra3Var4), 8.0f, 0.0f, 2);
                        String strC = p6a.c(R.string.edit_screen_btn_reset, ra3Var4);
                        i07 i07Var = jn4.a;
                        nc7.b(strC, lu4VarK, ((hn4) ra3Var4.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var)).b.h, ra3Var4, 0, 0, 131064);
                    } else {
                        ra3Var4.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1572870, 18);
            ra3Var.p(true);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zF = ra3Var.f(v94VarA) | ra3Var.d(i13) | ra3Var.d(i12);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                bool = boolValueOf;
                b81 b81Var = new b81(v94VarA, i13, i12, null, 1);
                v94Var = v94VarA;
                ra3Var.k0(b81Var);
                objO3 = b81Var;
            } else {
                v94Var = v94VarA;
                bool = boolValueOf;
            }
            f79.c((n93) objO3, ra3Var, bool);
            s86 s86VarB = t86.b(st6.d);
            lu4 lu4VarD3 = r48.d(ln8.e(nt6.e(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), st6.b), s86VarB), ((ef1) qz6VarB.getValue()).a, s86VarB);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarD3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            xz2 xz2Var = nt6.c;
            a30 a30Var2 = ro3.f0;
            boolean zF2 = ((458752 & i7) == 131072) | ((57344 & i7) == 16384) | ((3670016 & i7) == 1048576) | ra3Var.f(qz6VarB2) | ((i7 & 7168) == 2048) | ra3Var.h(dt7Var) | ((234881024 & i7) == 67108864) | ((i8 & 14) == 4) | ra3Var.f(fg1VarM) | ((i7 & 1879048192) == 536870912);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == lo8Var) {
                ra3Var2 = ra3Var;
                z83 z83Var2 = new z83() { // from class: x71
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        j94 j94Var = (j94) obj;
                        j94Var.getClass();
                        pg1 pg1Var2 = pg1Var;
                        List list2 = pg1Var2.g;
                        z4 z4Var = new z4(19);
                        int size2 = list2.size();
                        i5 i5Var = new i5(10, z4Var, list2);
                        j5 j5Var = new j5(5, list2);
                        long j4 = j;
                        boolean z4 = z2;
                        qz6 qz6Var = qz6VarB2;
                        boolean z5 = z;
                        dt7 dt7Var2 = dt7Var;
                        n93 n93Var2 = n93Var;
                        j94Var.h(size2, i5Var, j5Var, new ij1(2039820996, true, new e81(list2, j4, z4, pg1Var2, qz6Var, z5, dt7Var2, n93Var2)));
                        List list3 = pg1Var2.h;
                        if (list3.size() > 0) {
                            j94.g(j94Var, null, new ij1(1136372300, true, new a81(qz6Var, 0)), 3);
                        }
                        z4 z4Var2 = new z4(20);
                        j94Var.h(list3.size(), new i5(11, z4Var2, list3), new j5(6, list3), new ij1(2039820996, true, new f81(list3, j4, z4, z5, dt7Var2, n93Var2, z83Var, 0)));
                        j94.g(j94Var, null, new ij1(-1099000889, true, new v21(7, fg1VarM, dt7Var2, x83Var)), 3);
                        return mm7.a;
                    }
                };
                ra3Var2.k0(z83Var2);
                objO4 = z83Var2;
            } else {
                ra3Var2 = ra3Var;
            }
            ra3 ra3Var4 = ra3Var2;
            s8a.b(xz2Var, v94Var, null, isVar, a30Var2, null, false, null, (z83) objO4, ra3Var4, 221190, 460);
            ra3Var3 = ra3Var4;
            ra3Var3.p(true);
            ra3Var3.p(true);
        } else {
            ra3Var3.U();
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(i, i2, z, pg1Var, j, z2, j2, n93Var, x83Var, z83Var, x83Var2, i3) { // from class: y71
                public final /* synthetic */ int U;
                public final /* synthetic */ int V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ pg1 X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ long a0;
                public final /* synthetic */ n93 b0;
                public final /* synthetic */ x83 c0;
                public final /* synthetic */ z83 d0;
                public final /* synthetic */ x83 e0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(7);
                    s58.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        hi0.y(bj5VarI, 9.29f, 16.29f, 5.7f, 12.7f);
        bj5VarI.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarI.h(10.0f, 14.17f);
        bj5VarI.i(6.88f, -6.88f);
        bj5VarI.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.i(-7.59f, 7.59f);
        bj5VarI.e(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Update", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(11.0f, 8.0f);
        bj5Var.o(5.0f);
        bj5Var.i(4.25f, 2.52f);
        bj5Var.i(0.77f, -1.28f);
        bj5Var.i(-3.52f, -2.09f);
        bj5Var.n(8.0f);
        bj5Var.f(11.0f);
        bj5Var.c();
        bj5Var.j(21.0f, 10.0f);
        bj5Var.n(3.0f);
        bj5Var.i(-2.64f, 2.64f);
        bj5Var.d(16.74f, 4.01f, 14.49f, 3.0f, 12.0f, 3.0f);
        bj5Var.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5Var.m(4.03f, 9.0f, 9.0f, 9.0f);
        bj5Var.m(9.0f, -4.03f, 9.0f, -9.0f);
        bj5Var.g(-2.0f);
        bj5Var.e(0.0f, 3.86f, -3.14f, 7.0f, -7.0f, 7.0f);
        bj5Var.m(-7.0f, -3.14f, -7.0f, -7.0f);
        bj5Var.m(3.14f, -7.0f, 7.0f, -7.0f);
        bj5Var.e(1.93f, 0.0f, 3.68f, 0.79f, 4.95f, 2.05f);
        bj5Var.h(14.0f, 10.0f);
        bj5Var.f(21.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean d(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }
}
