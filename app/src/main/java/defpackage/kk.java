package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kk implements sn4 {
    public final sk a;
    public tl5[] b;
    public tl5[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final jk h = new jk(this, 1);
    public final jk i = new jk(this, 0);

    public kk(sk skVar) {
        this.a = skVar;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((nn4) list.get(0)).g(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((nn4) list.get(i2)).g(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((nn4) list.get(0)).c0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((nn4) list.get(i2)).c0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        ch5 ch5Var;
        int size = list.size();
        tl5[] tl5VarArr = new tl5[size];
        int size2 = list.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            nn4 nn4Var = (nn4) list.get(i);
            Object objL = nn4Var.l();
            nk nkVar = objL instanceof nk ? (nk) objL : null;
            if (nkVar != null && ((Boolean) nkVar.b.getValue()).booleanValue()) {
                tl5 tl5VarE = nn4Var.e(j);
                long j3 = (((long) tl5VarE.V) & 4294967295L) | (((long) tl5VarE.U) << 32);
                tl5VarArr[i] = tl5VarE;
                j2 = j3;
            }
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            nn4 nn4Var2 = (nn4) list.get(i2);
            if (tl5VarArr[i2] == null) {
                tl5VarArr[i2] = nn4Var2.e(j);
            }
        }
        if (vn4Var.v()) {
            ch5Var = new ch5(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                tl5 tl5Var = tl5VarArr[i5];
                if (tl5Var != null) {
                    Object objL2 = ((nn4) list.get(i5)).l();
                    nk nkVar2 = objL2 instanceof nk ? (nk) objL2 : null;
                    if (nkVar2 == null || !((Boolean) nkVar2.c.getValue()).booleanValue()) {
                        int i6 = tl5Var.U;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = tl5Var.V;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            ch5Var = new ch5(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int iIntValue = ((Number) ch5Var.U).intValue();
        int iIntValue2 = ((Number) ch5Var.V).intValue();
        boolean zV = vn4Var.v();
        lr2 lr2Var = lr2.U;
        if (zV) {
            this.b = tl5VarArr;
            this.d = iIntValue;
            this.f = iIntValue2;
            return vn4Var.p0(iIntValue, iIntValue2, lr2Var, this.h);
        }
        this.a.c.setValue(new tx3((((long) iIntValue) << 32) | (((long) iIntValue2) & 4294967295L)));
        this.c = tl5VarArr;
        this.e = iIntValue;
        this.g = iIntValue2;
        return vn4Var.p0(iIntValue, iIntValue2, lr2Var, this.i);
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((nn4) list.get(0)).e0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((nn4) list.get(i2)).e0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((nn4) list.get(0)).X(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((nn4) list.get(i2)).X(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
