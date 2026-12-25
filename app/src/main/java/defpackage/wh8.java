package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wh8 {
    public ArrayList a = new ArrayList();
    public volatile db8 b = db8.X;

    public final void a(db8 db8Var) {
        c89.n(db8Var, "newState");
        if (this.b == db8Var || this.b == db8.Y) {
            return;
        }
        this.b = db8Var;
        if (this.a.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.a;
        this.a = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        e83.s();
    }
}
