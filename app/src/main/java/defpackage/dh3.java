package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dh3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ vw6 W;

    public /* synthetic */ dh3(z83 z83Var, vw6 vw6Var, int i) {
        this.U = i;
        this.V = z83Var;
        this.W = vw6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        vw6 vw6Var = this.W;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : vw6Var.V) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                z83Var.n(linkedHashMap.keySet());
                break;
            default:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : vw6Var.V) {
                    if (((Boolean) entry2.getValue()).booleanValue()) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                z83Var.n(df1.m0(linkedHashMap2.keySet()));
                break;
        }
        return mm7Var;
    }
}
