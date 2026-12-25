package defpackage;

import android.os.Parcelable;
import java.util.BitSet;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c99 {
    public static final dx7 a = new dx7(0.31006f, 0.31616f);
    public static final dx7 b = new dx7(0.34567f, 0.3585f);
    public static final dx7 c = new dx7(0.32168f, 0.33767f);
    public static final dx7 d = new dx7(0.31271f, 0.32902f);
    public static final float[] e = {0.964212f, 1.0f, 0.825188f};

    public static final void a(r82 r82Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3Var.c0(-823408084);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                r82Var = (r82) fz8.c(m26.a(r82.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            ra3Var.q();
            boolean zH = ra3Var.h(r82Var) | ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new ou0(r82Var, q05Var, (rp1) null, 27);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, r82Var, q05Var, 21);
        }
    }

    public static final boolean b(hd7 hd7Var) {
        cm5 cm5Var;
        om5 om5Var = hd7Var.c;
        wq2 wq2Var = (om5Var == null || (cm5Var = om5Var.b) == null) ? null : new wq2(cm5Var.b);
        boolean z = false;
        if (wq2Var != null && wq2Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public static final f59 c(String str, Parcelable.Creator creator) {
        ig8 ig8Var = new ig8(creator);
        String strConcat = str.concat("-bin");
        BitSet bitSet = jd8.d;
        kd8 kd8Var = new kd8(strConcat, ig8Var);
        String strConcat2 = "REQ-".concat(strConcat);
        Logger logger = lb8.a;
        return new f59(kd8Var, new v2(strConcat2, 3), new v2("RESH-".concat(strConcat), 3), new v2("REST-".concat(strConcat), 3));
    }
}
