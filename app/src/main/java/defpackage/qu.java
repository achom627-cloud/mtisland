package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qu {
    public final lc0 a;
    public final i36 b;
    public final Object c;
    public final LinkedHashMap d;
    public final CopyOnWriteArrayList e;

    public qu(he7 he7Var, hj0 hj0Var, t04 t04Var) {
        he7Var.getClass();
        hj0Var.getClass();
        t04Var.getClass();
        this.a = l69.a(e69.h(new y37(t04Var), e69.h(he7Var.f, new cr1("CXCP-AudioRestrictionControllerImpl"))));
        this.b = new i36(16);
        this.c = new Object();
        this.d = new LinkedHashMap();
        this.e = new CopyOnWriteArrayList();
        hj0Var.a(fj0.V, new b0(5, this));
    }

    public final ru a() {
        LinkedHashMap linkedHashMap = this.d;
        if (linkedHashMap.containsValue(new ru(3))) {
            return new ru(3);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new ru(1))) {
            return new ru(1);
        }
        synchronized (this.c) {
        }
        if (linkedHashMap.containsValue(new ru(0))) {
            return new ru(0);
        }
        synchronized (this.c) {
        }
        return null;
    }
}
