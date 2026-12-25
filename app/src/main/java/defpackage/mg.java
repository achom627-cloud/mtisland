package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mg implements z83 {
    public static final mg V = new mg(0);
    public static final mg W = new mg(1);
    public static final mg X = new mg(2);
    public static final mg Y = new mg(3);
    public static final mg Z = new mg(4);
    public static final mg a0 = new mg(5);
    public static final mg b0 = new mg(6);
    public static final mg c0 = new mg(7);
    public static final mg d0 = new mg(8);
    public static final mg e0 = new mg(9);
    public static final mg f0 = new mg(10);
    public static final mg g0 = new mg(11);
    public static final mg h0 = new mg(12);
    public static final mg i0 = new mg(13);
    public static final mg j0 = new mg(14);
    public static final mg k0 = new mg(15);
    public static final mg l0 = new mg(16);
    public final /* synthetic */ int U;

    public /* synthetic */ mg(int i) {
        this.U = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return mm7Var;
            case 1:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.k(zk6Var, 0);
                return mm7Var;
            case 2:
                ((Throwable) obj).getClass();
                return mm7Var;
            case 3:
                ((Throwable) obj).getClass();
                return mm7Var;
            case 4:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                return a99.b(ff1Var.a, true);
            case 5:
                return Long.valueOf(((Number) obj).longValue());
            case 6:
                return Long.valueOf(((Number) obj).longValue());
            case 7:
                float[] fArr = ((mn4) obj).a;
                return mm7Var;
            case 8:
                float[] fArr2 = ((mn4) obj).a;
                return mm7Var;
            case 9:
                ((Number) obj).intValue();
                return null;
            case 10:
                ((Number) obj).intValue();
                return null;
            case 11:
                if (oz3.d(obj, Boolean.FALSE)) {
                    return new ef1(ef1.j);
                }
                obj.getClass();
                return new ef1(hw4.b(((Integer) obj).intValue()));
            case 12:
                ff1 ff1Var2 = (ff1) obj;
                ff1Var2.getClass();
                return a99.b(ff1Var2.a, true);
            case 13:
                gf1 gf1Var = (gf1) obj;
                gf1Var.getClass();
                return a99.c(gf1Var.a, true);
            case 14:
                if1 if1Var = (if1) obj;
                if1Var.getClass();
                return a99.e(if1Var.a, true);
            case 15:
                Throwable th = (Throwable) obj;
                if (th != null && !(th instanceof CancellationException) && cba.f("CXCP", 6)) {
                    Log.e("CXCP", "Surface setup error!", th);
                }
                return mm7Var;
            default:
                return null;
        }
    }
}
