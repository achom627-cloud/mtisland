package defpackage;

import android.media.AudioFormat;
import android.os.ParcelFileDescriptor;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class su implements Closeable {
    public final ParcelFileDescriptor U;
    public final AudioFormat V;

    public su(ParcelFileDescriptor parcelFileDescriptor, AudioFormat audioFormat) {
        this.U = parcelFileDescriptor;
        this.V = audioFormat;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = this.U;
        if (parcelFileDescriptor != null) {
            parcelFileDescriptor.close();
        }
    }
}
