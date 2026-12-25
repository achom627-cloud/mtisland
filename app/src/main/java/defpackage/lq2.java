package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lq2 implements Runnable {
    public static final /* synthetic */ lq2 V = new lq2(1);
    public final /* synthetic */ int U;

    public /* synthetic */ lq2(int i) {
        this.U = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (iq2.d()) {
                        iq2.a().e();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 1:
            default:
                return;
        }
    }

    private final /* synthetic */ void a() {
    }

    private final void b() {
    }
}
