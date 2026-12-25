package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k73 implements a4 {
    public final /* synthetic */ int U;
    public final /* synthetic */ r73 V;

    public /* synthetic */ k73(r73 r73Var, int i) {
        this.U = i;
        this.V = r73Var;
    }

    @Override // defpackage.a4
    public final void a(Object obj) {
        int i = this.U;
        r73 r73Var = this.V;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                o73 o73Var = (o73) r73Var.C.pollFirst();
                if (o73Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = o73Var.U;
                    if (r73Var.c.v(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            default:
                z3 z3Var = (z3) obj;
                o73 o73Var2 = (o73) r73Var.C.pollFirst();
                if (o73Var2 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str2 = o73Var2.U;
                    int i3 = o73Var2.V;
                    e73 e73VarV = r73Var.c.v(str2);
                    if (e73VarV == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str2);
                    } else {
                        e73VarV.q(i3, z3Var.U, z3Var.V);
                    }
                }
                break;
        }
    }
}
