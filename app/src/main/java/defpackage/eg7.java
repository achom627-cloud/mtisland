package defpackage;

import java.nio.charset.MalformedInputException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eg7 extends MalformedInputException {
    public final String U;

    public eg7(String str) {
        super(0);
        this.U = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.U;
    }
}
