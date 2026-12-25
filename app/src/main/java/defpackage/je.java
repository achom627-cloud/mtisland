package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class je {
    public final Context a;
    public final dc2 b;
    public final long c;
    public final wf5 d;

    public je(Context context, dc2 dc2Var, long j, wf5 wf5Var) {
        this.a = context;
        this.b = dc2Var;
        this.c = j;
        this.d = wf5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!je.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        je jeVar = (je) obj;
        return oz3.d(this.a, jeVar.a) && oz3.d(this.b, jeVar.b) && ef1.d(this.c, jeVar.c) && oz3.d(this.d, jeVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        int i = ef1.k;
        return this.d.hashCode() + uq1.c(iHashCode, 31, this.c);
    }
}
