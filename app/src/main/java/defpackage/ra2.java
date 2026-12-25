package defpackage;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra2 extends o8a {
    public final Object b = new Object();
    public final ExecutorService c = Executors.newFixedThreadPool(4, new rh0(1));
    public volatile Handler d;
}
