package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x51 implements Map.Entry, k34 {
    public final /* synthetic */ int U = 1;
    public Object V;
    public Object W;
    public final /* synthetic */ h34 X;

    public x51(yz6 yz6Var) {
        this.X = yz6Var;
        Map.Entry entry = (Map.Entry) yz6Var.Y;
        entry.getClass();
        this.V = entry.getKey();
        Map.Entry entry2 = (Map.Entry) yz6Var.Y;
        entry2.getClass();
        this.W = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.W).equals(entry.getKey()) && this.V.equals(entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.U) {
            case 0:
                return (String) this.W;
            default:
                return this.V;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.U) {
            case 0:
                return this.V;
            default:
                return this.W;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.U) {
            case 0:
                return this.V.hashCode() ^ ((String) this.W).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i = this.U;
        h34 h34Var = this.X;
        switch (i) {
            case 0:
                obj.getClass();
                Object obj2 = this.V;
                this.V = obj;
                z51 z51Var = (z51) h34Var;
                int iA = z51Var.a((String) this.W);
                if (iA >= 0) {
                    z51Var.V[iA] = obj;
                }
                return obj2;
            default:
                yz6 yz6Var = (yz6) h34Var;
                vw6 vw6Var = (vw6) yz6Var.W;
                if (vw6Var.d().d != yz6Var.V) {
                    ev2.b();
                    return null;
                }
                Object obj3 = this.W;
                vw6Var.put(this.V, obj);
                this.W = obj;
                return obj3;
        }
    }

    public String toString() {
        switch (this.U) {
            case 0:
                return ((String) this.W) + '=' + this.V;
            default:
                return super.toString();
        }
    }

    public x51(z51 z51Var, String str, Object obj) {
        this.X = z51Var;
        this.W = str;
        this.V = obj;
    }
}
