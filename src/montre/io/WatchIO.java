package montre.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import montre.model.WatchModel;

/**
 * Sauvegarde et chargement du modèle via sérialisation.
 */
public final class WatchIO {
    private WatchIO() {
    }

    public static void save(WatchModel model, File file) throws IOException {
        ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file));
        try {
            output.writeObject(model);
        } finally {
            output.close();
        }
    }

    public static WatchModel load(File file) throws IOException, ClassNotFoundException {
        ObjectInputStream input = new ObjectInputStream(new FileInputStream(file));
        try {
            return (WatchModel) input.readObject();
        } finally {
            input.close();
        }
    }
}
