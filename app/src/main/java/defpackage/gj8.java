package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gj8 {
    public final ArrayList a = new ArrayList();

    public final void a(Object obj, String str) {
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(str.length() + 1 + strValueOf.length());
        sb.append(str);
        sb.append('=');
        sb.append(strValueOf);
        this.a.add(sb.toString());
    }

    public final String toString() {
        return this.a.toString();
    }
}
