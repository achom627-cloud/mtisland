package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uo3 extends IOException implements wp1 {
    public final String U;
    public final Long V;

    public uo3(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        sb.append(l == null ? "unknown" : l);
        sb.append(" ms]");
        super(sb.toString(), th);
        this.U = str;
        this.V = l;
    }

    @Override // defpackage.wp1
    public final Throwable a() {
        return new uo3(this.U, this.V, getCause());
    }
}
