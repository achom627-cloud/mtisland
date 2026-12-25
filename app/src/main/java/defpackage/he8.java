package defpackage;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he8 {
    public static final Logger d = Logger.getLogger(he8.class.getName());
    public static he8 e;
    public String a;
    public final LinkedHashSet b;
    public ec8 c;

    public he8() {
        new ee8(this);
        this.a = "unknown";
        this.b = new LinkedHashSet();
        this.c = ec8.Z;
    }

    public final de8 a(String str) {
        ec8 ec8Var;
        if (str == null) {
            return null;
        }
        synchronized (this) {
            ec8Var = this.c;
        }
        return (de8) ec8Var.get(str.toLowerCase(Locale.US));
    }

    public final synchronized void b() {
        try {
            HashMap map = new HashMap();
            String strC = "unknown";
            int iD = Integer.MIN_VALUE;
            for (de8 de8Var : this.b) {
                String strC2 = de8Var.c();
                de8 de8Var2 = (de8) map.get(strC2);
                if (de8Var2 != null) {
                    if (de8Var2.d() < de8Var.d()) {
                        map.put(strC2, de8Var);
                    }
                } else {
                    map.put(strC2, de8Var);
                }
                if (iD < de8Var.d()) {
                    iD = de8Var.d();
                    strC = de8Var.c();
                }
            }
            this.c = ec8.a(map.entrySet());
            this.a = strC;
        } catch (Throwable th) {
            throw th;
        }
    }
}
