package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class m05 extends j05 implements Iterable, h34 {
    public static final /* synthetic */ int a0 = 0;
    public final p01 Z;

    public m05(p05 p05Var) {
        super(p05Var);
        this.Z = new p01(this);
    }

    @Override // defpackage.j05
    public final i05 e(uu4 uu4Var) {
        i05 i05VarE = super.e(uu4Var);
        p01 p01Var = this.Z;
        p01Var.getClass();
        return p01Var.k(i05VarE, uu4Var, false, (m05) p01Var.b);
    }

    @Override // defpackage.j05
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m05) || !super.equals(obj)) {
            return false;
        }
        p01 p01Var = this.Z;
        int iE = ((hy6) p01Var.d).e();
        p01 p01Var2 = ((m05) obj).Z;
        if (iE != ((hy6) p01Var2.d).e() || p01Var.c != p01Var2.c) {
            return false;
        }
        hy6 hy6Var = (hy6) p01Var.d;
        hy6Var.getClass();
        for (j05 j05Var : (hn1) nl6.b(new i0(3, hy6Var))) {
            if (!j05Var.equals(((hy6) p01Var2.d).b(j05Var.V.a))) {
                return false;
            }
        }
        return true;
    }

    public final i05 h(uu4 uu4Var, j05 j05Var) {
        return this.Z.k(super.e(uu4Var), uu4Var, true, j05Var);
    }

    @Override // defpackage.j05
    public final int hashCode() {
        p01 p01Var = this.Z;
        int iC = p01Var.c;
        hy6 hy6Var = (hy6) p01Var.d;
        int iE = hy6Var.e();
        for (int i = 0; i < iE; i++) {
            iC = (((iC * 31) + hy6Var.c(i)) * 31) + ((j05) hy6Var.f(i)).hashCode();
        }
        return iC;
    }

    public final i05 i(String str, boolean z, j05 j05Var) {
        i05 i05VarI;
        str.getClass();
        p01 p01Var = this.Z;
        p01Var.getClass();
        m05 m05Var = (m05) p01Var.b;
        i05 i05VarE = m05Var.V.e(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = m05Var.iterator();
        while (true) {
            o05 o05Var = (o05) it;
            i05VarI = null;
            if (!o05Var.hasNext()) {
                break;
            }
            j05 j05Var2 = (j05) o05Var.next();
            if (!oz3.d(j05Var2, j05Var)) {
                if (j05Var2 instanceof m05) {
                    i05VarI = ((m05) j05Var2).i(str, false, m05Var);
                } else {
                    j05Var2.getClass();
                    i05VarI = j05Var2.V.e(str);
                }
            }
            if (i05VarI != null) {
                arrayList.add(i05VarI);
            }
        }
        i05 i05Var = (i05) df1.R(arrayList);
        m05 m05Var2 = m05Var.W;
        if (m05Var2 != null && z && !m05Var2.equals(j05Var)) {
            i05VarI = m05Var2.i(str, true, m05Var);
        }
        return (i05) df1.R(bt.w(new i05[]{i05VarE, i05Var, i05VarI}));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        p01 p01Var = this.Z;
        p01Var.getClass();
        return new o05(p01Var);
    }

    @Override // defpackage.j05
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        p01 p01Var = this.Z;
        String str = (String) p01Var.f;
        p01Var.getClass();
        j05 j05VarI = (str == null || r27.G(str)) ? null : p01Var.i(str, true);
        if (j05VarI == null) {
            j05VarI = p01Var.h(p01Var.c);
        }
        sb.append(" startDestination=");
        if (j05VarI == null) {
            String str2 = (String) p01Var.f;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = (String) p01Var.e;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(p01Var.c));
                }
            }
        } else {
            sb.append("{");
            sb.append(j05VarI.toString());
            sb.append("}");
        }
        return sb.toString();
    }
}
