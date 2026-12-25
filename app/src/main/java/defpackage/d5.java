package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ d5(oy4 oy4Var, fg1 fg1Var, int i, qx0 qx0Var, zf zfVar) {
        this.U = 1;
        this.V = oy4Var;
        this.Y = fg1Var;
        this.W = i;
        this.Z = qx0Var;
        this.X = zfVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        int i2 = 0;
        mm7 mm7Var = mm7.a;
        int i3 = this.W;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj5;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                List list = (List) qz6Var.getValue();
                j94Var.h(list.size(), new i5(0, new z4(1), list), new j5(0, list), new ij1(2039820996, true, new k5(list, qz6Var, (zf) obj4, (r5) obj3, (q05) obj2, this.W)));
                return mm7Var;
            case 1:
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                List list2 = (List) ((qz6) obj5).getValue();
                j94Var2.h(list2.size(), new i5(4, new z4(9), list2), new j5(1, list2), new ij1(2039820996, true, new mr(list2, (fg1) obj3, this.W, (qx0) obj2, (zf) obj4)));
                return mm7Var;
            case 2:
                tl5[] tl5VarArr = (tl5[]) obj5;
                hh1 hh1Var = (hh1) obj4;
                vn4 vn4Var = (vn4) obj3;
                int[] iArr = (int[]) obj2;
                sl5 sl5Var = (sl5) obj;
                int length = tl5VarArr.length;
                int i4 = 0;
                while (i2 < length) {
                    tl5 tl5Var = tl5VarArr[i2];
                    int i5 = i4 + 1;
                    tl5Var.getClass();
                    Object objL = tl5Var.l();
                    d96 d96Var = objL instanceof d96 ? (d96) objL : null;
                    d64 layoutDirection = vn4Var.getLayoutDirection();
                    j79 j79Var = d96Var != null ? d96Var.c : null;
                    sl5Var.i(tl5Var, j79Var != null ? j79Var.c(i3, tl5Var.U, layoutDirection) : hh1Var.b.a(tl5Var.U, i3, layoutDirection), iArr[i4], 0.0f);
                    i2++;
                    i4 = i5;
                }
                return mm7Var;
            case 3:
                final q05 q05Var = (q05) obj2;
                final Context context = (Context) obj4;
                final sl2 sl2Var = (sl2) obj3;
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                j94.g(j94Var3, "hint", iz8.b, 2);
                ym1.c(j94Var3, qz8.k((List) obj5), i3, new sd2(8), new ij1(1009523750, true, new q93() { // from class: il2
                    @Override // defpackage.q93
                    public final Object o(Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                        int i6;
                        lu4 lu4Var = (lu4) obj7;
                        y31 y31Var = (y31) obj8;
                        ra3 ra3Var = (ra3) obj9;
                        int iIntValue = ((Integer) obj10).intValue();
                        ((q74) obj6).getClass();
                        lu4Var.getClass();
                        y31Var.getClass();
                        if ((iIntValue & 48) == 0) {
                            i6 = (ra3Var.f(lu4Var) ? 32 : 16) | iIntValue;
                        } else {
                            i6 = iIntValue;
                        }
                        if ((iIntValue & 384) == 0) {
                            i6 |= (iIntValue & 512) == 0 ? ra3Var.f(y31Var) : ra3Var.h(y31Var) ? 256 : 128;
                        }
                        byte b = 0;
                        if (ra3Var.R(i6 & 1, (i6 & 1169) != 1168)) {
                            q05 q05Var2 = q05Var;
                            boolean zH = ra3Var.h(q05Var2);
                            Object objO = ra3Var.O();
                            int i7 = 3;
                            lo8 lo8Var = wk1.a;
                            Object obj11 = objO;
                            if (zH || objO == lo8Var) {
                                hn hnVar = new hn(q05Var2, i7, b);
                                ra3Var.k0(hnVar);
                                obj11 = hnVar;
                            }
                            n93 n93Var = (n93) obj11;
                            Context context2 = context;
                            boolean zH2 = ra3Var.h(context2) | ra3Var.h(q05Var2);
                            sl2 sl2Var2 = sl2Var;
                            int i8 = i6 & 896;
                            boolean zH3 = zH2 | ra3Var.h(sl2Var2) | (i8 == 256 || ((i6 & 512) != 0 && ra3Var.h(y31Var)));
                            Object objO2 = ra3Var.O();
                            if (zH3 || objO2 == lo8Var) {
                                objO2 = new jl2(y31Var, context2, q05Var2, sl2Var2, 0);
                                ra3Var.k0(objO2);
                            }
                            z83 z83Var = (z83) objO2;
                            boolean zH4 = ra3Var.h(sl2Var2);
                            if (i8 == 256 || ((i6 & 512) != 0 && ra3Var.h(y31Var))) {
                                b = 1;
                            }
                            int i9 = (zH4 ? 1 : 0) | b;
                            Object objO3 = ra3Var.O();
                            Object obj12 = objO3;
                            if (i9 != 0 || objO3 == lo8Var) {
                                up0 up0Var = new up0(23, sl2Var2, y31Var);
                                ra3Var.k0(up0Var);
                                obj12 = up0Var;
                            }
                            int i10 = i6 >> 3;
                            lg9.b(lu4Var, y31Var, n93Var, z83Var, (x83) obj12, ra3Var, (i10 & 14) | (y31.c << 3) | (i10 & 112));
                        } else {
                            ra3Var.U();
                        }
                        return mm7.a;
                    }
                }));
                j94.g(j94Var3, null, new ij1(457064129, true, new wj1(11)), 3);
                return mm7Var;
            case 4:
                b53 b53Var = (b53) obj4;
                b53 b53Var2 = (b53) obj3;
                ni niVar = (ni) obj2;
                x20 x20Var = (x20) obj;
                if (((b53) obj5) != ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean zK = r79.k(b53Var, b53Var2, i3, niVar);
                Boolean boolValueOf = Boolean.valueOf(zK);
                if (zK || !x20Var.a()) {
                    return boolValueOf;
                }
                return null;
            default:
                b53 b53Var3 = (b53) obj4;
                x16 x16Var = (x16) obj3;
                ni niVar2 = (ni) obj2;
                x20 x20Var2 = (x20) obj;
                if (((b53) obj5) != ((n43) ((uc) x99.i(b53Var3)).getFocusOwner()).f()) {
                    return Boolean.TRUE;
                }
                boolean zN = y48.n(i3, niVar2, b53Var3, x16Var);
                Boolean boolValueOf2 = Boolean.valueOf(zN);
                if (zN || !x20Var2.a()) {
                    return boolValueOf2;
                }
                return null;
        }
    }

    public /* synthetic */ d5(b53 b53Var, b53 b53Var2, Object obj, int i, ni niVar, int i2) {
        this.U = i2;
        this.V = b53Var;
        this.X = b53Var2;
        this.Y = obj;
        this.W = i;
        this.Z = niVar;
    }

    public /* synthetic */ d5(qz6 qz6Var, zf zfVar, r5 r5Var, q05 q05Var, int i) {
        this.U = 0;
        this.V = qz6Var;
        this.X = zfVar;
        this.Y = r5Var;
        this.Z = q05Var;
        this.W = i;
    }

    public /* synthetic */ d5(List list, int i, q05 q05Var, Context context, sl2 sl2Var) {
        this.U = 3;
        this.V = list;
        this.W = i;
        this.Z = q05Var;
        this.X = context;
        this.Y = sl2Var;
    }

    public /* synthetic */ d5(tl5[] tl5VarArr, hh1 hh1Var, int i, vn4 vn4Var, int[] iArr) {
        this.U = 2;
        this.V = tl5VarArr;
        this.X = hh1Var;
        this.W = i;
        this.Y = vn4Var;
        this.Z = iArr;
    }
}
