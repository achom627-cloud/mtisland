package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pe2 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public j30 g;
    public int h;
    public final /* synthetic */ se2 i;

    public pe2(se2 se2Var, String str) {
        this.i = se2Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.U.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.U.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final qe2 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            se2 se2Var = this.i;
            if (i >= size) {
                this.h++;
                return new qe2(se2Var, this);
            }
            if (!se2Var.k0.z((aj5) arrayList.get(i))) {
                try {
                    se2Var.G(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
