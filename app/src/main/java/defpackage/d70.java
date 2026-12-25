package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@r15("bottomSheet")
public final class d70 extends s15 {
    public final cu4 c;
    public final ji5 d = a5a.k(Boolean.FALSE);
    public final ij1 e = new ij1(-1433084388, true, new g8(1, this));

    public d70(cu4 cu4Var) {
        this.c = cu4Var;
    }

    @Override // defpackage.s15
    public final j05 a() {
        return new a70(this, aj8.a);
    }

    @Override // defpackage.s15
    public final void d(List list, y05 y05Var) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            b().g((uz4) list.get(i));
        }
    }

    @Override // defpackage.s15
    public final void e(yz4 yz4Var) {
        this.a = yz4Var;
        this.b = true;
        this.d.setValue(Boolean.TRUE);
    }

    @Override // defpackage.s15
    public final void f(uz4 uz4Var, boolean z) {
        b().e(uz4Var, z);
    }
}
