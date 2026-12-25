package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb8 {
    public static final gb8 a;

    static {
        gb8 xe8Var;
        AtomicReference atomicReference = new AtomicReference();
        try {
            xe8Var = (gb8) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(gb8.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            xe8Var = new xe8();
        } catch (Exception e2) {
            e83.p("Storage override failed to initialize", e2);
            return;
        }
        a = xe8Var;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            lb8.a.logp(Level.FINE, "io.grpc.Context$LazyStorage", "<clinit>", "Storage override doesn't exist. Using default", th);
        }
    }
}
