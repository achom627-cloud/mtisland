package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l56 extends tz2 {
    public static final aj5 Z;
    public final ClassLoader W;
    public final tz2 X;
    public final g77 Y;

    static {
        String str = aj5.V;
        Z = sv4.l("/", false);
    }

    public l56(ClassLoader classLoader) {
        e34 e34Var = tz2.U;
        e34Var.getClass();
        this.W = classLoader;
        this.X = e34Var;
        this.Y = new g77(new fa5(9, this));
    }

    @Override // defpackage.tz2
    public final List E(aj5 aj5Var) throws FileNotFoundException {
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        String strS = c.b(aj5Var2, aj5Var, true).d(aj5Var2).U.s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (ch5 ch5Var : (List) this.Y.getValue()) {
            tz2 tz2Var = (tz2) ch5Var.U;
            aj5 aj5Var3 = (aj5) ch5Var.V;
            try {
                List listE = tz2Var.E(aj5Var3.e(strS));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listE) {
                    if (fa6.b((aj5) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    aj5 aj5Var4 = (aj5) obj2;
                    aj5Var4.getClass();
                    String strReplace = r27.O(aj5Var3.U.s(), aj5Var4.U.s()).replace('\\', '/');
                    strReplace.getClass();
                    arrayList2.add(aj5Var2.e(strReplace));
                }
                df1.w(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return df1.m0(linkedHashSet);
        }
        ev2.n(aj5Var, "file not found: ");
        return null;
    }

    @Override // defpackage.tz2
    public final kz2 G(aj5 aj5Var) {
        aj5Var.getClass();
        if (!fa6.b(aj5Var)) {
            return null;
        }
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        String strS = c.b(aj5Var2, aj5Var, true).d(aj5Var2).U.s();
        for (ch5 ch5Var : (List) this.Y.getValue()) {
            kz2 kz2VarG = ((tz2) ch5Var.U).G(((aj5) ch5Var.V).e(strS));
            if (kz2VarG != null) {
                return kz2VarG;
            }
        }
        return null;
    }

    @Override // defpackage.tz2
    public final d34 I(aj5 aj5Var) throws FileNotFoundException {
        if (!fa6.b(aj5Var)) {
            ev2.n(aj5Var, "file not found: ");
            return null;
        }
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        String strS = c.b(aj5Var2, aj5Var, true).d(aj5Var2).U.s();
        Iterator it = ((List) this.Y.getValue()).iterator();
        while (it.hasNext()) {
            ch5 ch5Var = (ch5) it.next();
            try {
                return ((tz2) ch5Var.U).I(((aj5) ch5Var.V).e(strS));
            } catch (FileNotFoundException unused) {
            }
        }
        ev2.n(aj5Var, "file not found: ");
        return null;
    }

    @Override // defpackage.tz2
    public final d34 Q(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException("resources are not writable");
    }

    @Override // defpackage.tz2
    public final ft6 R(aj5 aj5Var, boolean z) throws IOException {
        aj5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.tz2
    public final ix6 T(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        if (!fa6.b(aj5Var)) {
            ev2.n(aj5Var, "file not found: ");
            return null;
        }
        aj5 aj5Var2 = Z;
        aj5Var2.getClass();
        URL resource = this.W.getResource(c.b(aj5Var2, aj5Var, false).d(aj5Var2).U.s());
        if (resource == null) {
            ev2.n(aj5Var, "file not found: ");
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return f79.k(inputStream);
    }

    @Override // defpackage.tz2
    public final ft6 g(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.tz2
    public final void h(aj5 aj5Var, aj5 aj5Var2) throws IOException {
        aj5Var.getClass();
        aj5Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.tz2
    public final void r(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.tz2
    public final void v(aj5 aj5Var) throws IOException {
        aj5Var.getClass();
        throw new IOException(this + " is read-only");
    }
}
