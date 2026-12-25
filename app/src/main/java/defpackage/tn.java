package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tn implements ya6 {
    public final /* synthetic */ int a;
    public final Object b;

    public tn(e26 e26Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        e26Var.s("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.ya6
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((vn) obj).p().getClass();
                return bundle;
            default:
                Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                d0a.a(bundleA, "classes_to_restore", df1.m0((LinkedHashSet) obj));
                return bundleA;
        }
    }

    public tn(vn vnVar) {
        this.a = 0;
        this.b = vnVar;
    }
}
