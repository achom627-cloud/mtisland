package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m26 {
    public static final n26 a;

    static {
        n26 n26Var = null;
        try {
            n26Var = (n26) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (n26Var == null) {
            n26Var = new n26();
        }
        a = n26Var;
    }

    public static pb1 a(Class cls) {
        a.getClass();
        return new pb1(cls);
    }

    public static void b(rj7 rj7Var, sj7 sj7Var) {
        n26 n26Var = a;
        List listSingletonList = Collections.singletonList(sj7Var);
        n26Var.getClass();
        listSingletonList.getClass();
        if (rj7Var.X == null) {
            rj7Var.X = listSingletonList;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + rj7Var + "' have already been initialized.").toString());
    }

    public static sj7 c(Class cls) {
        pb1 pb1VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new sj7(pb1VarA, list, 0);
    }

    public static sj7 d(Class cls, s34 s34Var) {
        pb1 pb1VarA = a(cls);
        List listSingletonList = Collections.singletonList(s34Var);
        a.getClass();
        listSingletonList.getClass();
        return new sj7(pb1VarA, listSingletonList, 0);
    }

    public static sj7 e(Class cls, s34... s34VarArr) {
        pb1 pb1VarA = a(cls);
        List listI = bt.I(s34VarArr);
        a.getClass();
        return new sj7(pb1VarA, listI, 0);
    }
}
