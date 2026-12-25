package defpackage;

import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qy extends cu7 {
    public final String b;
    public zw7 c;

    public qy(ra6 ra6Var) {
        String string = (String) ra6Var.a("SaveableStateHolder_BackStackEntryKey");
        if (string == null) {
            string = UUID.randomUUID().toString();
            ra6Var.c("SaveableStateHolder_BackStackEntryKey", string);
        }
        this.b = string;
    }

    @Override // defpackage.cu7
    public final void d() {
        zw7 zw7Var = this.c;
        if (zw7Var == null) {
            oz3.i("saveableStateHolderRef");
            throw null;
        }
        ha6 ha6Var = (ha6) ((WeakReference) zw7Var.V).get();
        if (ha6Var != null) {
            ha6Var.c(this.b);
        }
        zw7 zw7Var2 = this.c;
        if (zw7Var2 != null) {
            ((WeakReference) zw7Var2.V).clear();
        } else {
            oz3.i("saveableStateHolderRef");
            throw null;
        }
    }
}
