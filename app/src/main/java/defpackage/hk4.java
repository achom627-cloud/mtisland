package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk4 implements x83 {
    public final /* synthetic */ dt7 U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;
    public final /* synthetic */ al4 X;
    public final /* synthetic */ oy4 Y;

    public hk4(dt7 dt7Var, oy4 oy4Var, oy4 oy4Var2, al4 al4Var, oy4 oy4Var3) {
        this.U = dt7Var;
        this.V = oy4Var;
        this.W = oy4Var2;
        this.X = al4Var;
        this.Y = oy4Var3;
    }

    @Override // defpackage.x83
    public final Object c() {
        s86 s86Var = lk4.a;
        this.V.setValue(Boolean.FALSE);
        this.U.d();
        List list = (List) this.W.getValue();
        if (list != null && !list.equals((List) this.Y.getValue())) {
            al4 al4Var = this.X;
            xq7.I(al4Var, new hn3(al4Var, list, null, 6));
        }
        return mm7.a;
    }
}
