package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class za6 {
    public final ab6 a;
    public final fa5 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final g68 c = new g68(24);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public za6(ab6 ab6Var, fa5 fa5Var) {
        this.a = ab6Var;
        this.b = fa5Var;
    }

    public final void a() {
        ab6 ab6Var = this.a;
        if (ab6Var.i().h != sb4.V) {
            ev2.r("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                ev2.r("SavedStateRegistry was already attached.");
                return;
            }
            this.b.c();
            ab6Var.i().a(new zz4(2, this));
            this.e = true;
        }
    }
}
