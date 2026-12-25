package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jv6 implements fl1, Iterable, h34 {
    public int V;
    public int X;
    public int Y;
    public boolean a0;
    public int b0;
    public HashMap d0;
    public lx4 e0;
    public int[] U = new int[0];
    public Object[] W = new Object[0];
    public final Object Z = new Object();
    public ArrayList c0 = new ArrayList();

    public final int b(ma3 ma3Var) {
        if (this.a0) {
            al1.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!ma3Var.a()) {
            wr5.a("Anchor refers to a group that was removed");
        }
        return ma3Var.a;
    }

    public final void c() {
        this.d0 = new HashMap();
    }

    public final iv6 e() {
        if (this.a0) {
            ev2.r("Cannot read while a writer is pending");
            return null;
        }
        this.Y++;
        return new iv6(this);
    }

    public final mv6 h() {
        if (this.a0) {
            al1.a("Cannot start a writer when another writer is pending");
        }
        if (this.Y > 0) {
            al1.a("Cannot start a writer when a reader is pending");
        }
        this.a0 = true;
        this.b0++;
        return new mv6(this);
    }

    public final boolean i(ma3 ma3Var) {
        int iE;
        return ma3Var.a() && (iE = lv6.e(this.c0, ma3Var.a, this.V)) >= 0 && oz3.d(this.c0.get(iE), ma3Var);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ih3(this, 0, this.V);
    }

    public final ta3 j(int i) {
        int i2;
        ArrayList arrayList;
        int iE;
        HashMap map = this.d0;
        if (map != null) {
            if (this.a0) {
                al1.a("use active SlotWriter to crate an anchor for location instead");
            }
            ma3 ma3Var = (i < 0 || i >= (i2 = this.V) || (iE = lv6.e((arrayList = this.c0), i, i2)) < 0) ? null : (ma3) arrayList.get(iE);
            if (ma3Var != null) {
                return (ta3) map.get(ma3Var);
            }
        }
        return null;
    }
}
