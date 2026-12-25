package defpackage;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tz2 implements Closeable {
    public static final e34 U;
    public static final aj5 V;

    static {
        e34 e34Var;
        try {
            Class.forName("java.nio.file.Files");
            e34Var = new q35();
        } catch (ClassNotFoundException unused) {
            e34Var = new e34();
        }
        U = e34Var;
        String str = aj5.V;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        V = sv4.l(property, false);
        ClassLoader classLoader = l56.class.getClassLoader();
        classLoader.getClass();
        new l56(classLoader);
    }

    public abstract List E(aj5 aj5Var);

    public final kz2 F(aj5 aj5Var) throws FileNotFoundException {
        aj5Var.getClass();
        kz2 kz2VarG = G(aj5Var);
        if (kz2VarG != null) {
            return kz2VarG;
        }
        ev2.n(aj5Var, "no such file: ");
        return null;
    }

    public abstract kz2 G(aj5 aj5Var);

    public abstract d34 I(aj5 aj5Var);

    public abstract d34 Q(aj5 aj5Var);

    public abstract ft6 R(aj5 aj5Var, boolean z);

    public abstract ix6 T(aj5 aj5Var);

    public abstract ft6 g(aj5 aj5Var);

    public abstract void h(aj5 aj5Var, aj5 aj5Var2);

    public final void m(aj5 aj5Var) {
        rs rsVar = new rs();
        while (aj5Var != null && !z(aj5Var)) {
            rsVar.addFirst(aj5Var);
            aj5Var = aj5Var.c();
        }
        Iterator<E> it = rsVar.iterator();
        while (it.hasNext()) {
            r((aj5) it.next());
        }
    }

    public abstract void r(aj5 aj5Var);

    public abstract void v(aj5 aj5Var);

    public final void y(aj5 aj5Var) {
        aj5Var.getClass();
        v(aj5Var);
    }

    public final boolean z(aj5 aj5Var) {
        aj5Var.getClass();
        return G(aj5Var) != null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
