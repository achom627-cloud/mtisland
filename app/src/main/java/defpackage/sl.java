package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl implements Choreographer.FrameCallback {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ sl(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.U = 2;
        this.V = context;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((Runnable) obj).run();
                break;
            case 1:
                da2 da2Var = af2.a;
                ((wl0) obj).I(yj4.a, Long.valueOf(j));
                break;
            default:
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new eo((Context) obj, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }

    public /* synthetic */ sl(int i, Runnable runnable) {
        this.U = i;
        this.V = runnable;
    }
}
