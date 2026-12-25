package defpackage;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w63 implements us3 {
    public final us3 V;
    public final Object U = new Object();
    public final HashSet W = new HashSet();

    public w63(us3 us3Var) {
        this.V = us3Var;
    }

    @Override // defpackage.us3
    public final Image N() {
        return this.V.N();
    }

    @Override // defpackage.us3
    public int b() {
        return this.V.b();
    }

    @Override // defpackage.us3
    public int c() {
        return this.V.c();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        HashSet hashSet;
        this.V.close();
        synchronized (this.U) {
            hashSet = new HashSet(this.W);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((v63) it.next()).a(this);
        }
    }

    public final void g(v63 v63Var) {
        synchronized (this.U) {
            this.W.add(v63Var);
        }
    }

    @Override // defpackage.us3
    public final int getFormat() {
        return this.V.getFormat();
    }

    @Override // defpackage.us3
    public ts3[] p() {
        return this.V.p();
    }

    @Override // defpackage.us3
    public js3 w() {
        return this.V.w();
    }
}
