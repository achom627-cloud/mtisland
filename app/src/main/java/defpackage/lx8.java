package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lx8 extends nw8 {
    public final /* synthetic */ mx8 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx8(mx8 mx8Var) {
        super(2);
        this.a0 = mx8Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        mx8 mx8Var = this.a0;
        c89.o(i, mx8Var.d0);
        Object[] objArr = mx8Var.c0;
        int i2 = i + i;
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
