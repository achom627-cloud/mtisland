package defpackage;

import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u69 {
    public static final Class[] a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final void a(lu4 lu4Var, boolean z, mo6 mo6Var, int i, int i2, String str, z83 z83Var, ra3 ra3Var, int i3) {
        boolean z2;
        long j;
        String str2;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        mo6Var.getClass();
        str.getClass();
        z83Var.getClass();
        ra3Var2.c0(1006844569);
        int i4 = i3 | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.f(mo6Var) ? 256 : 128) | (ra3Var2.d(i) ? 2048 : 1024) | (ra3Var2.d(i2) ? 16384 : 8192) | (ra3Var2.f(str) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.h(z83Var) ? 1048576 : 524288);
        if (ra3Var2.R(i4 & 1, (599187 & i4) != 599186)) {
            long j2 = ef1.i;
            ma7 ma7VarN = cn2.n(p58.f(ra3Var2).q, p58.f(ra3Var2).q, j2, j2, j2, j2, j2, ra3Var2, 2147469260);
            j26 j26Var = new j26();
            Object objO = ra3Var2.O();
            if (objO == wk1.a) {
                objO = a5a.k(str);
                ra3Var2.k0(objO);
            }
            j26Var.U = (oy4) objO;
            int i5 = 2;
            f79.c(new b71(j26Var, str, z83Var, null, 2), ra3Var2, str);
            lu4 lu4VarD = r48.d(nt6.e(ze9.k(nt6.c(lu4Var, 1.0f), 16.0f, 0.0f, 2), st6.B), p58.f(ra3Var2).D, mo6Var);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarD);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            iu4 iu4Var = iu4.b;
            n9a.b((String) ((oy4) j26Var.U).getValue(), new hc(6, j26Var), x79.d(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 14)), false, hd7.a(p58.g(ra3Var2).k, p58.f(ra3Var2).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214), i29.c(182563128, new z61(i, i5), ra3Var2), null, k6a.e0, j44.d, null, true, 0, 0, null, ma7VarN, ra3Var, 12583296, 12804096, 4013912);
            ra3Var2 = ra3Var;
            h5a.b(ra3Var2, new k74(1.0f, true));
            if (((CharSequence) ((oy4) j26Var.U).getValue()).length() == 0) {
                ra3Var2.a0(729218884);
                j = p58.f(ra3Var2).A;
                z2 = false;
                ra3Var2.p(false);
            } else {
                z2 = false;
                ra3Var2.a0(729220390);
                j = p58.f(ra3Var2).q;
                ra3Var2.p(false);
            }
            long j3 = j;
            if (!z || ((CharSequence) ((oy4) j26Var.U).getValue()).length() == 0) {
                ra3Var2.a0(1131064959);
                uq3.a(no8.e(i2, ra3Var2, ((i4 >> 9) & 112) | 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), j3, ra3Var2, 48, 0);
                ra3Var2.p(z2);
            } else {
                ra3Var2.a0(1131356576);
                lu4 lu4VarK = ze9.k(nt6.p(nt6.r(iu4Var), 2), 16.0f, 0.0f, 2);
                int iOrdinal = xq7.g((String) ((oy4) j26Var.U).getValue()).ordinal();
                if (iOrdinal == 0) {
                    str2 = "Int";
                } else if (iOrdinal == 1) {
                    str2 = "Long";
                } else if (iOrdinal == 2) {
                    str2 = "Double";
                } else if (iOrdinal == 3) {
                    str2 = "Boolean";
                } else {
                    if (iOrdinal != 4) {
                        ev2.m();
                        return;
                    }
                    str2 = "String";
                }
                nc7.b(str2, lu4VarK, j3, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).k, ra3Var, 0, 0, 131064);
                ra3Var2 = ra3Var;
                ra3Var2.p(z2);
            }
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ur1(lu4Var, z, mo6Var, i, i2, str, z83Var, i3);
        }
    }

    public static final boolean b(Object obj) {
        if (obj instanceof nw6) {
            nw6 nw6Var = (nw6) obj;
            if (nw6Var.f() == lo8.Z || nw6Var.f() == z09.b0 || nw6Var.f() == hu4.a0) {
                Object value = nw6Var.getValue();
                if (value == null) {
                    return true;
                }
                return b(value);
            }
        } else if (!(obj instanceof j93) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (a[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
