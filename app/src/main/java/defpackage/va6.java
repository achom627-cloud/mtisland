package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class va6 implements ya6 {
    public final e26 a;
    public boolean b;
    public Bundle c;
    public final g77 d;

    public va6(e26 e26Var, ju7 ju7Var) {
        e26Var.getClass();
        this.a = e26Var;
        this.d = new g77(new fa5(12, ju7Var));
    }

    @Override // defpackage.ya6
    public final Bundle a() {
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        for (Map.Entry entry : ((wa6) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA2 = ((pi1) ((ra6) entry.getValue()).b.Z).a();
            if (!bundleA2.isEmpty()) {
                str.getClass();
                bundleA.putBundle(str, bundleA2);
            }
        }
        this.b = false;
        return bundleA;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleJ = this.a.j("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        if (bundleJ != null) {
            bundleA.putAll(bundleJ);
        }
        this.c = bundleA;
        this.b = true;
    }
}
