package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qj implements uj {
    public final nj a;
    public final nj b;

    public qj(nj njVar, nj njVar2) {
        this.a = njVar;
        this.b = njVar2;
    }

    @Override // defpackage.uj
    public final z00 e() {
        return new ty6(this.a.e(), this.b.e());
    }

    @Override // defpackage.uj
    public final List f() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.uj
    public final boolean g() {
        return this.a.g() && this.b.g();
    }
}
