package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nn3 {
    public static final pu a;

    static {
        sj7 sj7Var;
        pb1 pb1VarA = m26.a(Map.class);
        try {
            s34 s34VarB = c7a.b(m26.d(mn3.class, s34.c));
            s34 s34VarB2 = c7a.b(m26.c(Object.class));
            n26 n26Var = m26.a;
            pb1 pb1VarA2 = m26.a(Map.class);
            List listAsList = Arrays.asList(s34VarB, s34VarB2);
            n26Var.getClass();
            listAsList.getClass();
            n26Var.getClass();
            sj7Var = new sj7(pb1VarA2, listAsList, 2);
        } catch (Throwable unused) {
            sj7Var = null;
        }
        a = new pu("EngineCapabilities", new pj7(pb1VarA, false, sj7Var));
        wm6.g(jp3.a);
    }
}
