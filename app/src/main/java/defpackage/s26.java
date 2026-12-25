package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s26 extends zt3 {
    public final /* synthetic */ t26 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(t26 t26Var) {
        super(0);
        this.a0 = t26Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t26 t26Var = this.a0;
        qi9.d(i, t26Var.d0);
        Object[] objArr = t26Var.c0;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a0.d0;
    }
}
