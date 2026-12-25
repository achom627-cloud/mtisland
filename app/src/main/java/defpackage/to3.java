package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class to3 {
    public static final pu a;

    static {
        sj7 sj7VarD;
        sj7 sj7VarC;
        sj7 sj7VarE;
        sj7 sj7VarE2;
        sj7 sj7VarE3;
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        m54.a("io.ktor.client.plugins.HttpRequestRetry");
        int i = so3.b0;
        pb1 pb1VarA = m26.a(jc1.class);
        sj7 sj7VarE4 = null;
        try {
            s34 s34Var = s34.c;
            pb1 pb1VarA2 = m26.a(ic1.class);
            m26.a.getClass();
            rj7 rj7Var = new rj7(pb1VarA2);
            m26.b(rj7Var, m26.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            sj7VarD = m26.d(jc1.class, c7a.b(new sj7(rj7Var, list, 0)));
        } catch (Throwable unused) {
            sj7VarD = null;
        }
        new pu("RetryFeature", new pj7(pb1VarA, false, sj7VarD));
        pb1 pb1VarA3 = m26.a(Integer.class);
        try {
            sj7VarC = m26.c(cls2);
        } catch (Throwable unused2) {
            sj7VarC = null;
        }
        a = new pu("MaxRetriesPerRequestAttributeKey", new pj7(pb1VarA3, false, sj7VarC));
        pb1 pb1VarA4 = m26.a(o93.class);
        boolean zH = qj7.h(3, null);
        try {
            s34 s34Var2 = s34.c;
            sj7VarE = m26.e(o93.class, c7a.b(m26.c(ap3.class)), c7a.b(m26.c(mo3.class)), c7a.b(m26.c(k92.class)), c7a.b(m26.c(cls)));
        } catch (Throwable unused3) {
            sj7VarE = null;
        }
        new pu("ShouldRetryPerRequestAttributeKey", new pj7(pb1VarA4, zH, sj7VarE));
        pb1 pb1VarA5 = m26.a(o93.class);
        boolean zH2 = qj7.h(3, null);
        try {
            s34 s34Var3 = s34.c;
            sj7VarE2 = m26.e(o93.class, c7a.b(m26.c(ap3.class)), c7a.b(m26.c(no3.class)), c7a.b(m26.c(Throwable.class)), c7a.b(m26.c(cls)));
        } catch (Throwable unused4) {
            sj7VarE2 = null;
        }
        new pu("ShouldRetryOnExceptionPerRequestAttributeKey", new pj7(pb1VarA5, zH2, sj7VarE2));
        pb1 pb1VarA6 = m26.a(n93.class);
        boolean zH3 = qj7.h(2, null);
        try {
            s34 s34Var4 = s34.c;
            sj7VarE3 = m26.e(n93.class, c7a.b(m26.c(zo3.class)), c7a.b(m26.c(no3.class)), c7a.b(m26.c(mm7.class)));
        } catch (Throwable unused5) {
            sj7VarE3 = null;
        }
        new pu("ModifyRequestPerRequestAttributeKey", new pj7(pb1VarA6, zH3, sj7VarE3));
        pb1 pb1VarA7 = m26.a(n93.class);
        boolean zH4 = qj7.h(2, null);
        try {
            s34 s34Var5 = s34.c;
            sj7VarE4 = m26.e(n93.class, c7a.b(m26.c(yo3.class)), c7a.b(m26.c(cls2)), c7a.b(m26.c(Long.TYPE)));
        } catch (Throwable unused6) {
        }
        new pu("RetryDelayPerRequestAttributeKey", new pj7(pb1VarA7, zH4, sj7VarE4));
    }
}
