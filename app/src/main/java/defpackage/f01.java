package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f01 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ f01(int i, ed0 ed0Var, b90 b90Var, oy4 oy4Var) {
        this.U = 6;
        this.W = i;
        this.X = ed0Var;
        this.Y = b90Var;
        this.V = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        x83 x83Var;
        int i = this.U;
        int i2 = 8;
        int i3 = 13;
        int i4 = 0;
        rs1Var = null;
        rs1Var = null;
        rs1 rs1Var = null;
        int i5 = this.W;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.V;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                List list = (List) obj4;
                h01 h01Var = (h01) obj3;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, "global", new ij1(-1979174779, true, new d71(11, h01Var, (qz6) obj2)), 2);
                j94.g(j94Var, "apps_title", xl8.a, 2);
                j94Var.h(list.size(), new i5(i2, new z4(i3), list), new j5(3, list), new ij1(2039820996, true, new g01(list, list, h01Var, i5)));
                return mm7Var;
            case 1:
                qz6 qz6Var = (qz6) obj2;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                List list2 = (List) qz6Var.getValue();
                j94Var2.h(list2.size(), new i5(12, new z4(23), list2), new j5(7, list2), new ij1(2039820996, true, new mr(list2, qz6Var, (zf) obj4, (ya1) obj3, this.W, 1)));
                return mm7Var;
            case 2:
                qz6 qz6Var2 = (qz6) obj2;
                cb1 cb1Var = (cb1) obj3;
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                List list3 = (List) qz6Var2.getValue();
                j94Var3.h(list3.size(), new i5(i3, new z4(25), list3), new j5(8, list3), new ij1(2039820996, true, new mr(list3, qz6Var2, (zf) obj4, cb1Var, this.W, 2)));
                return mm7Var;
            case 3:
                qx3 qx3Var = (qx3) obj3;
                ux4 ux4Var = (ux4) obj2;
                if (obj == ((mc2) obj4)) {
                    ev2.r("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof zz6) {
                    int i6 = qx3Var.a - i5;
                    int iD = ux4Var.d(obj);
                    ux4Var.g(Math.min(i6, iD >= 0 ? ux4Var.c[iD] : Integer.MAX_VALUE), obj);
                }
                return mm7Var;
            case 4:
                hl3 hl3Var = (hl3) obj4;
                vn4 vn4Var = (vn4) obj3;
                tl5 tl5Var = (tl5) obj2;
                sl5 sl5Var = (sl5) obj;
                int i7 = hl3Var.c;
                kb7 kb7Var = hl3Var.b;
                vh7 vh7Var = hl3Var.d;
                tc7 tc7Var = (tc7) hl3Var.e.c();
                kb7Var.a(vd5.V, o9a.b(sl5Var, i7, vh7Var, tc7Var != null ? tc7Var.a : null, vn4Var.getLayoutDirection() == d64.V, tl5Var.U), i5, tl5Var.U);
                sl5.l(sl5Var, tl5Var, Math.round(-kb7Var.a.i()), 0);
                return mm7Var;
            case 5:
                tl5[] tl5VarArr = (tl5[]) obj4;
                f96 f96Var = (f96) obj3;
                int[] iArr = (int[]) obj2;
                sl5 sl5Var2 = (sl5) obj;
                int length = tl5VarArr.length;
                int i8 = 0;
                while (i4 < length) {
                    tl5 tl5Var2 = tl5VarArr[i4];
                    int i9 = i8 + 1;
                    tl5Var2.getClass();
                    Object objL = tl5Var2.l();
                    d96 d96Var = objL instanceof d96 ? (d96) objL : null;
                    j79 j79Var = d96Var != null ? d96Var.c : null;
                    sl5Var2.i(tl5Var2, iArr[i8], j79Var != null ? j79Var.c(i5, tl5Var2.V, d64.U) : f96Var.b.a(tl5Var2.V, i5), 0.0f);
                    i4++;
                    i8 = i9;
                }
                return mm7Var;
            default:
                ed0 ed0Var = (ed0) obj4;
                b90 b90Var = (b90) obj3;
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                rs1 rs1Var2 = (rs1) ((x83) ((oy4) obj2).getValue()).c();
                if (i5 > 0) {
                    boolean zD = ed0Var.D(i5);
                    int i10 = i5 - 1;
                    if (zD == ed0Var.D(i10) && (x83Var = b90Var.a[i10]) != null) {
                        rs1Var = (rs1) x83Var.c();
                    }
                }
                zf zfVarA = rs1Var2.a();
                cm0 cm0Var = w64Var.U;
                ic1 ic1Var = cm0Var.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).E(zfVarA, 0);
                    if (rs1Var != null) {
                        zf zfVarA2 = rs1Var.a();
                        ic1 ic1Var2 = cm0Var.V;
                        long jY2 = ic1Var2.y();
                        ic1Var2.q().m();
                        try {
                            ((i36) ic1Var2.V).E(zfVarA2, 0);
                            w64Var.a();
                            ic1Var2.q().j();
                            ic1Var2.H(jY2);
                        } catch (Throwable th) {
                            ic1Var2.q().j();
                            ic1Var2.H(jY2);
                            throw th;
                        }
                    } else {
                        w64Var.a();
                    }
                    uq1.r(ic1Var, jY);
                    return mm7Var;
                } catch (Throwable th2) {
                    uq1.r(ic1Var, jY);
                    throw th2;
                }
        }
    }

    public /* synthetic */ f01(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.U = i2;
        this.X = obj;
        this.Y = obj2;
        this.V = obj3;
        this.W = i;
    }

    public /* synthetic */ f01(qz6 qz6Var, zf zfVar, cu7 cu7Var, int i, int i2) {
        this.U = i2;
        this.V = qz6Var;
        this.X = zfVar;
        this.Y = cu7Var;
        this.W = i;
    }

    public /* synthetic */ f01(tl5[] tl5VarArr, f96 f96Var, int i, int[] iArr) {
        this.U = 5;
        this.X = tl5VarArr;
        this.Y = f96Var;
        this.W = i;
        this.V = iArr;
    }
}
