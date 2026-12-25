package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class az5 {
    public static final zy5 b = new zy5(true, null, null);
    public static final az5 c = new az5();
    public final qy4 a;

    public az5() {
        qy4 qy4Var = new qy4();
        qy4Var.W = new Object();
        qy4Var.U = 0;
        qy4Var.V = false;
        qy4Var.Y = new HashMap();
        qy4Var.Z = new CopyOnWriteArraySet();
        qy4Var.X = new AtomicReference(b);
        this.a = qy4Var;
    }
}
