package defpackage;

import android.media.ImageWriter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bf implements ImageWriter.OnImageReleasedListener, vn7, AutoCloseable {
    public final ImageWriter U;
    public final int V;
    public final ou W = f4a.c(null);

    public bf(ImageWriter imageWriter, int i) {
        this.U = imageWriter;
        this.V = i;
        imageWriter.getMaxImages();
        imageWriter.getFormat();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        if (this.W.a == null) {
            return;
        }
        e83.s();
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(ImageWriter.class))) {
            return this.U;
        }
        return null;
    }

    public final String toString() {
        return "ImageWriter-" + p17.a(this.U.getFormat()) + '-' + ((Object) ("Input-" + this.V));
    }
}
