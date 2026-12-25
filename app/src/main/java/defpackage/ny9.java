package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ny9 {
    public static IOException a(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException b(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return a(file, iOException);
        }
        if (!parentFile.exists()) {
            return a(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
            }
            return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
        }
        return parentFile.canWrite() ? a(file, iOException) : a(file, iOException);
    }

    public static final byte c(char c) {
        if (c < '~') {
            return n91.b[c];
        }
        return (byte) 0;
    }

    public static final lu4 d(lu4 lu4Var, float f) {
        return f == 0.0f ? lu4Var : j89.c(lu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, null, false, null, 1048319);
    }

    public static final String e(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }
}
