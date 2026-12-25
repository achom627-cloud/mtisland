package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j08 {
    public static final j08 b;
    public qe a;

    static {
        j08 j08Var = new j08();
        j08Var.a = null;
        b = j08Var;
    }

    public static qe a(Context context) {
        qe qeVar;
        j08 j08Var = b;
        synchronized (j08Var) {
            try {
                if (j08Var.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    j08Var.a = new qe(context, false);
                }
                qeVar = j08Var.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qeVar;
    }
}
