package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yk5 extends h1 implements cu3 {
    public final /* synthetic */ int U;
    public final rk5 V;

    public /* synthetic */ yk5(rk5 rk5Var, int i) {
        this.U = i;
        this.V = rk5Var;
    }

    @Override // defpackage.y
    public final int b() {
        int i = this.U;
        rk5 rk5Var = this.V;
        switch (i) {
            case 0:
                rk5Var.getClass();
                break;
            default:
                rk5Var.getClass();
                break;
        }
        return rk5Var.V;
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.U;
        rk5 rk5Var = this.V;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = rk5Var.get(entry.getKey());
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && rk5Var.containsKey(entry.getKey());
            default:
                return rk5Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.U) {
            case 0:
                ui7 ui7Var = this.V.U;
                vi7[] vi7VarArr = new vi7[8];
                for (int i = 0; i < 8; i++) {
                    vi7VarArr[i] = new wi7(0);
                }
                return new zk5(ui7Var, vi7VarArr);
            default:
                ui7 ui7Var2 = this.V.U;
                vi7[] vi7VarArr2 = new vi7[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    vi7VarArr2[i2] = new wi7(1);
                }
                return new zk5(ui7Var2, vi7VarArr2);
        }
    }
}
