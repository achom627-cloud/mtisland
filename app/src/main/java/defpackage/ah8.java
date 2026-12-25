package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ah8 implements xj8 {
    public final AtomicLong a = new AtomicLong();

    @Override // defpackage.xj8
    public final void zza() {
        this.a.getAndAdd(1L);
    }
}
