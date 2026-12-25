package defpackage;

import android.net.TetheringManager$TetheringEventCallback;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kl3 implements TetheringManager$TetheringEventCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ zs1 b;

    public /* synthetic */ kl3(zs1 zs1Var, int i) {
        this.a = i;
        this.b = zs1Var;
    }

    public final void onTetheredInterfacesChanged(Set set) {
        int i = this.a;
        zs1 zs1Var = this.b;
        set.getClass();
        switch (i) {
            case 0:
                boolean zIsEmpty = set.isEmpty();
                boolean z = !zIsEmpty;
                ll3 ll3Var = (ll3) zs1Var;
                if (z != ll3Var.e) {
                    ll3Var.e = z;
                    if (zIsEmpty) {
                        ll3Var.b.c();
                    }
                }
                break;
            default:
                boolean zIsEmpty2 = set.isEmpty();
                boolean z2 = !zIsEmpty2;
                ml3 ml3Var = (ml3) zs1Var;
                if (z2 != ml3Var.e) {
                    ml3Var.e = z2;
                    if (!zIsEmpty2) {
                        ml3Var.b.c();
                    }
                }
                break;
        }
    }
}
