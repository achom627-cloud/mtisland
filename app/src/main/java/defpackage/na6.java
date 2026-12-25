package defpackage;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class na6 implements ka6, ab6 {
    public final /* synthetic */ la6 U;
    public ic4 V;
    public e26 W;

    public na6(la6 la6Var) {
        this.U = la6Var;
        Object objF = la6Var.f("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objF instanceof Bundle ? (Bundle) objF : null;
        if (bundle != null && this.W == null) {
            e26 e26Var = new e26(new za6(this, new fa5(13, this)), 3);
            this.W = e26Var;
            e26Var.o(bundle);
        }
        la6Var.a("androidx.savedstate.SavedStateRegistry", new fa5(11, this));
    }

    @Override // defpackage.ka6
    public final ja6 a(String str, x83 x83Var) {
        return this.U.a(str, x83Var);
    }

    @Override // defpackage.ab6
    public final e26 c() {
        e26 e26Var = this.W;
        if (e26Var == null) {
            e26 e26Var2 = new e26(new za6(this, new fa5(13, this)), 3);
            this.W = e26Var2;
            e26Var2.o(null);
            e26Var = e26Var2;
        }
        return (e26) e26Var.W;
    }

    @Override // defpackage.ka6
    public final boolean d(Object obj) {
        return this.U.d(obj);
    }

    @Override // defpackage.ka6
    public final Map e() {
        return this.U.e();
    }

    @Override // defpackage.ka6
    public final Object f(String str) {
        return this.U.f(str);
    }

    @Override // defpackage.fc4
    public final ic4 i() {
        ic4 ic4Var = this.V;
        if (ic4Var != null) {
            return ic4Var;
        }
        ic4 ic4Var2 = new ic4(this, false);
        this.V = ic4Var2;
        return ic4Var2;
    }
}
