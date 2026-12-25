package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra3 {
    public int A;
    public int B;
    public boolean C;
    public final qa3 D;
    public final ArrayList E;
    public boolean F;
    public iv6 G;
    public jv6 H;
    public mv6 I;
    public boolean J;
    public qk5 K;
    public l81 L;
    public final xk1 M;
    public ma3 N;
    public i03 O;
    public xr6 P;
    public final gl1 Q;
    public final xq1 R;
    public boolean S;
    public long T;
    public sa3 U;
    public final il7 a;
    public final dl1 b;
    public final jv6 c;
    public final ky4 d;
    public final l81 e;
    public final l81 f;
    public final i86 g;
    public final il1 h;
    public ua3 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public jx4 p;
    public boolean q;
    public boolean r;
    public lx4 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final ux3 n = new ux3();
    public final ArrayList s = new ArrayList();
    public final ux3 t = new ux3();
    public qk5 u = qk5.X;
    public final ux3 x = new ux3();
    public int z = -1;

    public ra3(il7 il7Var, dl1 dl1Var, jv6 jv6Var, ky4 ky4Var, l81 l81Var, l81 l81Var2, i86 i86Var, il1 il1Var) {
        this.a = il7Var;
        this.b = dl1Var;
        this.c = jv6Var;
        this.d = ky4Var;
        this.e = l81Var;
        this.f = l81Var2;
        this.g = i86Var;
        this.h = il1Var;
        this.C = dl1Var.f() || dl1Var.d();
        this.D = new qa3(0, this);
        this.E = new ArrayList();
        iv6 iv6VarE = jv6Var.e();
        iv6VarE.c();
        this.G = iv6VarE;
        jv6 jv6Var2 = new jv6();
        if (dl1Var.f()) {
            jv6Var2.c();
        }
        if (dl1Var.d()) {
            jv6Var2.e0 = new lx4();
        }
        this.H = jv6Var2;
        mv6 mv6VarH = jv6Var2.h();
        mv6VarH.e(true);
        this.I = mv6VarH;
        this.M = new xk1(this, l81Var);
        iv6 iv6VarE2 = this.H.e();
        try {
            ma3 ma3VarA = iv6VarE2.a(0);
            iv6VarE2.c();
            this.N = ma3VarA;
            this.O = new i03();
            this.Q = new gl1(this);
            xq1 xq1VarJ = dl1Var.j();
            xq1 xq1VarB = B();
            this.R = xq1VarJ.F(xq1VarB == null ? gr2.U : xq1VarB);
        } catch (Throwable th) {
            iv6VarE2.c();
            throw th;
        }
    }

    public static final int Q(ra3 ra3Var, int i, boolean z, int i2) throws Throwable {
        int i3;
        long[] jArr;
        int i4;
        int i5;
        iv6 iv6Var;
        iv6 iv6Var2 = ra3Var.G;
        int i6 = 0;
        if (iv6Var2.j(i)) {
            int i7 = iv6Var2.i(i);
            Object objP = iv6Var2.p(iv6Var2.b, i);
            if (i7 == 206 && oz3.d(objP, al1.e)) {
                Object objH = iv6Var2.h(i, 0);
                va3 va3Var = objH instanceof va3 ? (va3) objH : null;
                c36 c36Var = va3Var != null ? va3Var.a : null;
                oa3 oa3Var = c36Var instanceof oa3 ? (oa3) c36Var : null;
                if (oa3Var != null) {
                    iy4 iy4Var = oa3Var.U.e;
                    Object[] objArr = iy4Var.b;
                    long[] jArr2 = iy4Var.a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr2[i8];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i6;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        ra3 ra3Var2 = (ra3) objArr[(i8 << 3) + i11];
                                        jv6 jv6Var = ra3Var2.c;
                                        if (jv6Var.V <= 0 || (jv6Var.U[1] & 67108864) == 0) {
                                            i5 = i6;
                                        } else {
                                            il1 il1Var = ra3Var2.h;
                                            synchronized (il1Var.X) {
                                                il1Var.p();
                                                hy4 hy4Var = il1Var.h0;
                                                il1Var.h0 = k0a.c();
                                                try {
                                                    il1Var.p0.h0(hy4Var);
                                                } catch (Throwable th) {
                                                    il1Var.h0 = hy4Var;
                                                    throw th;
                                                }
                                            }
                                            l81 l81Var = new l81();
                                            ra3Var2.L = l81Var;
                                            iv6 iv6VarE = ra3Var2.c.e();
                                            try {
                                                ra3Var2.G = iv6VarE;
                                                xk1 xk1Var = ra3Var2.M;
                                                l81 l81Var2 = xk1Var.b;
                                                try {
                                                    xk1Var.b = l81Var;
                                                    ra3Var2.P(0);
                                                    xk1 xk1Var2 = ra3Var2.M;
                                                    xk1Var2.b();
                                                    try {
                                                        if (xk1Var2.c) {
                                                            iv6Var = iv6VarE;
                                                            try {
                                                                xk1Var2.b.a.f(ed5.c);
                                                                if (xk1Var2.c) {
                                                                    xk1Var2.d(false);
                                                                    xk1Var2.d(false);
                                                                    xk1Var2.b.a.f(oc5.c);
                                                                    i5 = 0;
                                                                    xk1Var2.c = false;
                                                                }
                                                                xk1Var.b = l81Var2;
                                                                iv6Var.c();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                xk1Var.b = l81Var2;
                                                                throw th;
                                                            }
                                                        } else {
                                                            iv6Var = iv6VarE;
                                                        }
                                                        xk1Var.b = l81Var2;
                                                        iv6Var.c();
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        iv6Var.c();
                                                        throw th;
                                                    }
                                                    i5 = 0;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    iv6Var = iv6VarE;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                iv6Var = iv6VarE;
                                            }
                                        }
                                        ra3Var.b.r(ra3Var2.h);
                                    } else {
                                        jArr2 = jArr2;
                                        i5 = i6;
                                        i9 = i9;
                                    }
                                    j >>= i9;
                                    i11++;
                                    i9 = i9;
                                    i6 = i5;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                i4 = i6;
                                if (i10 != i9) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                i4 = i6;
                            }
                            if (i8 == length) {
                                break;
                            }
                            i8++;
                            i6 = i4;
                            jArr2 = jArr;
                        }
                    }
                }
                return iv6Var2.o(i);
            }
            i3 = 1;
            if (!iv6Var2.l(i)) {
                return iv6Var2.o(i);
            }
        } else {
            i3 = 1;
            if (iv6Var2.d(i)) {
                int i12 = iv6Var2.b[(i * 5) + 3] + i;
                int iQ = 0;
                for (int i13 = i + 1; i13 < i12; i13 += iv6Var2.b[(i13 * 5) + 3]) {
                    boolean zL = iv6Var2.l(i13);
                    if (zL) {
                        ra3Var.M.c();
                        xk1 xk1Var3 = ra3Var.M;
                        Object objN = iv6Var2.n(i13);
                        xk1Var3.c();
                        xk1Var3.h.add(objN);
                    }
                    iQ += Q(ra3Var, i13, zL || z, zL ? 0 : i2 + iQ);
                    if (zL) {
                        ra3Var.M.c();
                        ra3Var.M.a();
                    }
                }
                if (!iv6Var2.l(i)) {
                    return iQ;
                }
            } else if (!iv6Var2.l(i)) {
                return iv6Var2.o(i);
            }
        }
        return i3;
    }

    public final boolean A() {
        if (!D() || this.w) {
            return true;
        }
        m16 m16VarZ = z();
        return (m16VarZ == null || (m16VarZ.b & 4) == 0) ? false : true;
    }

    public final gl1 B() {
        if (this.b.k()) {
            return this.Q;
        }
        return null;
    }

    public final boolean C() {
        return this.S;
    }

    public final boolean D() {
        m16 m16VarZ;
        return (this.S || this.y || this.w || (m16VarZ = z()) == null || (m16VarZ.b & 8) != 0) ? false : true;
    }

    public final void E(ArrayList arrayList) {
        iv6 iv6Var;
        ra3 ra3Var = this;
        l81 l81Var = ra3Var.f;
        xk1 xk1Var = ra3Var.M;
        l81 l81Var2 = xk1Var.b;
        try {
            xk1Var.b = l81Var;
            l81Var.a.f(cd5.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ch5 ch5Var = (ch5) arrayList.get(i);
                ov4 ov4Var = (ov4) ch5Var.U;
                ov4Var.getClass();
                ma3 ma3VarA = l1a.a(null);
                jv6 jv6VarD = lv6.d(null);
                int iB = jv6VarD.b(ma3VarA);
                qx3 qx3Var = new qx3();
                xk1Var.b();
                nd5 nd5Var = xk1Var.b.a;
                nd5Var.f(lc5.c);
                u79.f(nd5Var, 0, qx3Var, 1, ma3VarA);
                if (jv6VarD == ra3Var.H) {
                    if (!ra3Var.I.w) {
                        al1.a("Check failed");
                    }
                    ra3Var.w();
                }
                iv6 iv6VarE = jv6VarD.e();
                try {
                    iv6VarE.r(iB);
                    xk1Var.f = iB;
                    l81 l81Var3 = new l81();
                    try {
                        iv6Var = iv6VarE;
                        try {
                            J(null, null, null, kr2.U, new e5(this, l81Var3, iv6VarE, ov4Var, 18));
                            l81 l81Var4 = xk1Var.b;
                            l81Var4.getClass();
                            if (!l81Var3.a.e()) {
                                nd5 nd5Var2 = l81Var4.a;
                                nd5Var2.f(hc5.c);
                                u79.f(nd5Var2, 0, l81Var3, 1, qx3Var);
                            }
                            iv6Var.c();
                            xk1Var.b.a.f(ed5.c);
                            i++;
                            ra3Var = this;
                        } catch (Throwable th) {
                            th = th;
                            iv6Var.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iv6Var = iv6VarE;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iv6Var = iv6VarE;
                }
            }
            xk1Var.b();
            xk1Var.b.a.f(pc5.c);
            xk1Var.f = 0;
            xk1Var.b = l81Var2;
        } catch (Throwable th4) {
            xk1Var.b = l81Var2;
            throw th4;
        }
    }

    public final void F(qk5 qk5Var, Object obj) {
        Y(126665345, null);
        G();
        l0(obj);
        long j = this.T;
        try {
            this.T = 126665345L;
            if (this.S) {
                mv6.z(this.I);
            }
            boolean z = (this.S || oz3.d(this.G.f(), qk5Var)) ? false : true;
            if (z) {
                M(qk5Var);
            }
            V(202, al1.c, qk5Var, 0);
            this.K = null;
            boolean z2 = this.w;
            this.w = z;
            hw9.b(this, new ij1(-59194059, true, new a0(23, obj)));
            this.w = z2;
            p(false);
            this.K = null;
            this.T = j;
            p(false);
        } catch (Throwable th) {
            try {
                t29.c(th, new na3(1, this));
                throw th;
            } catch (Throwable th2) {
                p(false);
                this.K = null;
                this.T = j;
                p(false);
                throw th2;
            }
        }
    }

    public final Object G() {
        boolean z = this.S;
        lo8 lo8Var = wk1.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof u66)) {
                return objM;
            }
        } else if (this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected");
            return lo8Var;
        }
        return lo8Var;
    }

    public final List H() {
        dl1 dl1Var = this.b;
        cl1 cl1VarH = dl1Var.h();
        il1 il1Var = cl1VarH != null ? (il1) cl1VarH : null;
        if (il1Var != null) {
            jv6 jv6Var = il1Var.Z;
            iv6 iv6VarE = lv6.d(jv6Var).e();
            try {
                Integer numD = r29.d(iv6VarE, dl1Var, 0, iv6VarE.c);
                iv6VarE.c();
                if (numD != null) {
                    iv6 iv6VarE2 = lv6.d(jv6Var).e();
                    try {
                        return df1.U(r29.f(iv6VarE2, numD.intValue(), 0), il1Var.p0.H());
                    } finally {
                        iv6VarE2.c();
                    }
                }
            } catch (Throwable th) {
                iv6VarE.c();
                throw th;
            }
        }
        return kr2.U;
    }

    public final int I(int i) {
        int iQ = this.G.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.G.k(iQ)) {
                i2++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    public final Object J(il1 il1Var, il1 il1Var2, Integer num, List list, x83 x83Var) {
        Object objC;
        boolean z = this.F;
        int i = this.k;
        try {
            this.F = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ch5 ch5Var = (ch5) list.get(i2);
                m16 m16Var = (m16) ch5Var.U;
                Object obj = ch5Var.V;
                if (obj != null) {
                    g0(m16Var, obj);
                } else {
                    g0(m16Var, null);
                }
            }
            if (il1Var == null) {
                objC = x83Var.c();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (il1Var2 == null || il1Var2.equals(il1Var) || iIntValue < 0) {
                    objC = x83Var.c();
                } else {
                    il1Var.l0 = il1Var2;
                    il1Var.m0 = iIntValue;
                    try {
                        objC = x83Var.c();
                        il1Var.l0 = null;
                        il1Var.m0 = 0;
                    } catch (Throwable th) {
                        il1Var.l0 = null;
                        il1Var.m0 = 0;
                        throw th;
                    }
                }
                if (objC == null) {
                    objC = x83Var.c();
                }
            }
            this.F = z;
            this.k = i;
            return objC;
        } catch (Throwable th2) {
            this.F = z;
            this.k = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[LOOP:7: B:37:0x00cb->B:56:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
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
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0177
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void K() {
        /*
            Method dump skipped, instruction units count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra3.K():void");
    }

    public final void L() throws Throwable {
        int i;
        P(this.G.g);
        xk1 xk1Var = this.M;
        xk1Var.d(false);
        ux3 ux3Var = xk1Var.d;
        ra3 ra3Var = xk1Var.a;
        iv6 iv6Var = ra3Var.G;
        if (iv6Var.c > 0 && ux3Var.a(-2) != (i = iv6Var.i)) {
            if (!xk1Var.c && xk1Var.e) {
                xk1Var.d(false);
                xk1Var.b.a.f(sc5.c);
                xk1Var.c = true;
            }
            if (i > 0) {
                ma3 ma3VarA = iv6Var.a(i);
                ux3Var.c(i);
                xk1Var.d(false);
                nd5 nd5Var = xk1Var.b.a;
                nd5Var.f(rc5.c);
                u79.e(nd5Var, 0, ma3VarA);
                xk1Var.c = true;
            }
        }
        xk1Var.b.a.f(ad5.c);
        int i2 = xk1Var.f;
        iv6 iv6Var2 = ra3Var.G;
        xk1Var.f = iv6Var2.b[(iv6Var2.g * 5) + 3] + i2;
    }

    public final void M(qk5 qk5Var) {
        lx4 lx4Var = this.v;
        if (lx4Var == null) {
            lx4Var = new lx4();
            this.v = lx4Var;
        }
        lx4Var.i(this.G.g, qk5Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void N(int i, int i2, int i3) {
        iv6 iv6Var = this.G;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (iv6Var.q(i) == i2) {
                i3 = i2;
            } else if (iv6Var.q(i2) == i) {
                i3 = i;
            } else if (iv6Var.q(i) == iv6Var.q(i2)) {
                i3 = iv6Var.q(i);
            } else {
                int iQ = i;
                int i4 = 0;
                while (iQ > 0 && iQ != i3) {
                    iQ = iv6Var.q(iQ);
                    i4++;
                }
                int iQ2 = i2;
                int i5 = 0;
                while (iQ2 > 0 && iQ2 != i3) {
                    iQ2 = iv6Var.q(iQ2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iQ3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iQ3 = iv6Var.q(iQ3);
                }
                int i8 = i5 - i4;
                int iQ4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iQ4 = iv6Var.q(iQ4);
                }
                i3 = iQ3;
                for (int iQ5 = iQ4; i3 != iQ5; iQ5 = iv6Var.q(iQ5)) {
                    i3 = iv6Var.q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (iv6Var.l(i)) {
                this.M.a();
            }
            i = iv6Var.q(i);
        }
        o(i2, i3);
    }

    public final Object O() {
        boolean z = this.S;
        lo8 lo8Var = wk1.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof u66)) {
                return objM instanceof va3 ? ((va3) objM).a : objM;
            }
        } else if (this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected");
            return lo8Var;
        }
        return lo8Var;
    }

    public final void P(int i) throws Throwable {
        boolean zL = this.G.l(i);
        xk1 xk1Var = this.M;
        if (zL) {
            xk1Var.c();
            Object objN = this.G.n(i);
            xk1Var.c();
            xk1Var.h.add(objN);
        }
        Q(this, i, zL, 0);
        xk1Var.c();
        if (zL) {
            xk1Var.a();
        }
    }

    public final boolean R(int i, boolean z) {
        m16 m16VarZ;
        if ((i & 1) == 0 && (this.S || this.y)) {
            xr6 xr6Var = this.P;
            if (xr6Var != null && (m16VarZ = z()) != null && xr6Var.a()) {
                int i2 = m16VarZ.b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                m16VarZ.b = i3;
                m16VarZ.b = (this.y ? i2 | 129 : i3 & (-129)) | 256;
                nd5 nd5Var = this.M.b.a;
                nd5Var.f(zc5.c);
                u79.e(nd5Var, 0, m16VarZ);
                this.b.q(m16VarZ);
                return false;
            }
        } else if (!z && D()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    public final void S() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.G.s() + this.l;
            return;
        }
        iv6 iv6Var = this.G;
        int iG = iv6Var.g();
        int[] iArr = iv6Var.b;
        int i = iv6Var.g;
        Object objP = i < iv6Var.h ? iv6Var.p(iArr, i) : null;
        Object objF = iv6Var.f();
        int i2 = this.m;
        lo8 lo8Var = wk1.a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(lo8Var)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) iG), 3) ^ ((long) i2);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i2);
            }
            Z(null, (iArr[(iv6Var.g * 5) + 1] & 1073741824) != 0);
            K();
            iv6Var.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(lo8Var)) {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i2), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.T = jRotateLeft;
        Z(null, (iArr[(iv6Var.g * 5) + 1] & 1073741824) != 0);
        K();
        iv6Var.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
        } else if (objP instanceof Enum) {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void T() {
        iv6 iv6Var = this.G;
        int i = iv6Var.i;
        this.l = i >= 0 ? iv6Var.b[(i * 5) + 1] & 67108863 : 0;
        iv6Var.t();
    }

    public final void U() {
        if (this.l != 0) {
            al1.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        m16 m16VarZ = z();
        if (m16VarZ != null) {
            int i = m16VarZ.b;
            if ((i & 128) == 0) {
                m16VarZ.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            T();
        } else {
            K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0326  */
    /* JADX WARN: Code duplicated, block: B:176:0x033c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0357  */
    /* JADX WARN: Code duplicated, block: B:180:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x036a  */
    /* JADX WARN: Code duplicated, block: B:187:0x036d  */
    /* JADX WARN: Code duplicated, block: B:188:0x036f  */
    /* JADX WARN: Code duplicated, block: B:192:0x039d  */
    /* JADX WARN: Code duplicated, block: B:193:0x039f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    public final void V(int i, Object obj, Object obj2, int i2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        ua3 ua3Var;
        ua3 ua3Var2;
        ArrayList arrayList;
        lx4 lx4Var;
        int i3;
        Object objValueOf;
        hy4 hy4Var;
        Object objG;
        yx4 yx4Var;
        mv6 mv6Var;
        int i4;
        Object obj3;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        int i9;
        iv6 iv6Var;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        iv6 iv6Var2;
        int i13;
        Object objP;
        mv6 mv6Var2;
        int i14;
        ua3 ua3Var3;
        Object obj4 = obj;
        if (this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.m;
        Object obj5 = wk1.a;
        if (obj4 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) i15);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj4 == null) {
                this.m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.S) {
                this.G.k++;
                mv6Var2 = this.I;
                i14 = mv6Var2.t;
                if (z) {
                    mv6Var2.Q(obj5, obj5, true, i);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    mv6Var2.Q(obj4, obj2, false, i);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    mv6Var2.Q(obj4, obj5, false, i);
                }
                ua3Var3 = this.j;
                if (ua3Var3 != null) {
                    int i16 = (-2) - i14;
                    z34 z34Var = new z34(-1, i, i16, -1);
                    ua3Var3.e.i(i16, new hh3(-1, this.k - ua3Var3.b, 0));
                    ua3Var3.d.add(z34Var);
                }
                v(z, null);
                return;
            }
            if (i2 != 1 && this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.j == null) {
                int iG = this.G.g();
                if (!z2 && iG == i) {
                    iv6Var2 = this.G;
                    i13 = iv6Var2.g;
                    if (i13 < iv6Var2.h) {
                        objP = iv6Var2.p(iv6Var2.b, i13);
                    } else {
                        objP = null;
                    }
                    if (oz3.d(obj4, objP)) {
                        Z(obj2, z);
                        z3 = z2;
                    }
                }
                iv6Var = this.G;
                iArr = iv6Var.b;
                arrayList2 = new ArrayList();
                if (iv6Var.k <= 0) {
                    i10 = iv6Var.g;
                    while (i10 < iv6Var.h) {
                        int i17 = i10 * 5;
                        int i18 = iArr[i17];
                        Object objP2 = iv6Var.p(iArr, i10);
                        i11 = iArr[i17 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new z34(objP2, i18, i10, i12));
                        i10 += iArr[i17 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.j = new ua3(this.k, arrayList2);
            } else {
                z3 = z2;
            }
            ua3Var = this.j;
            if (ua3Var != null) {
                arrayList = ua3Var.d;
                lx4Var = ua3Var.e;
                i3 = ua3Var.b;
                if (obj4 != null) {
                    objValueOf = new g14(Integer.valueOf(i), obj4);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                hy4Var = ((fw4) ua3Var.f.getValue()).a;
                objG = hy4Var.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof yx4) {
                    yx4Var = (yx4) objG;
                    Object objL = yx4Var.l(0);
                    if (yx4Var.i()) {
                        hy4Var.k(objValueOf);
                    }
                    if (yx4Var.b == 1) {
                        hy4Var.m(objValueOf, yx4Var.f());
                    }
                    objG = objL;
                } else {
                    hy4Var.k(objValueOf);
                }
                z34 z34Var2 = (z34) objG;
                if (!z3 || z34Var2 == null) {
                    this.G.k++;
                    this.S = true;
                    this.K = null;
                    if (this.I.w) {
                        mv6 mv6VarH = this.H.h();
                        this.I = mv6VarH;
                        mv6VarH.M();
                        this.J = false;
                        this.K = null;
                    }
                    this.I.d();
                    mv6Var = this.I;
                    int i19 = mv6Var.t;
                    if (z) {
                        mv6Var.Q(obj5, obj5, true, i);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i4 = 0;
                        mv6Var.Q(obj5, obj2, false, i);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        mv6Var.Q(obj3, obj5, false, i);
                    }
                    this.N = this.I.b(i19);
                    int i20 = (-2) - i19;
                    z34 z34Var3 = new z34(-1, i, i20, -1);
                    lx4Var.i(i20, new hh3(-1, this.k - i3, i4));
                    arrayList.add(z34Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.k;
                    }
                    ua3Var2 = new ua3(i5, arrayList3);
                } else {
                    int i21 = z34Var2.c;
                    arrayList.add(z34Var2);
                    hh3 hh3Var = (hh3) lx4Var.b(i21);
                    this.k = (hh3Var != null ? hh3Var.b : -1) + i3;
                    hh3 hh3Var2 = (hh3) lx4Var.b(i21);
                    int i22 = hh3Var2 != null ? hh3Var2.a : -1;
                    int i23 = ua3Var.c;
                    int i24 = i22 - i23;
                    int i25 = 8;
                    if (i22 <= i23) {
                        i6 = i24;
                        if (i23 > i22) {
                            Object[] objArr3 = lx4Var.c;
                            long[] jArr = lx4Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j = jArr[i26];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                hh3 hh3Var3 = (hh3) objArr3[(i26 << 3) + i28];
                                                int i29 = hh3Var3.a;
                                                if (i29 == i22) {
                                                    hh3Var3.a = i23;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i22 + 1 <= i29 && i29 < i23) {
                                                        hh3Var3.a = i29 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i28++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i26 == length) {
                                        break;
                                    }
                                    i26++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = lx4Var.c;
                        long[] jArr2 = lx4Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j2 = jArr2[i30];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length2)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j2 & 255) < 128) {
                                            i9 = i25;
                                            hh3 hh3Var4 = (hh3) objArr4[(i30 << 3) + i32];
                                            i8 = i24;
                                            int i33 = hh3Var4.a;
                                            if (i33 == i22) {
                                                hh3Var4.a = i23;
                                            } else if (i23 <= i33 && i33 < i22) {
                                                hh3Var4.a = i33 + 1;
                                            }
                                        } else {
                                            i8 = i24;
                                            i9 = i25;
                                        }
                                        j2 >>= i9;
                                        i32++;
                                        i25 = i9;
                                        i24 = i8;
                                    }
                                    i6 = i24;
                                    if (i31 != i25) {
                                        break;
                                    }
                                } else {
                                    i6 = i24;
                                }
                                if (i30 == length2) {
                                    break;
                                }
                                i30++;
                                i24 = i6;
                                i25 = 8;
                            }
                        } else {
                            i6 = i24;
                        }
                    }
                    xk1 xk1Var = this.M;
                    int i34 = xk1Var.f;
                    ra3 ra3Var = xk1Var.a;
                    xk1Var.f = (i21 - ra3Var.G.g) + i34;
                    this.G.r(i21);
                    if (i6 > 0) {
                        xk1Var.d(false);
                        ux3 ux3Var = xk1Var.d;
                        iv6 iv6Var3 = ra3Var.G;
                        if (iv6Var3.c > 0 && ux3Var.a(-2) != (i7 = iv6Var3.i)) {
                            if (!xk1Var.c && xk1Var.e) {
                                xk1Var.d(false);
                                xk1Var.b.a.f(sc5.c);
                                xk1Var.c = true;
                            }
                            if (i7 > 0) {
                                ma3 ma3VarA = iv6Var3.a(i7);
                                ux3Var.c(i7);
                                xk1Var.d(false);
                                nd5 nd5Var = xk1Var.b.a;
                                nd5Var.f(rc5.c);
                                u79.e(nd5Var, 0, ma3VarA);
                                xk1Var.c = true;
                            }
                        }
                        nd5 nd5Var2 = xk1Var.b.a;
                        nd5Var2.f(wc5.c);
                        nd5Var2.d[nd5Var2.e - nd5Var2.b[nd5Var2.c - 1].a] = i6;
                    }
                    Z(obj2, z);
                    ua3Var2 = null;
                }
            } else {
                ua3Var2 = null;
            }
            v(z, ua3Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.T = jRotateLeft;
        if (obj4 == null) {
            this.m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.S) {
            this.G.k++;
            mv6Var2 = this.I;
            i14 = mv6Var2.t;
            if (z) {
                mv6Var2.Q(obj5, obj5, true, i);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                mv6Var2.Q(obj4, obj2, false, i);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                mv6Var2.Q(obj4, obj5, false, i);
            }
            ua3Var3 = this.j;
            if (ua3Var3 != null) {
                int i110 = (-2) - i14;
                z34 z34Var4 = new z34(-1, i, i110, -1);
                ua3Var3.e.i(i110, new hh3(-1, this.k - ua3Var3.b, 0));
                ua3Var3.d.add(z34Var4);
            }
            v(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.j == null) {
            int iG2 = this.G.g();
            if (!z2) {
                iv6Var2 = this.G;
                i13 = iv6Var2.g;
                if (i13 < iv6Var2.h) {
                    objP = iv6Var2.p(iv6Var2.b, i13);
                } else {
                    objP = null;
                }
                if (oz3.d(obj4, objP)) {
                    Z(obj2, z);
                    z3 = z2;
                }
            }
            iv6Var = this.G;
            iArr = iv6Var.b;
            arrayList2 = new ArrayList();
            if (iv6Var.k <= 0) {
                i10 = iv6Var.g;
                while (i10 < iv6Var.h) {
                    int i111 = i10 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = iv6Var.p(iArr, i10);
                    i11 = iArr[i111 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new z34(objP3, i112, i10, i12));
                    i10 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.j = new ua3(this.k, arrayList2);
        } else {
            z3 = z2;
        }
        ua3Var = this.j;
        if (ua3Var != null) {
            arrayList = ua3Var.d;
            lx4Var = ua3Var.e;
            i3 = ua3Var.b;
            if (obj4 != null) {
                objValueOf = new g14(Integer.valueOf(i), obj4);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            hy4Var = ((fw4) ua3Var.f.getValue()).a;
            objG = hy4Var.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof yx4) {
                yx4Var = (yx4) objG;
                Object objL2 = yx4Var.l(0);
                if (yx4Var.i()) {
                    hy4Var.k(objValueOf);
                }
                if (yx4Var.b == 1) {
                    hy4Var.m(objValueOf, yx4Var.f());
                }
                objG = objL2;
            } else {
                hy4Var.k(objValueOf);
            }
            z34 z34Var5 = (z34) objG;
            if (z3) {
            }
            this.G.k++;
            this.S = true;
            this.K = null;
            if (this.I.w) {
                mv6 mv6VarH2 = this.H.h();
                this.I = mv6VarH2;
                mv6VarH2.M();
                this.J = false;
                this.K = null;
            }
            this.I.d();
            mv6Var = this.I;
            int i113 = mv6Var.t;
            if (z) {
                mv6Var.Q(obj5, obj5, true, i);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i4 = 0;
                mv6Var.Q(obj5, obj2, false, i);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                mv6Var.Q(obj3, obj5, false, i);
            }
            this.N = this.I.b(i113);
            int i210 = (-2) - i113;
            z34 z34Var6 = new z34(-1, i, i210, -1);
            lx4Var.i(i210, new hh3(-1, this.k - i3, i4));
            arrayList.add(z34Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.k;
            }
            ua3Var2 = new ua3(i5, arrayList4);
        } else {
            ua3Var2 = null;
        }
        v(z, ua3Var2);
    }

    public final void W() {
        V(-127, null, null, 0);
    }

    public final void X(int i, bc5 bc5Var) {
        V(i, bc5Var, null, 0);
    }

    public final void Y(int i, Object obj) {
        V(i, obj, null, 0);
    }

    public final void Z(Object obj, boolean z) {
        if (z) {
            iv6 iv6Var = this.G;
            if (iv6Var.k <= 0) {
                if ((iv6Var.b[(iv6Var.g * 5) + 1] & 1073741824) == 0) {
                    wr5.a("Expected a node group");
                }
                iv6Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            xk1 xk1Var = this.M;
            xk1Var.getClass();
            xk1Var.d(false);
            nd5 nd5Var = xk1Var.b.a;
            nd5Var.f(hd5.c);
            u79.e(nd5Var, 0, obj);
        }
        this.G.u();
    }

    public final void a() {
        i();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        i03 i03Var = this.O;
        i03Var.c.c();
        i03Var.b.c();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        iv6 iv6Var = this.G;
        if (!iv6Var.f) {
            iv6Var.c();
        }
        if (this.I.w) {
            return;
        }
        w();
    }

    public final void a0(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            V(i, null, null, 0);
            return;
        }
        if (this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        iv6 iv6Var = this.G;
        boolean z = this.S;
        lo8 lo8Var = wk1.a;
        if (z) {
            iv6Var.k++;
            this.I.Q(lo8Var, lo8Var, false, i);
            v(false, null);
            return;
        }
        if (iv6Var.g() == i && ((i3 = iv6Var.g) >= iv6Var.h || (iv6Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            iv6Var.u();
            v(false, null);
            return;
        }
        if (iv6Var.k <= 0 && (i2 = iv6Var.g) != iv6Var.h) {
            int i4 = this.k;
            L();
            this.M.e(i4, iv6Var.s());
            f89.a(this.s, i2, iv6Var.g);
        }
        iv6Var.k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            mv6 mv6VarH = this.H.h();
            this.I = mv6VarH;
            mv6VarH.M();
            this.J = false;
            this.K = null;
        }
        mv6 mv6Var = this.I;
        mv6Var.d();
        int i5 = mv6Var.t;
        mv6Var.Q(lo8Var, lo8Var, false, i);
        this.N = mv6Var.b(i5);
        v(false, null);
    }

    public final void b(n93 n93Var, Object obj) {
        if (this.S) {
            nd5 nd5Var = this.O.b;
            nd5Var.f(id5.c);
            u79.e(nd5Var, 0, obj);
            qj7.f(2, n93Var);
            u79.e(nd5Var, 1, n93Var);
            return;
        }
        xk1 xk1Var = this.M;
        xk1Var.b();
        nd5 nd5Var2 = xk1Var.b.a;
        nd5Var2.f(id5.c);
        qj7.f(2, n93Var);
        u79.f(nd5Var2, 0, obj, 1, n93Var);
    }

    public final void b0(int i) {
        V(i, null, null, 0);
    }

    public final boolean c(float f) {
        Object objG = G();
        if ((objG instanceof Float) && f == ((Number) objG).floatValue()) {
            return false;
        }
        l0(Float.valueOf(f));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final ra3 c0(int i) {
        m16 m16Var;
        boolean z;
        a0(i);
        boolean z2 = this.S;
        i86 i86Var = this.g;
        ArrayList arrayList = this.E;
        il1 il1Var = this.h;
        if (z2) {
            m16 m16Var2 = new m16(il1Var);
            arrayList.add(m16Var2);
            l0(m16Var2);
            m16Var2.e = this.B;
            m16Var2.b &= -17;
            i86Var.h();
            return this;
        }
        int i2 = this.G.i;
        ArrayList arrayList2 = this.s;
        int iC = f89.c(i2, arrayList2);
        c04 c04Var = iC >= 0 ? (c04) arrayList2.remove(iC) : null;
        Object objM = this.G.m();
        if (oz3.d(objM, wk1.a)) {
            m16Var = new m16(il1Var);
            l0(m16Var);
        } else {
            objM.getClass();
            m16Var = (m16) objM;
        }
        if (c04Var == null) {
            int i3 = m16Var.b;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                m16Var.b = i3 & (-65);
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = m16Var.b;
        m16Var.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(m16Var);
        m16Var.e = this.B;
        m16Var.b &= -17;
        i86Var.h();
        int i5 = m16Var.b;
        if ((i5 & 256) != 0) {
            m16Var.b = (i5 & (-257)) | 512;
            nd5 nd5Var = this.M.b.a;
            nd5Var.f(fd5.c);
            u79.e(nd5Var, 0, m16Var);
            if (!this.y) {
                int i6 = m16Var.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.G.i;
                    m16Var.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final boolean d(int i) {
        Object objG = G();
        if ((objG instanceof Integer) && i == ((Number) objG).intValue()) {
            return false;
        }
        l0(Integer.valueOf(i));
        return true;
    }

    public final void d0(Object obj) {
        if (!this.S && this.G.g() == 207 && !oz3.d(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.g;
            this.y = true;
        }
        V(207, null, obj, 0);
    }

    public final boolean e(long j) {
        Object objG = G();
        if ((objG instanceof Long) && j == ((Number) objG).longValue()) {
            return false;
        }
        l0(Long.valueOf(j));
        return true;
    }

    public final void e0() {
        V(125, null, null, 2);
        this.r = true;
    }

    public final boolean f(Object obj) {
        if (oz3.d(G(), obj)) {
            return false;
        }
        l0(obj);
        return true;
    }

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
    public final void f0() {
        this.m = 0;
        this.G = this.c.e();
        V(100, null, null, 0);
        dl1 dl1Var = this.b;
        dl1Var.t();
        qk5 qk5VarI = dl1Var.i();
        this.x.c(this.w ? 1 : 0);
        this.w = f(qk5VarI);
        this.K = null;
        if (!this.q) {
            this.q = dl1Var.e();
        }
        if (!this.C) {
            this.C = dl1Var.f();
        }
        if (this.C) {
            i07 i07Var = hl1.a;
            i07Var.getClass();
            qk5VarI = qk5VarI.d(i07Var, new j07(B()));
        }
        this.u = qk5VarI;
        Set set = (Set) h39.c(qk5VarI, xw3.a);
        if (set != null) {
            set.add(x());
            dl1Var.o(set);
        }
        V(Long.hashCode(dl1Var.g()), null, null, 0);
    }

    public final boolean g(boolean z) {
        Object objG = G();
        if ((objG instanceof Boolean) && z == ((Boolean) objG).booleanValue()) {
            return false;
        }
        l0(Boolean.valueOf(z));
        return true;
    }

    public final boolean g0(m16 m16Var, Object obj) {
        ma3 ma3Var = m16Var.c;
        if (ma3Var == null) {
            return false;
        }
        int iB = this.G.a.b(l1a.a(ma3Var));
        if (!this.F || iB < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iC = f89.c(iB, arrayList);
        if (iC < 0) {
            int i = -(iC + 1);
            if (!(obj instanceof mc2)) {
                obj = null;
            }
            arrayList.add(i, new c04(m16Var, iB, obj));
            return true;
        }
        c04 c04Var = (c04) arrayList.get(iC);
        if (!(obj instanceof mc2)) {
            c04Var.c = null;
            return true;
        }
        Object obj2 = c04Var.c;
        if (obj2 == null) {
            c04Var.c = obj;
            return true;
        }
        if (obj2 instanceof iy4) {
            ((iy4) obj2).a(obj);
            return true;
        }
        iy4 iy4Var = sb6.a;
        iy4 iy4Var2 = new iy4(2);
        iy4Var2.k(obj2);
        iy4Var2.k(obj);
        c04Var.c = iy4Var2;
        return true;
    }

    public final boolean h(Object obj) {
        if (G() == obj) {
            return false;
        }
        l0(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void h0(hy4 hy4Var) {
        ArrayList arrayList = this.s;
        for (int i = qz8.i(arrayList); -1 < i; i--) {
            c04 c04Var = (c04) arrayList.get(i);
            ma3 ma3Var = c04Var.a.c;
            ma3 ma3VarA = ma3Var != null ? l1a.a(ma3Var) : null;
            if (ma3VarA == null || !ma3VarA.a()) {
                arrayList.remove(i);
            } else {
                int i2 = c04Var.b;
                int i3 = ma3VarA.a;
                if (i2 != i3) {
                    c04Var.b = i3;
                }
            }
        }
        Object[] objArr = hy4Var.b;
        Object[] objArr2 = hy4Var.c;
        long[] jArr = hy4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            Object obj2 = objArr2[i7];
                            obj.getClass();
                            m16 m16Var = (m16) obj;
                            ma3 ma3Var2 = m16Var.c;
                            if (ma3Var2 != null) {
                                int i8 = l1a.a(ma3Var2).a;
                                if (obj2 == m7a.g0) {
                                    obj2 = null;
                                }
                                arrayList.add(new c04(m16Var, i8, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        bf1.t(arrayList, f89.a);
    }

    public final void i() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.T = 0L;
        this.r = false;
        xk1 xk1Var = this.M;
        xk1Var.c = false;
        xk1Var.d.b = 0;
        xk1Var.f = 0;
        xk1Var.e = true;
        xk1Var.g = 0;
        xk1Var.h.clear();
        xk1Var.i = -1;
        xk1Var.j = -1;
        xk1Var.k = -1;
        xk1Var.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final void i0(int i, int i2) {
        if (m0(i) != i2) {
            if (i < 0) {
                jx4 jx4Var = this.p;
                if (jx4Var == null) {
                    jx4Var = new jx4();
                    this.p = jx4Var;
                }
                jx4Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                iArr = new int[this.G.c];
                bt.t(-1, 0, 6, iArr);
                this.o = iArr;
            }
            iArr[i] = i2;
        }
    }

    public final Object j(dx5 dx5Var) {
        return h39.c(l(), dx5Var);
    }

    public final void j0(int i, int i2) {
        int iM0 = m0(i);
        if (iM0 != i2) {
            int i3 = i2 - iM0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iM1 = m0(i) + i3;
                i0(i, iM1);
                for (int i4 = size; -1 < i4; i4--) {
                    ua3 ua3Var = (ua3) arrayList.get(i4);
                    if (ua3Var != null && ua3Var.a(i, iM1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                iv6 iv6Var = this.G;
                if (i < 0) {
                    i = iv6Var.i;
                } else if (iv6Var.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final void k(x83 x83Var) {
        if (!this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            al1.a("createNode() can only be called when inserting");
        }
        ux3 ux3Var = this.n;
        int i = ux3Var.a[ux3Var.b - 1];
        mv6 mv6Var = this.I;
        ma3 ma3VarB = mv6Var.b(mv6Var.v);
        this.l++;
        i03 i03Var = this.O;
        nd5 nd5Var = i03Var.b;
        nd5Var.f(tc5.d);
        u79.e(nd5Var, 0, x83Var);
        nd5Var.d[nd5Var.e - nd5Var.b[nd5Var.c - 1].a] = i;
        u79.e(nd5Var, 1, ma3VarB);
        nd5 nd5Var2 = i03Var.c;
        nd5Var2.f(tc5.e);
        nd5Var2.d[nd5Var2.e - nd5Var2.b[nd5Var2.c - 1].a] = i;
        u79.e(nd5Var2, 0, ma3VarB);
    }

    public final void k0(Object obj) {
        if (obj instanceof c36) {
            va3 va3Var = new va3((c36) obj, this.m - 1);
            if (this.S) {
                nd5 nd5Var = this.M.b.a;
                nd5Var.f(yc5.c);
                u79.e(nd5Var, 0, va3Var);
            }
            this.d.add(obj);
            obj = va3Var;
        }
        l0(obj);
    }

    public final qk5 l() {
        qk5 qk5Var;
        qk5 qk5Var2 = this.K;
        if (qk5Var2 != null) {
            return qk5Var2;
        }
        int iQ = this.G.i;
        boolean z = this.S;
        bc5 bc5Var = al1.c;
        if (z && this.J) {
            int iE = this.I.v;
            while (iE > 0) {
                if (this.I.s(iE) == 202 && oz3.d(this.I.t(iE), bc5Var)) {
                    Object objQ = this.I.q(iE);
                    objQ.getClass();
                    qk5 qk5Var3 = (qk5) objQ;
                    this.K = qk5Var3;
                    return qk5Var3;
                }
                mv6 mv6Var = this.I;
                iE = mv6Var.E(mv6Var.b, iE);
            }
        }
        if (this.G.c > 0) {
            while (iQ > 0) {
                if (this.G.i(iQ) == 202) {
                    iv6 iv6Var = this.G;
                    if (oz3.d(iv6Var.p(iv6Var.b, iQ), bc5Var)) {
                        lx4 lx4Var = this.v;
                        if (lx4Var == null || (qk5Var = (qk5) lx4Var.b(iQ)) == null) {
                            iv6 iv6Var2 = this.G;
                            Object objB = iv6Var2.b(iv6Var2.b, iQ);
                            objB.getClass();
                            qk5Var = (qk5) objB;
                        }
                        this.K = qk5Var;
                        return qk5Var;
                    }
                }
                iQ = this.G.q(iQ);
            }
        }
        qk5 qk5Var4 = this.u;
        this.K = qk5Var4;
        return qk5Var4;
    }

    public final void l0(Object obj) {
        if (this.S) {
            mv6 mv6Var = this.I;
            if (mv6Var.n <= 0 || mv6Var.i == mv6Var.k) {
                mv6Var.F(obj);
                return;
            }
            lx4 lx4Var = mv6Var.s;
            if (lx4Var == null) {
                lx4Var = new lx4();
            }
            mv6Var.s = lx4Var;
            int i = mv6Var.v;
            Object objB = lx4Var.b(i);
            if (objB == null) {
                objB = new yx4();
                lx4Var.i(i, objB);
            }
            ((yx4) objB).a(obj);
            return;
        }
        iv6 iv6Var = this.G;
        boolean z = iv6Var.n;
        xk1 xk1Var = this.M;
        if (!z) {
            ma3 ma3VarA = iv6Var.a(iv6Var.i);
            nd5 nd5Var = xk1Var.b.a;
            nd5Var.f(gc5.c);
            u79.f(nd5Var, 0, ma3VarA, 1, obj);
            return;
        }
        int iB = (iv6Var.l - lv6.b(iv6Var.b, iv6Var.i)) - 1;
        if (xk1Var.a.G.i - xk1Var.f >= 0) {
            xk1Var.d(true);
            nd5 nd5Var2 = xk1Var.b.a;
            nd5Var2.f(tc5.g);
            u79.e(nd5Var2, 0, obj);
            nd5Var2.d[nd5Var2.e - nd5Var2.b[nd5Var2.c - 1].a] = iB;
            return;
        }
        iv6 iv6Var2 = this.G;
        ma3 ma3VarA2 = iv6Var2.a(iv6Var2.i);
        nd5 nd5Var3 = xk1Var.b.a;
        nd5Var3.f(tc5.f);
        u79.f(nd5Var3, 0, obj, 1, ma3VarA2);
        nd5Var3.d[nd5Var3.e - nd5Var3.b[nd5Var3.c - 1].a] = iB;
    }

    public final nk1 m() {
        Collection collection;
        if (!this.b.k()) {
            return null;
        }
        pd4 pd4VarG = qz8.g();
        mv6 mv6Var = this.I;
        pd4VarG.addAll(r29.c(mv6Var, null, mv6Var.t, null));
        iv6 iv6Var = this.G;
        boolean z = iv6Var.f;
        int[] iArr = iv6Var.b;
        if (z || iv6Var.c == 0) {
            collection = kr2.U;
        } else {
            d06 d06Var = new d06(iv6Var);
            int iQ = iv6Var.i;
            Object objValueOf = Integer.valueOf(iv6Var.l - lv6.b(iArr, iQ));
            while (iQ >= 0) {
                d06Var.z(iv6Var.i(iQ), iv6Var.k(iQ) ? iv6Var.p(iArr, iQ) : wk1.a, iv6Var.a.j(iQ), objValueOf);
                objValueOf = iv6Var.a(iQ);
                iQ = iv6Var.q(iQ);
            }
            collection = (ArrayList) d06Var.b;
        }
        pd4VarG.addAll(collection);
        pd4VarG.addAll(H());
        return new nk1(qz8.f(pd4VarG), this.C);
    }

    public final int m0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        jx4 jx4Var = this.p;
        if (jx4Var != null && jx4Var.c(i) >= 0) {
            int iC = jx4Var.c(i);
            if (iC >= 0) {
                return jx4Var.c[iC];
            }
            b66.l(kq5.n("Cannot find value for key ", i));
        }
        return 0;
    }

    public final void n(hy4 hy4Var, n93 n93Var) {
        ArrayList arrayList = this.s;
        if (this.F) {
            al1.a("Reentrant composition is not supported");
        }
        this.g.h();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(iw6.j().g());
            this.v = null;
            h0(hy4Var);
            this.k = 0;
            this.F = true;
            try {
                f0();
                Object objG = G();
                if (objG != n93Var && n93Var != null) {
                    l0(n93Var);
                }
                qa3 qa3Var = this.D;
                ty4 ty4VarD = a5a.d();
                try {
                    ty4VarD.c(qa3Var);
                    bc5 bc5Var = al1.a;
                    if (n93Var != null) {
                        X(200, bc5Var);
                        hw9.b(this, n93Var);
                        p(false);
                    } else if (!this.w || objG == null || objG.equals(wk1.a)) {
                        S();
                    } else {
                        X(200, bc5Var);
                        qj7.f(2, objG);
                        hw9.b(this, (n93) objG);
                        p(false);
                    }
                    ty4VarD.n(ty4VarD.W - 1);
                    u();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        al1.a("Check failed");
                    }
                    w();
                    Trace.endSection();
                } catch (Throwable th) {
                    ty4VarD.n(ty4VarD.W - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    t29.c(th2, new na3(2, this));
                    throw th2;
                } catch (Throwable th3) {
                    this.F = false;
                    arrayList.clear();
                    a();
                    if (!this.I.w) {
                        al1.a("Check failed");
                    }
                    w();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void n0() {
        if (!this.r) {
            al1.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            al1.a("useNode() called while inserting");
        }
        iv6 iv6Var = this.G;
        Object objN = iv6Var.n(iv6Var.i);
        xk1 xk1Var = this.M;
        xk1Var.c();
        xk1Var.h.add(objN);
        if (this.y && (objN instanceof fk1)) {
            xk1Var.b();
            xk1Var.b.a.f(kd5.c);
        }
    }

    public final void o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        o(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object objN = this.G.n(i);
            xk1 xk1Var = this.M;
            xk1Var.c();
            xk1Var.h.add(objN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039a  */
    /* JADX WARN: Code duplicated, block: B:202:0x050c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    public final void p(boolean z) {
        long jRotateRight;
        ux3 ux3Var;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ux3 ux3Var2;
        int i7;
        iy4 iy4Var;
        int i8;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i10;
        int i11;
        Object[] objArr;
        long[] jArr;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        int i13;
        Object[] objArr3;
        long[] jArr3;
        int i14;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        ux3 ux3Var3 = this.n;
        int i15 = ux3Var3.a[ux3Var3.b - 2] - 1;
        boolean z2 = this.S;
        lo8 lo8Var = wk1.a;
        if (z2) {
            mv6 mv6Var = this.I;
            int i16 = mv6Var.v;
            int iS = mv6Var.s(i16);
            Object objT = this.I.t(i16);
            Object objQ = this.I.q(i16);
            if (objT != null) {
                jRotateRight2 = Long.rotateRight(this.T, 3) ^ ((long) (objT instanceof Enum ? ((Enum) objT).ordinal() : objT.hashCode()));
            } else if (objQ == null || iS != 207 || objQ.equals(lo8Var)) {
                jRotateRight2 = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) iS);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objQ.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight2, 3);
        } else {
            iv6 iv6Var = this.G;
            int i17 = iv6Var.i;
            int i18 = iv6Var.i(i17);
            iv6 iv6Var2 = this.G;
            Object objP = iv6Var2.p(iv6Var2.b, i17);
            iv6 iv6Var3 = this.G;
            Object objB = iv6Var3.b(iv6Var3.b, i17);
            if (objP != null) {
                jRotateRight = Long.rotateRight(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode()));
            } else if (objB == null || i18 != 207 || objB.equals(lo8Var)) {
                jRotateRight = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) i18);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight, 3);
        }
        int i19 = this.l;
        ua3 ua3Var = this.j;
        ArrayList arrayList4 = this.s;
        xk1 xk1Var = this.M;
        if (ua3Var != null) {
            lx4 lx4Var = ua3Var.e;
            int i20 = ua3Var.b;
            ArrayList arrayList5 = ua3Var.a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = ua3Var.d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i21 = 0; i21 < size; i21++) {
                    hashSet2.add(arrayList6.get(i21));
                }
                i = -1;
                iy4 iy4Var2 = sb6.a;
                iy4 iy4Var3 = new iy4();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i22 < size3) {
                    z34 z34Var = (z34) arrayList5.get(i22);
                    if (hashSet2.contains(z34Var)) {
                        ux3Var2 = ux3Var3;
                        i7 = i22;
                        if (!iy4Var3.c(z34Var)) {
                            int i25 = i23;
                            if (i25 < size2) {
                                z34 z34Var2 = (z34) arrayList6.get(i25);
                                if (z34Var2 != z34Var) {
                                    hh3 hh3Var = (hh3) lx4Var.b(z34Var2.c);
                                    int i26 = hh3Var != null ? hh3Var.b : -1;
                                    iy4Var3.a(z34Var2);
                                    i10 = i24;
                                    if (i26 != i10) {
                                        hh3 hh3Var2 = (hh3) lx4Var.b(z34Var2.c);
                                        int i27 = hh3Var2 != null ? hh3Var2.c : z34Var2.d;
                                        iy4Var = iy4Var3;
                                        int i28 = i26 + i20;
                                        i8 = size2;
                                        int i29 = i10 + i20;
                                        if (i27 > 0) {
                                            i9 = i20;
                                            int i30 = xk1Var.l;
                                            if (i30 > 0) {
                                                arrayList2 = arrayList5;
                                                if (xk1Var.j == i28 - i30 && xk1Var.k == i29 - i30) {
                                                    xk1Var.l = i30 + i27;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            xk1Var.c();
                                            xk1Var.j = i28;
                                            xk1Var.k = i29;
                                            xk1Var.l = i27;
                                        } else {
                                            i9 = i20;
                                            arrayList2 = arrayList5;
                                            xk1Var.getClass();
                                        }
                                        if (i26 <= i10) {
                                            int i31 = i27;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i10 > i26) {
                                                Object[] objArr5 = lx4Var.c;
                                                long[] jArr5 = lx4Var.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i32 = 0;
                                                    while (true) {
                                                        long j = jArr5[i32];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i33 = 8 - ((~(i32 - length)) >>> 31);
                                                            int i34 = 0;
                                                            while (i34 < i33) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    hh3 hh3Var3 = (hh3) objArr5[(i32 << 3) + i34];
                                                                    jArr2 = jArr5;
                                                                    int i35 = hh3Var3.b;
                                                                    i13 = i26;
                                                                    if (i26 <= i35 && i35 < i13 + i31) {
                                                                        hh3Var3.b = (i35 - i13) + i10;
                                                                    } else if (i13 + 1 <= i35 && i35 < i10) {
                                                                        hh3Var3.b = i35 - i31;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i13 = i26;
                                                                }
                                                                j >>= 8;
                                                                i34++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i26 = i13;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                            if (i33 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                        }
                                                        if (i32 == length) {
                                                            break;
                                                        }
                                                        i32++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i26 = i12;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = lx4Var.c;
                                            long[] jArr6 = lx4Var.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i36 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i36];
                                                    int i37 = i27;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i38 = 8 - ((~(i36 - length2)) >>> 31);
                                                        int i39 = 0;
                                                        while (i39 < i38) {
                                                            if ((j2 & 255) < 128) {
                                                                i14 = i39;
                                                                hh3 hh3Var4 = (hh3) objArr6[(i36 << 3) + i39];
                                                                objArr4 = objArr6;
                                                                int i40 = hh3Var4.b;
                                                                jArr4 = jArr6;
                                                                if (i26 <= i40 && i40 < i26 + i37) {
                                                                    hh3Var4.b = (i40 - i26) + i10;
                                                                } else if (i10 <= i40 && i40 < i26) {
                                                                    hh3Var4.b = i40 + i37;
                                                                }
                                                            } else {
                                                                i14 = i39;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i39 = i14 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i38 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i36 == length2) {
                                                        break;
                                                    }
                                                    i36++;
                                                    arrayList4 = arrayList4;
                                                    i27 = i37;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i11 = i7;
                                    } else {
                                        iy4Var = iy4Var3;
                                        i8 = size2;
                                        i9 = i20;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i11 = i7;
                                } else {
                                    arrayList4 = arrayList4;
                                    iy4Var = iy4Var3;
                                    i8 = size2;
                                    i9 = i20;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i10 = i24;
                                    i11 = i7 + 1;
                                }
                                i23 = i25 + 1;
                                hh3 hh3Var5 = (hh3) lx4Var.b(z34Var2.c);
                                int i41 = i10 + (hh3Var5 != null ? hh3Var5.c : z34Var2.d);
                                i22 = i11;
                                ua3Var = ua3Var;
                                iy4Var3 = iy4Var;
                                size2 = i8;
                                i20 = i9;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i24 = i41;
                                ux3Var3 = ux3Var2;
                            } else {
                                i23 = i25;
                                ux3Var3 = ux3Var2;
                                i22 = i7;
                            }
                        }
                    } else {
                        ux3Var2 = ux3Var3;
                        hh3 hh3Var6 = (hh3) lx4Var.b(z34Var.c);
                        int i42 = hh3Var6 != null ? hh3Var6.b : -1;
                        int i43 = z34Var.c;
                        i7 = i22;
                        xk1Var.e(i42 + i20, z34Var.d);
                        ua3Var.a(i43, 0);
                        xk1Var.f = (i43 - xk1Var.a.G.g) + xk1Var.f;
                        this.G.r(i43);
                        L();
                        this.G.s();
                        f89.a(arrayList4, i43, this.G.b[(i43 * 5) + 3] + i43);
                    }
                    i22 = i7 + 1;
                    ux3Var3 = ux3Var2;
                }
                ux3Var = ux3Var3;
                arrayList = arrayList4;
                xk1Var.c();
                if (arrayList5.size() > 0) {
                    iv6 iv6Var4 = this.G;
                    xk1Var.f = (iv6Var4.h - xk1Var.a.G.g) + xk1Var.f;
                    iv6Var4.t();
                }
            } else {
                ux3Var = ux3Var3;
                arrayList = arrayList4;
                i = -1;
            }
        } else {
            ux3Var = ux3Var3;
            arrayList = arrayList4;
            i = -1;
        }
        boolean z3 = this.S;
        if (!z3) {
            iv6 iv6Var5 = this.G;
            int i44 = iv6Var5.m - iv6Var5.l;
            if (i44 > 0) {
                if (i44 > 0) {
                    xk1Var.d(false);
                    ux3 ux3Var4 = xk1Var.d;
                    iv6 iv6Var6 = xk1Var.a.G;
                    if (iv6Var6.c > 0 && ux3Var4.a(-2) != (i6 = iv6Var6.i)) {
                        if (!xk1Var.c && xk1Var.e) {
                            xk1Var.d(false);
                            xk1Var.b.a.f(sc5.c);
                            xk1Var.c = true;
                        }
                        if (i6 > 0) {
                            ma3 ma3VarA = iv6Var6.a(i6);
                            ux3Var4.c(i6);
                            xk1Var.d(false);
                            nd5 nd5Var = xk1Var.b.a;
                            nd5Var.f(rc5.c);
                            u79.e(nd5Var, 0, ma3VarA);
                            xk1Var.c = true;
                        }
                    }
                    nd5 nd5Var2 = xk1Var.b.a;
                    nd5Var2.f(gd5.c);
                    nd5Var2.d[nd5Var2.e - nd5Var2.b[nd5Var2.c - 1].a] = i44;
                } else {
                    xk1Var.getClass();
                }
            }
        }
        int i45 = this.k;
        while (true) {
            iv6 iv6Var7 = this.G;
            if (iv6Var7.k > 0 || (i5 = iv6Var7.g) == iv6Var7.h) {
                break;
            }
            L();
            xk1Var.e(i45, this.G.s());
            f89.a(arrayList, i5, this.G.g);
        }
        if (z3) {
            if (z) {
                i03 i03Var = this.O;
                nd5 nd5Var3 = i03Var.c;
                if (nd5Var3.c == 0) {
                    al1.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                nd5 nd5Var4 = i03Var.b;
                ld5[] ld5VarArr = nd5Var3.b;
                int i46 = nd5Var3.c - 1;
                nd5Var3.c = i46;
                ld5 ld5Var = ld5VarArr[i46];
                ld5VarArr[i46] = null;
                nd5Var4.f(ld5Var);
                Object[] objArr7 = nd5Var3.f;
                Object[] objArr8 = nd5Var4.f;
                int i47 = nd5Var4.g;
                int i48 = ld5Var.b;
                int i49 = nd5Var3.g;
                int i50 = i49 - i48;
                System.arraycopy(objArr7, i50, objArr8, i47 - i48, i49 - i50);
                Object[] objArr9 = nd5Var3.f;
                int i51 = nd5Var3.g;
                Arrays.fill(objArr9, i51 - i48, i51, (Object) null);
                int[] iArr = nd5Var3.d;
                int[] iArr2 = nd5Var4.d;
                int i52 = nd5Var4.e;
                int i53 = ld5Var.a;
                int i54 = nd5Var3.e;
                bt.j(i52 - i53, i54 - i53, i54, iArr, iArr2);
                nd5Var3.g -= i48;
                nd5Var3.e -= i53;
                i19 = 1;
            }
            iv6 iv6Var8 = this.G;
            if (iv6Var8.k <= 0) {
                wr5.a("Unbalanced begin/end empty");
            }
            iv6Var8.k--;
            mv6 mv6Var2 = this.I;
            int i55 = mv6Var2.v;
            mv6Var2.j();
            if (this.G.k <= 0) {
                int i56 = (-2) - i55;
                this.I.k();
                this.I.e(true);
                ma3 ma3Var = this.N;
                boolean zE = this.O.b.e();
                jv6 jv6Var = this.H;
                if (zE) {
                    xk1Var.b();
                    xk1Var.d(false);
                    ux3 ux3Var5 = xk1Var.d;
                    iv6 iv6Var9 = xk1Var.a.G;
                    if (iv6Var9.c <= 0 || ux3Var5.a(-2) == (i4 = iv6Var9.i)) {
                        i3 = 1;
                    } else {
                        if (!xk1Var.c && xk1Var.e) {
                            xk1Var.d(false);
                            xk1Var.b.a.f(sc5.c);
                            xk1Var.c = true;
                        }
                        if (i4 > 0) {
                            ma3 ma3VarA2 = iv6Var9.a(i4);
                            ux3Var5.c(i4);
                            xk1Var.d(false);
                            nd5 nd5Var5 = xk1Var.b.a;
                            nd5Var5.f(rc5.c);
                            u79.e(nd5Var5, 0, ma3VarA2);
                            i3 = 1;
                            xk1Var.c = true;
                        } else {
                            i3 = 1;
                        }
                    }
                    xk1Var.c();
                    nd5 nd5Var6 = xk1Var.b.a;
                    nd5Var6.f(uc5.c);
                    u79.f(nd5Var6, 0, ma3Var, i3, jv6Var);
                    r3 = 0;
                } else {
                    i03 i03Var2 = this.O;
                    xk1Var.b();
                    xk1Var.d(false);
                    ux3 ux3Var6 = xk1Var.d;
                    iv6 iv6Var10 = xk1Var.a.G;
                    if (iv6Var10.c > 0 && ux3Var6.a(-2) != (i2 = iv6Var10.i)) {
                        if (!xk1Var.c && xk1Var.e) {
                            xk1Var.d(false);
                            xk1Var.b.a.f(sc5.c);
                            xk1Var.c = true;
                        }
                        if (i2 > 0) {
                            ma3 ma3VarA3 = iv6Var10.a(i2);
                            ux3Var6.c(i2);
                            xk1Var.d(false);
                            nd5 nd5Var7 = xk1Var.b.a;
                            nd5Var7.f(rc5.c);
                            u79.e(nd5Var7, 0, ma3VarA3);
                            xk1Var.c = true;
                        }
                    }
                    xk1Var.c();
                    nd5 nd5Var8 = xk1Var.b.a;
                    nd5Var8.f(vc5.c);
                    int i57 = nd5Var8.g - nd5Var8.b[nd5Var8.c - 1].b;
                    Object[] objArr10 = nd5Var8.f;
                    objArr10[i57] = ma3Var;
                    objArr10[i57 + 1] = jv6Var;
                    objArr10[i57 + 2] = i03Var2;
                    this.O = new i03();
                    r3 = 0;
                }
                this.S = r3;
                if (this.c.V != 0) {
                    i0(i56, r3);
                    j0(i56, i19);
                }
            }
        } else {
            if (z) {
                xk1Var.a();
            }
            int i58 = xk1Var.a.G.i;
            ux3 ux3Var7 = xk1Var.d;
            int i59 = i;
            if (ux3Var7.a(i59) > i58) {
                al1.a("Missed recording an endGroup");
            }
            if (ux3Var7.a(i59) == i58) {
                xk1Var.d(false);
                ux3Var7.b();
                xk1Var.b.a.f(oc5.c);
            }
            int i60 = this.G.i;
            if (i19 != m0(i60)) {
                j0(i60, i19);
            }
            if (z) {
                i19 = 1;
            }
            this.G.e();
            xk1Var.c();
        }
        ArrayList arrayList7 = this.i;
        ua3 ua3Var2 = (ua3) arrayList7.remove(arrayList7.size() - 1);
        if (ua3Var2 != null && !z3) {
            ua3Var2.c++;
        }
        this.j = ua3Var2;
        this.k = ux3Var.b() + i19;
        this.m = ux3Var.b();
        this.l = ux3Var.b() + i19;
    }

    public final void q() {
        p(false);
        m16 m16VarZ = z();
        if (m16VarZ != null) {
            int i = m16VarZ.b;
            if ((i & 1) != 0) {
                m16VarZ.b = i | 2;
            }
        }
    }

    public final void r() {
        p(true);
    }

    public final void s() {
        p(false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080 A[LOOP:0: B:15:0x003e->B:27:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[EDGE_INSN: B:28:0x0083->B:29:0x0084 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x0080]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0083 A[SYNTHETIC] */
    public final m16 t() {
        m16 m16Var;
        ma3 ma3VarA;
        i00 i00Var;
        ArrayList arrayList = this.E;
        m16 m16Var2 = !arrayList.isEmpty() ? (m16) arrayList.remove(arrayList.size() - 1) : null;
        if (m16Var2 != null) {
            m16Var2.b &= -9;
            this.g.h();
            int i = this.B;
            ux4 ux4Var = m16Var2.f;
            if (ux4Var == null || (m16Var2.b & 16) != 0) {
                i00Var = null;
                break;
            }
            Object[] objArr = ux4Var.b;
            int[] iArr = ux4Var.c;
            long[] jArr = ux4Var.a;
            int length = jArr.length - 2;
            if (length < 0) {
                i00Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                i00Var = new i00(m16Var2, i, ux4Var, 4);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    i00Var = null;
                    break;
                }
                if (i2 == length) {
                    i00Var = null;
                    break;
                }
                i2++;
            }
            xk1 xk1Var = this.M;
            if (i00Var != null) {
                nd5 nd5Var = xk1Var.b.a;
                nd5Var.f(nc5.c);
                u79.f(nd5Var, 0, i00Var, 1, this.h);
            }
            int i6 = m16Var2.b;
            if ((i6 & 512) != 0) {
                m16Var2.b = i6 & (-513);
                nd5 nd5Var2 = xk1Var.b.a;
                nd5Var2.f(qc5.c);
                u79.e(nd5Var2, 0, m16Var2);
                int i7 = m16Var2.b;
                m16Var2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    m16Var2.b = i7 & (-1153);
                    if (this.z == this.G.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (m16Var2 != null) {
            int i8 = m16Var2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (m16Var2.c == null) {
                    if (this.S) {
                        mv6 mv6Var = this.I;
                        ma3VarA = mv6Var.b(mv6Var.v);
                    } else {
                        iv6 iv6Var = this.G;
                        ma3VarA = iv6Var.a(iv6Var.i);
                    }
                    m16Var2.c = ma3VarA;
                }
                m16Var2.b &= -5;
                m16Var = m16Var2;
            } else {
                m16Var = null;
            }
        } else {
            m16Var = null;
        }
        p(false);
        return m16Var;
    }

    public final void u() {
        p(false);
        this.b.c();
        p(false);
        xk1 xk1Var = this.M;
        if (xk1Var.c) {
            xk1Var.d(false);
            xk1Var.d(false);
            xk1Var.b.a.f(oc5.c);
            xk1Var.c = false;
        }
        xk1Var.b();
        if (xk1Var.d.b != 0) {
            al1.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            al1.a("Start/end imbalance");
        }
        i();
        this.G.c();
        this.w = this.x.b() != 0;
    }

    public final void v(boolean z, ua3 ua3Var) {
        this.i.add(this.j);
        this.j = ua3Var;
        int i = this.l;
        ux3 ux3Var = this.n;
        ux3Var.c(i);
        ux3Var.c(this.m);
        ux3Var.c(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void w() {
        jv6 jv6Var = new jv6();
        if (this.C) {
            jv6Var.c();
        }
        if (this.b.d()) {
            jv6Var.e0 = new lx4();
        }
        this.H = jv6Var;
        mv6 mv6VarH = jv6Var.h();
        mv6VarH.e(true);
        this.I = mv6VarH;
    }

    public final fl1 x() {
        sa3 sa3Var = this.U;
        if (sa3Var != null) {
            return sa3Var;
        }
        sa3 sa3Var2 = new sa3(this.h);
        this.U = sa3Var2;
        return sa3Var2;
    }

    public final qk5 y() {
        return l();
    }

    public final m16 z() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (m16) arrayList.get(arrayList.size() - 1);
    }
}
