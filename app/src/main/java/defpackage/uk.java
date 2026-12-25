package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uk implements sn4 {
    public final ol a;
    public boolean b;

    public uk(ol olVar) {
        this.a = olVar;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iG = ((nn4) list.get(0)).g(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iG2 = ((nn4) list.get(i2)).g(i);
                if (iG2 > iG) {
                    iG = iG2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iG;
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iC0 = ((nn4) list.get(0)).c0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iC1 = ((nn4) list.get(i2)).c0(i);
                if (iC1 > iC0) {
                    iC0 = iC1;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iC0;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        ji5 ji5Var = this.a.b;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            tl5 tl5VarE = ((nn4) list.get(i)).e(j);
            iMax = Math.max(iMax, tl5VarE.U);
            iMax2 = Math.max(iMax2, tl5VarE.V);
            arrayList.add(tl5VarE);
        }
        if (vn4Var.v()) {
            this.b = true;
            ji5Var.setValue(new tx3((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            ji5Var.setValue(new tx3((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return vn4Var.p0(iMax, iMax2, lr2.U, new tk(0, arrayList));
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iE0 = ((nn4) list.get(0)).e0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iE1 = ((nn4) list.get(i2)).e0(i);
                if (iE1 > iE0) {
                    iE0 = iE1;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iE0;
    }

    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iX = ((nn4) list.get(0)).X(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iX2 = ((nn4) list.get(i2)).X(i);
                if (iX2 > iX) {
                    iX = iX2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iX;
    }
}
