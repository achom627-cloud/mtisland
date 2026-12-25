package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm4 extends y {
    public final /* synthetic */ int U;
    public final Object V;

    public /* synthetic */ gm4(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.y
    public final int b() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((hm4) obj).a.groupCount() + 1;
            default:
                rk5 rk5Var = (rk5) obj;
                rk5Var.getClass();
                return rk5Var.V;
        }
    }

    public em4 c(int i) {
        Matcher matcher = ((hm4) this.V).a;
        ox3 ox3VarI = xu9.i(matcher.start(i), matcher.end(i));
        if (ox3VarI.U < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new em4(strGroup, ox3VarI);
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.U) {
            case 0:
                if (obj == null ? true : obj instanceof em4) {
                    return super.contains((em4) obj);
                }
                return false;
            default:
                return ((rk5) this.V).containsValue(obj);
        }
    }

    @Override // defpackage.y, java.util.Collection, java.util.List
    public boolean isEmpty() {
        switch (this.U) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.U) {
            case 0:
                return new xh7(new y77(new cf1(0, qz8.h(this)), new h84(9, this), 1));
            default:
                ui7 ui7Var = ((rk5) this.V).U;
                vi7[] vi7VarArr = new vi7[8];
                for (int i = 0; i < 8; i++) {
                    vi7VarArr[i] = new wi7(2);
                }
                return new zk5(ui7Var, vi7VarArr);
        }
    }
}
