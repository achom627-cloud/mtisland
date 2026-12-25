package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yc8 extends lc8 {
    public static final wd8 a = new wd8(new xc8());

    public abstract String b();

    public wd8 c(Map map) {
        return a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(b(), "policy");
        j30VarC.n("priority", String.valueOf(5));
        j30VarC.k("available", true);
        return j30VarC.toString();
    }
}
