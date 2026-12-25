package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jf9 {
    public static kt3 a;

    public static final void a(final lu4 lu4Var, final ff1 ff1Var, final boolean z, final boolean z2, final boolean z3, x83 x83Var, final x83 x83Var2, List list, ra3 ra3Var, final int i, final int i2) {
        int i3;
        final List list2;
        int i4;
        x83 x83Var3;
        float f;
        lj ljVar;
        Object rh5Var;
        xj1 xj1Var;
        Boolean bool;
        lj ljVar2;
        ra3 ra3Var2;
        oy4 oy4Var;
        qz6 qz6Var;
        e04 e04Var;
        ra3 ra3Var3 = ra3Var;
        lu4Var.getClass();
        ff1Var.getClass();
        int i5 = ff1Var.b;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var3.c0(-1098856508);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var3.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i3 | (ra3Var3.h(ff1Var) ? 32 : 16) | (ra3Var3.g(z2) ? 2048 : 1024) | (ra3Var3.g(z3) ? 16384 : 8192) | (ra3Var3.h(x83Var2) ? 1048576 : 524288);
        int i7 = i2 & 128;
        if (i7 != 0) {
            i4 = i6 | 12582912;
            list2 = list;
        } else {
            list2 = list;
            i4 = i6 | (ra3Var3.f(list2) ? 8388608 : 4194304);
        }
        int i8 = i4;
        if (ra3Var3.R(i8 & 1, (i8 & 4793491) != 4793490)) {
            if (i7 != 0) {
                list2 = null;
            }
            Context context = (Context) ra3Var3.j(id.b);
            boolean zF = ra3Var3.f(context) | ra3Var3.f((Configuration) ra3Var3.j(id.a));
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = j33.b(sh9.a(context).B, ra3Var3);
            }
            long j = ((ef1) objO).a;
            fg1 fg1VarM = ((hn4) ra3Var3.j(jn4.a)).a;
            if (z) {
                ra3Var3.a0(560878543);
            } else {
                ra3Var3.a0(560879366);
                fg1VarM = xq7.m(context, z2);
            }
            ra3Var3.p(false);
            Object objO2 = ra3Var3.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.TRUE);
                ra3Var3.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            Object objO3 = ra3Var3.O();
            if (objO3 == lo8Var) {
                objO3 = pk4.a(0.0f);
                ra3Var3.k0(objO3);
            }
            lj ljVar3 = (lj) objO3;
            if (z3) {
                f = st6.d;
            } else {
                int i9 = st6.a;
                f = 24.0f;
            }
            fg1 fg1Var = fg1VarM;
            List list3 = list2;
            qz6 qz6VarA = wj.a(f, mn1.c, null, ra3Var3, 0, 12);
            boolean zH = ra3Var3.h(ljVar3);
            Object objO4 = ra3Var3.O();
            int i10 = 23;
            if (zH || objO4 == lo8Var) {
                objO4 = new g8(i10, ljVar3);
                ra3Var3.k0(objO4);
            }
            lu4 lu4VarD = ia9.d(lu4Var, (o93) objO4);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarD);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z4 = ra3Var3.S;
            e04 e04Var2 = u64.M0;
            if (z4) {
                ra3Var3.k(e04Var2);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var3, sn4VarD);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var3, lu4VarD2);
            long j2 = fg1Var.h;
            long j3 = fg1Var.a;
            Object objO5 = ra3Var3.O();
            if (objO5 == lo8Var) {
                objO5 = pk4.a(z3 ? 1.0f : 0.0f);
                ra3Var3.k0(objO5);
            }
            lj ljVar4 = (lj) objO5;
            Object objO6 = ra3Var3.O();
            if (objO6 == lo8Var) {
                objO6 = pk4.a(z3 ? 0.0f : -15.0f);
                ra3Var3.k0(objO6);
            }
            lj ljVar5 = (lj) objO6;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zH2 = ((i8 & 57344) == 16384) | ra3Var3.h(ljVar5) | ra3Var3.h(ljVar3) | ra3Var3.h(ljVar4);
            Object objO7 = ra3Var3.O();
            if (zH2 || objO7 == lo8Var) {
                ljVar = ljVar4;
                xj1Var = xj1Var3;
                bool = boolValueOf;
                ljVar2 = ljVar5;
                ra3Var2 = ra3Var3;
                oy4Var = oy4Var2;
                rh5Var = new rh5(oy4Var, z3, ljVar2, ljVar3, ljVar, null);
                ra3Var2.k0(rh5Var);
            } else {
                ljVar2 = ljVar5;
                ra3Var2 = ra3Var3;
                xj1Var = xj1Var3;
                bool = boolValueOf;
                oy4Var = oy4Var2;
                ljVar = ljVar4;
                rh5Var = objO7;
            }
            f79.c((n93) rh5Var, ra3Var2, bool);
            Object objO8 = ra3Var2.O();
            if (objO8 == lo8Var) {
                objO8 = new ar3(oy4Var, null, 3);
                ra3Var2.k0(objO8);
            }
            f79.c((n93) objO8, ra3Var2, mm7.a);
            String strC = p6a.c(z3 ? R.string.accessibility_selected : R.string.accessibility_not_selected, ra3Var2);
            boolean zD = ra3Var2.d(i5);
            Object objO9 = ra3Var2.O();
            if (zD || objO9 == lo8Var) {
                objO9 = j33.b(hw4.b(i5), ra3Var2);
            }
            long j4 = ((ef1) objO9).a;
            lj ljVar6 = ljVar2;
            ef1 ef1Var = hw4.j(r21.D) == i5 ? new ef1(fg1Var.B) : null;
            xz2 xz2Var = nt6.c;
            boolean zF2 = ra3Var2.f(r23) | ra3Var2.e(j4) | ra3Var2.e(j) | ra3Var2.f(ef1Var);
            ef1 ef1Var2 = ef1Var;
            Object objO10 = ra3Var2.O();
            if (zF2 || objO10 == lo8Var) {
                objO10 = new r50(r23, j4, j, ef1Var2, 2);
                qz6Var = r23;
                ra3Var2.k0(objO10);
            } else {
                qz6Var = qz6VarA;
            }
            lu4 lu4VarB = d79.b(xz2Var, (z83) objO10);
            boolean zF3 = ra3Var2.f(qz6Var);
            Object objO11 = ra3Var2.O();
            if (zF3 || objO11 == lo8Var) {
                objO11 = new yq(qz6Var, 13);
                ra3Var2.k0(objO11);
            }
            lu4 lu4VarB2 = j89.b(lu4VarB, (z83) objO11);
            boolean zF4 = ra3Var2.f(strC) | ((i8 & 112) == 32 || ra3Var2.h(ff1Var));
            Object objO12 = ra3Var2.O();
            if (zF4 || objO12 == lo8Var) {
                objO12 = new z94(26, ff1Var, strC);
                ra3Var2.k0(objO12);
            }
            lu4 lu4VarB3 = pk6.b(lu4VarB2, false, (z83) objO12);
            Object objO13 = ra3Var2.O();
            if (objO13 == lo8Var) {
                x83Var3 = x83Var;
                objO13 = new f55(6, x83Var3);
                ra3Var2.k0(objO13);
            } else {
                x83Var3 = x83Var;
            }
            x83 x83Var4 = (x83) objO13;
            boolean z5 = (i8 & 3670016) == 1048576;
            Object objO14 = ra3Var2.O();
            if (z5 || objO14 == lo8Var) {
                objO14 = new f55(7, x83Var2);
                ra3Var2.k0(objO14);
            }
            lu4 lu4VarD3 = u58.d(lu4VarB3, x83Var4, (x83) objO14, 239);
            s86 s86Var = t86.a;
            lu4VarD3.getClass();
            s86Var.getClass();
            if (list3 != null && !list3.isEmpty()) {
                lu4VarD3 = rk3.e(lu4VarD3, list3, s86Var);
            }
            b30 b30Var2 = ro3.Z;
            t70 t70Var = t70.a;
            lu4 lu4VarA = t70Var.a(lu4VarD3, b30Var2);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarA);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var = e04Var2;
                ra3Var2.k(e04Var);
            } else {
                e04Var = r13;
                ra3Var2.n0();
            }
            t58.e(xj1Var2, ra3Var2, sn4VarD2);
            xj1 xj1Var6 = xj1Var;
            t58.e(xj1Var6, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var4, ra3Var2);
            t58.e(xj1Var5, ra3Var2, lu4VarD4);
            boolean zH3 = ra3Var2.h(ljVar) | ra3Var2.h(ljVar6);
            Object objO15 = ra3Var2.O();
            if (zH3 || objO15 == lo8Var) {
                objO15 = new z94(27, ljVar, ljVar6);
                ra3Var2.k0(objO15);
            }
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = j89.b(iu4Var, (z83) objO15).c(xz2Var);
            boolean zE = ra3Var2.e(j2);
            Object objO16 = ra3Var2.O();
            if (zE || objO16 == lo8Var) {
                objO16 = new v5(23, j2);
                ra3Var2.k0(objO16);
            }
            lu4 lu4VarB4 = d79.b(lu4VarC, (z83) objO16);
            sn4 sn4VarD3 = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarB4);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var2, ra3Var2, sn4VarD3);
            t58.e(xj1Var6, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var4, ra3Var2);
            t58.e(xj1Var5, ra3Var2, lu4VarD5);
            ra3 ra3Var4 = ra3Var2;
            uq3.a(no8.e(R.drawable.ic_big_check, ra3Var2, 6), null, t70Var.a(iu4Var, b30Var2), j3, ra3Var4, 48, 0);
            ra3Var3 = ra3Var4;
            uq1.s(ra3Var3, true, true, true);
            list2 = list3;
        } else {
            x83Var3 = x83Var;
            ra3Var3.U();
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            final x83 x83Var5 = x83Var3;
            m16VarT.d = new n93() { // from class: ph5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    jf9.a(lu4Var, ff1Var, z, z2, z3, x83Var5, x83Var2, list2, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r3 == 1.0d) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap b(android.graphics.drawable.Drawable r17, android.graphics.Bitmap.Config r18, defpackage.gt6 r19, defpackage.kb6 r20, defpackage.gt6 r21, boolean r22) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            r6 = r20
            r7 = r21
            boolean r3 = r0 instanceof android.graphics.drawable.BitmapDrawable
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r11 = 32
            if (r3 == 0) goto L5a
            r3 = r0
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            android.graphics.Bitmap r12 = r3.getBitmap()
            android.graphics.Bitmap$Config r3 = r12.getConfig()
            if (r1 == 0) goto L29
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 != r4) goto L27
            goto L29
        L27:
            r4 = r1
            goto L2b
        L29:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
        L2b:
            if (r3 != r4) goto L5a
            if (r22 == 0) goto L30
            goto L59
        L30:
            int r3 = r12.getWidth()
            int r4 = r12.getHeight()
            long r3 = defpackage.h99.a(r3, r4, r2, r6, r7)
            long r13 = r3 >> r11
            int r5 = (int) r13
            long r3 = r3 & r9
            int r3 = (int) r3
            r6 = r3
            int r3 = r12.getWidth()
            int r4 = r12.getHeight()
            r8 = r7
            r7 = r20
            double r3 = defpackage.h99.b(r3, r4, r5, r6, r7, r8)
            r6 = r7
            r7 = r8
            r13 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 != 0) goto L5a
        L59:
            return r12
        L5a:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r3 = defpackage.ar7.b(r0)
            r4 = 512(0x200, float:7.175E-43)
            if (r3 <= 0) goto L67
            goto L68
        L67:
            r3 = r4
        L68:
            int r5 = defpackage.ar7.a(r0)
            if (r5 <= 0) goto L6f
            r4 = r5
        L6f:
            long r12 = defpackage.h99.a(r3, r4, r2, r6, r7)
            long r14 = r12 >> r11
            int r2 = (int) r14
            long r8 = r12 & r9
            int r5 = (int) r8
            r16 = r4
            r4 = r2
            r2 = r3
            r3 = r16
            double r4 = defpackage.h99.b(r2, r3, r4, r5, r6, r7)
            double r6 = (double) r2
            double r6 = r6 * r4
            int r2 = defpackage.ln4.h(r6)
            double r6 = (double) r3
            double r4 = r4 * r6
            int r3 = defpackage.ln4.h(r4)
            if (r1 == 0) goto L95
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 != r4) goto L97
        L95:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
        L97:
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r2, r3, r1)
            android.graphics.Rect r4 = r0.getBounds()
            int r5 = r4.left
            int r6 = r4.top
            int r7 = r4.right
            int r4 = r4.bottom
            r8 = 0
            r0.setBounds(r8, r8, r2, r3)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r1)
            r0.draw(r2)
            r0.setBounds(r5, r6, r7, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf9.b(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, gt6, kb6, gt6, boolean):android.graphics.Bitmap");
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(14.0f, 10.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(11.0f);
        bj5Var.n(10.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 6.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(11.0f);
        bj5Var.n(6.0f);
        bj5Var.c();
        bj5Var.j(18.0f, 14.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(4.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.0f);
        bj5Var.o(4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(4.0f);
        bj5Var.o(-2.0f);
        bj5Var.f(18.0f);
        bj5Var.c();
        bj5Var.j(3.0f, 16.0f);
        bj5Var.g(7.0f);
        bj5Var.o(-2.0f);
        bj5Var.f(3.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
