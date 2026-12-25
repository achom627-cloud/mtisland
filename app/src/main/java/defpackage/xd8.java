package defpackage;

import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd8 {
    public abstract ce8 a(URI uri, g84 g84Var);

    public ce8 b(ze8 ze8Var, g84 g84Var) {
        return a(URI.create(ze8Var.toString()), g84Var);
    }

    public abstract String c();
}
