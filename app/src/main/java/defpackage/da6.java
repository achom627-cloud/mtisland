package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class da6 implements Runnable {
    public final /* synthetic */ int U;
    public final Runnable V;

    public da6(c29 c29Var, Runnable runnable) {
        this.U = 2;
        this.V = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        Runnable runnable = this.V;
        switch (i) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    eba.d("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                Deque deque = (Deque) jt4.V.get();
                ni9.e(deque);
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                jt4.V.set(new ArrayDeque());
                runnable.run();
                break;
        }
    }

    public String toString() {
        switch (this.U) {
            case 2:
                return this.V.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ da6(int i, Runnable runnable) {
        this.U = i;
        this.V = runnable;
    }
}
