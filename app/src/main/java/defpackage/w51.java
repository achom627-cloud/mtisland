package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w51 extends q0 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z51 V;

    public /* synthetic */ w51(z51 z51Var, int i) {
        this.U = i;
        this.V = z51Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.U) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.entries does not support add");
            default:
                ((String) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.keys does not support add");
        }
    }

    @Override // defpackage.q0
    public final int b() {
        int i = this.U;
        z51 z51Var = this.V;
        switch (i) {
            case 0:
                break;
        }
        return z51Var.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.U) {
            case 0:
                if (qj7.i(obj)) {
                    return super.contains((Map.Entry) obj);
                }
                return false;
            default:
                if (!(obj instanceof String)) {
                    return false;
                }
                return this.V.containsKey((String) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.U;
        z51 z51Var = this.V;
        switch (i) {
            case 0:
                return new v51(z51Var, 0);
            default:
                return new v51(z51Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.U) {
            case 0:
                if (qj7.i(obj)) {
                    return super.remove((Map.Entry) obj);
                }
                return false;
            default:
                if (obj instanceof String) {
                    return this.V.remove((String) obj) != null;
                }
                return false;
        }
    }
}
