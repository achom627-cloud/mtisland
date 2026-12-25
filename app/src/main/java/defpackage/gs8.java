package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs8 extends wp8 implements Serializable {
    public final Object U;
    public final Object V;

    public gs8(Object obj, Object obj2) {
        this.U = obj;
        this.V = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.U;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.V;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
