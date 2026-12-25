package defpackage;

import android.graphics.Matrix;
import android.media.Image;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ze implements us3 {
    public final Image U;
    public final i36[] V;
    public final sw W;

    public ze(Image image) {
        this.U = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.V = new i36[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.V[i] = new i36(7, planes[i]);
            }
        } else {
            this.V = new i36[0];
        }
        this.W = new sw(u77.b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // defpackage.us3
    public final Image N() {
        return this.U;
    }

    @Override // defpackage.us3
    public final int b() {
        return this.U.getHeight();
    }

    @Override // defpackage.us3
    public final int c() {
        return this.U.getWidth();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    @Override // defpackage.us3
    public final int getFormat() {
        return this.U.getFormat();
    }

    @Override // defpackage.us3
    public final ts3[] p() {
        return this.V;
    }

    @Override // defpackage.us3
    public final js3 w() {
        return this.W;
    }
}
