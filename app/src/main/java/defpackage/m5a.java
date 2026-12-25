package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m5a {
    public static final ec8 b = ec8.b(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public m5a(Context context, hq6 hq6Var) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        bi1.a(context);
        synchronized (k6a.class) {
            if (k6a.V == null) {
                k6a.V = new k6a(0);
            }
        }
        this.a = "common";
        i36 i36VarN = i36.N();
        gi3 gi3Var = new gi3(5, this);
        i36VarN.getClass();
        i36.T(gi3Var);
        i36 i36VarN2 = i36.N();
        Objects.requireNonNull(hq6Var);
        b68 b68Var = new b68(hq6Var, 2);
        i36VarN2.getClass();
        i36.T(b68Var);
        ec8 ec8Var = b;
        if (ec8Var.containsKey("common")) {
            gm2.d(context, (String) ec8Var.get("common"), false);
        }
    }
}
