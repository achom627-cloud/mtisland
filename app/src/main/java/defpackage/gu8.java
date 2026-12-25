package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class gu8 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = iu8.T;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = uq8.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static tb9 b(int i, int i2, z30 z30Var, String str, pd9 pd9Var) {
        try {
            lc9 lc9VarP = yc9.p();
            int i3 = z30Var.a;
            lc9VarP.b();
            yc9.o((yc9) lc9VarP.V, i3);
            String str2 = z30Var.c;
            lc9VarP.b();
            yc9.r((yc9) lc9VarP.V, str2);
            int i4 = z30Var.b;
            if (i4 != 0) {
                lc9VarP.b();
                yc9.t((yc9) lc9VarP.V, i4);
            }
            if (i != 0) {
                lc9VarP.b();
                yc9.u((yc9) lc9VarP.V, i);
            }
            if (str != null) {
                lc9VarP.b();
                yc9.q((yc9) lc9VarP.V, str);
            }
            mb9 mb9VarR = tb9.r();
            mb9VarR.c(lc9VarP);
            mb9VarR.b();
            tb9.q((tb9) mb9VarR.V, i2);
            if (!pd9Var.equals(pd9.V)) {
                mb9VarR.b();
                tb9.u((tb9) mb9VarR.V, pd9Var);
            }
            return (tb9) mb9VarR.a();
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static hc9 c(int i, pd9 pd9Var) {
        try {
            ac9 ac9VarP = hc9.p();
            ac9VarP.b();
            hc9.o((hc9) ac9VarP.V, i);
            if (!pd9Var.equals(pd9.V)) {
                ac9VarP.b();
                hc9.r((hc9) ac9VarP.V, pd9Var);
            }
            return (hc9) ac9VarP.a();
        } catch (Exception e) {
            uq8.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
