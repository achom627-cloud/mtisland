package defpackage;

import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2a {
    public final /* synthetic */ int a = 3;

    public static final boolean a(sk6 sk6Var) {
        return !sk6Var.k().U.c(wk6.j);
    }

    public static final lu4 b(lu4 lu4Var, a01 a01Var, ef1 ef1Var, ra3 ra3Var, int i, int i2) {
        lu4Var.getClass();
        a01Var.getClass();
        if ((i2 & 2) != 0) {
            ef1Var = null;
        }
        long jB = a01Var.b(ef1Var);
        bu1 bu1VarD = a01Var.d(ra3Var);
        if (bu1VarD == null) {
            return lu4Var;
        }
        lu4 lu4VarE = ln8.e(r48.d(lu4Var, jB, bu1VarD), bu1VarD);
        float f = gn1.a;
        return g0a.b(lu4VarE, 0.813f, 0.813f);
    }

    public static final boolean c(sk6 sk6Var) {
        Object objG = sk6Var.d.U.g(wk6.L);
        if (objG == null) {
            objG = null;
        }
        bg7 bg7Var = (bg7) objG;
        hy4 hy4Var = sk6Var.d.U;
        Object objG2 = hy4Var.g(wk6.z);
        if (objG2 == null) {
            objG2 = null;
        }
        y76 y76Var = (y76) objG2;
        boolean z = bg7Var != null;
        Object objG3 = hy4Var.g(wk6.K);
        if (((Boolean) (objG3 != null ? objG3 : null)) == null || (y76Var != null && y76Var.a == 4)) {
            return z;
        }
        return true;
    }

    public static final String d(sk6 sk6Var, Resources resources) {
        int iC;
        nk6 nk6Var = sk6Var.d;
        nk6 nk6Var2 = sk6Var.d;
        Object objG = nk6Var.U.g(wk6.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        hy4 hy4Var = nk6Var2.U;
        Object objG2 = hy4Var.g(wk6.L);
        if (objG2 == null) {
            objG2 = null;
        }
        bg7 bg7Var = (bg7) objG2;
        Object objG3 = hy4Var.g(wk6.z);
        if (objG3 == null) {
            objG3 = null;
        }
        y76 y76Var = (y76) objG3;
        if (bg7Var != null) {
            int iOrdinal = bg7Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    if (objG == null) {
                        objG = resources.getString(R.string.indeterminate);
                    }
                } else if (y76Var != null && y76Var.a == 2 && objG == null) {
                    objG = resources.getString(R.string.state_off);
                }
            } else if (y76Var != null && y76Var.a == 2 && objG == null) {
                objG = resources.getString(R.string.state_on);
            }
        }
        Object objG4 = hy4Var.g(wk6.K);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((y76Var == null || y76Var.a != 4) && objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = hy4Var.g(wk6.c);
        if (objG5 == null) {
            objG5 = null;
        }
        bw5 bw5Var = (bw5) objG5;
        if (bw5Var != null) {
            if (bw5Var != bw5.d) {
                if (objG == null) {
                    be1 be1Var = bw5Var.b;
                    float f = be1Var.b;
                    float f2 = be1Var.a;
                    float f3 = f - f2 == 0.0f ? 0.0f : (bw5Var.a - f2) / (be1Var.b - f2);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    if (f3 == 0.0f) {
                        iC = 0;
                    } else {
                        iC = f3 == 1.0f ? 100 : xu9.c(Math.round(f3 * 100.0f), 1, 99);
                    }
                    objG = resources.getString(R.string.template_percent, Integer.valueOf(iC));
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        yk6 yk6Var = wk6.G;
        if (hy4Var.c(yk6Var)) {
            hy4 hy4Var2 = new sk6(sk6Var.a, true, sk6Var.c, nk6Var2).k().U;
            Object objG6 = hy4Var2.g(wk6.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = hy4Var2.g(wk6.C);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = hy4Var2.g(yk6Var);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final nm e(sk6 sk6Var) {
        Object objG = sk6Var.d.U.g(wk6.G);
        if (objG == null) {
            objG = null;
        }
        nm nmVar = (nm) objG;
        Object objG2 = sk6Var.d.U.g(wk6.C);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return nmVar == null ? list != null ? (nm) df1.H(list) : null : nmVar;
    }

    public static final boolean f(sk6 sk6Var, Resources resources) {
        if (wr9.g(sk6Var)) {
            return false;
        }
        nk6 nk6Var = sk6Var.d;
        if (nk6Var.W) {
            return true;
        }
        Object objG = nk6Var.U.g(wk6.a);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        return !((list != null ? (String) df1.H(list) : null) == null && e(sk6Var) == null && d(sk6Var, resources) == null && !c(sk6Var)) && g(sk6Var);
    }

    public static final boolean g(sk6 sk6Var) {
        if (!sk6Var.o()) {
            List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                if (q1a.b((sk6) listI.get(i))) {
                }
            }
            u64 u64VarU = sk6Var.c.u();
            while (true) {
                if (u64VarU == null) {
                    u64VarU = null;
                    break;
                }
                nk6 nk6VarW = u64VarU.w();
                if (nk6VarW != null && nk6VarW.W) {
                    break;
                }
                u64VarU = u64VarU.u();
            }
            return !(u64VarU != null);
        }
        return false;
    }

    public int hashCode() {
        switch (this.a) {
            case 3:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                String strD = m26.a(getClass()).d();
                strD.getClass();
                return strD;
            default:
                return super.toString();
        }
    }
}
