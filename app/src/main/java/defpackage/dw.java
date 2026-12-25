package defpackage;

import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dw {
    public tt3 a;
    public tt3 b;
    public final tt3 c = null;
    public final Size d;
    public final int e;
    public final ArrayList f;
    public final boolean g;
    public final qm2 h;
    public final qm2 i;

    public dw(Size size, int i, ArrayList arrayList, boolean z, qm2 qm2Var, qm2 qm2Var2) {
        if (size == null) {
            b66.d("Null size");
            throw null;
        }
        this.d = size;
        this.e = i;
        this.f = arrayList;
        this.g = z;
        this.h = qm2Var;
        this.i = qm2Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dw) {
            dw dwVar = (dw) obj;
            return this.d.equals(dwVar.d) && this.e == dwVar.e && this.f.equals(dwVar.f) && this.g == dwVar.g && this.h == dwVar.h && this.i == dwVar.i;
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() ^ ((((((((((this.d.hashCode() ^ 1000003) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003) ^ (this.g ? 1231 : 1237)) * 583896283) ^ this.h.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.d + ", inputFormat=" + this.e + ", outputFormats=" + this.f + ", virtualCamera=" + this.g + ", imageReaderProxyProvider=null, postviewSettings=null, requestEdge=" + this.h + ", errorEdge=" + this.i + "}";
    }
}
