package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vn8 {
    public final ue8[] a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    static {
        new vn8(new ue8[0]);
    }

    public vn8(ue8[] ue8VarArr) {
        this.a = ue8VarArr;
    }

    public final void a() {
        int i = 0;
        if (!this.b.compareAndSet(false, true)) {
            return;
        }
        while (true) {
            ue8[] ue8VarArr = this.a;
            if (i >= ue8VarArr.length) {
                return;
            }
            ue8 ue8Var = ue8VarArr[i];
            i++;
        }
    }
}
