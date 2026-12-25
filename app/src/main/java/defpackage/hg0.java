package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 {
    public final Map a;
    public final Object b = new Object();
    public final LinkedHashMap c = new LinkedHashMap();
    public final re0 d;

    public hg0(String str, Map map, Context context, he7 he7Var, hj0 hj0Var) {
        this.a = map;
        hj0Var.a(fj0.U, new b0(8, this));
        re0 re0VarA = a(str);
        if (re0VarA != null) {
            this.d = re0VarA;
            return;
        }
        StringBuilder sb = new StringBuilder("Failed to load the default backend for ");
        sb.append((Object) gg0.a(str));
        ev2.l(sb, "! Available backends are ", map.keySet());
        throw null;
    }

    public final re0 a(String str) {
        str.getClass();
        synchronized (this.b) {
            try {
                re0 re0Var = (re0) this.c.get(new gg0(str));
                if (re0Var != null) {
                    return re0Var;
                }
                ij0 ij0Var = (ij0) this.a.get(new gg0(str));
                re0 re0Var2 = ij0Var != null ? ij0Var.a : null;
                if (re0Var2 != null) {
                    if (!str.equals("CXCP-Camera2")) {
                        throw new IllegalStateException(("Unexpected backend id! Expected " + ((Object) gg0.a(str)) + " but it was actually " + ((Object) gg0.a("CXCP-Camera2"))).toString());
                    }
                    this.c.put(new gg0(str), re0Var2);
                }
                return re0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
