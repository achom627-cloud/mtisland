package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cf8 extends jf8 {
    @Override // defpackage.jf8
    public final pe8 a(int i) {
        try {
            return (pe8) b(i).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return pe8.f.d(e);
        } catch (CancellationException e2) {
            return pe8.f.d(e2);
        } catch (ExecutionException e3) {
            return pe8.b(e3);
        }
    }

    public abstract o29 b(int i);
}
