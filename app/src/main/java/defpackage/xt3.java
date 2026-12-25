package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xt3 extends zt3 {
    public final transient int a0;
    public final transient int b0;
    public final /* synthetic */ zt3 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt3(zt3 zt3Var, int i, int i2) {
        super(0);
        this.c0 = zt3Var;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // defpackage.vt3
    public final Object[] c() {
        return this.c0.c();
    }

    @Override // defpackage.vt3
    public final int e() {
        return this.c0.h() + this.a0 + this.b0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi9.d(i, this.b0);
        return this.c0.get(i + this.a0);
    }

    @Override // defpackage.vt3
    public final int h() {
        return this.c0.h() + this.a0;
    }

    @Override // defpackage.zt3, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.zt3, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.zt3, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final zt3 subList(int i, int i2) {
        qi9.f(i, i2, this.b0);
        int i3 = this.a0;
        return this.c0.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b0;
    }

    @Override // defpackage.zt3, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
