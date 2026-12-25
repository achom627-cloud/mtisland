package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm1 {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public qm1 a() {
        return new qm1(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(gb1... gb1VarArr) {
        if (!this.a) {
            ev2.o("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(gb1VarArr.length);
        for (gb1 gb1Var : gb1VarArr) {
            arrayList.add(gb1Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.a) {
            ev2.o("no cipher suites for cleartext connections");
        } else if (strArr2.length != 0) {
            this.c = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ev2.o("At least one cipher suite is required");
        }
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Serializable, java.lang.String[]] */
    public void c(xf7... xf7VarArr) {
        if (!this.a) {
            ev2.o("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(xf7VarArr.length);
        for (xf7 xf7Var : xf7VarArr) {
            arrayList.add(xf7Var.U);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (!this.a) {
            ev2.o("no TLS versions for cleartext connections");
        } else if (strArr2.length != 0) {
            this.d = (String[]) Arrays.copyOf(strArr2, strArr2.length);
        } else {
            ev2.o("At least one TLS version is required");
        }
    }
}
