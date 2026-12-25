package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b98 extends i48 {
    public final /* synthetic */ t98 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b98(t98 t98Var) {
        super(3);
        this.a0 = t98Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        t98 t98Var = this.a0;
        p99.f(i, t98Var.c0);
        Object[] objArr = t98Var.b0;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a0.c0;
    }
}
