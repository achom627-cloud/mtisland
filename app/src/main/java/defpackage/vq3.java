package defpackage;

import android.app.Activity;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vq3 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ vq3(k21 k21Var, pg1 pg1Var, x6 x6Var, qz6 qz6Var) {
        this.U = 7;
        this.W = k21Var;
        this.X = pg1Var;
        this.Y = x6Var;
        this.V = qz6Var;
    }

    private final Object a(Object obj, Object obj2) {
        a01 a01Var = (a01) this.V;
        ht0 ht0Var = (ht0) this.W;
        String str = (String) this.X;
        ye yeVar = (ye) this.Y;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
            ra3Var.U();
        } else if (a01Var.a == iu0.H0) {
            ra3Var.a0(-1833248925);
            f9a.c(ht0Var, true, a01Var, str, str, null, null, null, false, ra3Var, 48, 480);
            ra3Var.p(false);
        } else if (yeVar != null) {
            ra3Var.a0(-1833246039);
            y48.b(yeVar, ht0Var.e, a01Var, ra3Var, 0);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-1833243328);
            x89.a(ht0Var.e, a01Var, Integer.valueOf(R.drawable.ic_android_mini_24), null, ra3Var, 0, 8);
            ra3Var.p(false);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x025f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0268  */
    /* JADX WARN: Code duplicated, block: B:62:0x026b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0280  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int iIntValue;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        js jsVar = i18.c;
        int i2 = 5;
        int i3 = 4;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        final int i4 = 2;
        int i5 = 3;
        mm7 mm7Var = mm7.a;
        int i6 = 1;
        Object obj3 = this.Y;
        int i7 = 7;
        Object obj4 = this.X;
        Object obj5 = this.W;
        Object obj6 = this.V;
        switch (i) {
            case 0:
                final qz6 qz6Var = (qz6) obj6;
                final dr3 dr3Var = (dr3) obj4;
                final qz6 qz6Var2 = (qz6) obj5;
                final dt7 dt7Var = (dt7) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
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
                    lu4 lu4VarF = nt6.f(iu4Var, et1.d, Float.NaN);
                    a30 a30Var = ro3.f0;
                    lu4 lu4VarP2 = nt6.p(lu4VarF, 2);
                    float f = et1.c;
                    lu4 lu4VarJ = ze9.j(lu4VarP2, f + 4.0f, 10.0f);
                    is isVar = i18.a;
                    f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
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
                    nc7.b(p6a.c(R.string.select_icon_title, ra3Var), nt6.p(g96.b(nt6.p(iu4Var, 3), 1.0f), 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 1, 0, et1.a(ra3Var), ra3Var, 0, 24960, 109560);
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_outline);
                        r67 r67Var = r67.V;
                        objO = qz8.l(new p67(numValueOf2, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_rounded), null, null, r67Var, null, null, null, 502));
                        ra3Var.k0(objO);
                    }
                    List list = (List) objO;
                    lu4 lu4VarE = nt6.e(nt6.n(iu4Var, 108.0f), st6.D);
                    int iIntValue3 = ((Number) qz6Var.getValue()).intValue();
                    ra4 ra4Var = new ra4(new ef1(p58.f(ra3Var).i), null, new ef1(p58.f(ra3Var).h), null, new ch2(20.0f), null, null, false, 490);
                    boolean zH = ra3Var.h(dr3Var);
                    Object objO2 = ra3Var.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new ip1(27, dr3Var);
                        ra3Var.k0(objO2);
                    }
                    gt9.b(lu4VarE, list, iIntValue3, ra4Var, false, false, false, (z83) objO2, ra3Var, 0, 112);
                    ra3Var.p(true);
                    lu4 lu4VarC = hi0.c(1.0f, r48.d(ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var).D, sq1.Y.U), false);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    t58.e(xj1Var2, ra3Var, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD3);
                    v94 v94VarA = y94.a(0, 0, 3, ra3Var);
                    final long j = p58.f(ra3Var).a;
                    final long j2 = p58.f(ra3Var).b;
                    final long j3 = p58.f(ra3Var).q;
                    xz2 xz2Var = nt6.c;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, 14.0f, 7);
                    boolean zF = ra3Var.f(qz6Var2) | ra3Var.e(j) | ra3Var.e(j2) | ra3Var.e(j3) | ra3Var.h(dt7Var) | ra3Var.h(dr3Var) | ra3Var.f(qz6Var);
                    Object objO3 = ra3Var.O();
                    if (zF || objO3 == lo8Var) {
                        objO3 = new z83() { // from class: wq3
                            @Override // defpackage.z83
                            public final Object n(Object obj7) {
                                j94 j94Var = (j94) obj7;
                                j94Var.getClass();
                                for (Iterator it = xm4.c.iterator(); it.hasNext(); it = it) {
                                    int iIntValue4 = ((Number) it.next()).intValue();
                                    List list2 = (List) xm4.b.get(Integer.valueOf(iIntValue4));
                                    if (list2 == null) {
                                        list2 = kr2.U;
                                    }
                                    if (!list2.isEmpty()) {
                                        j94.g(j94Var, kq5.n("header_", iIntValue4), new ij1(1872307213, true, new mh3(iIntValue4, 4)), 2);
                                        ArrayList arrayListX = df1.x(list2, 5);
                                        j94Var.h(arrayListX.size(), new i5(19, new kc(iIntValue4, 9), arrayListX), new og(1, arrayListX), new ij1(802480018, true, new br3(arrayListX, qz6Var2, j, j2, j3, dt7Var, dr3Var, qz6Var)));
                                    }
                                }
                                return mm7.a;
                            }
                        };
                        ra3Var.k0(objO3);
                    }
                    s8a.a(xz2Var, v94VarA, wf5VarD, null, null, null, false, null, (z83) objO3, ra3Var, 6, 504);
                    ze9.a(v94VarA, ze9.j(t70.a.a(nt6.b(iu4Var, 1.0f), ro3.a0), 4.0f, st6.d), p58.f(ra3Var).a, ra3Var, 0);
                    ra3Var.p(true);
                    lu4 lu4VarK = ze9.k(nt6.e(iu4Var, et1.e), f, 0.0f, 2);
                    f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 48);
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL4 = ra3Var.l();
                    lu4 lu4VarD4 = x29.d(ra3Var, lu4VarK);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA2);
                    t58.e(xj1Var2, ra3Var, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD4);
                    boolean zH2 = ra3Var.h(dr3Var);
                    Object objO4 = ra3Var.O();
                    if (zH2 || objO4 == lo8Var) {
                        final int i8 = 0;
                        objO4 = new x83() { // from class: xq3
                            @Override // defpackage.x83
                            public final Object c() {
                                int i9 = i8;
                                mm7 mm7Var2 = mm7.a;
                                dr3 dr3Var2 = dr3Var;
                                switch (i9) {
                                    case 0:
                                        xq7.I(dr3Var2, new cr3(dr3Var2, null, 0));
                                        break;
                                    default:
                                        xq7.I(dr3Var2, new cr3(dr3Var2, null, 1));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO4);
                    }
                    x7a.c((x83) objO4, null, false, null, null, null, null, g19.a, ra3Var, 805306368, 510);
                    h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
                    boolean zH3 = ra3Var.h(dr3Var);
                    Object objO5 = ra3Var.O();
                    if (zH3 || objO5 == lo8Var) {
                        final int i9 = 1;
                        objO5 = new x83() { // from class: xq3
                            @Override // defpackage.x83
                            public final Object c() {
                                int i10 = i9;
                                mm7 mm7Var2 = mm7.a;
                                dr3 dr3Var2 = dr3Var;
                                switch (i10) {
                                    case 0:
                                        xq7.I(dr3Var2, new cr3(dr3Var2, null, 0));
                                        break;
                                    default:
                                        xq7.I(dr3Var2, new cr3(dr3Var2, null, 1));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO5);
                    }
                    x7a.a((x83) objO5, null, false, null, null, null, null, null, g19.b, ra3Var, 805306368, 510);
                    ra3Var.p(true);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                oy4 oy4Var = (oy4) obj5;
                e6 e6Var = (e6) obj4;
                qz6 qz6Var3 = (qz6) obj6;
                pg1 pg1Var = (pg1) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean z = ((n31) oy4Var.getValue()).b;
                    boolean zH4 = ra3Var2.h(e6Var);
                    Object objO6 = ra3Var2.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new t5(e6Var, 3);
                        ra3Var2.k0(objO6);
                    }
                    x83 x83Var = (x83) objO6;
                    k21 k21Var = ((y31) qz6Var3.getValue()).a;
                    g77 g77Var = k21.h1;
                    d5a.a(iu4.b, z, x83Var, k21Var, pg1Var, ra3Var2, 4102);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                qz6 qz6Var4 = (qz6) obj6;
                qz6 qz6Var5 = (qz6) obj5;
                pg1 pg1Var2 = (pg1) obj4;
                j7 j7Var = (j7) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    lu4 lu4VarA = rv4.a(iu4Var, null, 3);
                    boolean zBooleanValue = ((Boolean) qz6Var4.getValue()).booleanValue();
                    long j4 = ((y31) qz6Var5.getValue()).a.r;
                    boolean z2 = ((y31) qz6Var5.getValue()).a.s;
                    boolean zH5 = ra3Var3.h(j7Var);
                    Object objO7 = ra3Var3.O();
                    if (zH5 || objO7 == lo8Var) {
                        objO7 = new b7(j7Var, 8);
                        ra3Var3.k0(objO7);
                    }
                    x83 x83Var2 = (x83) objO7;
                    boolean zH6 = ra3Var3.h(j7Var);
                    Object objO8 = ra3Var3.O();
                    if (zH6 || objO8 == lo8Var) {
                        objO8 = new d7(j7Var, 1);
                        ra3Var3.k0(objO8);
                    }
                    n93 n93Var = (n93) objO8;
                    boolean zH7 = ra3Var3.h(j7Var);
                    Object objO9 = ra3Var3.O();
                    if (zH7 || objO9 == lo8Var) {
                        objO9 = new f7(j7Var, 0);
                        ra3Var3.k0(objO9);
                    }
                    z83 z83Var = (z83) objO9;
                    boolean zH8 = ra3Var3.h(j7Var);
                    Object objO10 = ra3Var3.O();
                    if (zH8 || objO10 == lo8Var) {
                        objO10 = new f7(j7Var, 1);
                        ra3Var3.k0(objO10);
                    }
                    i1a.a(lu4VarA, zBooleanValue, 0L, j4, z2, pg1Var2, R.string.add_shortcut_adaptive_colors, x83Var2, n93Var, z83Var, (z83) objO10, ra3Var3, 384);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                qz6 qz6Var6 = (qz6) obj6;
                qz6 qz6Var7 = (qz6) obj5;
                pg1 pg1Var3 = (pg1) obj4;
                w7 w7Var = (w7) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var4, 0);
                    int iHashCode5 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL5 = ra3Var4.l();
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarD5 = x29.d(ra3Var4, iu4Var2);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, hh1VarA2);
                    t58.e(m7a.Z, ra3Var4, qk5VarL5);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD5);
                    boolean zBooleanValue2 = ((Boolean) qz6Var6.getValue()).booleanValue();
                    long j5 = ((y31) qz6Var7.getValue()).a.m;
                    boolean z3 = ((y31) qz6Var7.getValue()).a.n;
                    boolean zH9 = ra3Var4.h(w7Var);
                    Object objO11 = ra3Var4.O();
                    if (zH9 || objO11 == lo8Var) {
                        objO11 = new k7(w7Var, 7);
                        ra3Var4.k0(objO11);
                    }
                    x83 x83Var3 = (x83) objO11;
                    boolean zH10 = ra3Var4.h(w7Var);
                    Object objO12 = ra3Var4.O();
                    if (zH10 || objO12 == lo8Var) {
                        objO12 = new p7(w7Var, 3);
                        ra3Var4.k0(objO12);
                    }
                    n93 n93Var2 = (n93) objO12;
                    boolean zH11 = ra3Var4.h(w7Var);
                    Object objO13 = ra3Var4.O();
                    if (zH11 || objO13 == lo8Var) {
                        objO13 = new r7(w7Var, 1);
                        ra3Var4.k0(objO13);
                    }
                    z83 z83Var2 = (z83) objO13;
                    boolean zH12 = ra3Var4.h(w7Var);
                    Object objO14 = ra3Var4.O();
                    if (zH12 || objO14 == lo8Var) {
                        objO14 = new r7(w7Var, 2);
                        ra3Var4.k0(objO14);
                    }
                    i1a.a(iu4Var2, zBooleanValue2, 9L, j5, z3, pg1Var3, R.string.add_slider_toggle_colors, x83Var3, n93Var2, z83Var2, (z83) objO14, ra3Var4, 390);
                    er3 er3Var = ((y31) qz6Var7.getValue()).a.M;
                    boolean zH13 = ra3Var4.h(w7Var);
                    Object objO15 = ra3Var4.O();
                    if (zH13 || objO15 == lo8Var) {
                        objO15 = new r7(w7Var, 3);
                        ra3Var4.k0(objO15);
                    }
                    z83 z83Var3 = (z83) objO15;
                    boolean zH14 = ra3Var4.h(w7Var);
                    Object objO16 = ra3Var4.O();
                    if (zH14 || objO16 == lo8Var) {
                        objO16 = new r7(w7Var, i3);
                        ra3Var4.k0(objO16);
                    }
                    a3a.a(R.string.add_slider_toggle_shape, er3Var, er3.W, z83Var3, (z83) objO16, false, ra3Var4, 3078, 64);
                    ra3Var4.p(true);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                ((Integer) obj2).getClass();
                b3a.a((lu4) obj6, (oq3) obj5, (sq1) obj4, (z83) obj3, (ra3) obj, hv9.j(65));
                return mm7Var;
            case 5:
                lu4 lu4Var = (lu4) obj6;
                oy4 oy4Var2 = (oy4) obj5;
                ij1 ij1Var = (ij1) obj4;
                b20 b20Var = (b20) obj3;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int i10 = 2;
                if (ra3Var5.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    Object objO17 = ra3Var5.O();
                    if (objO17 == lo8Var) {
                        objO17 = new sh(oy4Var2, i10);
                        ra3Var5.k0(objO17);
                    }
                    lu4 lu4VarC2 = ed9.c(lu4Var, (z83) objO17);
                    sn4 sn4VarD2 = o70.d(ro3.V, true);
                    int iHashCode6 = Long.hashCode(ra3Var5.T);
                    qk5 qk5VarL6 = ra3Var5.l();
                    lu4 lu4VarD6 = x29.d(ra3Var5, lu4VarC2);
                    qk1.h.getClass();
                    ra3Var5.e0();
                    if (ra3Var5.S) {
                        ra3Var5.k(e04Var);
                    } else {
                        ra3Var5.n0();
                    }
                    t58.e(m7a.a0, ra3Var5, sn4VarD2);
                    t58.e(m7a.Z, ra3Var5, qk5VarL6);
                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode6));
                    t58.d(ra3Var5);
                    t58.e(m7a.Y, ra3Var5, lu4VarD6);
                    ij1Var.k(ra3Var5, 0);
                    Object objO18 = ra3Var5.O();
                    if (objO18 == lo8Var) {
                        objO18 = new rh(oy4Var2, 3);
                        ra3Var5.k0(objO18);
                    }
                    b20Var.b((x83) objO18, ra3Var5, 6);
                    ra3Var5.p(true);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 6:
                qz6 qz6Var8 = (qz6) obj6;
                an0 an0Var = (an0) obj5;
                oy4 oy4Var3 = (oy4) obj4;
                oy4 oy4Var4 = (oy4) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (ra3Var6.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean zF2 = ra3Var6.f(qz6Var8);
                    Object objO19 = ra3Var6.O();
                    if (zF2 || objO19 == lo8Var) {
                        objO19 = new fq0(qz6Var8, i5);
                        ra3Var6.k0(objO19);
                    }
                    final x83 x83Var4 = (x83) objO19;
                    boolean zF3 = ra3Var6.f(an0Var);
                    Object objO20 = ra3Var6.O();
                    if (zF3 || objO20 == lo8Var) {
                        objO20 = new nn0(an0Var, i2);
                        ra3Var6.k0(objO20);
                    }
                    x83 x83Var5 = (x83) objO20;
                    ed0 ed0Var = (ed0) ra3Var6.j(xq7.c);
                    dc2 dc2Var = (dc2) ra3Var6.j(ol1.h);
                    oy4 oy4VarC = a5a.c(ed0Var.v, ra3Var6);
                    oy4 oy4VarC2 = a5a.c(ed0Var.x, ra3Var6);
                    oy4 oy4VarC3 = a5a.c(ed0Var.z, ra3Var6);
                    oy4 oy4VarC4 = a5a.c(ed0Var.B, ra3Var6);
                    oy4 oy4VarC5 = a5a.c(ed0Var.D, ra3Var6);
                    boolean zF4 = ra3Var6.f((o9) oy4VarC3.getValue()) | ra3Var6.f(ed0Var) | ra3Var6.f(dc2Var) | ra3Var6.f((ap1) oy4VarC.getValue()) | ra3Var6.f((ap1) oy4VarC2.getValue()) | ra3Var6.f((o9) oy4VarC4.getValue()) | ra3Var6.d(((vr4) oy4VarC5.getValue()).ordinal()) | ra3Var6.f(x83Var4) | ra3Var6.f(x83Var5);
                    Object objO21 = ra3Var6.O();
                    if (zF4 || objO21 == lo8Var) {
                        final gs4 gs4Var = new gs4(ed0Var, (ap1) oy4VarC.getValue(), (ap1) oy4VarC2.getValue(), (vr4) oy4VarC5.getValue(), (o9) oy4VarC3.getValue(), (o9) oy4VarC4.getValue(), dc2Var.W(16.0f));
                        ns1 ns1Var = mn1.a;
                        float fC = dc2Var.C(8.0f);
                        long jA = ee9.a(dc2Var.F0(Float.intBitsToFloat((int) (((ap1) oy4VarC.getValue()).a >> 32))), dc2Var.F0(Float.intBitsToFloat((int) (((ap1) oy4VarC.getValue()).a & 4294967295L))));
                        long jA2 = ee9.a(dc2Var.F0(Float.intBitsToFloat((int) (((ap1) oy4VarC2.getValue()).a >> 32))), dc2Var.F0(Float.intBitsToFloat((int) (((ap1) oy4VarC2.getValue()).a & 4294967295L))));
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (((ap1) oy4VarC2.getValue()).a & 4294967295L));
                        float f2 = gn1.a;
                        float f3 = fIntBitsToFloat * 0.68666667f;
                        int i11 = ln4.i(Float.intBitsToFloat((int) (((ap1) oy4VarC2.getValue()).a & 4294967295L)));
                        int i12 = ln4.i(f3);
                        if ((i11 - i12) % 2 != 0) {
                            i12++;
                        }
                        float fF0 = dc2Var.F0(i12);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (((ap1) oy4VarC2.getValue()).a & 4294967295L));
                        final int i13 = 0;
                        z83 z83Var4 = new z83() { // from class: mq0
                            @Override // defpackage.z83
                            public final Object n(Object obj7) {
                                int i14 = i13;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                dc2 dc2Var2 = (dc2) obj7;
                                switch (i14) {
                                    case 0:
                                        dc2Var2.getClass();
                                        int iE = gs4Var2.e((rs1) x83Var6.c());
                                        return new lx3((((long) gs4Var2.f((rs1) x83Var6.c())) & 4294967295L) | (((long) iE) << 32));
                                    default:
                                        dc2Var2.getClass();
                                        int iH = gs4Var2.h((rs1) x83Var6.c());
                                        return new lx3((((long) gs4Var2.i((rs1) x83Var6.c())) & 4294967295L) | (((long) iH) << 32));
                                }
                            }
                        };
                        iu4 iu4Var3 = iu4.b;
                        lu4 lu4VarJ2 = nt6.j(jA, bd9.c(iu4Var3, z83Var4));
                        final int i14 = 1;
                        lu4 lu4VarJ3 = nt6.j(jA2, bd9.c(iu4Var3, new z83() { // from class: mq0
                            @Override // defpackage.z83
                            public final Object n(Object obj7) {
                                int i15 = i14;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                dc2 dc2Var2 = (dc2) obj7;
                                switch (i15) {
                                    case 0:
                                        dc2Var2.getClass();
                                        int iE = gs4Var2.e((rs1) x83Var6.c());
                                        return new lx3((((long) gs4Var2.f((rs1) x83Var6.c())) & 4294967295L) | (((long) iE) << 32));
                                    default:
                                        dc2Var2.getClass();
                                        int iH = gs4Var2.h((rs1) x83Var6.c());
                                        return new lx3((((long) gs4Var2.i((rs1) x83Var6.c())) & 4294967295L) | (((long) iH) << 32));
                                }
                            }
                        }));
                        o9 o9Var = (o9) oy4VarC3.getValue();
                        o9 o9Var2 = (o9) oy4VarC4.getValue();
                        final int i15 = 3;
                        lu4 lu4VarX = f58.x(nt6.i(ze9.m(iu4Var3, dc2Var.F0(((ap1) oy4VarC.getValue()).d), 0.0f, 0.0f, 0.0f, 14), fF0), ed0Var, fC, x83Var5, new x83() { // from class: np0
                            @Override // defpackage.x83
                            public final Object c() {
                                float fG;
                                int i16 = i15;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                switch (i16) {
                                    case 0:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    case 1:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                    case 2:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    default:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                }
                                return Float.valueOf(fG);
                            }
                        });
                        final int i16 = 0;
                        lu4 lu4VarX2 = f58.x(nt6.i(ze9.m(iu4Var3, 0.0f, 0.0f, dc2Var.F0(((ap1) oy4VarC2.getValue()).d), 0.0f, 11), fF0), ed0Var, fC, x83Var5, new x83() { // from class: np0
                            @Override // defpackage.x83
                            public final Object c() {
                                float fG;
                                int i17 = i16;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                switch (i17) {
                                    case 0:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    case 1:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                    case 2:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    default:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                }
                                return Float.valueOf(fG);
                            }
                        });
                        lu4 lu4VarJ4 = nt6.j(jA, iu4Var3);
                        final int i17 = 1;
                        lu4 lu4VarX3 = f58.x(lu4VarJ4, ed0Var, fC, x83Var5, new x83() { // from class: np0
                            @Override // defpackage.x83
                            public final Object c() {
                                float fG;
                                int i18 = i17;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                switch (i18) {
                                    case 0:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    case 1:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                    case 2:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    default:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                }
                                return Float.valueOf(fG);
                            }
                        });
                        lu4 lu4VarX4 = f58.x(nt6.j(jA2, iu4Var3), ed0Var, fC, x83Var5, new x83() { // from class: np0
                            @Override // defpackage.x83
                            public final Object c() {
                                float fG;
                                int i18 = i4;
                                x83 x83Var6 = x83Var4;
                                gs4 gs4Var2 = gs4Var;
                                switch (i18) {
                                    case 0:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    case 1:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                    case 2:
                                        fG = gs4Var2.g((rs1) x83Var6.c());
                                        break;
                                    default:
                                        fG = gs4Var2.d((rs1) x83Var6.c());
                                        break;
                                }
                                return Float.valueOf(fG);
                            }
                        });
                        long jS0 = dc2Var.s0(fIntBitsToFloat2 * 0.46f);
                        float f4 = gn1.a;
                        float fF1 = dc2Var.F0(fIntBitsToFloat2 * 0.31333333f);
                        float f5 = gn1.b;
                        ra3Var6 = ra3Var6;
                        objO21 = new ht0(lu4VarJ2, lu4VarJ3, o9Var, o9Var2, lu4VarX, lu4VarX2, lu4VarX3, lu4VarX4, jS0, fF1, dc2Var.F0(fIntBitsToFloat2 * 0.15666667f), !ed0Var.w(), 6144);
                        ra3Var6.k0(objO21);
                    }
                    ht0 ht0Var = (ht0) objO21;
                    Object objO22 = ra3Var6.O();
                    if (objO22 == lo8Var) {
                        objO22 = a5a.e(new nn0(an0Var, 6));
                        ra3Var6.k0(objO22);
                    }
                    boolean z4 = ((Boolean) ((qz6) objO22).getValue()).booleanValue() && oz3.d(oy4Var3.getValue(), wz0.a);
                    er0 er0Var = z4 ? null : (er0) oy4Var4.getValue();
                    Object objO23 = ra3Var6.O();
                    if (objO23 == lo8Var) {
                        objO23 = new c60(i7);
                        ra3Var6.k0(objO23);
                    }
                    x79.b(er0Var, (z83) objO23, !z4, i29.c(748638790, new kx7(oy4Var4, ht0Var, oy4Var3, an0Var, 1), ra3Var6), ra3Var6, 25016, 0);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 7:
                k21 k21Var2 = (k21) obj5;
                pg1 pg1Var4 = (pg1) obj4;
                x6 x6Var = (x6) obj3;
                qz6 qz6Var9 = (qz6) obj6;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (ra3Var7.R(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    b30 b30Var = ro3.Z;
                    Object objO24 = ra3Var7.O();
                    if (objO24 == lo8Var) {
                        objO24 = new c60(14);
                        ra3Var7.k0(objO24);
                    }
                    z83 z83Var5 = (z83) objO24;
                    Object objO25 = ra3Var7.O();
                    if (objO25 == lo8Var) {
                        objO25 = new c60(15);
                        ra3Var7.k0(objO25);
                    }
                    ij1 ij1VarC = i29.c(-261654426, new x21(pg1Var4, x6Var, qz6Var9, i6), ra3Var7);
                    g77 g77Var2 = k21.h1;
                    ln4.b(k21Var2, null, z83Var5, b30Var, "previewStyle", (z83) objO25, ij1VarC, ra3Var7, 1797512, 2);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 8:
                a01 a01Var = (a01) obj6;
                ht0 ht0Var2 = (ht0) obj5;
                String str = (String) obj4;
                v85 v85Var = (v85) obj3;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!ra3Var8.R(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    ra3Var8.U();
                } else if (a01Var.a == iu0.E0) {
                    ra3Var8.a0(-1376520671);
                    int i18 = 0;
                    for (int i19 = 0; i19 < str.length(); i19++) {
                        if (str.charAt(i19) == ':') {
                            i18++;
                        }
                    }
                    f9a.c(ht0Var2, false, a01Var, str, i18 == 2 ? "0:00:00" : "00:00", null, null, null, false, ra3Var8, 48, 480);
                    ra3Var8.p(false);
                } else {
                    ra3Var8.a0(1756718854);
                    s69.b(v85Var, ht0Var2.f, a01Var, null, ra3Var8, 0, 8);
                    ra3Var8.p(false);
                }
                return mm7Var;
            case 9:
                ((Integer) obj2).getClass();
                q69.a((String) obj6, (z83) obj5, (x83) obj4, (x83) obj3, (ra3) obj, hv9.j(3073));
                return mm7Var;
            case 10:
                a01 a01Var2 = (a01) obj6;
                Integer num = (Integer) obj5;
                hs4 hs4Var = (hs4) obj4;
                ht0 ht0Var3 = (ht0) obj3;
                ra3 ra3Var9 = (ra3) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (ra3Var9.R(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    iu0 iu0Var = a01Var2.a;
                    Integer num2 = a01Var2.h;
                    iu0Var.getClass();
                    int iOrdinal = iu0Var.ordinal();
                    if (iOrdinal != 38) {
                        switch (iOrdinal) {
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                                ra3Var9.a0(1775753419);
                                if (num2 != null) {
                                    num = num2;
                                }
                                if (num == null) {
                                    ra3Var9.a0(-1328187846);
                                    iIntValue = xu9.c(xq7.P(ra3Var9), 0, 100);
                                    ra3Var9.p(false);
                                } else {
                                    ra3Var9.a0(-1328190078);
                                    ra3Var9.p(false);
                                    iIntValue = num.intValue();
                                }
                                m58.b(hs4Var, iIntValue, a01Var2, ht0Var3, ra3Var9, 0);
                                ra3Var9.p(false);
                                break;
                            default:
                                ra3Var9.a0(1776015090);
                                int iOrdinal2 = iu0Var.ordinal();
                                if (iOrdinal2 == 0) {
                                    ra3Var9.a0(1776043145);
                                    x89.a(ht0Var3.f, a01Var2, null, null, ra3Var9, 0, 12);
                                    ra3Var9.p(false);
                                } else if (iOrdinal2 != 36) {
                                    switch (iOrdinal2) {
                                        case 5:
                                        case 7:
                                            ra3Var9.a0(-1328151468);
                                            r48.b(hs4Var, ht0Var3.f, a01Var2, null, ra3Var9, 0, 8);
                                            ra3Var9.p(false);
                                            break;
                                        case 6:
                                            ra3Var9.a0(1777169871);
                                            s48.c(0, a01Var2, ra3Var9, hs4Var, ht0Var3.f);
                                            ra3Var9.p(false);
                                            break;
                                        case 8:
                                        case 9:
                                            ra3Var9.a0(-1328165741);
                                            s69.b(new v85(num2 != null ? num2.intValue() : 0, iu0Var == iu0.c0 ? Integer.valueOf(R.drawable.ic_percentage_small_alt) : null, d.U), ht0Var3.f, a01Var2, null, ra3Var9, 0, 8);
                                            ra3Var9.p(false);
                                            break;
                                        default:
                                            ra3Var9.a0(1777388886);
                                            ra3Var9.p(false);
                                            break;
                                    }
                                } else {
                                    ra3Var9.a0(-1328175547);
                                    f9a.e(ht0Var3.h, a01Var2, ht0Var3.i, ht0Var3.j, ht0Var3.d, ht0Var3.k, null, null, null, hs4Var, null, false, ra3Var9, 0, 0, 3520);
                                    ra3Var9.p(false);
                                }
                                ra3Var9.p(false);
                                break;
                        }
                    } else {
                        ra3Var9.a0(1775753419);
                        if (num2 != null) {
                            num = num2;
                        }
                        if (num == null) {
                            ra3Var9.a0(-1328187846);
                            iIntValue = xu9.c(xq7.P(ra3Var9), 0, 100);
                            ra3Var9.p(false);
                        } else {
                            ra3Var9.a0(-1328190078);
                            ra3Var9.p(false);
                            iIntValue = num.intValue();
                        }
                        m58.b(hs4Var, iIntValue, a01Var2, ht0Var3, ra3Var9, 0);
                        ra3Var9.p(false);
                    }
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 11:
                ((Integer) obj2).getClass();
                u1a.b((lu4) obj6, (String) obj5, (x83) obj4, (z83) obj3, (ra3) obj, hv9.j(7));
                return mm7Var;
            case 12:
                ((Integer) obj2).getClass();
                k2a.e((List) obj6, (Set) obj5, (x83) obj4, (z83) obj3, (ra3) obj, hv9.j(385));
                return mm7Var;
            case 13:
                ((Integer) obj2).getClass();
                h9a.a((x83) obj6, (lu4) obj5, (w84) obj4, (m84) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 14:
                ((Integer) obj2).getClass();
                jn4.b((fg1) obj6, (tp6) obj5, (ck7) obj4, (ij1) obj3, (ra3) obj, hv9.j(3073));
                return mm7Var;
            case 15:
                ((Integer) obj2).getClass();
                rc9.r((List) obj6, (String) obj5, (z83) obj4, (x83) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 16:
                ((Integer) obj2).getClass();
                rc9.f((String) obj6, (z83) obj5, (hd7) obj4, (lu4) obj3, (ra3) obj, hv9.j(49));
                return mm7Var;
            case 17:
                return a(obj, obj2);
            case 18:
                ((Integer) obj2).getClass();
                gf5.b((ij1) obj6, (lu4) obj5, (wf5) obj4, (z83) obj3, (ra3) obj, hv9.j(7));
                return mm7Var;
            default:
                qz6 qz6Var10 = (qz6) obj6;
                qz6 qz6Var11 = (qz6) obj5;
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj4;
                Activity activity = (Activity) obj3;
                ra3 ra3Var10 = (ra3) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                int i20 = WidgetPickerActivity.A0;
                if (ra3Var10.R(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    qd7.a(((Number) qz6Var10.getValue()).intValue(), ((Number) qz6Var11.getValue()).intValue(), widgetPickerActivity.getWindow(), false, false, i29.c(869272613, new ud0(i3, widgetPickerActivity, activity), ra3Var10), ra3Var10, 196608, 24);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ vq3(oy4 oy4Var, e6 e6Var, qz6 qz6Var, pg1 pg1Var) {
        this.U = 1;
        this.W = oy4Var;
        this.X = e6Var;
        this.V = qz6Var;
        this.Y = pg1Var;
    }

    public /* synthetic */ vq3(oy4 oy4Var, dr3 dr3Var, oy4 oy4Var2, dt7 dt7Var) {
        this.U = 0;
        this.V = oy4Var;
        this.X = dr3Var;
        this.W = oy4Var2;
        this.Y = dt7Var;
    }

    public /* synthetic */ vq3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }

    public /* synthetic */ vq3(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.U = i2;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }
}
