package defpackage;

import android.content.ClipDescription;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rb7 {
    public boolean A;
    public final fm7 a;
    public hb4 d;
    public x83 f;
    public qc1 g;
    public gr1 h;
    public hm5 i;
    public ni3 j;
    public r43 k;
    public final ji5 l;
    public final ji5 m;
    public long n;
    public ad7 o;
    public long p;
    public final ji5 q;
    public final ji5 r;
    public int s;
    public ac7 t;
    public x8a u;
    public ad7 v;
    public final ji5 w;
    public final e26 x;
    public final pb7 y;
    public final x8a z;
    public s95 b = fv9.a;
    public z83 c = new an3(28);
    public final ji5 e = a5a.k(new ac7((String) null, 0, 7));

    public rb7(fm7 fm7Var) {
        this.a = fm7Var;
        Boolean bool = Boolean.TRUE;
        this.l = a5a.k(bool);
        this.m = a5a.k(bool);
        this.n = 0L;
        this.p = 0L;
        this.q = a5a.k(null);
        this.r = a5a.k(null);
        this.s = -1;
        this.t = new ac7((String) null, 0L, 7);
        this.w = a5a.k(Boolean.FALSE);
        e26 e26Var = new e26(15, false);
        e26Var.W = lg7.U;
        this.x = e26Var;
        this.y = new pb7(this);
        this.z = new x8a(this);
    }

    public static final ch5 a(rb7 rb7Var) {
        String str;
        ad7 ad7Var;
        nm nmVarM = rb7Var.m();
        if (nmVarM == null || (str = nmVarM.V) == null || (ad7Var = rb7Var.v) == null) {
            return null;
        }
        long j = ad7Var.a;
        return new ch5(str, new ad7(faa.a(rb7Var.b.l((int) (j >> 32)), rb7Var.b.l((int) (j & 4294967295L)))));
    }

    public static final void b(rb7 rb7Var, ad7 ad7Var) {
        nm nmVarM;
        String str;
        gr1 gr1Var;
        if (ad7Var == null) {
            return;
        }
        long j = ad7Var.a;
        hm5 hm5Var = rb7Var.i;
        if (hm5Var == null || (nmVarM = rb7Var.m()) == null || (str = nmVarM.V) == null) {
            return;
        }
        s95 s95Var = rb7Var.b;
        long jA = faa.a(s95Var.l((int) (j >> 32)), s95Var.l((int) (j & 4294967295L)));
        if (str.length() <= 0 || ad7.c(jA) || (gr1Var = rb7Var.h) == null) {
            return;
        }
        t7a.e(gr1Var, null, null, new ho1(hm5Var, str, jA, ad7Var, rb7Var, s95Var, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0158  */
    public static final long c(rb7 rb7Var, ac7 ac7Var, long j, boolean z, boolean z2, b66 b66Var, boolean z3, oi3 oi3Var) {
        tc7 tc7VarD;
        long j2;
        int i;
        long j3;
        ak6 ak6Var;
        ak6 ak6Var2;
        boolean z4;
        ni3 ni3Var;
        zj6 zj6VarB;
        zj6 zj6Var;
        zj6 zj6Var2;
        ak6 ak6Var3;
        hb4 hb4Var = rb7Var.d;
        if (hb4Var == null || (tc7VarD = hb4Var.d()) == null) {
            return ad7.b;
        }
        s95 s95Var = rb7Var.b;
        long j4 = ac7Var.b;
        nm nmVar = ac7Var.a;
        int i2 = ad7.c;
        long jA = faa.a(s95Var.l((int) (j4 >> 32)), rb7Var.b.l((int) (j4 & 4294967295L)));
        int iB = tc7VarD.b(j, false);
        int i3 = (z2 || z) ? iB : (int) (jA >> 32);
        if (!z2 || z) {
            j2 = 4294967295L;
            i = iB;
        } else {
            j2 = 4294967295L;
            i = (int) (jA & 4294967295L);
        }
        x8a x8aVar = rb7Var.u;
        int i4 = -1;
        if (z || x8aVar == null) {
            j3 = j2;
        } else {
            j3 = j2;
            int i5 = rb7Var.s;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        sc7 sc7Var = tc7VarD.a;
        if (z) {
            ak6Var = null;
        } else {
            int i6 = (int) (jA >> 32);
            int i7 = (int) (jA & j3);
            ak6Var = new ak6(new zj6(l1a.c(sc7Var, i6), i6, 1L), new zj6(l1a.c(sc7Var, i7), i7, 1L), ad7.g(jA));
        }
        x8a x8aVar2 = new x8a(z2, ak6Var, new vz(i3, i, i4, sc7Var), 5);
        if (ak6Var != null && x8aVar != null && z2 == x8aVar.V) {
            vz vzVar = (vz) x8aVar.X;
            if (i3 == vzVar.b && i == vzVar.c) {
                return j4;
            }
        }
        rb7Var.u = x8aVar2;
        rb7Var.s = iB;
        int i8 = b66Var.U;
        ks1 ks1Var = ks1.U;
        switch (i8) {
            case 10:
                vz vzVar2 = (vz) x8aVar2.X;
                ak6Var2 = new ak6(vzVar2.a(vzVar2.b), vzVar2.a(vzVar2.c), x8aVar2.p() == ks1Var);
                break;
            case 11:
                ak6Var2 = j1a.a(x8aVar2, cn2.c0);
                break;
            case 12:
                ak6Var2 = j1a.a(x8aVar2, wd1.d0);
                break;
            default:
                ak6Var2 = (ak6) x8aVar2.W;
                vz vzVar3 = (vz) x8aVar2.X;
                if (ak6Var2 != null) {
                    zj6 zj6Var3 = ak6Var2.b;
                    zj6 zj6Var4 = ak6Var2.a;
                    if (x8aVar2.V) {
                        zj6VarB = j1a.b(x8aVar2, vzVar3, zj6Var4);
                        zj6Var2 = zj6Var3;
                        zj6Var3 = zj6Var4;
                        zj6Var = zj6VarB;
                    } else {
                        zj6VarB = j1a.b(x8aVar2, vzVar3, zj6Var3);
                        zj6Var = zj6Var4;
                        zj6Var2 = zj6VarB;
                    }
                    if (!oz3.d(zj6VarB, zj6Var3)) {
                        ak6 ak6Var4 = new ak6(zj6Var, zj6Var2, x8aVar2.p() == ks1Var || (x8aVar2.p() == ks1.W && zj6Var.b > zj6Var2.b));
                        vz vzVar4 = (vz) x8aVar2.X;
                        zj6 zj6Var5 = ak6Var4.a;
                        long j5 = zj6Var5.c;
                        zj6 zj6Var6 = ak6Var4.b;
                        if (j5 != zj6Var6.c) {
                            boolean z5 = ak6Var4.c;
                            if ((z5 ? zj6Var5 : zj6Var6).b == 0) {
                                if (((sc7) vzVar4.e).a.a.V.length() == (z5 ? zj6Var6 : zj6Var5).b) {
                                    ak6Var3 = (ak6) x8aVar2.W;
                                    String str = ((sc7) vzVar4.e).a.a.V;
                                    if (ak6Var3 == null) {
                                    }
                                }
                            }
                        } else if (zj6Var5.b == zj6Var6.b) {
                            ak6Var3 = (ak6) x8aVar2.W;
                            String str2 = ((sc7) vzVar4.e).a.a.V;
                            if (ak6Var3 == null && str2.length() != 0) {
                                boolean z6 = x8aVar2.V;
                                String str3 = ((sc7) vzVar4.e).a.a.V;
                                int i9 = vzVar4.b;
                                int length = str3.length();
                                if (i9 == 0) {
                                    int iB2 = m6a.b(str3, 0);
                                    ak6Var2 = !z6 ? ak6.a(ak6Var4, null, j1a.d(zj6Var6, vzVar4, iB2), false, 1) : ak6.a(ak6Var4, j1a.d(zj6Var5, vzVar4, iB2), null, true, 2);
                                } else if (i9 != length) {
                                    boolean z7 = ak6Var3.c;
                                    int iC = z6 ^ z7 ? m6a.c(str3, i9) : m6a.b(str3, i9);
                                    ak6Var2 = !z6 ? ak6.a(ak6Var4, null, j1a.d(zj6Var6, vzVar4, iC), z7, 1) : ak6.a(ak6Var4, j1a.d(zj6Var5, vzVar4, iC), null, z7, 2);
                                } else {
                                    int iC2 = m6a.c(str3, length);
                                    ak6Var2 = !z6 ? ak6.a(ak6Var4, null, j1a.d(zj6Var6, vzVar4, iC2), true, 1) : ak6.a(ak6Var4, j1a.d(zj6Var5, vzVar4, iC2), null, false, 2);
                                }
                                break;
                            }
                        }
                        ak6Var2 = ak6Var4;
                    }
                } else {
                    ak6Var2 = j1a.a(x8aVar2, cn2.c0);
                }
                break;
        }
        long jA2 = faa.a(rb7Var.b.k(ak6Var2.a.b), rb7Var.b.k(ak6Var2.b.b));
        if (ad7.b(jA2, j4)) {
            return j4;
        }
        boolean z8 = ad7.g(jA2) != ad7.g(j4) && ad7.b(faa.a((int) (jA2 & j3), (int) (jA2 >> 32)), j4);
        boolean z9 = ad7.c(jA2) && ad7.c(j4);
        if (z3 && nmVar.V.length() > 0 && !z8 && !z9 && oi3Var != null && (ni3Var = rb7Var.j) != null) {
            ((yl5) ni3Var).a(oi3Var.a);
        }
        rb7Var.c.n(e(nmVar, jA2));
        rb7Var.v = new ad7(jA2);
        if (!z3) {
            rb7Var.t(!ad7.c(jA2));
        }
        hb4 hb4Var2 = rb7Var.d;
        if (hb4Var2 != null) {
            hb4Var2.q.setValue(Boolean.valueOf(z3));
        }
        hb4 hb4Var3 = rb7Var.d;
        if (hb4Var3 != null) {
            hb4Var3.m.setValue(Boolean.valueOf(!ad7.c(jA2) && s9a.d(rb7Var, true)));
        }
        hb4 hb4Var4 = rb7Var.d;
        if (hb4Var4 != null) {
            z4 = false;
            hb4Var4.n.setValue(Boolean.valueOf(!ad7.c(jA2) && s9a.d(rb7Var, false)));
        } else {
            z4 = false;
        }
        hb4 hb4Var5 = rb7Var.d;
        if (hb4Var5 != null) {
            hb4Var5.o.setValue(Boolean.valueOf((ad7.c(jA2) && s9a.d(rb7Var, true)) ? true : z4));
        }
        return jA2;
    }

    public static ac7 e(nm nmVar, long j) {
        return new ac7(nmVar, j, (ad7) null);
    }

    public final dz6 d(boolean z) {
        gr1 gr1Var = this.h;
        rp1 rp1Var = null;
        if (gr1Var == null) {
            return null;
        }
        return t7a.e(gr1Var, null, jr1.X, new c6(this, z, rp1Var, 11), 1);
    }

    public final void f() {
        gr1 gr1Var = this.h;
        if (gr1Var != null) {
            t7a.e(gr1Var, null, jr1.X, new lb7(this, null, 1), 1);
        }
    }

    public final void g(p95 p95Var) {
        if (!ad7.c(n().b)) {
            hb4 hb4Var = this.d;
            tc7 tc7VarD = hb4Var != null ? hb4Var.d() : null;
            int iE = (p95Var == null || tc7VarD == null) ? ad7.e(n().b) : this.b.k(tc7VarD.b(p95Var.a, true));
            ac7 ac7VarA = ac7.a(n(), null, faa.a(iE, iE), 5);
            this.c.n(ac7VarA);
            this.v = new ad7(ac7VarA.b);
        }
        q((p95Var == null || n().a.V.length() <= 0) ? ci3.U : ci3.W);
        t(false);
    }

    public final void h(boolean z) {
        r43 r43Var;
        hb4 hb4Var = this.d;
        if (hb4Var != null && !hb4Var.b() && (r43Var = this.k) != null) {
            r43.a(r43Var);
        }
        this.t = n();
        t(z);
        q(ci3.V);
    }

    public final p95 i() {
        return (p95) this.r.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final boolean k() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final long l(boolean z) {
        tc7 tc7VarD;
        long j;
        hb4 hb4Var = this.d;
        if (hb4Var == null || (tc7VarD = hb4Var.d()) == null) {
            return 9205357640488583168L;
        }
        sc7 sc7Var = tc7VarD.a;
        vv4 vv4Var = sc7Var.b;
        nm nmVarM = m();
        if (nmVarM == null) {
            return 9205357640488583168L;
        }
        if (!oz3.d(nmVarM.V, sc7Var.a.a.V)) {
            return 9205357640488583168L;
        }
        ac7 ac7VarN = n();
        if (z) {
            long j2 = ac7VarN.b;
            int i = ad7.c;
            j = j2 >> 32;
        } else {
            long j3 = ac7VarN.b;
            int i2 = ad7.c;
            j = j3 & 4294967295L;
        }
        int iL = this.b.l((int) j);
        boolean zG = ad7.g(n().b);
        long j4 = sc7Var.c;
        int iD = vv4Var.d(iL);
        if (iD >= vv4Var.f) {
            return 9205357640488583168L;
        }
        boolean z2 = sc7Var.a(((!z || zG) && (z || !zG)) ? Math.max(iL + (-1), 0) : iL) == sc7Var.h(iL);
        vv4Var.m(iL);
        int length = ((nm) vv4Var.a.V).V.length();
        ArrayList arrayList = vv4Var.h;
        uh5 uh5Var = (uh5) arrayList.get(iL == length ? qz8.i(arrayList) : n09.a(iL, arrayList));
        uf ufVar = uh5Var.a;
        int iD2 = uh5Var.d(iL);
        qc7 qc7Var = ufVar.d;
        return (((long) Float.floatToRawIntBits(xu9.b(vv4Var.b(iD), 0.0f, (int) (j4 & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(xu9.b(z2 ? qc7Var.j(iD2, false) : qc7Var.k(iD2, false), 0.0f, (int) (j4 >> 32)))) << 32);
    }

    public final nm m() {
        hb4 hb4Var = this.d;
        if (hb4Var != null) {
            return hb4Var.a.a;
        }
        return null;
    }

    public final ac7 n() {
        return (ac7) this.e.getValue();
    }

    public final void o() {
        dz6 dz6Var;
        fa7 fa7Var = (fa7) this.x.V;
        if (fa7Var == null || (dz6Var = fa7Var.o0) == null) {
            return;
        }
        dz6Var.m(null);
        fa7Var.o0 = null;
    }

    public final void p() {
        gr1 gr1Var = this.h;
        if (gr1Var != null) {
            t7a.e(gr1Var, null, jr1.X, new lb7(this, null, 2), 1);
        }
    }

    public final void q(ci3 ci3Var) {
        hb4 hb4Var = this.d;
        if (hb4Var != null) {
            if (hb4Var.a() == ci3Var) {
                hb4Var = null;
            }
            if (hb4Var != null) {
                hb4Var.k.setValue(ci3Var);
            }
        }
    }

    public final void r() {
        hb4 hb4Var;
        z97 z97Var;
        dw6 dw6VarD = x4a.d();
        rp1 rp1Var = null;
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            if (!k() || ((hb4Var = this.d) != null && !((Boolean) hb4Var.q.getValue()).booleanValue())) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                return;
            }
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            e26 e26Var = this.x;
            if (((lg7) e26Var.W) == lg7.U) {
                yv3.c("ToolbarRequester is not initialized.");
            }
            fa7 fa7Var = (fa7) e26Var.V;
            if (fa7Var == null || !fa7Var.h0) {
                return;
            }
            dz6 dz6Var = fa7Var.o0;
            if ((dz6Var == null || !dz6Var.h()) && (z97Var = (z97) d39.b(fa7Var, aa7.b)) != null) {
                fa7Var.o0 = t7a.e(fa7Var.L0(), null, jr1.X, new zx5((Object) fa7Var, (Object) z97Var, false, rp1Var, 17), 1);
            }
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(sp1 sp1Var) {
        qb7 qb7Var;
        if (sp1Var instanceof qb7) {
            qb7Var = (qb7) sp1Var;
            int i = qb7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qb7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                qb7Var = new qb7(this, sp1Var);
            }
        } else {
            qb7Var = new qb7(this, sp1Var);
        }
        Object objValueOf = qb7Var.Y;
        int i2 = qb7Var.a0;
        if (i2 == 0) {
            fy9.e(objValueOf);
            qc1 qc1Var = this.g;
            if (qc1Var != null) {
                qb7Var.X = this;
                qb7Var.a0 = 1;
                if (!(qc1Var instanceof ec)) {
                    ev2.g(hi0.k("Extracting native reference is only supported from androidx.compose.ui.platform.AndroidClipboard instances but received ", m26.a(qc1Var.getClass()).c()));
                    return null;
                }
                ClipDescription primaryClipDescription = ((ec) qc1Var).a.l().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription == null ? false : primaryClipDescription.hasMimeType("text/*"));
                Object obj = hr1.U;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = qb7Var.X;
        fy9.e(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.w.setValue(bool);
        return mm7.a;
    }

    public final void t(boolean z) {
        hb4 hb4Var = this.d;
        if (hb4Var != null) {
            hb4Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            r();
        } else {
            o();
        }
    }
}
