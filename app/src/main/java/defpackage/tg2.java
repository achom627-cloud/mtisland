package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg2 {
    public static final pu a;
    public static final pu b;
    public static final g77 c;
    public static final ic1 d;

    static {
        sj7 sj7VarC;
        sj7 sj7VarC2;
        pb1 pb1VarA = m26.a(mm7.class);
        sj7 sj7VarD = null;
        try {
            sj7VarC = m26.c(mm7.class);
        } catch (Throwable unused) {
            sj7VarC = null;
        }
        a = new pu("SkipSaveBody", new pj7(pb1VarA, false, sj7VarC));
        pb1 pb1VarA2 = m26.a(mm7.class);
        try {
            sj7VarC2 = m26.c(mm7.class);
        } catch (Throwable unused2) {
            sj7VarC2 = null;
        }
        b = new pu("ResponseBodySaved", new pj7(pb1VarA2, false, sj7VarC2));
        c = new g77(new gg1(28));
        d = new ic1("SaveBody", new gg1(2), new sd2(5));
        int i = sg2.b0;
        pb1 pb1VarA3 = m26.a(jc1.class);
        try {
            s34 s34Var = s34.c;
            pb1 pb1VarA4 = m26.a(ic1.class);
            m26.a.getClass();
            rj7 rj7Var = new rj7(pb1VarA4);
            m26.b(rj7Var, m26.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            sj7VarD = m26.d(jc1.class, c7a.b(new sj7(rj7Var, list, 0)));
        } catch (Throwable unused3) {
        }
        new pu("DoubleReceivePlugin", new pj7(pb1VarA3, false, sj7VarD));
    }
}
