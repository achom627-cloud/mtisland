package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mi7 {
    public static volatile hv1 e;
    public final sc1 a;
    public final sc1 b;
    public final ea2 c;
    public final io7 d;

    public mi7(sc1 sc1Var, sc1 sc1Var2, ea2 ea2Var, io7 io7Var, gh5 gh5Var) {
        this.a = sc1Var;
        this.b = sc1Var2;
        this.c = ea2Var;
        this.d = io7Var;
        ((Executor) gh5Var.V).execute(new cx6(8, gh5Var));
    }

    public static mi7 a() {
        hv1 hv1Var = e;
        if (hv1Var != null) {
            return (mi7) hv1Var.Z.get();
        }
        ev2.r("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (mi7.class) {
                try {
                    if (e == null) {
                        xr xrVar = new xr();
                        context.getClass();
                        xrVar.U = context;
                        e = xrVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final uu4 c(kc0 kc0Var) {
        Set setUnmodifiableSet = kc0Var instanceof kc0 ? Collections.unmodifiableSet(kc0.d) : Collections.singleton(new as2("proto"));
        ic1 ic1VarA = nx.a();
        kc0Var.getClass();
        ic1VarA.V = "cct";
        String str = kc0Var.a;
        String str2 = kc0Var.b;
        if (str2 == null) {
            str2 = "";
        }
        ic1VarA.W = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        return new uu4(17, setUnmodifiableSet, ic1VarA.j(), this);
    }
}
