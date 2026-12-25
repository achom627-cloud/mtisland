package defpackage;

import android.util.LruCache;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sv7 {
    public static final LruCache a = new LruCache(32);

    public static File a(File file) {
        file.getClass();
        return new File(uq1.k(file.getPath(), ".levels"));
    }

    public static void b(File file, float[] fArr) {
        file.getClass();
        try {
            File fileA = a(file);
            int length = fArr.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (xu9.b(fArr[i], 0.0f, 1.0f) * 255.0f);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ip8.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
