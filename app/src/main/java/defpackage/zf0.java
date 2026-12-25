package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf0 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(int i, String str, boolean z) {
        cv7 cv7Var;
        str.getClass();
        synchronized (this.a) {
            cv7Var = (cv7) this.b.get(new ii0(str));
        }
        if (cv7Var == null) {
            return;
        }
        cv7Var.b.a(new kg3(i, z));
    }
}
